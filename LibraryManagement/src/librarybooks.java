import java.sql.*; // 1. 이 줄이 맨 위에 꼭 있어야 합니다!

public class librarybooks {
    // 2. 반드시 아래처럼 'public void selectAllBooks() {' 로 시작해야 합니다.
    public void selectAllBooks() {
        String url = "jdbc:mariadb://192.168.100.20:3306/library";
        String user = "root";
        String password = "security";

        // [보안 패치] 실행할 쿼리문을 미리 준비합니다.
        String sql = "SELECT * FROM books";

        try {
            // 드라이버 로드
            Class.forName("org.mariadb.jdbc.Driver");

            // [보안 패치] Statement 대신 안전한 PreparedStatement를 사용하도록 수정했습니다.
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