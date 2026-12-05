-- Sample rows, each inserted only if it is not there yet
INSERT INTO book (title, author, isbn, category, total_copies, available_copies)
  SELECT 'Clean Code','Robert C. Martin','9780132350884','Programming',3,3 FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM book WHERE isbn='9780132350884');
INSERT INTO book (title, author, isbn, category, total_copies, available_copies)
  SELECT 'Effective Java','Joshua Bloch','9780134685991','Programming',2,2 FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM book WHERE isbn='9780134685991');
INSERT INTO book (title, author, isbn, category, total_copies, available_copies)
  SELECT 'The Alchemist','Paulo Coelho','9780062315007','Fiction',4,4 FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM book WHERE isbn='9780062315007');
INSERT INTO book (title, author, isbn, category, total_copies, available_copies)
  SELECT 'Wings of Fire','A. P. J. Abdul Kalam','9788173711466','Biography',3,3 FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM book WHERE isbn='9788173711466');
INSERT INTO member (name, email, phone)
  SELECT 'Aarav Sharma','aarav@example.com','9876543210' FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM member WHERE email='aarav@example.com');
INSERT INTO member (name, email, phone)
  SELECT 'Priya Nair','priya@example.com','9123456780' FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM member WHERE email='priya@example.com');
