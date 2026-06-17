import java.sql.*;

public class librarybooks {
    public void selectAllBooks() {
        String url = "jdbc:mariadb://192.168.100.20:3306/library";

        // [보안 패치] DB 계정 정보를 소스코드에 직접 적지 않고 시스템 환경변수에서 안전하게 가져옵니다.
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        String sql = "SELECT * FROM books";

        try {
            Class.forName("org.mariadb.jdbc.Driver");

            try (Connection conn = DriverManager.getConnection(url, user, password);
                 PreparedStatement pstmt = conn.prepareStatement(sql);
                 ResultSet rs = pstmt.executeQuery()) {

                System.out.println("\n[ 도서 목록 조회 결과 ]");
                System.out.println("--------------------------------------------------");
                System.out.printf("%-3s | %-15s | %-15s | %-5s\n", "ID", "제목", "저자", "상태");
                System.out.println("--------------------------------------------------");

                while (rs.next()) {
                    int id = rs.getInt("book_id");
                    String title = rs.getString("title");
                    String author = rs.getString("author");
                    int available = rs.getInt("is_available");
                    String status = (available == 1) ? "대출 가능" : "대출 중";

                    System.out.printf("%-3d | %-15s | %-15s | %-5s\n", id, title, author, status);
                }
                System.out.println("--------------------------------------------------");
            }
        } catch (Exception e) {
            System.out.println("❌ 에러 발생: " + e.getMessage());
            e.printStackTrace();
        }
    }
}