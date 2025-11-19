# JDBC를 사용한 간단한 Spring MVC 게시판 애플리케이션

이 프로젝트는 Spring MVC와 순수 JDBC를 사용하여 구현한 간단한 웹 애플리케이션입니다.

## 프로젝트 구조

```
src/main/java/kr/java/jdbc/
├── WebAppInitializer.java      # Spring Web Application 초기화
├── config/
│   └── WebConfig.java          # Spring MVC 설정
├── controller/
│   └── BoardController.java    # 게시판 관련 웹 요청 처리
├── entity/
│   └── Board.java              # 게시판 데이터 모델 (Record)
├── repository/
│   └── BoardRepository.java    # 데이터베이스 연동 (JDBC)
└── util/
    └── DBUtil.java             # 데이터베이스 연결 유틸리티
```

## 주요 파일 설명

### `WebAppInitializer.java`

- `WebApplicationInitializer`를 구현하여 `web.xml` 없이 서블릿 컨텍스트를 프로그래밍 방식으로 설정합니다.
- `AnnotationConfigWebApplicationContext`를 사용하여 `WebConfig` 설정 클래스를 등록합니다.
- `DispatcherServlet`을 생성하고 서블릿 컨텍스트에 등록하여 모든 요청("/")을 처리하도록 합니다.

### `WebConfig.java`

- `@Configuration`, `@EnableWebMvc`, `@ComponentScan` 애노테이션을 사용하여 Spring MVC 애플리케이션을 설정합니다.
- `configureViewResolvers` 메서드를 오버라이드하여 JSP 뷰 리졸버를 설정합니다. 뷰 파일은 `/WEB-INF/views/` 디렉토리에 위치하며 `.jsp` 확장자를 가집니다.

### `DBUtil.java`

- `dotenv-java` 라이브러리를 사용하여 `.env` 파일에서 데이터베이스 연결 정보를 안전하게 로드합니다.
- `DriverManager.getConnection()`을 사용하여 MySQL 데이터베이스에 대한 `Connection` 객체를 생성하고 반환합니다.
- `.env` 파일에는 `DB_URL`, `DB_USER`, `DB_PW`와 같은 환경 변수를 정의해야 합니다.

### `Board.java`

- Java 14부터 도입된 `record`를 사용하여 불변의 데이터 객체를 간결하게 정의합니다.
- `boardId`, `content`, `createdAt` 필드를 가집니다.

### `BoardController.java`

- `@Controller` 애노테이션을 사용하여 이 클래스가 웹 요청을 처리하는 컨트롤러임을 나타냅니다.
- `BoardRepository`를 의존성 주입받아 사용합니다.
- `@GetMapping`으로 게시글 목록을 조회하고, `@PostMapping`으로 새 게시글을 등록하는 기능을 처리합니다.
- `login` 메서드는 SQL Injection에 안전한 `PreparedStatement`의 사용 예시를 보여주기 위한 로그인 처리 예시입니다.

### `BoardRepository.java`

- `@Repository` 애노테이션을 사용하여 데이터 접근 계층의 컴포넌트임을 나타냅니다.
- 생성자에서 `DBUtil`을 통해 `Connection` 객체를 얻습니다.
- **`login(String username)`**: `PreparedStatement`를 사용하여 SQL Injection 공격을 방지하는 방법을 보여줍니다. `?`를 파라미터 플레이스홀더로 사용하고 `setString` 메서드로 값을 바인딩하여 쿼리와 데이터를 분리합니다.
- **`save(String content)`**: `Statement`와 문자열 포매팅(`formatted`)을 사용하여 SQL 쿼리를 생성합니다. 이 방식은 SQL Injection에 취약할 수 있습니다.
- **`findAll()`**: `SELECT * FROM BOARD` 쿼리를 실행하여 모든 게시글을 `List<Board>` 형태로 반환합니다.

## 학습 포인트

- **Spring MVC 설정**: `WebApplicationInitializer`와 Java 기반 설정을 통한 Spring MVC 프로젝트 구성 방법을 학습합니다.
- **JDBC 연동**: `DriverManager`를 사용한 기본적인 데이터베이스 연결 및 `Statement`, `PreparedStatement`, `ResultSet`의 사용법을 익힙니다.
- **SQL Injection 방지**: `Statement`와 `PreparedStatement`의 차이점을 이해하고, `PreparedStatement`를 사용하여 어떻게 SQL Injection을 방지할 수 있는지 학습합니다.
- **계층형 아키텍처**: Controller, Repository 등 역할에 따라 클래스를 분리하는 기본적인 계층형 아키텍처를 이해합니다.
- **환경 변수 관리**: `dotenv`를 사용하여 데이터베이스 자격 증명과 같은 민감한 정보를 코드와 분리하여 관리하는 방법을 배웁니다.
