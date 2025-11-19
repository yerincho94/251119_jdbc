package kr.java.jdbc.util;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

// DB를 사용한다?
// 1. Driver -> Connection (최소 한개만 만들어도됨)
// 2. Connection -> Sql Query
public class DBUtil {
    public static Connection getConnection() {
        System.out.println("DB Connection 시작");
        try {
            // 1단계 - 드라이버를 인식
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 2단계
            Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
            String DB_URL = dotenv.get("DB_URL");
            String DB_USER = dotenv.get("DB_USER");
            String DB_PW = dotenv.get("DB_PW");
            // Properties - 유사 map (key, value)
            Properties properties = new Properties();
            properties.setProperty("user", DB_USER);
            properties.setProperty("password", DB_PW);

            Connection conn =  DriverManager.getConnection(
                    DB_URL,
//                    DB_USER,
//                    DB_PW
                    properties
            );
            System.out.println("DB Connection 성공");
            return conn;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
