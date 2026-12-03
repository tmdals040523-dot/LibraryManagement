package project;

// 도서 한 권의 정보와 대여 상태를 관리하는 클래스
public class Book {
    private final int id;// 도서 고유 번호
    private String title;// 도서 제목
    private String author;// 도서 저자
    private int borrowerId; // 0: 대여 가능, 그 외: 대여한 이용자 번호

    // 도서 객체를 생성할 때 번호, 제목, 저자를 전달받아 초기화하는 생성자
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.borrowerId = 0;// 새로 등록한 도서는 아직 대여되지 않았으므로 0으로 초기화
    }

    public int getId() { return id; }// 도서 번호 반환
    public String getTitle() { return title; }// 도서 제목 반환
    public String getAuthor() { return author; }// 도서 저자 반환
    public int getBorrowerId() { return borrowerId; }// 현재 대여한 이용자의 번호를 반환한다. 0은 미대여 상태
    public boolean isBorrowed() { return borrowerId != 0; }// 대여자 번호가 0이 아니면 true, 0이면 false를 반환

    // 도서 번호는 유지하고 제목과 저자만 수정
    public void update(String title, String author) {
        this.title = title;
        this.author = author;
    }
    // 이용자 번호를 받아 도서의 대여 상태를 변경
    public void borrow(int memberId) {
        if (isBorrowed()) {
            System.out.println("이미 대여 중인 도서입니다.");
        }
        else if (memberId <= 0) {
            System.out.println("잘못된 이용자 번호입니다.");
        }
        else {
            borrowerId = memberId;
        }
    }

    // 도서 반납
    public void returnBook() {
        // 대여 중인 도서인지 확인
        if (isBorrowed()) {
            borrowerId = 0; // 대여 가능 상태로 변경
        }
        else {
            System.out.println("대여 중인 도서가 아닙니다.");
        }
    }
    // 도서 정보를 문자열로 반환
    @Override
    public String toString() {
        String state;
        // 대여 상태에 따라 문자열 설정
        if (isBorrowed()) {
            state = "대여 중 (이용자 " + borrowerId + ")";
        }
        else {
            state = "대여 가능";
        }
        return id + " | " + title + " | " + author + " | " + state;
    }

}
