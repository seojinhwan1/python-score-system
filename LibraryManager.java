import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class LibraryManager {
    // 취약점 1: 데이터베이스 접속 비밀번호가 소스코드에 그대로 노출됨 (하드코딩 취약점)
    private static final String DB_URL = "jdbc:mysql://localhost:3306/library";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "secret_password_1234"; 

    public void searchBook(String title) {
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            Statement stmt = conn.createStatement();
            
            // 취약점 2: 사용자가 입력한 title을 그대로 SQL문에 더함 (SQL Injection 취약점)
            String query = "SELECT * FROM books WHERE title = '" + title + "'";
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                System.out.println("도서명: " + rs.getString("title") + ", 저자: " + rs.getString("author"));
            }
            
            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        manager.searchBook("자바의 정석");
    }
}
