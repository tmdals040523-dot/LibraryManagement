package project;

// 도서관 이용자 한 명의 정보를 표현하는 클래스
public class Member {
    private int id;// 이용자 고유 번호
    private String name;// 이용자의 이름
    // 이용자 번호와 이름을 전달받아 객체를 초기화하는 생성자
    public Member(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public int getId() { return id; }// 이용자 번호를 반환
    public String getName() { return name; }// 이용자 이름을 반환
    public String toString() { return id + " | " + name; }// 번호와 이름을 출력용 문자열로 반환
}
