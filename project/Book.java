package project;

// 도서 한 권의 정보와 대여 상태를 관리하는 클래스
public class Book {
    private final int id;
    private String title;
    private String author;
    private int borrowerId; // 0: 대여 가능, 그 외: 대여한 이용자 번호

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.borrowerId = 0;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getBorrowerId() { return borrowerId; }
    public boolean isBorrowed() { return borrowerId != 0; }

    // 도서 번호는 유지하고 제목과 저자만 수정
    public void update(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void borrow(int memberId) {
        if (isBorrowed()) {
            throw new IllegalArgumentException("이미 대여 중인 도서입니다.");
        }
        if (memberId <= 0) {
            throw new IllegalArgumentException("잘못된 이용자 번호입니다.");
        }
        borrowerId = memberId;
    }

    public void returnBook() {
        if (!isBorrowed()) {
            throw new IllegalArgumentException("대여 중인 도서가 아닙니다.");
        }
        borrowerId = 0;
    }

    @Override
    public String toString() {
        String state = isBorrowed() ? "대여 중 (이용자 " + borrowerId + ")" : "대여 가능";
        return id + " | " + title + " | " + author + " | " + state;
    }
}
