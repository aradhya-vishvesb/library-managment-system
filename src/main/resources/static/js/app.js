// Plain JavaScript for JSP pages: live table search, delete confirm, auto-hide alerts
document.addEventListener("DOMContentLoaded", () => {
  const search = document.querySelector("[data-filter]");
  if (search) search.addEventListener("input", () => {
    const q = search.value.toLowerCase();
    document.querySelectorAll(search.dataset.filter + " tbody tr").forEach((tr) => {
      tr.style.display = tr.textContent.toLowerCase().includes(q) ? "" : "none";
    });
  });
  document.querySelectorAll("form[data-confirm]").forEach((f) =>
    f.addEventListener("submit", (e) => { if (!confirm(f.dataset.confirm)) e.preventDefault(); }));
  document.querySelectorAll(".alert").forEach((a) => setTimeout(() => (a.style.display = "none"), 4000));
});
