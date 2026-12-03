package project;

import java.util.ArrayList;

// 도서와 이용자의 정보를 관리하는 클래스
public class Library {
    // 도서 객체를 저장하는 ArrayList
    private ArrayList<Book> books = new ArrayList<Book>();
    // 이용자 객체를 저장하는 ArrayList
    private ArrayList<Member> members = new ArrayList<Member>();
    // 전체 도서 목록 반환
    public ArrayList<Book> getBooks() {
        return books;
    }
    // 전체 이용자 목록 반환
    public ArrayList<Member> getMembers() {
        return members;
    }
    // 도서 번호를 이용하여 도서 검색
    public Book findBook(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                return books.get(i);
            }
        }
        // 도서가 존재하지 않는 경우
        return null;
    }
    // 이용자 번호를 이용하여 이용자 검색
    public Member findMember(int id) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId() == id) {
                return members.get(i);
            }
        }
        // 이용자가 존재하지 않는 경우
        return null;
    }
    // 문자열이 올바르게 입력되었는지 검사
    private boolean validText(String text) {
        // 문자열이 존재하지 않는 경우
        if (text == null) {
            return false;
        }
        // 빈 문자열 또는 공백만 입력한 경우
        if (text.trim().length() == 0) {
            return false;
        }
        // 파일 저장에 사용되는 구분 문자가 포함된 경우
        if (text.contains("|")) {
            return false;
        }
        // 줄바꿈 문자가 포함된 경우
        if (text.contains("\n") || text.contains("\r")) {
            return false;
        }
        return true;
    }
    // 1. 도서 등록
    public boolean addBook(int id, String title, String author) {
        // 도서 번호가 양수가 아닌 경우
        if (id <= 0) {
            System.out.println("도서 번호는 양수여야 합니다.");
            return false;
        }
        // 동일한 번호의 도서가 존재하는 경우
        if (findBook(id) != null) {
            System.out.println("이미 등록된 도서 번호입니다.");
            return false;
        }
        // 제목 또는 저자가 올바르지 않은 경우
        if (!validText(title) || !validText(author)) {
            System.out.println("제목과 저자를 올바르게 입력하세요.");
            return false;
        }
        // 새로운 도서 객체 생성
        Book b = new Book(id, title.trim(), author.trim());
        // 도서 목록에 객체 추가
        books.add(b);
        return true;
    }
    // 2. 제목 또는 저자로 도서 검색
    public ArrayList<Book> searchBooks(String keyword) {
        // 검색 결과를 저장할 ArrayList 생성
        ArrayList<Book> result = new ArrayList<Book>();
        // 빈 검색어를 입력한 경우
        if (keyword.trim().length() == 0) {
            return result;
        }
        // 영문 대소문자 구분 없이 검색하기 위해 소문자로 변환
        keyword = keyword.toLowerCase();
        // 전체 도서 목록 순회
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            String title = b.getTitle().toLowerCase();
            String author = b.getAuthor().toLowerCase();
            // 제목 또는 저자에 검색어가 포함되어 있는지 확인
            if (title.contains(keyword) || author.contains(keyword)) {
                result.add(b);
            }
        }
        return result;
    }
    // 3. 도서 정보 수정
    public boolean updateBook(int id, String title, String author) {
        Book b = findBook(id);
        // 도서가 존재하지 않는 경우
        if (b == null) {
            System.out.println("존재하지 않는 도서입니다.");
            return false;
        }
        // 새로운 제목 또는 저자가 올바르지 않은 경우
        if (!validText(title) || !validText(author)) {
            System.out.println("제목과 저자를 올바르게 입력하세요.");
            return false;
        }
        // 도서 정보 수정
        b.update(title.trim(), author.trim());
        return true;
    }
    // 4. 도서 삭제
    public boolean deleteBook(int id) {
        Book b = findBook(id);
        // 도서가 존재하지 않는 경우
        if (b == null) {
            System.out.println("존재하지 않는 도서입니다.");
            return false;
        }
        // 대여 중인 도서는 삭제 불가능
        if (b.isBorrowed()) {
            System.out.println("대여 중인 도서는 삭제할 수 없습니다.");
            return false;
        }
        // 도서 목록에서 해당 객체 삭제
        books.remove(b);
        return true;
    }
    // 5. 이용자 등록
    public boolean addMember(int id, String name) {
        // 이용자 번호가 양수가 아닌 경우
        if (id <= 0) {
            System.out.println("이용자 번호는 양수여야 합니다.");
            return false;
        }
        // 동일한 번호의 이용자가 존재하는 경우
        if (findMember(id) != null) {
            System.out.println("이미 등록된 이용자 번호입니다.");
            return false;
        }
        // 이름이 올바르지 않은 경우
        if (!validText(name)) {
            System.out.println("이름을 올바르게 입력하세요.");
            return false;
        }
        // 새로운 이용자 객체 생성
        Member m = new Member(id, name.trim());
        // 이용자 목록에 객체 추가
        members.add(m);
        return true;
    }
    // 6. 이용자 삭제
    public boolean deleteMember(int id) {
        Member m = findMember(id);
        // 이용자가 존재하지 않는 경우
        if (m == null) {
            System.out.println("존재하지 않는 이용자입니다.");
            return false;
        }
        // 해당 이용자가 대여한 도서가 있는지 검사
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getBorrowerId() == id) {
                System.out.println("대여한 도서가 있는 이용자는 삭제할 수 없습니다.");
                return false;
            }
        }
        // 이용자 목록에서 해당 객체 삭제
        members.remove(m);
        return true;
    }
    // 7. 도서 대여
    public boolean borrowBook(int bookId, int memberId) {
        // 대여하려는 도서와 이용자 검색
        Book b = findBook(bookId);
        Member m = findMember(memberId);
        // 도서가 존재하지 않는 경우
        if (b == null) {
            System.out.println("존재하지 않는 도서입니다.");
            return false;
        }
        // 이용자가 존재하지 않는 경우
        if (m == null) {
            System.out.println("존재하지 않는 이용자입니다.");
            return false;
        }
        // 이미 대여 중인 도서인 경우
        if (b.isBorrowed()) {
            System.out.println("이미 대여 중인 도서입니다.");
            return false;
        }
        // Book 클래스의 borrow 메소드를 호출하여 대여 처리
        b.borrow(memberId);
        return true;
    }
    // 8. 도서 반납
    public boolean returnBook(int id) {
        // 반납하려는 도서 검색
        Book b = findBook(id);
        // 도서가 존재하지 않는 경우
        if (b == null) {
            System.out.println("존재하지 않는 도서입니다.");
            return false;
        }
        // 대여 중인 도서가 아닌 경우
        if (!b.isBorrowed()) {
            System.out.println("대여 중인 도서가 아닙니다.");
            return false;
        }
        // Book 클래스의 returnBook 메소드를 호출하여 반납 처리
        b.returnBook();

        return true;
    }
    // 9. 대여 중인 도서 목록 반환
    public ArrayList<Book> getBorrowedBooks() {
        // 대여 중인 도서를 저장할 ArrayList 생성
        ArrayList<Book> result = new ArrayList<Book>();
        // 전체 도서 목록 순회
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            // 대여 중인 도서만 결과 목록에 추가
            if (b.isBorrowed()) {
                result.add(b);
            }
        }
        return result;
    }
}