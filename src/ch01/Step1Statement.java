package ch01;

import java.math.BigDecimal;
import java.sql.*;

public class Step1Statement {
    public static void main(String[] args) {
     String url = "jdbc:mysql://localhost:3306/shop?serverTimezone=Asia/Seoul";
     String user = System.getenv("DB_USER");
     String password = System.getenv("DB_PASSWORD");
        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            // 1. Connection 객체 필요 - 생성 - 세션 생성 (논리적으로 연결된 상태를 의미함)
            // 2. Statement 객체 필요 (문자열을 쿼리 객체로 변경해줌)
            // 3. ResultSet 객체 필요 (뭐리가 실행되면 결과 집합을 담고 있음)
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM product");
            System.out.println("===== 상품 목록 출력 =====");

            // rs.next() 다음 행이 존재하는가? 있으면 true 없으면 false
            while (rs.next()) {
               int id = rs.getInt("id");
               int categoryId = rs.getInt("category_id");
               String name = rs.getString("name");
               BigDecimal price = rs.getBigDecimal("price");
               int stock = rs.getInt("stock");
               String description = rs.getString("description");
               Date date = rs.getDate("created_at");

               System.out.println
                       ("\uD83D\uDCE6 상품 ID : " + id +
                        " | \uD83D\uDCC2 카테고리 ID : " + categoryId +
                        " | \uD83C\uDFF7\uFE0F 상품명 : " + name +
                        " | \uD83D\uDCB0 가격 : " + price +
                        " | \uD83D\uDCCA 재고 : " + stock +
                        " | \uD83D\uDCDD 설명 : " + description +
                        " | ⏰ 생성 날짜 및 시간 : " + date + " | ");

            }

        } catch (SQLException e) {
            System.err.println("오류 발생 : " +e.getMessage());
            System.out.println("SQLState : "  +e.getSQLState());
        }


    }
}
