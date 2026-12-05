// React single-page view that talks to the Spring Boot REST API (/api/*)
const { useState, useEffect } = React;

const api = {
  get: (u) => fetch("/api" + u).then((r) => r.json()),
  post: (u, body) => fetch("/api" + u, { method: "POST", headers: { "Content-Type": "application/json" }, body: JSON.stringify(body || {}) })
    .then(async (r) => { const d = await r.json(); if (!r.ok) throw new Error(d.error || "Request failed"); return d; }),
};

function Stat({ label, value, danger }) {
  return <div className={"panel stat" + (danger ? " danger" : "")}><small>{label}</small><b>{value}</b></div>;
}

function App() {
  const [stats, setStats] = useState({});
  const [books, setBooks] = useState([]);
  const [members, setMembers] = useState([]);
  const [loans, setLoans] = useState([]);
  const [tab, setTab] = useState("books");
  const [q, setQ] = useState("");
  const [msg, setMsg] = useState(null);
  const [form, setForm] = useState({ title: "", author: "", isbn: "", category: "", totalCopies: 1 });
  const [issue, setIssue] = useState({ bookId: "", memberId: "" });

  const load = () => Promise.all([api.get("/stats"), api.get("/books"), api.get("/members"), api.get("/loans")])
    .then(([s, b, m, l]) => { setStats(s); setBooks(b); setMembers(m); setLoans(l); });
  useEffect(() => { load(); }, []);
  const flash = (text, err) => { setMsg({ text, err }); setTimeout(() => setMsg(null), 3500); };

  const addBook = (e) => { e.preventDefault();
    api.post("/books", { ...form, totalCopies: Number(form.totalCopies) }).then(() => {
      flash("Book added"); setForm({ title: "", author: "", isbn: "", category: "", totalCopies: 1 }); load(); }); };
  const doIssue = (e) => { e.preventDefault();
    api.post("/loans", { bookId: Number(issue.bookId), memberId: Number(issue.memberId) })
      .then(() => { flash("Book issued for 14 days"); setIssue({ bookId: "", memberId: "" }); load(); })
      .catch((err) => flash(err.message, true)); };
  const doReturn = (id) => api.post(`/loans/${id}/return`).then(() => { flash("Book returned"); load(); });

  const shown = books.filter((b) => `${b.title} ${b.author} ${b.isbn || ""}`.toLowerCase().includes(q.toLowerCase()));
  const status = (l) => (l.returned ? "returned" : l.overdue ? "overdue" : "issued");

  return (
    <>
      <header className="nav">
        <a className="brand" href="/">SHELFWISE</a>
        <nav>
          <a href="/">JSP Dashboard</a>
          {["books", "loans"].map((t) => (
            <a key={t} href="#" className={tab === t ? "active" : ""} onClick={(e) => { e.preventDefault(); setTab(t); }}>
              {t === "books" ? "Books" : "Issue / Return"}</a>))}
        </nav>
      </header>
      <main className="container">
        <h1>React Command Deck</h1>
        {msg && <div className={"alert" + (msg.err ? " err" : "")}>{msg.text}</div>}
        <div className="stats">
          <Stat label="Titles" value={stats.books ?? "-"} />
          <Stat label="Members" value={stats.members ?? "-"} />
          <Stat label="Issued now" value={stats.issued ?? "-"} />
          <Stat label="Overdue" value={stats.overdue ?? "-"} danger />
        </div>

        {tab === "books" && <>
          <form className="row panel" onSubmit={addBook}>
            <input required placeholder="Title" value={form.title} onChange={(e) => setForm({ ...form, title: e.target.value })} />
            <input required placeholder="Author" value={form.author} onChange={(e) => setForm({ ...form, author: e.target.value })} />
            <input placeholder="ISBN" value={form.isbn} onChange={(e) => setForm({ ...form, isbn: e.target.value })} />
            <input placeholder="Category" value={form.category} onChange={(e) => setForm({ ...form, category: e.target.value })} />
            <input type="number" min="1" style={{ flex: "0 1 90px" }} value={form.totalCopies} onChange={(e) => setForm({ ...form, totalCopies: e.target.value })} />
            <button className="btn">Add book</button>
          </form>
          <form className="row"><input placeholder="Search title, author or ISBN..." value={q} onChange={(e) => setQ(e.target.value)} /></form>
          <div className="panel"><table>
            <thead><tr><th>Title</th><th>Author</th><th>Category</th><th>Available</th></tr></thead>
            <tbody>{shown.map((b) => <tr key={b.id}><td>{b.title}</td><td>{b.author}</td><td>{b.category}</td><td>{b.availableCopies} / {b.totalCopies}</td></tr>)}</tbody>
          </table></div>
        </>}

        {tab === "loans" && <>
          <form className="row panel" onSubmit={doIssue}>
            <select required value={issue.bookId} onChange={(e) => setIssue({ ...issue, bookId: e.target.value })}>
              <option value="">Choose a book</option>
              {books.filter((b) => b.availableCopies > 0).map((b) => <option key={b.id} value={b.id}>{b.title}</option>)}
            </select>
            <select required value={issue.memberId} onChange={(e) => setIssue({ ...issue, memberId: e.target.value })}>
              <option value="">Choose a member</option>
              {members.map((m) => <option key={m.id} value={m.id}>{m.name}</option>)}
            </select>
            <button className="btn">Issue book</button>
          </form>
          <div className="panel"><table>
            <thead><tr><th>Book</th><th>Member</th><th>Due</th><th>Status</th><th>Fine (Rs)</th><th></th></tr></thead>
            <tbody>{loans.map((l) => <tr key={l.id}>
              <td>{l.book.title}</td><td>{l.member.name}</td><td>{l.dueDate}</td>
              <td><span className={"badge " + status(l)}>{status(l)}</span></td><td>{l.fine}</td>
              <td>{!l.returned && <button className="btn ghost" onClick={() => doReturn(l.id)}>Return</button>}</td>
            </tr>)}</tbody>
          </table></div>
        </>}
      </main>
    </>
  );
}

ReactDOM.createRoot(document.getElementById("root")).render(<App />);
