package project;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main {

    // 메뉴 출력
    public static void printMenu() {
        System.out.println("\n===== 도서 · 대여 관리 프로그램 =====");
        System.out.println("1. 도서 등록");
        System.out.println("2. 전체 도서 조회");
        System.out.println("3. 도서 검색");
        System.out.println("4. 도서 수정");
        System.out.println("5. 도서 삭제");
        System.out.println("6. 이용자 등록");
        System.out.println("7. 이용자 조회");
        System.out.println("8. 도서 대여");
        System.out.println("9. 도서 반납");
        System.out.println("10. 대여 현황 조회");
        System.out.println("11. 이용자 삭제");
        System.out.println("12. 파일 저장");
        System.out.println("0. 저장 후 종료");
    }

    // 도서 목록 출력
    public static void printBooks(ArrayList<Book> books) {
        if (books.size() == 0) {
            System.out.println("해당하는 도서가 없습니다.");
        }

        for (int i = 0; i < books.size(); i++) {
            System.out.println(books.get(i));
        }
    }

    // 이용자 목록 출력
    public static void printMembers(ArrayList<Member> members) {
        if (members.size() == 0) {
            System.out.println("등록된 이용자가 없습니다.");
        }

        for (int i = 0; i < members.size(); i++) {
            System.out.println(members.get(i));
        }
    }

    // 대여 현황 출력
    public static void printLoans(Library library) {
        ArrayList<Book> borrowed = library.getBorrowedBooks();

        System.out.println("전체 도서: "
                + library.getBooks().size() + "권");

        System.out.println("대여 중: "
                + borrowed.size() + "권");

        for (int i = 0; i < borrowed.size(); i++) {
            Book b = borrowed.get(i);
            Member m = library.findMember(b.getBorrowerId());

            System.out.println(b + " | 대여자: " + m.getName());
        }
    }

    public static void main(String[] args) {

        FileManager fm = new FileManager("library.txt");

        // 기존 파일에서 데이터 불러오기
        Library library = fm.load();

        if (library == null) {
            System.out.println("데이터 불러오기 실패");
            return;
        }

        Scanner sc = new Scanner(System.in);

        while (true) {

            printMenu();

            System.out.print("메뉴 선택: ");

            if (!sc.hasNext()) {
                sc.close();
                return;
            }

            try {
                int menu = sc.nextInt();
                sc.nextLine();

                // 데이터 변경 여부
                boolean changed = false;

                switch (menu) {

                    // 1. 도서 등록
                    case 1: {
                        System.out.print("도서 번호: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("제목: ");
                        String title = sc.nextLine();

                        System.out.print("저자: ");
                        String author = sc.nextLine();

                        changed = library.addBook(id, title, author);
                        break;
                    }

                    // 2. 전체 도서 조회
                    case 2: {
                        printBooks(library.getBooks());
                        break;
                    }

                    // 3. 도서 검색
                    case 3: {
                        System.out.print("검색어: ");
                        String keyword = sc.nextLine();

                        printBooks(library.searchBooks(keyword));
                        break;
                    }

                    // 4. 도서 수정
                    case 4: {
                        System.out.print("수정할 도서 번호: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("새 제목: ");
                        String title = sc.nextLine();

                        System.out.print("새 저자: ");
                        String author = sc.nextLine();

                        changed = library.updateBook(id, title, author);
                        break;
                    }

                    // 5. 도서 삭제
                    case 5: {
                        System.out.print("삭제할 도서 번호: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        changed = library.deleteBook(id);
                        break;
                    }

                    // 6. 이용자 등록
                    case 6: {
                        System.out.print("이용자 번호: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("이용자 이름: ");
                        String name = sc.nextLine();

                        changed = library.addMember(id, name);
                        break;
                    }

                    // 7. 이용자 조회
                    case 7: {
                        printMembers(library.getMembers());
                        break;
                    }

                    // 8. 도서 대여
                    case 8: {
                        System.out.print("대여할 도서 번호: ");
                        int bookId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("이용자 번호: ");
                        int memberId = sc.nextInt();
                        sc.nextLine();

                        changed = library.borrowBook(bookId, memberId);
                        break;
                    }

                    // 9. 도서 반납
                    case 9: {
                        System.out.print("반납할 도서 번호: ");
                        int bookId = sc.nextInt();
                        sc.nextLine();

                        changed = library.returnBook(bookId);
                        break;
                    }

                    // 10. 대여 현황 조회
                    case 10: {
                        printLoans(library);
                        break;
                    }

                    // 11. 이용자 삭제
                    case 11: {
                        System.out.print("삭제할 이용자 번호: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        changed = library.deleteMember(id);
                        break;
                    }

                    // 12. 파일 저장
                    case 12: {
                        if (fm.save(library)) {
                            System.out.println("파일 저장 완료");
                        }
                        break;
                    }

                    // 0. 프로그램 종료
                    case 0: {
                        if (fm.save(library)) {
                            System.out.println("저장 완료. 프로그램 종료");
                            sc.close();
                            return;
                        }
                        break;
                    }

                    default: {
                        System.out.println("잘못된 메뉴 번호입니다.");
                    }
                }

                // 데이터가 변경되면 자동 저장
                if (changed) {
                    System.out.println("처리 완료");

                    if (fm.save(library)) {
                        System.out.println("자동 저장 완료");
                    }
                }

            } catch (InputMismatchException e) {
                System.out.println("정수를 입력하세요.");
                sc.nextLine();
            }
        }
    }
}