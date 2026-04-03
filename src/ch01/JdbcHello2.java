package ch01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcHello2 {
    public static void main(String[] args) {
        // 연결 정보
        String url = "jdbc:mysql://localhost:3306/shop?serverTimezone=Asia/Seoul";
        String user = "xxxxxxxxxxxxxxxx";
        String password = "xxxxxxxxxxxxxxxxxx";
        System.out.println("로컬 컴퓨터에 저장한 환경변수 이름으로 값을 확인 해보자");
        System.out.println("user : " + user);
        System.out.println("password : " + password);

        // 실무에서는 비밀번호 코드를 직접 작성하지 않음
        // 환경변수나 설정 파일 이용 (.env, application.properties, application.ymal)
        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            System.out.println("연결 성공 됨.");
            System.out.println("DB 제품명 : " + connection.getMetaData().getDatabaseProductName());
            System.out.println("DB 버전 : " + connection.getMetaData().getDatabaseProductVersion());


        } catch (SQLException e) {
            System.err.println("DB랑 연결 실패함");
            e.printStackTrace();
        }


    }
}
