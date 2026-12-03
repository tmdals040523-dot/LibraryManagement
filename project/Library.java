package project;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<Book>();
    private ArrayList<Member> members = new ArrayList<Member>();

    public ArrayList<Book> getBooks() { return books; }
    public ArrayList<Member> getMembers() { return members; }

    public Book findBook(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) return books.get(i);
        }
        return null;
    }
    public Member findMember(int id) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId() == id) return members.get(i);
        }
        return null;
    }
    // 파일 구분 문자와 빈 입력 방지
    private boolean validText(String text) {
        return text != null && text.trim().length() > 0
                && !text.contains("|") && !text.contains("\n") && !text.contains("\r");
    }
    private boolean fail(String message) {
        System.out.println(message);
        return false;
    }
    public boolean addBook(int id, String title, String author) {
        if (id <= 0) return fail("도서 번호는 양수여야 합니다.");
        if (findBook(id) != null) return fail("이미 등록된 도서 번호입니다.");
        if (!validText(title) || !validText(author)) return fail("제목과 저자를 올바르게 입력하세요. (| 사용 불가)");
        books.add(new Book(id, title.trim(), author.trim()));
        return true;
    }
    public ArrayList<Book> searchBooks(String keyword) {
        ArrayList<Book> result = new ArrayList<Book>();
        if (keyword.trim().length() == 0) return result;
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                    b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) result.add(b);
        }
        return result;
    }
    public boolean updateBook(int id, String title, String author) {
        Book b = findBook(id);
        if (b == null) return fail("존재하지 않는 도서입니다.");
        if (!validText(title) || !validText(author)) return fail("제목과 저자를 올바르게 입력하세요. (| 사용 불가)");
        b.update(title.trim(), author.trim());
        return true;
    }
    public boolean deleteBook(int id) {
        Book b = findBook(id);
        if (b == null) return fail("존재하지 않는 도서입니다.");
        if (b.isBorrowed()) return fail("대여 중인 도서는 삭제할 수 없습니다.");
        books.remove(b);
        return true;
    }
    public boolean addMember(int id, String name) {
        if (id <= 0) return fail("이용자 번호는 양수여야 합니다.");
        if (findMember(id) != null) return fail("이미 등록된 이용자 번호입니다.");
        if (!validText(name)) return fail("이름을 올바르게 입력하세요. (| 사용 불가)");
        members.add(new Member(id, name.trim()));
        return true;
    }
    public boolean deleteMember(int id) {
        Member m = findMember(id);
        if (m == null) return fail("존재하지 않는 이용자입니다.");
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBorrowerId() == id) return fail("대여한 도서가 있는 이용자는 삭제할 수 없습니다.");
        }
        members.remove(m);
        return true;
    }
    public boolean borrowBook(int bookId, int memberId) {
        Book b = findBook(bookId);
        if (b == null) return fail("존재하지 않는 도서입니다.");
        if (findMember(memberId) == null) return fail("존재하지 않는 이용자입니다.");
        if (b.isBorrowed()) return fail("이미 대여 중인 도서입니다.");
        b.borrow(memberId);
        return true;
    }
    public boolean returnBook(int id) {
        Book b = findBook(id);
        if (b == null) return fail("존재하지 않는 도서입니다.");
        if (!b.isBorrowed()) return fail("대여 중인 도서가 아닙니다.");
        b.returnBook();
        return true;
    }
    public ArrayList<Book> getBorrowedBooks() {
        ArrayList<Book> result = new ArrayList<Book>();
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).isBorrowed()) result.add(books.get(i));
        }
        return result;
    }
}
