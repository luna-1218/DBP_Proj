//DBP와 JAVA의 연결 코드

import java.io.FileInputStream;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBConnection {
    public static void main(String[] args) {
        System.out.println("실행 성공!");


        try {
            // DB 접속 정보는 프로젝트 폴더의 db.properties에서 읽습니다. (GitHub에 올라가지 않아요)
            Properties props = new Properties();
            try (FileInputStream in = new FileInputStream("db.properties")) {
                props.load(in);
            }

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn =
                    DriverManager.getConnection(
                            props.getProperty("db.url"),
                            props.getProperty("db.user"),
                            props.getProperty("db.password")
                    );

            System.out.println("DB 연결 성공!");

            conn.close();

        } catch (Exception e) {

            System.out.println("DB 연결 실패");
            e.printStackTrace();
        }
    }
}