package project;

import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private String filename;
    public FileManager(String filename) { this.filename = filename; }

    // FileWriter를 이용하여 이용자, 도서 순서로 저장
    public boolean save(Library library) {
        FileWriter writer = null;
        try {
            writer = new FileWriter(filename);
            ArrayList<Member> members = library.getMembers();
            for (int i = 0; i < members.size(); i++) {
                Member m = members.get(i);
                writer.write("M|" + m.getId() + "|" + m.getName() + "\n");
            }
            ArrayList<Book> books = library.getBooks();
            for (int i = 0; i < books.size(); i++) {
                Book b = books.get(i);
                writer.write("B|" + b.getId() + "|" + b.getTitle() + "|"
                        + b.getAuthor() + "|" + b.getBorrowerId() + "\n");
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
        Library library = new Library();
        File file = new File(filename);
        if (!file.exists()) return library;
        FileReader reader = null;
        try {
            reader = new FileReader(filename);
            int c;
            String line = "";
            while ((c = reader.read()) != -1) {
                if (c == '\n') {
                    if (!loadLine(library, line.trim())) return null;
                    line = "";
                } else {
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
        } finally {
            if (reader != null) {
                try { reader.close(); }
                catch (IOException e) { System.out.println("파일 닫기 실패"); }
            }
        }
    }
    private boolean loadLine(Library library, String line) {
        if (line.length() == 0) return true;
        if (line.charAt(line.length() - 1) == '|') return false;
        String[] data = line.split("\\|");
        if (data.length == 3 && data[0].equals("M")) {
            return library.addMember(Integer.parseInt(data[1]), data[2]);
        } else if (data.length == 5 && data[0].equals("B")) {
            int id = Integer.parseInt(data[1]);
            int borrower = Integer.parseInt(data[4]);
            if (!library.addBook(id, data[2], data[3])) return false;
            if (borrower != 0) return library.borrowBook(id, borrower);
            return true;
        }
        return false;
    }
}

