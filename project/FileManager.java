package project;

import java.io.*;
import java.util.ArrayList;

// 도서, 이용자, 대여 상태를 텍스트 파일에 저장하고 복원하는 클래스
public class FileManager {
    private String filename;
    // 전달받은 파일 이름을 객체의 필드에 저장하는 생성자
    public FileManager(String filename) { this.filename = filename; }

    // FileWriter를 이용하여 이용자, 도서 순서로 저장
    public boolean save(Library library) {
        FileWriter writer = null;
        try {
            writer = new FileWriter(filename);
            // 저장할 이용자 목록을 가져온다.
            ArrayList<Member> members = library.getMembers();
            // 이용자 목록의 각 객체를 순서대로 파일에 기록한다.
            for (int i = 0; i < members.size(); i++) {
                Member m = members.get(i);
                // M은 이용자 구분 표시이며 번호와 이름을 세로줄로 구분하여 한 줄로 저장한다.
                writer.write("M|" + m.getId() + "|" + m.getName() + "\n");
            }
            // 저장할 전체 도서 목록을 가져온다.
            ArrayList<Book> books = library.getBooks();
            // 등록된 도서를 하나씩 파일에 기록한다.
            for (int i = 0; i < books.size(); i++) {
                Book b = books.get(i);
                // B는 도서 구분 표시이며 도서 번호, 제목, 저자, 대여자 번호를 한 줄로 저장한다.
                writer.write("B|" + b.getId() + "|" + b.getTitle() + "|" + b.getAuthor() + "|" + b.getBorrowerId() + "\n");
            }
            writer.close();
            writer = null;
            return true;
        } catch (IOException e) {
            System.out.println("파일 저장 실패");
            return false;
        } finally {
            if (writer != null) {
                try { writer.close(); }
                catch (IOException e) { System.out.println("파일 닫기 실패"); }
            }
        }
    }

    // FileReader의 read()로 문자 단위로 읽고 한 줄씩 복원
    public Library load() {
        // 복원한 데이터를 저장할 빈 도서관 객체를 생성
        Library library = new Library();
        // 파일 경로를 표현하는 File 객체를 생성
        File file = new File(filename);
        // 파일이 없으면 최초 실행으로 간주하고 빈 도서관을 반환
        if (!file.exists()) return library;
        FileReader reader = null;
        try {
            reader = new FileReader(filename);
            // 파일 끝을 뜻하는 -1도 표현하기 위해 int를 사용
            int c;
            // 읽어 온 문자를 한 줄씩 누적할 문자열
            String line = "";
            // 파일 끝(-1)에 도달할 때까지 문자를 하나씩 읽는다.
            while ((c = reader.read()) != -1) {
                // 줄바꿈 문자를 만나면 한 줄의 데이터가 완성된 것으로 판단
                if (c == '\n') {
                    // 한 줄의 앞뒤 공백을 제거하여 복원
                    if (!loadLine(library, line.trim())) return null;
                    line = "";
                } else {
                    // 읽은 정수값을 char로 변환하여 현재 줄에 추가
                    line = line + (char)c;
                }
            }
            if (!loadLine(library, line.trim())) return null;
            reader.close();
            reader = null;
            return library;
        } catch (IOException e) {
            System.out.println("파일 읽기 실패");
            return null;
        } catch (NumberFormatException e) {
            System.out.println("파일의 번호 형식이 잘못되었습니다.");
            return null;
            // 정상 처리 또는 예외 발생 여부와 관계없이 남아 있는 스트림을 정리
        } finally {
            if (reader != null) {
                try { reader.close(); }
                catch (IOException e) { System.out.println("파일 닫기 실패"); }
            }
        }
    }
    // 한 줄의 저장 데이터를 분리하고 형식에 따라 이용자 또는 도서로 복원
    private boolean loadLine(Library library, String line) {
        // 빈 줄은 저장 데이터가 아니므로 건너뛴다.
        if (line.length() == 0) return true;
        // 마지막 필드가 비어 있는 잘못된 저장 형식을 거부
        if (line.charAt(line.length() - 1) == '|') return false;
        // 세로줄을 기준으로 문자열을 배열로 분리
        String[] data = line.split("\\|");
        // M, 이용자 번호, 이름의 세 항목이면 이용자 데이터로 판단
        if (data.length == 3 && data[0].equals("M")) {
            // 문자열 번호를 정수로 바꿔 이용자를 등록하고 성공 여부를 반환
            return library.addMember(Integer.parseInt(data[1]), data[2]);
        }
        // B, 도서 번호, 제목, 저자, 대여자 번호의 다섯 항목이면 도서 데이터
        else if (data.length == 5 && data[0].equals("B")) {
            // 저장된 도서 번호를 정수로 변환
            int id = Integer.parseInt(data[1]);
            // 저장된 대여자 번호를 정수로 변환
            int borrower = Integer.parseInt(data[4]);
            // 도서를 먼저 등록하고 중복 번호 등으로 실패하면 복원을 중단
            if (!library.addBook(id, data[2], data[3])) return false;
            // 대여자 번호가 0이 아니면 기존 대여 상태까지 복원
            if (borrower != 0) return library.borrowBook(id, borrower);
            return true;
        }
        // M 또는 B 형식에 해당하지 않는 데이터는 잘못된 줄로 판단
        return false;
    }
}

