# LG CNS InspireCamp 7기 백엔드 수업 - Spring Boot 실습 과제

## 폴더 구성

| 경로 | 내용 |
|---|---|
| `src/main/java/com/inspirecamp7/myspringboot4lab` | 메인 클래스 (MySpringBoot4LabProjectApplication) |
| `src/main/java/.../myspringboot4lab/properties` | MyPropProperties - 설정값을 한 번에 묶어 받는 클래스 |
| `src/main/java/.../myspringboot4lab/runner` | MyPropRunner - 앱이 켜진 직후 설정값을 로그로 찍는 러너 / BookDataInitRunner - 출판사·책 샘플 데이터 (실습2-5, 과제 gist) |
| `src/main/java/.../myspringboot4lab/config` | MyEnvironment, ProdConfig, TestConfig - 빌더와 프로파일 |
| `src/main/java/.../myspringboot4lab/entity` | Book - books 테이블과 짝인 엔티티 (실습2-1) / BookDetail - 책 상세 정보, Book과 1:1 (실습2-4) / Publisher - 출판사, Book과 1:N (실습2-5) |
| `src/main/java/.../myspringboot4lab/repository` | BookRepository - 도서 저장, 조회 (실습2-1, 2-4에서 검색 · 페치 조인 추가) / BookDetailRepository - 상세 조회 (실습2-4) / PublisherRepository (실습2-5, BookRepository에도 출판사 쿼리 추가) |
| `src/main/java/.../myspringboot4lab/controller` | BookRestController - 도서 API 6개 (실습2-2, `lab_2-2` 브랜치) / BookController - Service만 부르는 컨트롤러 (실습2-3, 2-4에서 검색 · PATCH 추가) / PublisherController - 출판사 API 7개 (실습2-5) |
| `src/main/java/.../myspringboot4lab/controller/dto` | BookDTO - 신청서와 영수증 상자 (실습2-3, 2-4에서 상세 상자 · PATCH 상자, 2-5에서 gist로 바꾸고 출판사 칸 추가) / PublisherDTO (실습2-5, 과제 gist) |
| `src/main/java/.../myspringboot4lab/service` | BookService - 중복 검사, 변환, 트랜잭션 (실습2-3, 2-4에서 상세 연결 · PATCH, 2-5에서 출판사 연결 추가) / PublisherService (실습2-5) |
| `src/main/java/.../myspringboot4lab/exception` | BusinessException, ErrorCode - 우리 예외와 오류 목록 (실습2-2, 2-5에서 ErrorCode를 gist로 바꿈) |
| `src/main/java/.../myspringboot4lab/exception/advice` | ErrorObject, DefaultExceptionAdvice - 예외를 JSON 응답으로 (실습2-2) |
| `src/test/java/.../myspringboot4lab/repository` | BookRepositoryTest - 등록, 조회, 수정, 삭제 테스트 (실습2-1, `lab_2-1` 브랜치) / 1:1 저장 · 페치 조인 · 검색 테스트 (실습2-4, 과제 gist. 2-5에서 BookDetailRepositoryTest로 이름 바꿈) / 새 BookRepositoryTest, PublisherRepositoryTest (실습2-5, 과제 gist, H2) |
| `src/main/resources/application.properties` | 공통 설정 (myprop 값, 켤 프로파일) |
| `src/main/resources/application-prod.properties` | prod 프로파일용 설정 (로그 레벨 INFO, 실습2-1부터 MariaDB lab_db 연결, 2-5에서 `database-platform` 줄 삭제) |
| `src/main/resources/application-test.properties` | test 프로파일용 설정 (로그 레벨 DEBUG) |
| `src/main/resources/banner.txt` | 실행할 때 나오는 배너 |
| `.mvn/wrapper/maven-wrapper.properties` | 메이븐 버전을 3.9.11로 바꾼 파일 |
| `images/lab1` | 실습1 캡처 (실습마다 폴더를 나눔) |
| `images/lab2-1` | 실습2-1 캡처 |
| `images/lab2-2` | 실습2-2 캡처 |
| `images/lab2-3` | 실습2-3 캡처 |
| `images/lab2-4` | 실습2-4 캡처 |
| `images/lab2-5` | 실습2-5 캡처 |

## 실습 진행 현황

| 실습 | 주제 | 상태 |
|---|---|---|
| 실습1 | 프로젝트 생성, 설정값, 프로파일, 로깅, jar 실행 (1-1 ~ 1-9) | 완료 |
| 실습2-1 | Book 엔티티, BookRepository, 테스트 5개 (MariaDB lab_db, `lab_2-1` 브랜치) | 완료 |
| 실습2-2 | BookRestController, 예외 처리, Postman으로 API 6개 확인 (`lab_2-2` 브랜치) | 완료 |
| 실습2-3 | Service, DTO, @Valid, ErrorCode, Stream으로 나눠 만든 API 7개 (`lab_2-3` 브랜치) | 완료 |
| 실습2-4 | Book ↔ BookDetail 1:1, 페치 조인, 검색, PATCH(선택)까지 API 10개 (`lab_2-4` 브랜치) | 완료 |
| 실습2-5 | Publisher ↔ Book 1:N, 샘플 데이터 러너, 출판사 API 7개, Postman 23개 (`lab_2-5` 브랜치) | 완료 |

---

## IntelliJ 실습 내역

### 2026-11-26 ~ 11-27 ::: [Spring Boot 실습1] 프로젝트 생성부터 jar 실행까지

<details>
<summary>실습1 펼쳐 보기</summary>

#### 단계별 현황

| 번호 | 주제 | 상태 |
|---|---|---|
| 1-1 | Spring Initializr로 프로젝트 만들기 | 완료 |
| 1-2 | 배너 바꾸기 | 완료 |
| 1-3 | application.properties에 설정값 넣기 | 완료 |
| 1-4 | MyPropRunner에서 @Value로 설정값 꺼내기 | 완료 |
| 1-5 | MyPropProperties (@ConfigurationProperties)로 묶어 받고 Logger로 찍기 | 완료 |
| 1-6 | MyEnvironment (빌더)와 ProdConfig, TestConfig (프로파일) | 완료 |
| 1-7 | 프로파일별 로그 레벨 (prod는 INFO, test는 DEBUG) | 완료 |
| 1-8 | println을 logger.debug(), logger.info()로 바꾸기 | 완료 |
| 1-9 | jar 만들고 실행 명령으로 값 바꿔서 실행하기 | 완료 |

- 파일
  - 직접 작성 : `MyPropProperties`, `MyPropRunner`, `MyEnvironment`, `ProdConfig`, `TestConfig`
  - 직접 작성 : `application.properties`, `application-prod.properties`, `application-test.properties`, `banner.txt`
- 소요시간 : 약 __시간
- 참고한 예제 (수업 레포 SpringBoot4_Project)
  - `properties/MyBootProperties.java` : @ConfigurationProperties 클래스
  - `runner/MyRunner.java` : @Value, @Autowired, Logger를 쓰는 러너
  - `config/CustomVO.java`, `config/ProdConfig.java`, `config/TestConfig.java` : 빌더와 프로파일
  - `application.properties`, `application-prod.properties`, `application-test.properties` : 프로파일 켜기, 로그 레벨
  - `pom.xml` 112~116번 줄 : configuration-processor 의존성
  - TIL 2026-11-24 (배너, jar 만들기, 러너, 우선순위), 2026-11-25 (@ConfigurationProperties, 프로파일, 빌더, 로깅)

---

#### 1-1 프로젝트 만들기

- Spring Initializr : Spring Boot 4.0.10, Maven, Java 17, jar, properties
  - group `com.inspirecamp7`, artifact `MySpringBoot4LabProject`, package `com.inspirecamp7.myspringboot4lab`
  - 의존성 : Spring Web, Spring Data JPA, H2, MariaDB Driver, Thymeleaf, Validation, DevTools, Lombok, Actuator, Spring Boot Admin (Client)

#### 처음에 빌드가 안 됐던 문제

핵심 하나: 에러 메시지는 계속 바뀌었는데 원인은 하나였다. IntelliJ 2025.2가 메이븐 래퍼에 적힌 메이븐 3.10.1을 못 돌렸다.

![release version 5 에러](./images/lab1/01-error-release-version-5.png)

- 사진 설명 : 처음 실행했을 때. `release version 5 not supported`. 자바 17을 쓰는데 자바 5로 컴파일하려고 했다.
- 메이븐이 pom.xml을 못 읽으니 IntelliJ는 pom.xml에 적힌 "자바 17" 설정을 몰랐다. 그래서 아주 옛날 기본값(자바 5)으로 컴파일하려고 한 것이다.

![package does not exist 에러](./images/lab1/02-error-package-not-exist.png)

- 사진 설명 : 다시 빌드했을 때. `package org.springframework.boot does not exist`. 스프링 부트 라이브러리를 못 받아 왔다는 뜻이다. 라이브러리를 받아 오는 것도 메이븐이 하는 일이라 같은 원인이다.
- 메이븐 동기화 창에는 `Unable to create injector ... No implementation for ArtifactHandlerManager`가 떴다. TIL 11/25 1169번 줄에 같은 에러와 해결법을 적어 둔 게 있었다.

해결 : `.mvn/wrapper/maven-wrapper.properties`에서 3.10.1 줄을 `#`으로 막고, 3.9.11 줄을 새로 넣었다. 그다음 Maven 새로고침 버튼을 눌렀다.

```properties
wrapperVersion=3.3.4
distributionType=only-script
#distributionUrl=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.10.1/apache-maven-3.10.1-bin.zip
distributionUrl=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.11/apache-maven-3.9.11-bin.zip
```

![래퍼 파일 고치기 전](./images/lab1/03-wrapper-file-before-reload.png)

- 사진 설명 : 래퍼 파일을 열어 둔 상태. 아직 새로고침 전이라 에러가 그대로다.

![3.9.11로 바꾸고 빌드 성공](./images/lab1/04-wrapper-3.9.11-build-success.png)

- 사진 설명 : 3.9.11로 바꾸고 새로고침한 뒤. `빌드가 성공적으로 완료되었습니다`.

#### 헷갈렸던 것

- 의존성을 고르면 pom.xml에 들어가는데, 그걸 실제로 받아 오는 건 메이븐이다. 메이븐이 안 돌면 pom.xml에 적혀 있어도 소용이 없다.

---

#### 1-2 배너 바꾸기

핵심 하나: `src/main/resources`에 `banner.txt`라는 이름으로 두면 스프링이 알아서 찾아서 보여 준다.

```
    ____              __  __    ___    ____
   / __ )____  ____  / /_/ /   /   |  / __ )
  / __  / __ \/ __ \/ __/ /   / /| | / __  |
 / /_/ / /_/ / /_/ / /_/ /___/ ___ |/ /_/ /
/_____/\____/\____/\__/_____/_/  |_/_____/

${application.title} ${application.version}
Powered by Spring Boot ${spring-boot.version}
```

- 글자 그림은 수업 때 알려 주신 배너 사이트에서 "BootLAB"으로 만들었다.
- `${...}`는 실행할 때 진짜 값으로 바뀌는 자리다.

| 변수 | 어디서 오나 | 내 값 |
|---|---|---|
| `${spring-boot.version}` | pom.xml의 스프링 부트 버전 | 4.0.10 |
| `${application.version}` | jar 안의 MANIFEST.MF (pom.xml의 version) | 0.0.1-SNAPSHOT. jar로 실행할 때만 나온다 |
| `${application.title}` | jar 안의 MANIFEST.MF (pom.xml의 name) | 비어 있다. pom.xml의 `<name/>`이 비어 있어서 |

![IntelliJ에서 실행한 배너](./images/lab1/05-banner-run-success.png)

- 사진 설명 : IntelliJ에서 실행한 배너. 버전 자리가 비어 있다. IntelliJ는 jar가 아니라 `target/classes` 폴더에서 돌려서 MANIFEST.MF가 없기 때문이다. 1-9에서 jar로 실행하면 `0.0.1-SNAPSHOT`이 나온다.

#### 헷갈렸던 것

- 처음에 파일 이름이 확장자 없이 `banner`로 올라갔다. 이름이 정확히 `banner.txt`여야 스프링이 찾는다.

---

#### 1-3, 1-4 설정값 넣고 @Value로 꺼내기

핵심 하나: 설정값은 `application.properties`에 적고, 코드에서는 `@Value("${이름}")`으로 꺼낸다.

```properties
myprop.username = springboot
myprop.port=${random.int(1,100)}
```

- `${random.int(1,100)}` → 1~100 사이 숫자를 아무거나 뽑는다. 값을 꺼낼 때마다 새로 뽑는다.
- MyPropRunner는 `ApplicationRunner`를 구현했다. 앱이 다 켜진 직후에 `run()`이 한 번 불린다. 가게 문을 열자마자 하는 체크리스트 같은 것이다.
- `@Component` → 스프링이 이 러너를 빈으로 만들어야 `run()`도 불린다.
- `@Value("${myprop.username}")` → `${}` 안에 설정 이름을 적으면 그 값이 바로 아래 필드에 들어온다.

![@Value 실행 결과](./images/lab1/06-myproprunner-value-success.png)

- 사진 설명 : `환경변수 myprop.username : springboot`, `환경변수 myprop.port : 27`. 설정값이 필드에 들어왔다. 러너는 앱이 다 켜진 뒤에 돌아서 항상 로그 맨 끝에 찍힌다.

#### 헷갈렸던 것

- Alt+Enter로 import했더니 `lombok.Value`가 들어갔다. 설정값을 꺼내는 건 `org.springframework.beans.factory.annotation.Value`다. 이름이 같은 게 여러 개 뜨면 패키지 이름까지 보고 골라야 한다.
- 어노테이션 뒤에 세미콜론(`;`)을 붙였었다. 어노테이션은 바로 아래 줄에 붙는 표시라서 `;`를 안 쓴다.
- `implements ApplicationRunner`를 빠뜨렸었다. 이게 있어야 스프링이 "이건 러너구나" 하고 `run()`을 불러 준다.
- `Port 8080 was already in use` → 전에 실행한 앱이 아직 켜져 있었다. Spring Web이 있으면 톰캣이 계속 켜져 있어서 앱이 저절로 안 꺼진다. 실행 창의 빨간 ■로 끄고 다시 실행했다.

---

#### 1-5 @ConfigurationProperties로 묶어서 받기

핵심 하나: @Value는 값을 하나씩 따로 받는 것이고, @ConfigurationProperties는 신청서 한 장에 다 채워서 받는 것이다.

```java
@Component
@ConfigurationProperties("myprop")
@Getter @Setter
public class MyPropProperties {
    private String username;   // myprop.username
    private int port;          // myprop.port
}
```

#### MyPropProperties 원리

- `@Component` → 스프링이 이 클래스 객체를 만들어서 갖고 있는다. 그래야 다른 빈이 받아 쓸 수 있다.
- `@ConfigurationProperties("myprop")` → `myprop.`으로 시작하는 설정을 이 클래스 칸에 넣어 준다. 괄호 안에는 점 앞부분만 적는다.
- 칸 이름은 점 뒤 이름과 똑같이 맞춘다. 글자는 `String`, 숫자는 `int`다.
- `@Getter @Setter` → 롬복이 get, set 메서드를 만들어 준다. 스프링은 set으로 값을 넣고, 나는 get으로 꺼낸다.
- pom.xml에 `spring-boot-configuration-processor`를 넣었다. 프로그램이 돌아가는 데 필요한 건 아니다. IntelliJ가 `myprop.` 설정 이름을 알아보고 자동완성해 주게 하는 도우미다.

#### MyPropRunner에서 받아 쓰기

```java
@Autowired
MyPropProperties properties;

Logger logger = LoggerFactory.getLogger(MyPropRunner.class);
```

- `@Autowired` → 스프링이 갖고 있는 MyPropProperties 객체를 이 칸에 넣어 준다. `new`를 안 해도 값이 다 채워진 객체가 들어온다.
- `Logger` → `System.out.println` 대신 쓰는 출력 도구다. 괄호 안에 내 클래스 이름을 적어야 로그에 어느 클래스에서 찍었는지 같이 나온다.
- `logger.info("... : {}", properties.getUsername())` → 앞 글자 속 `{}` 자리에 쉼표 뒤의 값이 들어간다. `+`로 이어 붙이지 않는다.

![Logger 실행 결과](./images/lab1/07-mypropproperties-logger-success.png)

- 사진 설명 : `getUserName : springboot`, `getPort : 1`. 로그 줄은 앞에 시각, 레벨, 클래스 이름이 붙어서 println 줄보다 훨씬 길다.
- @Value로 꺼낸 port와 Properties로 꺼낸 port가 다르다. `${random.int}`는 꺼낼 때마다 새로 뽑고, 둘이 따로 꺼내서 다르다. 고장이 아니다.

#### 헷갈렸던 것

- 롬복을 쓰려면 "어노테이션 처리를 활성화하라"는 알림이 떠서 켰다. 롬복은 컴파일할 때 get, set 메서드를 만들어 넣는 도구라서 이게 켜져 있어야 한다.
- 로그 줄이 안 나오는 줄 알았다. 실제로는 로그 줄이 길어서 화면이 오른쪽으로 밀려 있었고, 짧은 println 줄은 왼쪽 끝에 있어서 빈 줄처럼 보였다. 실행 창 왼쪽의 Soft-Wrap 버튼을 켜면 긴 줄이 접혀서 보인다.
- 이때는 `logger.debug`가 아니라 `logger.info`로 찍어야 했다. 스프링 부트는 따로 정하지 않으면 INFO 이상만 보여 준다.
- `("myprop")`을 틀리게 적으면 에러가 안 나고 값이 조용히 `null`, `0`으로 들어온다. null이나 0이 나오면 여기부터 확인한다.

---

#### 1-6 빌더와 프로파일

핵심 하나: 빈으로 쓸 객체를 만드는 건 빌더, 그 빈 중 어느 것을 쓸지 고르는 건 프로파일이다.

```java
@Getter
@Builder
@ToString
public class MyEnvironment {
    String mode;
}
```

- `@Builder` → 객체를 만들 때 값을 이름으로 불러 가며 넣고 마지막에 `build()`로 완성하는 방법을 롬복이 만들어 준다. 샌드위치 주문처럼 원하는 재료를 말하고 마지막에 완성하는 것이다.
- `@ToString` → 로그로 찍으면 `MyEnvironment(mode=개발환경)`처럼 안의 값이 보인다. 없으면 `MyEnvironment@1b2c3d` 같은 알아보기 힘든 글자가 찍힌다.
- 값은 빌더로 넣어서 `@Setter`는 없다.

#### 빈 구성

| 설정 클래스 | 프로파일 | 빈 (메서드 이름) | mode |
|---|---|---|---|
| ProdConfig | prod | myEnvironment | 운영환경 |
| TestConfig | test | myEnvironment | 개발환경 |

```java
@Profile("prod")
@Configuration
public class ProdConfig {
    @Bean
    public MyEnvironment myEnvironment() {
        return MyEnvironment.builder().mode("운영환경").build();
    }
}
```

#### 원리

- `@Configuration`, `@Bean` → 스프링 프레임워크 실습3에서 쓴 것과 같다. `@Bean` 메서드가 return하는 객체가 빈이 된다.
- `@Profile("prod")` → 프로파일이 prod로 켜졌을 때만 이 클래스를 쓴다. 아니면 없는 것처럼 무시된다.
- 그래서 두 클래스가 같은 이름의 빈을 만들어도 부딪히지 않는다. 한 번에 하나만 켜지기 때문이다.
- `MyEnvironment.builder().mode("운영환경").build()` → 빌더 꺼내기 → mode 값 넣기 → 완성. 값을 넣을 때마다 빌더 자신을 다시 돌려줘서 점이 계속 이어진다.
- 과제 글에는 없지만 러너에서 MyEnvironment를 `@Autowired`로 받아 debug로 찍었다. 그래야 프로파일에 따라 개발환경/운영환경이 바뀌는 걸 눈으로 볼 수 있다.

![MyEnvironment 실행 결과](./images/lab1/08-test-profile-debug-info-myenvironment.png)

- 사진 설명 : `현재 MODE MyEnvironment(mode=개발환경)`. test 프로파일이 켜져서 TestConfig의 빈이 들어왔다.

---

#### 1-7, 1-8 프로파일별 로그 레벨

핵심 하나: 로그 레벨은 `logging.level.패키지이름=레벨` 모양으로 정한다. 정한 레벨과 그보다 중요한 로그만 찍힌다.

| 파일 | 내용 |
|---|---|
| `application.properties` | `spring.profiles.active=test` |
| `application-prod.properties` | `logging.level.com.inspirecamp7.myspringboot4lab=INFO` |
| `application-test.properties` | `logging.level.com.inspirecamp7.myspringboot4lab=DEBUG` |

- 로그 레벨 순서 : trace < debug < info < warn < error

| 정한 레벨 | debug | info | warn | error |
|---|---|---|---|---|
| DEBUG | ○ | ○ | ○ | ○ |
| INFO (기본) | ✕ | ○ | ○ | ○ |
| WARN | ✕ | ✕ | ○ | ○ |

#### 원리

- `com.inspirecamp7.myspringboot4lab`은 내 기본 패키지다. 메인 클래스(`@SpringBootApplication`)가 들어 있는 패키지라서 내가 만든 클래스가 전부 이 아래에 있다. 그래서 내 코드의 로그만 레벨이 바뀌고, 스프링이 찍는 로그는 그대로 INFO다.
- 이름 끝이 `-test`, `-prod`인 파일은 그 프로파일이 켜졌을 때만 읽힌다. 그래서 `application.properties`에 `spring.profiles.active=test`를 넣었다. IntelliJ에서 실행하면 test로 켜진다.
- 1-8에서 러너의 `System.out.println`을 로거로 바꿨다. @Value로 받은 값은 `logger.debug`, Properties로 받은 값은 `logger.info`로 찍었다. 수업 예제 `MyRunner.java`도 이렇게 나눠 놨다.
- println은 지우거나 주석 처리해야 안 찍힌다. 로거는 설정 한 줄로 켜고 끌 수 있다.

![test 프로파일 로그 레벨](./images/lab1/09-test-profile-debug-info-levels.png)

- 사진 설명 : test 프로파일로 실행. 내 줄 위 3개는 `DEBUG`, 아래 2개는 `INFO`다. test는 DEBUG로 정해서 debug 줄까지 다 보인다.

#### 헷갈렸던 것

- 과제 글의 "base package"를 그대로 `base package = INFO`라고 적었었다. 스프링은 `base package`라는 이름을 몰라서 그 줄을 그냥 무시한다. "내 기본 패키지의 로그 레벨"이라는 설명이었고, 실제로는 `logging.level.` 뒤에 패키지 이름을 적어야 한다.
- 프로파일을 안 켜면 `application-test.properties`도 TestConfig도 둘 다 안 쓰인다.

---

#### 1-9 jar 만들고 실행하기

핵심 하나: 소스를 하나도 안 고치고, 실행 명령만으로 설정값, 프로파일, 로그 레벨을 바꿀 수 있다.

#### jar 만들기

IntelliJ 터미널을 Command Prompt로 열고 수업 때 한 순서대로 쳤다.

```
set JAVA_HOME=C:\java\jdk-17.0.2
set PATH=%JAVA_HOME%\bin;%PATH%
mvnw package
```

![JAVA_HOME 에러](./images/lab1/10-error-java-home-not-defined.png)

- 사진 설명 : 교재 경로 `C:\java\jdk-17`을 그대로 쳐서 `JAVA_HOME environment variable is not defined correctly`가 떴다. 내 컴퓨터의 JDK 폴더는 `jdk-17.0.2`다. `mvnw`는 시작할 때 `JAVA_HOME` 폴더 안에 `bin\java.exe`가 있는지 먼저 확인하는데, 그 폴더가 없어서 멈춘 것이다.

![BUILD SUCCESS](./images/lab1/11-mvnw-package-build-success.png)

- 사진 설명 : 경로를 고치고 `mvnw package` → `BUILD SUCCESS`. 위에 `Tests run: 1, Failures: 0`도 있다. `mvnw package`는 jar로 묶기 전에 compile, test를 차례로 먼저 한다.
- `target` 폴더에 jar가 두 개 생긴다.
  - `MySpringBoot4LabProject-0.0.1-SNAPSHOT.jar` : 내 코드와 라이브러리가 다 들어 있다. 이걸로 실행한다.
  - `...jar.original` : 내 코드만 들어 있다. 실행이 안 된다.
- `set`으로 정한 값은 그 cmd 창에서만 쓸 수 있고 창을 닫으면 사라진다.

#### 실행 1 : 포트와 username 바꾸기

```
java -jar -Dserver.port=8083 .\target\MySpringBoot4LabProject-0.0.1-SNAPSHOT.jar --myprop.username=Springfw
```

- `-Dserver.port=8083` → jar 이름 앞에 붙는다. 자바 프로그램 자체에 주는 설정(VM 아규먼트)이다. 톰캣이 8080 대신 8083으로 열린다.
- `--myprop.username=Springfw` → jar 이름 뒤에 붙는다. 내 앱의 main으로 들어가는 값(프로그램 아규먼트)이다.
- 같은 설정이 여러 곳에 있으면 우선순위가 높은 쪽이 이긴다. 실행 명령의 `--`는 4위, jar 안 `application.properties`는 15위라서 `Springfw`가 `springboot`를 이긴다.

![첫 시도 결과](./images/lab1/12-jar-run1-username-not-changed.png)

- 사진 설명 : 처음 실행했을 때는 username이 그대로 `springboot`였다. 명령 끝의 `--myprop.username=Springfw`가 제대로 안 들어간 것 같다.

![실행 1 명령](./images/lab1/13-jar-run1-command.png)

- 사진 설명 : Ctrl+C로 앱을 끄고, 명령을 직접 다시 타이핑했다.

![실행 1 결과](./images/lab1/14-jar-run1-springfw-success.png)

- 사진 설명 : @Value로 받은 쪽과 Properties로 받은 쪽 둘 다 `Springfw`로 바뀌었다.
- 프로파일은 그대로 test다. jar 안에 든 `application.properties`에 `spring.profiles.active=test`가 있어서다. 그래서 DEBUG 줄과 `개발환경`도 나온다.
- 스레드 이름이 `restartedMain`이 아니라 `main`이다. jar로 켜면 DevTools가 자동으로 꺼진다.

#### 실행 2 : prod 프로파일 + 로그 레벨 WARN

```
java -jar -Dlogging.level.com.inspirecamp7.myspringboot4lab=warn .\target\MySpringBoot4LabProject-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

- `--spring.profiles.active=prod` → jar 안 `application.properties`의 test를 이겨서 prod로 켜진다. 그래서 ProdConfig(운영환경)와 `application-prod.properties`(INFO)가 쓰인다.
- `-Dlogging.level...=warn` → `application-prod.properties`에는 INFO라고 적혀 있지만 `-D`로 준 값이 더 우선이라 WARN이 이긴다. 교재 표로 보면 자바 시스템 속성은 9위, jar 안 프로파일 파일은 13위다.

![실행 2 첫 시도 명령](./images/lab1/15-jar-run2-command-typo-no-space.png)

![Unrecognized option 에러](./images/lab1/16-jar-run2-unrecognized-option-error.png)

- 사진 설명 : 첫 시도는 `Unrecognized option: --spring.profiles.active=prod`로 실패했다. 틀린 곳이 두 군데였다.
  - `warn` 뒤에 띄어쓰기가 없었다. 그래서 자바가 `warn.\target\...jar`까지 통째로 `-D` 값 하나로 읽었고, jar 파일이 안 들어온 셈이 됐다. 그다음 `--spring...`을 자바 자체 옵션으로 착각해서 모른다고 했다.
  - `imspirecamp7` 오타. 이건 에러가 안 나서 더 위험하다. 없는 패키지에 WARN을 걸게 돼서 내 패키지는 그대로 INFO가 되고, 내 info 줄이 그냥 찍혔을 것이다.

![실행 2 배너](./images/lab1/17-jar-run2-prod-warn-banner.png)

- 사진 설명 : 고쳐서 다시 실행. 배너 아래에 `0.0.1-SNAPSHOT`이 나왔다. jar로 실행해서 MANIFEST.MF가 있으니 `${application.version}` 자리가 채워진 것이다.

![실행 2 결과](./images/lab1/18-jar-run2-prod-warn-no-runner-logs.png)

- 사진 설명 : 로그가 `Tomcat started on port 8080`에서 끝난다. 이번엔 포트를 안 줘서 기본값 8080이다.
- 내 러너 줄 5개(debug 3, info 2)가 하나도 안 나온다. 내 패키지가 WARN이라 debug, info가 다 숨겨졌다. 정상이다.
- `Started MySpringBoot4LabProjectApplication ...` 줄과 `The following 1 profile is active` 줄도 안 나온다. 이 두 줄은 내 메인 클래스 이름으로 찍히는 로그라서 같이 숨겨졌다.
- 중간의 `WARN` 두 줄(`open-in-view`, `template location`)은 스프링의 다른 패키지가 낸 경고라 그대로 보인다.

#### 세 번 실행한 결과 비교

| 실행 | 프로파일 | 내 패키지 로그 레벨 | MyEnvironment | 내 러너 줄 |
|---|---|---|---|---|
| IntelliJ | test (application.properties) | DEBUG (application-test) | 개발환경 | 5줄 다 나옴 |
| jar 실행 1 | test (application.properties) | DEBUG (application-test) | 개발환경 | 5줄 다 나옴, username은 Springfw |
| jar 실행 2 | prod (`--`가 이김) | WARN (`-D`가 INFO를 이김) | 운영환경 (debug 줄이라 화면에는 안 보임) | 하나도 안 나옴 |

#### 헷갈렸던 것

- 기본 터미널인 PowerShell에서는 `mvnw package`를 못 알아들어서 Command Prompt로 바꿔서 쳤다.
- 실행한 jar 앱은 톰캣 때문에 안 꺼지고 계속 기다린다. 다음 명령을 치기 전에 Ctrl+C로 꺼야 한다. 안 끄면 포트가 이미 쓰는 중이라고 에러가 난다.
- 실행 2는 포트를 안 줘서 8080으로 열린다. IntelliJ에서 켠 앱도 8080을 쓰니까 IntelliJ 쪽 앱도 꺼야 했다.
- `-D`는 jar 이름 앞, `--`는 jar 이름 뒤에 쓴다. 명령은 띄어쓰기 하나로 뜻이 완전히 바뀐다.
- `target` 폴더와 jar는 `.gitignore`에 들어 있어서 깃허브에 안 올라간다.

</details>

---

### 2026-11-28 ~ 11-29 ::: [Spring Boot 실습2-1] Entity, Repository, 테스트 케이스 작성

<details>
<summary>실습2-1 펼쳐 보기</summary>

- 브랜치 : `lab_2-1` (실습1 제출본은 `main`에 그대로 둠)
- 파일
  - 직접 작성 : `entity/Book.java`, `repository/BookRepository.java`, `src/test/.../repository/BookRepositoryTest.java`
  - 수정 : `application-prod.properties` (MariaDB lab_db 연결), `application.properties` (켤 프로파일 test → prod)
- 소요시간 : 약 __시간
- 참고한 예제 (수업 레포 SpringBoot4_Project)
  - `entity/Customer.java` : 엔티티
  - `repository/CustomerRepository.java` : JpaRepository와 쿼리 메서드
  - `src/test/.../repository/CustomerRepositoryTest.java` : 등록, 수정, 조회 테스트
  - `application-prod.properties` 10~17번 줄 : 마리아DB 연결 설정
  - TIL 2026-11-26 (마리아DB 동기화, 엔티티와 PK 자동 생성, 계정과 설정 빈칸), 2026-11-27 (레포지토리와 쿼리 메서드, Optional, 테스트 클래스, 테스트와 트랜잭션, 업데이트와 더티 체킹)

#### 단계별 현황

| 단계 | 내용 | 상태 |
|---|---|---|
| 준비 | `lab_2-1` 브랜치, MariaDB lab 계정 | 완료 |
| DB 연결 | `application-prod.properties`에 lab_db 연결 설정 | 완료 |
| 엔티티 | Book | 완료 |
| 레포지토리 | BookRepository (findByIsbn, findByAuthor) | 완료 |
| 테스트 | testCreateBook, testFindByIsbn, testFindByAuthor, testUpdateBook, testDeleteBook | 완료 |

#### 테스트에 쓴 데이터 (과제 문서 표)

| title | author | isbn | price | publishDate |
|---|---|---|---|---|
| 스프링 부트 입문 | 홍길동 | 9788956746425 | 30000 | 2025-05-07 |
| JPA 프로그래밍 | 박둘리 | 9788956746432 | 35000 | 2025-04-30 |

---

#### 1. DB 준비 : lab_db와 lab 계정

핵심 하나: 마리아DB(건물)에 DB(방)를 만들고, 계정(출입증)에 그 방 권한(열쇠)을 줘야 앱이 그 DB를 쓸 수 있다.

![DB 목록](./images/lab2-1/01-show-databases-lab-db.png)

- 사진 설명 : `show databases;`. `lab_db`는 수업 중에 이미 만들어 둔 상태였다. 계정은 아직 없었다.

![lab 계정 스크립트](./images/lab2-1/02-gist-lab-account-script.png)

- 사진 설명 : 과제에 같이 나온 lab 계정 스크립트. 수업 때 boot 계정을 만든 것(TIL 11/26 791번 줄)과 같은 순서이고, 이름만 lab이다.
  - `CREATE USER 'lab'@'%' IDENTIFIED BY 'lab'` → 아이디 lab, 비밀번호 lab. `%`는 어느 컴퓨터에서 접속하든 허용한다는 뜻
  - `GRANT ALL PRIVILEGES ON lab_db.* TO 'lab'@'%'` → lab_db 안의 모든 권한을 lab에게 준다
  - `flush privileges` → 준 권한을 바로 적용한다

![계정 목록](./images/lab2-1/03-select-user-lab-created.png)

- 사진 설명 : `select user, host from user;`. `lab | %`가 생겼다. 다만 이 목록으로는 계정이 있다는 것만 보이고, 권한까지 들어갔는지는 안 보인다.

![lab 계정으로 접속](./images/lab2-1/04-lab-login-use-lab-db.png)

- 사진 설명 : 그래서 lab 계정으로 직접 들어가서 `use lab_db;` → `Database changed`. 권한까지 다 된 것이다.

#### 헷갈렸던 것

- 스크립트에 "root로 들어가라"는 말이 없는 줄 알았다. 1번 줄 `mysql -u root -p`가 바로 그 뜻이다. `-u root`는 root 사용자로, `-p`는 비밀번호를 물어보라는 뜻이다. 나는 root 비밀번호를 몰라서 관리자 권한 cmd에서 `-p` 없이 `mysql -u root`로 들어갔다.
- `create database lab_db`는 이미 DB가 있어서 에러가 나도 괜찮다. 나머지 줄만 이어서 치면 된다.
- 스크립트를 복사하면서 `MariaDB [mysql]> use lab_db;`처럼 앞의 안내 글자까지 쳐서 `ERROR 1064`가 났다. `>` 앞은 MariaDB가 보여 주는 글자라서 뒤의 명령만 친다.

---

#### 2. DB 연결 설정

핵심 하나: 스프링은 DB 이름, 계정, 비밀번호를 스스로 모른다. properties에 적어 줘야 그 DB에 붙는다. 과제 문서에는 안 적혀 있지만 수업 때 강사님이 boot_db에 붙인 방식(TIL 11/27 44번 줄, 수업 레포 `application-prod.properties` 10~17번 줄)을 그대로 따랐다.

```properties
# application-prod.properties
spring.datasource.url=jdbc:mariadb://${DB_HOST:127.0.0.1}:${DB_PORT:3306}/${DB_DATABASE:lab_db}
spring.datasource.username=${DB_USERNAME:lab}
spring.datasource.password=${DB_PASSWORD:lab}
spring.datasource.driverClassName=org.mariadb.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MariaDBDialect
```

```properties
# application.properties
spring.profiles.active=prod
```

| 줄 | 하는 일 |
|---|---|
| `url` | 어느 DB에 붙을지. `jdbc:mariadb://컴퓨터주소:포트/DB이름` 모양 |
| `username`, `password` | 그 DB에 들어갈 계정과 비밀번호 |
| `driverClassName` | 마리아DB와 대화하는 드라이버. pom.xml의 `mariadb-java-client` |
| `ddl-auto=update` | 엔티티를 보고 테이블을 자동으로 만들고, 엔티티가 바뀌면 테이블도 고친다 |
| `show-sql=true` | 하이버네이트가 만든 SQL을 콘솔에 찍는다. 테스트할 때 insert, update가 진짜 나갔는지 볼 수 있다 |
| `database-platform` | 마리아DB 말투(방언)로 SQL을 만든다 |

#### 원리

- `${DB_HOST:127.0.0.1}` → 설정 빈칸이다. 밖(실행 구성, 환경 변수)에서 값이 들어오면 그 값을 쓰고, 없으면 `:` 뒤의 기본값을 쓴다. 빈칸 옆에 연필로 적어 둔 기본 답 같은 것이다.
- **테스트는 IntelliJ 실행 구성에 넣은 값을 못 받는다.** 그래서 비밀번호 칸에 기본값이 없으면 테스트가 DB에 못 붙고 실패한다(TIL 11/27 562번 줄, 강사님도 `${DB_PASSWORD:boot}`로 기본값을 붙이셨다). 이번 과제는 테스트를 돌리는 거라 `${DB_PASSWORD:lab}`로 기본값을 붙였다.
- DB 설정을 prod 파일에 넣었으니 `application.properties`도 prod로 바꿨다. `-prod`로 끝나는 파일은 prod가 켜졌을 때만 읽힌다.
- 연결 설정이 없으면 에러는 안 난다. pom.xml에 H2가 있어서 메모리 안의 임시 DB를 쓴다. 대신 끝나면 데이터가 다 사라지고 lab_db에는 아무것도 안 남는다.

#### 헷갈렸던 것

![실행 구성 없음](./images/lab2-1/05-run-config-empty.png)

- 사진 설명 : 맨 위 툴바가 `현재 파일` 모드였다. 이 모드는 지금 열린 파일을 실행해서, properties를 열어 두면 실행 버튼이 안 눌린다. 메인 클래스 옆 ▶로 실행해도 실행 구성이 남지 않았다("추가된 실행 구성이 없습니다").
  - 해결 : 실행/디버그 구성 창에서 `+` → 애플리케이션 → 메인 클래스에 `MySpringBoot4LabProjectApplication`을 고르고 확인. 그러면 맨 위 칸에 이 이름이 고정되고, 어떤 파일을 열어 두든 그 옆 ▷(Shift+F10)로 앱이 켜진다.
  - 왼쪽 줄 번호 옆 ▶는 main이나 @Test가 있는 파일에서만 나온다.

![properties 오타](./images/lab2-1/06-prod-properties-mariadb-run.png)

![Incorrect port value 에러](./images/lab2-1/07-error-incorrect-port-value.png)

- 사진 설명 : 3번 줄이 `${DB_PORT:3306/...`로 `3306` 뒤의 `}`가 빠져 있었다. 빈칸이 안 닫혀서 스프링이 빈칸으로 못 알아보고 `${DB_PORT...` 글자를 그대로 드라이버에 넘겼다. 드라이버는 포트 자리에 숫자를 기대해서 `Incorrect port value`로 멈췄다.
- 처음 앱을 켰을 때는 이 오타가 있어도 에러가 안 났다. 그때는 엔티티가 하나도 없어서 DB에 실제로 접속할 일이 없었기 때문이다. Book을 만들고 테이블을 만들려고 처음 접속하면서 오타가 드러났다.

---

#### 3. Book 엔티티

핵심 하나: 엔티티 클래스는 가입 신청서 양식, 테이블은 신청서를 모아 둔 서류철, id는 접수 번호다(TIL 11/26 "엔티티와 PK 자동 생성 정리").

```java
@Entity
@Table(name = "books")
@DynamicUpdate
@Getter @Setter
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false, unique = true)
    private String isbn;

    @Column(nullable = false)
    private LocalDate publishDate;

    @Column(nullable = false)
    private Integer price;
}
```

| 붙인 것 | 하는 일 |
|---|---|
| `@Entity` | 이 클래스가 DB 테이블 하나와 짝이라는 표시 |
| `@Table(name = "books")` | 테이블 이름. 안 적으면 클래스 이름을 따라 `book`이 된다 |
| `@Id` | PK(접수 번호). 없으면 앱이 안 켜진다 |
| `@GeneratedValue(strategy = GenerationType.IDENTITY)` | DB가 insert할 때 번호를 1, 2, 3… 자동으로 붙인다 (`auto_increment`) |
| `@Column(nullable = false)` | 비워 두면 안 된다 |
| `unique = true` | 다른 줄과 겹치면 안 된다. 과제에서 isbn이 Unique |
| `@DynamicUpdate` | 수정할 때 바뀐 칸만 update 문에 넣는다 |
| `@Getter @Setter` | 롬복이 get/set을 만들어 준다. 테스트에서 set으로 넣고 get으로 확인한다 |

![create table books](./images/lab2-1/08-create-table-books.png)

- 사진 설명 : 앱을 켰더니 하이버네이트가 Book을 보고 테이블을 만들었다.
  - `create table books (id bigint not null auto_increment, ...)` → 테이블 만들기. `auto_increment`는 IDENTITY 때문이다
  - `alter table ... drop index if exists UK...` → 같은 이름의 중복 금지 규칙이 혹시 있으면 먼저 지우는 준비 동작
  - `alter table ... add constraint UK... unique (isbn)` → isbn에 중복 금지 규칙. `@Column(unique = true)`가 이 줄이 됐다
- 자바의 `publishDate`는 DB에서 `publish_date`가 된다. 낙타 모양 이름을 밑줄 모양으로 바꿔 준다.

#### 헷갈렸던 것

- 클래스 이름을 소문자 `book`으로 썼었다. 자바 클래스 이름은 대문자로 시작하는 게 약속이고, 다음에 Repository에서 `Book`으로 불러야 한다. 글자만 고치면 파일 이름과 안 맞아서 Shift+F6(이름 바꾸기)로 파일까지 같이 바꿨다.
- 수업 예제 `createdAt`에 붙어 있던 `@CreationTimestamp`, `updatable = false`를 `publishDate`에도 붙였었다. 이 둘은 "저장하는 순간의 현재 날짜를 자동으로 넣고, 그 뒤로는 못 고치게" 하는 것이다. 출판일은 테스트에서 내가 넣는 값이라 빼야 했다.
- `int`와 `Integer` : `int`는 비어 있을 수 없어서 값을 안 넣으면 0이 된다. `Integer`는 값이 없으면 `null`이 될 수 있다. 과제대로 `Integer`로 했다.

---

#### 4. BookRepository

핵심 하나: 메서드 이름만 규칙대로 적으면 스프링이 그 이름을 읽어서 SQL을 만들어 준다. 식당 주문서 양식처럼 칸만 채우면 주방이 알아서 요리한다(TIL 11/27 "레포지토리와 쿼리 메서드 정리").

```java
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);
    List<Book> findByAuthor(String author);
}
```

- class가 아니라 `interface`다. 메서드 이름만 적고, 실제로 DB를 다루는 코드는 스프링이 만든다.
- `JpaRepository<Book, Long>` → 꺾쇠 안은 다룰 엔티티와 그 id 타입이다. 물려받기만 하면 `save()`, `findById()`, `findAll()`, `delete()`가 공짜로 생긴다. 등록, 수정, 삭제 테스트는 이 기본 메서드로 했다.
- `findBy` + 칸 이름(첫 글자 대문자) → `findByIsbn`은 `where isbn=?`, `findByAuthor`는 `where author=?`가 된다. 칸 이름 철자가 틀리면 앱이 켜질 때 "그런 칸이 없다"는 에러가 난다.

| 돌려받는 것 | 언제 | 못 찾으면 |
|---|---|---|
| `Optional<Book>` | 결과가 한 개뿐일 때. isbn은 unique라 한 권 | 빈 상자 |
| `List<Book>` | 여러 개일 수 있을 때. 한 저자가 여러 권을 쓸 수 있음 | 빈 목록 (0개) |

- Optional은 택배 상자 같은 것이다. 물건이 들었을 수도, 비었을 수도 있지만 상자 자체는 꼭 온다. 그래서 열기 전에 "비었으면 어떻게 할지"를 정한다.

---

#### 5. BookRepositoryTest

핵심 하나: 테스트는 Given(준비) → When(실행) → Then(검증) 세 칸이다. 시험 문제 → 답 쓰기 → 채점이다. `assertThat(실제 값).isEqualTo(기대 값)`이 다르면 빨간색으로 실패한다.

- `@SpringBootTest` → 스프링 앱을 통째로 켠 상태에서 테스트한다. 그래서 `@Autowired`로 BookRepository를 받을 수 있다. 켜지는 프로파일이 prod라서 테스트도 lab_db에 붙는다.
- `@Transactional` → 테스트 안의 DB 작업을 한 묶음으로 처리하고, 끝나면 되돌린다(롤백). 연습장에 풀고 시험 끝나면 지우개로 지우는 것이다. `@Rollback(value = false)`를 같이 붙이면 지우지 않고 DB에 남긴다.

| 테스트 | 트랜잭션 | 하는 일 | 콘솔 SQL | DB에 남나 |
|---|---|---|---|---|
| testCreateBook | `@Transactional` + `@Rollback(false)` | 표의 두 권 저장 | insert 2번 | 남음 |
| testFindByIsbn | `@Transactional(readOnly = true)` | isbn으로 홍길동 책 찾기 | select | - |
| testFindByAuthor | `@Transactional(readOnly = true)` | 박둘리 책 목록 찾기 | select | - |
| testUpdateBook | `@Transactional` + `@Rollback(false)` | 홍길동 책 가격 바꾸기 | select, update | 남음 |
| testDeleteBook | `@Transactional` | 박둘리 책 지우고 다시 찾기 | select, delete, select | 롤백돼서 안 남음 |

##### testCreateBook : 도서 등록

```java
@Test
@Transactional
@Rollback(value = false)
void testCreateBook() {
    //Given (준비단계)
    Book book1 = new Book();
    book1.setTitle("스프링 부트 입문");
    book1.setAuthor("홍길동");
    book1.setIsbn("9788956746425");
    book1.setPrice(30000);
    book1.setPublishDate(LocalDate.of(2025, 5, 7));
    //When  (실행단계)
    Book addedBook1 = bookRepository.save(book1);
    //Then  (검증단계)
    assertThat(addedBook1).isNotNull();
    assertThat(addedBook1.getId()).isNotNull();
    assertThat(addedBook1.getTitle()).isEqualTo("스프링 부트 입문");

    // book2(박둘리)도 같은 방식으로 저장하고 검증
}
```

- id는 set으로 안 넣는다. DB가 insert할 때 번호를 붙인다. 번호는 저장하는 순간 정해지니까 미리 정한 숫자와 비교할 수 없고, `isNotNull()`로 "번호가 붙었는지"만 본다.
- 날짜는 `LocalDate.of(년, 월, 일)`로 만든다.
- `@Rollback(value = false)`로 남겨 둬서 뒤의 찾기, 수정, 삭제 테스트가 이 두 권으로 확인한다.

![등록 테스트 통과](./images/lab2-1/09-test-create-book-passed.png)

- 사진 설명 : `insert into books` 두 줄. insert에 `id`가 없는 건 DB가 붙이기 때문이다. `?` 자리에 set으로 넣은 값이 들어간다.

![DB에 두 권](./images/lab2-1/10-select-books-two-rows.png)

- 사진 설명 : `select * from books;` → id 1, 2로 두 권이 남아 있다.

##### testFindByIsbn : ISBN으로 도서 조회

```java
@Test
@Transactional(readOnly = true)
void testFindByIsbn() {
    Optional<Book> optionalBook = bookRepository.findByIsbn("9788956746425");

    assertThat(optionalBook).isNotEmpty();
    if(optionalBook.isPresent()) {
        Book existBook = optionalBook.get();
        assertThat(existBook.getIsbn()).isEqualTo("9788956746425");
    }
    optionalBook.ifPresent(book -> System.out.println(book.getTitle()));
}
```

- `isNotEmpty()` → 상자가 차 있나 먼저 확인한다. 이 줄이 없으면, 상자가 비었을 때 `if` 안으로 아예 안 들어가서 검사를 하나도 안 하고 통과해 버린다.
- `ifPresent(...)` → 들었으면 괄호 안의 일을 시킨다. 여기서는 제목을 찍었다.

![isbn 조회 통과](./images/lab2-1/12-test-find-by-isbn-passed.png)

- 사진 설명 : `select ... where` 다음에 `스프링 부트 입문`이 찍혔다. `findByIsbn` 이름만 적었는데 `where isbn=?` SQL이 나갔다.

##### testFindByAuthor : 저자명으로 도서 목록 조회

```java
@Test
@Transactional(readOnly = true)
void testFindByAuthor() {
    List<Book> listBook = bookRepository.findByAuthor("박둘리");
    assertThat(listBook).isNotEmpty();
    assertThat(listBook.get(0).getAuthor()).isEqualTo("박둘리");

    listBook.forEach(book -> System.out.println(book.getTitle()));
}
```

- `get(0)` → 목록의 첫 번째 책 통째(Book). 번호는 0부터다. 저자만 보려면 뒤에 `getAuthor()`를 붙인다.
- `forEach(...)` → 목록 안의 책을 하나씩 꺼내 괄호 안의 일을 시킨다. Optional의 `ifPresent`와 같은 모양이다.

![저자 조회 통과](./images/lab2-1/11-test-find-by-author-passed.png)

##### testUpdateBook : 도서 정보 수정

```java
@Test
@Transactional
@Rollback(value = false)
void testUpdateBook() {
    Book book = bookRepository.findByIsbn("9788956746425").orElseGet(() -> new Book());
    book.setPrice(30000);
    assertThat(book.getPrice()).isEqualTo(30000);
}
```

**원리 : save() 없이 수정이 된다 (더티 체킹)**

- JPA에서 수정은 update SQL을 쓰는 게 아니라, 찾아온 객체를 set으로 고치기만 하는 것이다.
- `@Transactional` 안에서 찾은 객체는 하이버네이트가 끝날 때까지 지켜본다. 끝날 때 처음 모습과 비교해서 바뀐 칸이 있으면 update를 알아서 보낸다.
- 도서관에서 빌린 책에 고친 곳이 있으면 반납할 때 사서가 알아서 기록해 주는 것과 같다.

![수정 테스트 통과](./images/lab2-1/14-test-update-book-passed.png)

- 사진 설명 : `select` 다음에 `update books set price=? where id=?`. `save()`를 안 불렀는데 update가 나갔다. `@DynamicUpdate` 때문에 바뀐 `price` 한 칸만 들어갔다.
- 처음에 30000 → 32000으로 바꿔 돌리고, 다시 32000 → 30000으로 되돌렸다. 위 화면이 되돌린 때다.

![수정 후 DB](./images/lab2-1/13-select-after-update.png)

- 사진 설명 : 되돌린 뒤 DB. 30000은 원래 값이기도 해서 이 표만으로는 수정됐는지 구분이 안 된다. 진짜 증거는 테스트 콘솔의 `update` 줄이다.

##### testDeleteBook : 도서 삭제

```java
@Test
@Transactional
void testDeleteBook() {
    Book existBook = bookRepository.findByIsbn("9788956746432")
            .orElseThrow(() -> new RuntimeException("도서를 찾을 수 없습니다."));
    assertThat(existBook.getIsbn()).isNotNull();

    bookRepository.delete(existBook);

    Optional<Book> optionalBook = bookRepository.findByIsbn("9788956746432");
    assertThat(optionalBook).isEmpty();
}
```

- 삭제 테스트는 "지우고 → 다시 찾았을 때 없으면 성공"이다.
- `orElseThrow(...)` → 상자가 차 있으면 꺼내 주고, 비었으면 그 자리에서 예외를 던져 테스트를 실패시킨다. 지우기 전에는 책이 꼭 있어야 하니 이걸로 꺼냈다.
- 다시 찾을 때는 꺼내지 않고 상자째로 받아서 `isEmpty()`로 "상자가 비었나"를 묻는다.
- `@Rollback(value = false)`는 일부러 안 붙였다. 진짜로 지우면 박둘리 책이 사라져서 testFindByAuthor가 그다음부터 실패한다. 되돌려도 다시 찾기 직전에 하이버네이트가 delete를 DB에 먼저 보내서 콘솔에는 찍힌다.

![삭제 테스트 통과](./images/lab2-1/15-test-delete-book-passed.png)

- 사진 설명 : `select` → `delete from books where id=?` → `select`. 테스트가 끝나면 롤백돼서 DB에는 두 권이 그대로 있다.

#### 헷갈렸던 것

- **id를 직접 넣었었다.** `setId(...)`를 쓰면 `save()`가 id가 차 있는 걸 보고 "이미 있는 책을 고치는 거구나" 하고 그 번호를 찾으러 간다. DB에 그 번호가 없으니 에러가 난다. `save()`는 id가 비어 있어야 새 책으로 보고 insert한다.
- **book1을 만들고 save를 안 했었다.** 객체를 만드는 것과 DB에 저장하는 건 다르다. `save()`를 불러야 insert가 나간다.
- **검증할 때 다른 책 값과 비교했었다.** book2(박둘리)를 저장한 결과를 `"홍길동"`과 비교해서 실패할 뻔했다. 돌려받은 책과 기대 값이 같은 책 것인지 맞춰야 한다.
- **예제 변수 이름을 그대로 가져왔었다.** `assertThat(existBook)`처럼 예제나 아래쪽에 있는 이름을 쓰면 그 줄에서는 아직 없는 변수라 빨간 줄이 난다. 예제를 옮길 때는 내 코드에서 그 역할을 하는 변수 이름으로 바꿔야 한다.
- **List에 `orElseThrow`를 붙였었다.** `orElseThrow`는 Optional(한 개짜리 상자)에만 있다. List는 `isNotEmpty()`, `size()`, `get(0)`으로 확인한다.
- **종류가 다른 것끼리 비교했었다.** `size()`(숫자 1)와 `"박둘리"`(글자), `get(0)`(책 통째)과 `"박둘리"`(글자)는 같을 수가 없다. 비교하려는 칸을 getter로 꺼내야 한다.
- **같은 값으로 수정하면 update가 안 나간다.** 원래 30000인데 30000으로 바꾸면 하이버네이트가 비교해 보고 바뀐 게 없어서 update를 안 보낸다. 테스트는 통과하지만 아무것도 수정되지 않은 것이다.
- **`orElseGet(() -> new Book())`의 약점.** 못 찾으면 빈 Book을 새로 만들어 준다. 그 빈 책에 가격을 넣고 확인하면 DB는 그대로인데 테스트가 통과한다. 수정 테스트에서 확실하게 하려면 `orElseThrow`가 낫다.
- **삭제 뒤 다시 찾을 때 `orElseThrow`를 썼었다.** 지운 뒤라 상자가 비어서 그 자리에서 예외가 터진다. 삭제는 됐는데 테스트는 실패로 나온다. 그리고 다시 찾는 줄을 testFindByIsbn에서 복사해 와서 isbn이 홍길동 책(…425)으로 돼 있었다. 지운 책과 다시 찾는 책이 같아야 한다.
- **5개를 한꺼번에 돌리면 testCreateBook만 실패한다.** 두 권이 이미 DB에 있어서 같은 isbn을 또 저장하려다 `Duplicate entry` 에러가 난다. isbn의 `unique`가 제대로 작동한다는 뜻이다. 테스트는 메서드 옆 ▶로 하나씩 돌렸다.
- **Book을 그냥 찍으면 `Book@3f2a1b` 같은 글자가 나온다.** `@ToString`이 없어서다. 그래서 `getTitle()`로 제목만 찍었다. 실습1에서 MyEnvironment에 `@ToString`을 붙인 것과 같은 이야기다.

</details>

---

### 2026-12-01 ~ 12-02 ::: [Spring Boot 실습2-2] BookRestController + Entity + Repository

<details>
<summary>실습2-2 펼쳐 보기</summary>

- 브랜치 : `lab_2-2` (Book, BookRepository가 필요해서 `lab_2-1`에서 갈라져 나옴)
- 파일
  - 직접 작성 : `controller/BookRestController.java`
  - 수업 것 그대로 사용 : `exception/BusinessException.java`, `exception/ErrorCode.java`, `exception/advice/ErrorObject.java`, `exception/advice/DefaultExceptionAdvice.java`
- 소요시간 : 약 __시간
- 참고한 예제 (수업 레포 SpringBoot4_Project)
  - `controller/UserRestController.java` : 등록, 목록, 번호로 조회, 이메일로 조회, 수정(PATCH), 삭제
  - `exception/BusinessException.java`, `exception/advice/ErrorObject.java`, `exception/advice/DefaultExceptionAdvice.java` : 예외 처리
  - TIL 2026-11-30 (REST API, 스프링 MVC 컨트롤러, 예외 처리, 패치 매핑, 사용자 API 정리), 2026-12-01 (ErrorCode, ResponseEntity, Stream map)

#### 만든 API

| 하는 일 | 메서드 · 주소 | 컨트롤러 메서드 | 레포지토리 | 없는 책이면 |
|---|---|---|---|---|
| 등록 | POST `/api/books` | create | save | - |
| 목록 | GET `/api/books` | getBooks | findAll | 빈 목록 `[]` |
| 번호로 하나 | GET `/api/books/{id}` | getBookById | findById | 404, 몸통 없음 (map / orElse) |
| isbn으로 하나 | GET `/api/books/isbn/{isbn}/` | getBookByIsbn | findByIsbn | 404 + ErrorObject JSON (BusinessException) |
| 수정 | PUT `/api/books/{id}` | updateBook | findById + save | 404 + ErrorObject JSON |
| 삭제 | DELETE `/api/books/{id}` | deleteBook | findById + delete | 404 + ErrorObject JSON |

---

#### 1. 준비 : 브랜치와 예외 클래스

핵심 하나: 컨트롤러에는 "없으면 보고서를 던진다" 한 줄만 쓰고, 손님에게 보낼 답장을 만드는 일은 예외 클래스들이 맡는다.

```
git checkout lab_2-1
git checkout -b lab_2-2
```

- 브랜치는 작업 공간을 따로 떼어 내는 것이다. `-b`는 새로 만들면서 그쪽으로 옮겨 가라는 뜻이고, 지금 있는 브랜치를 그대로 복사해서 시작한다.
- main에서 만들면 Book이 없다. 그래서 lab_2-1로 먼저 가서 만들었다.

과제 문서에 "BusinessException 과 Advice, ErrorObject 클래스는 그대로 사용하시면 됩니다"라고 돼 있어서 수업 것을 가져왔다. 하는 일은 TIL 11/30 "예외 처리 정리"의 비유로 보면 쉽다.

| 클래스 | 비유 | 하는 일 |
|---|---|---|
| BusinessException | 사고 보고서 | 메시지("도서를 찾을 수 없습니다")와 상태(`NOT_FOUND` = 404)를 담아서 던진다 |
| ErrorObject | 답장 양식 | `statusCode`, `message`, `timestamp` 칸에 담아 JSON으로 보낸다 |
| DefaultExceptionAdvice | 본사 민원실 | 어느 컨트롤러에서 예외가 터지든 여기서 받아 ErrorObject 양식으로 답한다 |

#### BusinessException

- `extends RuntimeException` → 자바의 "실행 중 예외"를 물려받았다. 자바 실습1의 `InvalidGradeException`은 `Exception`을 물려받아서 `throws`를 붙여야 했는데, 이건 안 붙여도 돼서 컨트롤러 어디서든 던질 수 있다.
- 생성자 `(메시지, 상태)` → 과제에서는 이걸 썼다. `(메시지)`만 주면 `this(...)`로 위 생성자를 부르고 상태는 417이 된다.
- 12/01 수업 때 생성자가 하나 더 생겼다. `(ErrorCode, 값들...)`이다. 그 버전을 가져와서 `ErrorCode`도 같이 넣었다.

#### ErrorCode

- enum은 정해 둔 값 목록이다. 식당 메뉴판처럼 오류 종류마다 "메시지 틀 + 상태 코드"를 한곳에 모아 두고 이름만 부른다. 던질 때마다 문장이 조금씩 달라지는 일이 없다.
- 메시지 틀의 `%s`는 빈칸이다. `formatMessage(...)`에 값을 넣으면 빈칸이 순서대로 채워진다.
- 이번 과제의 컨트롤러는 `(메시지, 상태)` 생성자만 써서 ErrorCode를 직접 부르지는 않는다. 수업에서는 Service 안에서 `new BusinessException(ErrorCode.이름, 값)`으로 썼다.

#### ErrorObject

- `@Data` → 롬복이 getter, setter, toString을 한 번에 만든다.
- `getTimestamp()`만 직접 만들었다. 저장해 둔 값이 아니라 꺼낼 때마다 지금 시각을 `2026-12-02 02:13:48 수 오전` 모양 글자로 만든다. `Locale.KOREA`라서 요일과 오전/오후가 한국어다.
- 스프링은 getter를 보고 JSON 칸을 만든다. 그래서 아무도 timestamp를 set하지 않았는데도 JSON에 시각이 나온다.

#### DefaultExceptionAdvice

- `@RestControllerAdvice` → 모든 컨트롤러의 예외를 한곳에서 받고, 돌려주는 값은 JSON으로 나간다.
- `@Slf4j` → 롬복이 `log` 변수를 만든다. 실습1에서 직접 쓴 `Logger logger = LoggerFactory.getLogger(...)`를 대신한다.
- 처리기가 예외 종류별로 있다.

| 처리기 | 받는 예외 | 상태 | 이번 과제에서 나온 경우 |
|---|---|---|---|
| 1 | BusinessException | 보고서에 적힌 상태 (404) | 없는 isbn 조회, 없는 번호 수정·삭제 |
| 2 | HttpMessageNotReadableException | 400 | 숫자 칸에 글자를 보냈을 때 (안 겪음) |
| 3 | RuntimeException | 500 | 수정할 때 isbn 중복 |

- `ResponseEntity`로 감싸는 이유 → 본문과 상태 번호를 같이 정하려고. 감싸지 않으면 에러 내용인데도 200(성공)으로 나갈 수 있다.
- 가져온 파일에는 입력값 검사(`@Valid`)에 걸렸을 때 처리기도 들어 있다. 다음 실습(DTO + @Valid)에서 쓰는 쪽이다.

#### 원리 : 어느 처리기로 가나

에러 코드 숫자로 고르는 게 아니라 예외의 종류(클래스)로 고른다. 예외도 `extends`로 이어진 족보가 있다.

```
RuntimeException                     ← 처리기 3
 ├─ BusinessException                ← 처리기 1
 ├─ HttpMessageNotReadableException  ← 처리기 2
 └─ 그 밖의 실행 중 예외들 (DB 중복 에러 등)
```

- 처리기 3은 "RuntimeException과 그 자식들 전부 받겠다"는 뜻이라, BusinessException이 터지면 처리기 1도 3도 받을 수 있다.
- 이때 스프링은 족보에서 더 가까운 쪽을 고른다. 처리기 1은 0칸, 처리기 3은 1칸 차이라서 처리기 1로 간다.
- 민원실에 "도서 분실 전담 창구"와 "일반 창구"가 있으면, 도서 분실 건은 전담 창구로 가고 전담 창구가 없는 민원만 일반 창구로 가는 것과 같다.
- 404, 400, 500은 창구가 정해진 다음에 그 처리기 안에서 넣는 숫자다.

#### 헷갈렸던 것

- Advice의 import 줄을 `myspringbootproject4lab`으로 고쳤었다. 수업 이름에 lab만 붙인 것이다. 내 패키지는 `myspringboot4lab`이고, 같은 파일 1번 줄 `package`와 같은 이름으로 시작해야 한다.
- 12/01 버전 BusinessException을 가져왔더니 ErrorCode가 없어서 빨간 줄이 났다. 새 생성자가 ErrorCode를 쓰기 때문이다. ErrorCode도 같이 가져와서 해결했다.

---

#### 2. 등록 : POST /api/books

핵심 하나: `@RestController`는 돌려준 객체를 JSON으로 바꿔서 응답하고, `@RequestBody`는 들어온 JSON을 객체로 바꿔서 받는다.

```java
@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookRestController {

    private final BookRepository bookRepository;

    // 도서 등록
    @PostMapping
    public Book create(@RequestBody Book book) {
        return bookRepository.save(book);
    }
```

| 붙인 것 | 하는 일 |
|---|---|
| `@RestController` | 메서드가 돌려준 객체를 HTML 화면이 아니라 JSON으로 응답한다 |
| `@RequestMapping("/api/books")` | 이 클래스 메서드들의 공통 주소. 건물의 층 안내판 |
| `@RequiredArgsConstructor` + `private final` | 롬복이 생성자를 만들고, 스프링이 그 생성자로 BookRepository를 넣어 준다(생성자 주입) |
| `@PostMapping` | POST 요청을 이 메서드에 연결한다. 그 층의 "등록 창구" |
| `@RequestBody` | 요청 본문 JSON을 Book으로 바꾼다. `"title"`을 보고 `setTitle(...)`을 부르는 식으로 채운다 |

- `save()`가 돌려준 Book에는 DB가 붙인 id가 들어 있다. 그게 JSON으로 바뀌어 Postman에 돌아간다.
- Postman은 켜져 있는 내 앱에 요청을 보낸다. 그래서 앱을 실행해 둔 채로 보내야 하고, 메서드를 추가할 때마다 앱을 다시 켜야 새 코드로 뜬다.

![컨트롤러와 DB 비우기](./images/lab2-2/01-controller-post-and-delete-books.png)

- 사진 설명 : 등록 메서드까지 쓴 컨트롤러. 아래 터미널에서는 실습2-1 테스트로 넣은 두 권을 먼저 지웠다(`delete from books;`). 과제 JSON도 같은 isbn이라 그대로 등록하면 중복 에러가 난다.

![POST 성공](./images/lab2-2/02-post-book-success.png)

- 사진 설명 : POST `/api/books`, Body → raw → JSON에 과제 JSON을 넣고 Send. id가 붙은 책이 돌아왔다.

![등록 후 DB](./images/lab2-2/03-select-books-after-post.png)

- 사진 설명 : 두 권이 id 3, 4로 들어갔다. 1, 2가 아닌 건 `delete`로 줄을 지워도 DB의 번호표 기계(`auto_increment`)가 다음 번호를 기억하기 때문이다.

#### 헷갈렸던 것

- MariaDB에 `mysql -u lab_db -p`로 들어가려 했었다. `-u` 뒤에는 계정(`lab`)이 오고, DB(`lab_db`)는 들어간 다음에 `use lab_db;`로 고른다. 계정은 출입증, DB는 방이다.

---

#### 3. 목록 : GET /api/books

```java
    // 도서 목록 조회
    @GetMapping
    public List<Book> getBooks() {
        return bookRepository.findAll();
    }
```

- `@GetMapping` → 같은 주소 `/api/books`라도 POST는 등록 메서드로, GET은 이 메서드로 나뉘어 간다.
- `findAll()` → JpaRepository가 공짜로 주는 메서드. 테이블의 줄을 전부 `List`로 준다. JSON으로는 `[ {...}, {...} ]`처럼 대괄호 안에 쉼표로 이어져서 나온다.

![GET 405](./images/lab2-2/04-get-405-method-not-allowed.png)

- 사진 설명 : 등록 메서드만 있을 때 GET을 보냈더니 `405 Method Not Allowed`. 주소는 있는데 그 방식(GET)을 받는 창구가 없다는 뜻이다. 주소 자체가 없으면 404다.
- 이 응답은 `status`, `error`, `trace` 모양이다. 우리 민원실까지 오지 않고 스프링이 기본으로 답한 것이라 ErrorObject 모양이 아니다.

![목록 조회](./images/lab2-2/05-get-all-books.png)

- 사진 설명 : `@GetMapping`을 만들고 다시 켜서 보낸 결과. 두 권이 대괄호 안에 나왔다.

#### 헷갈렸던 것

- 목록 메서드를 만들고도 계속 405가 났었다. 그 아래에 쓰다 만 번호 조회 메서드에 `getBooks(optionalBook)`이라는 컴파일 에러가 있어서, 새 코드로 앱이 안 뜨고 예전 앱(POST만 있는 것)이 계속 답하고 있었다.

---

#### 4. 번호로 조회 : GET /api/books/{id} (map / orElse)

과제 문서는 이 메서드를 이렇게 정했다.

```
1. getUserById() 메서드는 ResponseEntity<Book> Optional 클래스의 map() / orElse() 를 사용합니다.
   1. map() / orElse() 를 사용하는 방법 대신에 BusinessException 과 ErrorObject / DefaultExceptionAdvice 를 사용하셔도 됩니다.
```

두 방법 다 되는데, 본문대로 map / orElse로 했다.

```java
    // ID로 특정 도서 조회
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return bookRepository.findById(id)
                .map(book -> ResponseEntity.ok(book))
                .orElse(ResponseEntity.notFound().build());
    }
```

| 쓴 것 | 하는 일 |
|---|---|
| `"/{id}"` + `@PathVariable Long id` | 주소 `/api/books/3`의 `3`을 꺼내서 id에 넣는다. 주소는 글자지만 `Long`이라고 적으면 숫자로 바꿔 준다 |
| `ResponseEntity<Book>` | 상태 번호가 든 응답 봉투에 책을 담는다 |
| `ResponseEntity.ok(책)` | 200 + 책 JSON |
| `ResponseEntity.notFound().build()` | 404 + 몸통 없음 |
| Optional의 `map(...)` | 상자에 책이 있으면 꺼내서 괄호 안 람다로 바꾸고 다시 상자에 넣는다. 비었으면 빈 상자를 그대로 넘긴다 |
| Optional의 `orElse(...)` | 상자가 차 있으면 안의 것, 비었으면 괄호 안에 준 대신 쓸 값 |

#### 원리

- 세 칸으로 흐른다. ① `findById` → 책 상자, ② `map` → 책이 있으면 `ok(책)` 응답 봉투로 바꿈, ③ `orElse` → 비었으면 404 응답 봉투.
- `map`은 12/01 Stream에서 배운 것과 같은 "받아서 다른 것으로 바꾸기"(Function, T → R)다. Stream은 여러 개에, Optional은 상자 하나에 한다.
- `map`이 내놓는 것과 `orElse`가 내놓는 것은 같은 종류여야 한다. 한쪽은 책 제목(글자), 한쪽은 응답 봉투면 자바가 무엇을 돌려주는지 몰라서 에러가 난다. 그래서 둘 다 응답 봉투로 맞췄고, 메서드가 돌려주는 타입도 `ResponseEntity<Book>`이다.

![번호 3 조회](./images/lab2-2/06-get-book-by-id-3.png)

- 사진 설명 : GET `/api/books/3` → 200 + 홍길동 책.

![번호 99 조회](./images/lab2-2/07-get-book-by-id-99-404.png)

- 사진 설명 : GET `/api/books/99` → 404, Body 칸이 비어 있다. 상자가 비어서 `orElse`의 `notFound().build()`가 나갔다.

#### 헷갈렸던 것

- 상자에서 책을 꺼내려고 `getBooks(optionalBook)`을 썼었다. `getBooks()`는 내가 만든 목록 조회 메서드라 괄호 안에 아무것도 안 받는다. 상자에서 꺼내는 건 Optional의 기능(`orElseThrow`, `map`, `orElse`)이 한다.
- `map(book -> book.getTitle())`이라고 썼었다. 그러면 책 상자가 제목 상자가 된다. 필요한 건 책 → 응답 봉투였다.
- `ResponseEntity.ok(getBooks())`라고 썼었다. `getBooks()`는 DB의 책을 전부 다시 가져온다. 응답에 담을 건 찾은 책 한 권이고, `map` 괄호 안에는 화살표(`->`) 모양의 람다가 들어가야 한다. 실습2-1의 `ifPresent(book -> ...)`, `forEach(book -> ...)`와 같은 모양이다.
- 돌려주는 타입을 `Book`으로 둔 채라 빨간 줄이 났다. 이제 돌려주는 게 책이 아니라 응답 봉투라서 타입도 바꿔야 했다.
- 과제 문서에 BusinessException으로 해도 된다는 줄(1-1)이 있는 걸 늦게 알았다. 수업 `UserRestController`는 그쪽 방식이었다.

---

#### 5. isbn으로 조회 : GET /api/books/isbn/{isbn}/ (BusinessException)

과제 문서 2번 : getUserByIsbn() 메서드는 BusinessException 과 ErrorObject / DefaultExceptionAdvice 를 사용합니다.

```java
    // ISBN으로 조회
    @GetMapping("/isbn/{isbn}/")
    public Book getBookByIsbn(@PathVariable String isbn) {
        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BusinessException("도서를 찾을 수 없습니다.", HttpStatus.NOT_FOUND));
    }
```

- 수업 `getUserByEmail`과 같은 모양이다. isbn은 글자라 `String`으로 받고, 실습2-1에서 만든 `findByIsbn`으로 찾는다.
- 없으면 `orElseThrow`가 BusinessException(404)을 던지고, 민원실 처리기 1이 ErrorObject JSON으로 답한다.

#### 원리 : 주소 모양

- 끝의 `/` → 없으면 `/{id}`와 모양이 같아서 스프링이 어느 메서드로 보낼지 못 고른다(`Ambiguous handler methods`). 매핑에 `/`를 붙였으면 Postman 주소 끝에도 꼭 붙인다. 끝에 `/`가 있는 주소와 없는 주소를 다른 주소로 본다(TIL 11/30 "이메일로 조회").
- 가운데 `isbn` → "isbn으로 찾는 주소"라는 게 한눈에 보이고 `/{id}`와도 확실히 갈라진다.

![컨트롤러 코드](./images/lab2-2/09-controller-get-by-isbn-code.png)

![isbn 조회](./images/lab2-2/08-get-book-by-isbn.png)

- 사진 설명 : GET `/api/books/isbn/9788956746425/` → 200 + 홍길동 책. 콘솔에 `where isbn=?` select가 찍혔다.

![isbn 404](./images/lab2-2/10-get-book-by-isbn-404-errorobject.png)

- 사진 설명 : 없는 isbn `0000` → 404 + ErrorObject JSON. `message`는 컨트롤러에서 던진 메시지, `statusCode`는 `NOT_FOUND`를 민원실이 숫자로 바꾼 것, `timestamp`는 ErrorObject가 만든 지금 시각이다.

#### 404 두 방법 비교

| | 번호로 조회 (map / orElse) | isbn으로 조회 (BusinessException) |
|---|---|---|
| 없을 때 상태 | 404 | 404 |
| 응답 몸통 | 없음 | ErrorObject JSON (`message`, `statusCode`, `timestamp`) |
| 컨트롤러가 하는 일 | 404 응답 봉투를 직접 만들어 돌려준다 | 보고서만 던지고 답장은 민원실이 만든다 |
| 좋은 점 | 수업에서 안 배운 클래스 없이 컨트롤러 안에서 끝난다 | 왜 없는지 안내문이 가고, 모든 메서드가 같은 모양으로 답한다 |

---

#### 6. 수정 : PUT /api/books/{id}

```java
    // 도서 정보 수정
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book bookDetail) {
        Book bookById = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException("도서를 찾을 수 없습니다.", HttpStatus.NOT_FOUND));
        bookById.setTitle(bookDetail.getTitle());
        bookById.setAuthor(bookDetail.getAuthor());
        bookById.setIsbn(bookDetail.getIsbn());
        bookById.setPrice(bookDetail.getPrice());
        bookById.setPublishDate(bookDetail.getPublishDate());
        return bookRepository.save(bookById);
    }
```

- 매개변수가 두 개다. `@PathVariable`은 누구를 고칠지(주소의 번호), `@RequestBody`는 무엇으로 고칠지(본문 JSON)다.
- DB에서 찾아온 책에, 본문으로 받은 책의 값을 get → set으로 옮긴다.

| | PUT | PATCH |
|---|---|---|
| 뜻 | 통째로 새것으로 바꿈 | 일부 칸만 고침 |
| 비유 | 서류를 새 서류로 갈아 끼움 | 서류의 한 칸만 수정테이프로 고침 |
| 여기서 | 과제. 다섯 칸 전부 set | 수업 `updateUser`. 이름 한 칸만 set |

#### 원리 : 왜 save()를 부르나

- 실습2-1 테스트에서는 `@Transactional` 안이라 set만 해도 update가 나갔다(더티 체킹).
- 컨트롤러에는 `@Transactional`이 없다. 트랜잭션 밖에서는 하이버네이트가 객체를 지켜보지 않아서, set만 하면 DB에 안 들어간다. 그래서 `save()`로 저장한다.

![PUT 성공](./images/lab2-2/11-put-book-4-price-33000.png)

- 사진 설명 : PUT `/api/books/4`에 다섯 칸을 다 보내고 가격만 33000으로 바꿨다. 바뀐 책이 돌아왔다.

![PUT isbn 중복](./images/lab2-2/12-put-book-3-duplicate-isbn-500.png)

- 사진 설명 : 홍길동 책(3번)의 isbn을 박둘리 책 isbn으로 바꾸려 했더니 500. `Duplicate entry`는 isbn의 `unique` 규칙에 걸린 DB 에러다. BusinessException이 아니라서 민원실 처리기 3(RuntimeException)으로 갔다. 그래도 처리기 3도 ErrorObject 양식을 써서 모양은 같다.

#### 헷갈렸던 것

- 수업 예제를 따라 `@PatchMapping`을 썼었다. 과제는 PUT이라 PATCH 매핑이면 PUT 요청에 405가 난다. 매핑 어노테이션 이름은 요청 방식을 따라간다.
- 처음엔 `setTitle` 한 칸만 바꿨었다. PUT은 통째로 바꾸는 거라 id를 뺀 다섯 칸을 다 바꿔야 한다.
- PUT 본문에서 칸을 하나라도 빼면 그 칸이 null로 바뀌려다 `nullable = false`에 걸려 500이 난다. PUT은 통째로 보낸다.

---

#### 7. 삭제 : DELETE /api/books/{id}

```java
    // 도서 정보 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException("도서를 찾을 수 없습니다.", HttpStatus.NOT_FOUND));
        bookRepository.delete(book);

        return ResponseEntity.ok("Id = " + id + " 도서가 삭제되었습니다.");
    }
```

- `deleteById(id)` 한 줄로 지울 수도 있다. 하지만 `deleteById`는 그 번호가 없으면 조용히 넘어가서 404를 줄 수가 없다. 그래서 먼저 `findById`로 찾고, 없으면 404를 던지고, 있으면 `delete`한다(TIL 11/30 "사용자 API 정리").
- `ResponseEntity<?>` → `?`는 "몸통에 무엇이든 담을 수 있다"는 뜻이다. 여기서는 안내 글을 담았다.
- `ResponseEntity.ok("...")` → 200 + 안내 글. 지운 책 JSON을 줄 수도 있고(`ok(book)`), 빈 몸통(`ok().build()`)을 줄 수도 있다.

![DELETE 성공](./images/lab2-2/13-delete-book-4.png)

- 사진 설명 : DELETE `/api/books/4` → 200 + `Id = 4 도서가 삭제되었습니다.`

![DELETE 다시](./images/lab2-2/14-delete-book-4-again-404.png)

- 사진 설명 : 같은 번호를 한 번 더 지우려 하자 404 + ErrorObject JSON. 이미 지워서 `findById`가 빈 상자를 줬고 `orElseThrow`가 BusinessException을 던졌다.

#### 헷갈렸던 것

- 삭제에서도 `getBooks(bookRepository.findById(id))`처럼 목록 메서드로 감쌌었다. 번호 조회 때와 같은 실수다. 바로 위 수정 메서드 첫 줄에 이미 쓴 `findById(id).orElseThrow(...)` 모양 그대로 쓰면 된다.

---

#### 정리 : 상황별 응답

| 상황 | 터진 것 | 처리 | 상태 | 응답 몸통 |
|---|---|---|---|---|
| 없는 번호 조회 | 없음 (`orElse`) | 컨트롤러가 직접 | 404 | 없음 |
| 없는 isbn 조회, 없는 번호 수정 · 삭제 | BusinessException | 민원실 처리기 1 | 404 | ErrorObject |
| 수정하다 isbn 중복 | DB 중복 에러 | 민원실 처리기 3 | 500 | ErrorObject |
| GET 메서드를 만들기 전에 GET 요청 | 받을 창구 없음 | 스프링 기본 | 405 | `status`, `error`, `trace` |

</details>

---

### 2026-12-02 ~ 12-04 ::: [Spring Boot 실습2-3] RestController + Service + Entity와 Repository + @Valid + DTO

<details>
<summary>실습2-3 펼쳐 보기</summary>

- 브랜치 : `lab_2-3` (예외 클래스, Book, BookRepository가 필요해서 `lab_2-2`에서 갈라져 나옴)
- 파일
  - 새로 만듦 : `controller/dto/BookDTO.java`, `service/BookService.java`, `controller/BookController.java`
  - 고침 : `entity/Book.java` (빌더용 어노테이션 세 개), `repository/BookRepository.java` (`existsByIsbn` 추가)
  - 지움 : `controller/BookRestController.java` (2-2 버전은 `lab_2-2` 브랜치에 그대로 있음)
  - 그대로 사용 : `exception` 패키지 네 파일 (과제 문서 "Advice, ErrorCode enum은 그대로 사용하면 됩니다")
- 소요시간 : 약 __시간
- 참고한 예제 (수업 레포 SpringBoot4_Project의 `student_2-1` 브랜치)
  - `entity/Student.java` : 빌더가 붙은 엔티티
  - `controller/dto/StudentDTO.java` : 요청 상자, 응답 상자
  - `repository/StudentRepository.java` : `existsBy...`
  - `service/StudentService.java` : 등록, 조회, 목록(Stream), 수정, 삭제
  - `controller/StudentController.java` : Service만 부르는 컨트롤러
  - TIL 2026-12-01 (DTO, 빌더 패턴, Bean Validation, Service, Stream API)

#### 핵심 하나 : 일을 나눴다

2-2에서는 컨트롤러 혼자 다 했다. 요청을 받고, DB를 찾고, 없으면 예외를 던지고, 엔티티를 그대로 돌려줬다. 2-3에서는 이 일을 나눴다. 과제 문서의 "관심사 분리"가 이 뜻이다.

```
Postman ──신청서 DTO──▶ BookController ──▶ BookService ──▶ BookRepository ──▶ DB
Postman ◀──영수증 DTO── BookController ◀── BookService ◀── Book 엔티티 ◀───── DB
```

| 계층 | 하는 일 | 비유 |
|---|---|---|
| BookController | 요청을 받아 Service에 넘기고, 받은 결과를 상태 코드와 함께 포장해서 돌려준다 | 접수 창구 |
| BookService | 중복 검사, 없는 책 검사, 신청서 ↔ 장부 바꾸기, 트랜잭션 | 실무 담당자 |
| BookRepository | DB에서 찾고 저장하고 지운다 | 장부 보관실 |
| BookDTO | 손님과 주고받는 신청서와 영수증 | 신청서 · 영수증 |
| Book | DB 표와 1:1인 원본 | 원본 장부 |

#### 만든 API

| 하는 일 | 메서드 · 주소 | 성공 | 실패 |
|---|---|---|---|
| 등록 | POST `/api/books` | 201 | 400 (입력 검사), 409 (isbn 중복) |
| 목록 | GET `/api/books` | 200 | - |
| 번호로 하나 | GET `/api/books/{id}` | 200 | 404 |
| isbn으로 하나 | GET `/api/books/isbn/{isbn}/` | 200 | 404 |
| 저자로 목록 | GET `/api/books/author/{author}` | 200 | 없으면 빈 목록 `[]` |
| 수정 (보낸 칸만) | PUT `/api/books/{id}` | 200 | 404, 400 (글자 수) |
| 삭제 | DELETE `/api/books/{id}` | 204 | 404 |

---

#### 1. Book 엔티티에 빌더 붙이기

```java
@Entity
@Table(name = "books")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@DynamicUpdate
@Getter @Setter
public class Book {
```

- `@Builder` → `Book.builder().title(...).author(...).build()`처럼 칸 이름을 부르며 값을 넣고 마지막에 `build()`로 완성한다. 햄버거 주문서처럼 칸을 보며 적고 마지막에 "주문 완료"라고 하는 것이다. DTO에서 Book을 만들 때 쓴다.
- `@AllArgsConstructor` → 모든 칸을 한 번에 받는 생성자. `@Builder`가 마지막 `build()` 때 이걸 쓴다.
- `@NoArgsConstructor` → 빈 생성자. JPA는 DB에서 꺼낸 줄을 객체로 만들 때 빈 생성자를 꼭 쓴다. 원래는 자바가 몰래 만들어 주지만, `@AllArgsConstructor`로 생성자가 하나 생기면 더는 안 만들어 준다. 그래서 셋을 같이 붙인다.
- 수업 `Student.java`도 이 셋을 같이 붙였다.

---

#### 2. BookDTO : 신청서와 영수증

핵심 하나: 엔티티는 원본 장부라 손님에게 직접 주지 않는다. 손님은 신청서를 내고 영수증을 받는다.

- 엔티티를 그대로 주고받으면 DB 칸이 바뀔 때 API 모양도 같이 깨지고, 손님이 `id` 같은 칸까지 마음대로 보낼 수 있다(TIL 12/01 "엔티티를 그대로 쓰면 안 되는 이유").
- DTO에는 값과 검사 어노테이션만 있고 업무 로직은 없다. 로직은 Service가 맡는다.
- 상자 세 개를 `BookDTO` 한 파일 안에 `public static class`로 넣었다. 쓰는 쪽에서 `BookDTO.BookCreateRequest`처럼 어느 DTO의 어느 상자인지 한눈에 보인다.

| 상자 | 언제 | 칸 | 검사 | 메서드 |
|---|---|---|---|---|
| BookCreateRequest | 등록 신청서 | title, author, isbn, price, publishDate | 다 필수 | `toEntity()` : 신청서 → Book |
| BookUpdateRequest | 수정 신청서 | title, author, price, publishDate (isbn 없음) | 글자 수만 | 없음 |
| BookResponse | 영수증 | id + 다섯 칸 | 없음 | `fromEntity(Book)` : Book → 영수증 |

```java
public class BookDTO {
    //도서 생성 시 사용되는 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookCreateRequest {

        @NotBlank(message = "도서명 입력이 필요합니다")
        @Size(max = 100, message = "도서명은 100자를 넘을 수 없습니다.")
        private String title;

        @NotBlank(message = "저자명 입력이 필요합니다")
        @Size(max = 30, message = "저자명은 30자를 넘을 수 없습니다.")
        private String author;

        @NotBlank(message = "ISBN 입력이 필요합니다")
        @Size(max = 13, message = "ISBN은 13자를 넘을 수 없습니다.")
        private String isbn;

        @NotNull(message = "가격 등록이 필요합니다.")
        private Integer price;

        @NotNull(message = "입고일 입력이 필요합니다.")
        private LocalDate publishDate;

        public Book toEntity() {
            return Book.builder()
                    .title(title)
                    .author(author)
                    .isbn(isbn)
                    .price(price)
                    .publishDate(publishDate)
                    .build();
        }
    }
    //도서 정보 업데이트 시 사용되는 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookUpdateRequest {

        private Integer price;

        @Size(max = 100, message = "도서명은 100자를 넘을 수 없습니다.")
        private String title;

        @Size(max = 30, message = "저자명은 30자를 넘을 수 없습니다.")
        private String author;

        private LocalDate publishDate;
    }
    //클라이언트에게 반환되는 도서 정보 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookResponse {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        public static BookResponse fromEntity(Book book) {
            return BookResponse.builder()
                    .id(book.getId())
                    .title(book.getTitle())
                    .author(book.getAuthor())
                    .isbn(book.getIsbn())
                    .price(book.getPrice())
                    .publishDate(book.getPublishDate())
                    .build();
        }
    }
}
```

#### 원리 : 검사 어노테이션

신청서 칸마다 "필수", "몇 자 이내" 도장을 찍어 두고, 접수 창구(컨트롤러의 `@Valid`)에서 도장대로 검사한다. 검사에 걸리면 `message`의 문장이 응답에 나간다.

| 어노테이션 | 막는 것 | 쓸 수 있는 칸 |
|---|---|---|
| `@NotNull` | `null` | 숫자, 날짜, 글자 다 |
| `@NotEmpty` | `null`, `""` | 글자 |
| `@NotBlank` | `null`, `""`, `"   "` | 글자 |
| `@Size(max = 100)` | 길이 100 넘는 것. `null`은 통과 | 글자 |

- 등록 신청서는 다 필수라 글자 칸은 `@NotBlank`, 숫자 · 날짜 칸은 `@NotNull`을 붙였다.
- 수정 신청서는 바꿀 칸만 보내게 하려고 "비우면 안 됨" 도장을 하나도 안 붙였다. `@Size`는 `null`이면 통과라서 "안 보내도 되지만, 보내면 글자 수 제한"이 된다.

#### 원리 : toEntity와 fromEntity

- `toEntity()` → 이미 만들어진 신청서에게 "너로 Book 만들어 줘" 하고 부른다. 그래서 `static`이 없고, 자기 칸(`title` 등)을 이름만으로 쓴다.
- `fromEntity(Book)` → 아직 영수증이 없을 때 밖에서 Book을 받아 새 영수증을 만든다. 그래서 `static`이고, `BookDTO.BookResponse.fromEntity(book)`처럼 상자 이름으로 부른다.

#### 헷갈렸던 것

- 빌더 코드를 메서드 없이 상자 안에 바로 썼었다. 클래스 안 바로 아래에는 칸이나 메서드만 올 수 있다. 일을 시키는 코드는 메서드 `{ }` 안에 넣고, 만든 걸 `return`으로 돌려줘야 한다.
- `toEntity()` 안에서 수업처럼 `request.getTitle()`을 썼었다. 이 메서드는 신청서 안에 있어서 `request`라는 변수가 없다. 자기 칸 이름 `title`을 그대로 쓴다.
- 수정 신청서에 `@NotEmpty`를 붙였었다. 바꿀 칸만 보내는 게 안 되고, `@NotEmpty`는 글자 전용이라 `Integer`, `LocalDate`에 붙이면 검사할 때 에러가 난다.
- 과제 문서의 `if(request.getTitle() != null)` 코드를 DTO 안에 넣었었다. 그건 Service의 수정 메서드에 들어갈 업무 로직이다.
- `Response`를 치다가 톰캣 내부 클래스 `org.apache.coyote.Response`가 import 됐었다. 내 상자 이름은 `BookResponse`다.
- 검사 어노테이션은 `jakarta.validation.constraints` 것을 골라야 한다. 같은 이름이 다른 패키지에도 있어서, 잘못 고르면 빨간 줄 없이 검사만 안 된다.

---

#### 3. BookRepository : existsByIsbn 추가

```java
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);
    List<Book> findByAuthor(String author);
    boolean existsByIsbn(String isbn);
}
```

- `findBy...`는 찾은 걸 상자(Optional)나 목록(List)으로 주고, `existsBy...`는 그런 줄이 있는지만 `true / false`로 알려 준다.
- 등록할 때 같은 isbn이 이미 있는지 검사하는 데 쓴다. 수업 `StudentRepository`의 `existsByStudentNumber`와 같은 모양이다.

---

#### 4. BookService

```java
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    public List<BookDTO.BookResponse> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(BookDTO.BookResponse::fromEntity)
                .toList();
    }

    public BookDTO.BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));
        return BookDTO.BookResponse.fromEntity(book);
    }

    public BookDTO.BookResponse getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "isbn", isbn));
        return BookDTO.BookResponse.fromEntity(book);
    }

    public List<BookDTO.BookResponse> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author)
                .stream()
                .map(BookDTO.BookResponse::fromEntity)
                .toList();
    }

    @Transactional
    public BookDTO.BookResponse createBook(BookDTO.BookCreateRequest request) {
        //ISBN이 중복되는지 체크. 중복이면 익셉션이 발생하게 한다.
        if(bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessException(ErrorCode.ISBN_DUPLICATE,request.getIsbn());
        }
        //Request DTO => Entity로 변환
        Book book = request.toEntity();
        Book savedBook = bookRepository.save(book);
        //Entity => Response DTO로 변환
        return BookDTO.BookResponse.fromEntity(savedBook);
    }

    @Transactional
    public BookDTO.BookResponse updateBook(Long id, BookDTO.BookUpdateRequest request) {

        Book existBook = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        //변경이 필요한 필드만 업데이트
        if(request.getTitle() != null) {
            existBook.setTitle(request.getTitle());
        }
        if(request.getAuthor() != null) {
            existBook.setAuthor(request.getAuthor());
        }
        if(request.getPrice() != null) {
            existBook.setPrice(request.getPrice());
        }
        if(request.getPublishDate() != null) {
            existBook.setPublishDate(request.getPublishDate());
        }

        return BookDTO.BookResponse.fromEntity(existBook);
    }

    @Transactional
    public void deleteBook(Long id) {
        if(!bookRepository.existsById(id)) {
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                    "Book", "id", id);
        }
        bookRepository.deleteById(id);
    }
}
```

#### 원리 : 클래스 위 어노테이션

- `@Service` → 업무를 맡는 빈이라는 표시. `@Component`와 하는 일은 같고 역할이 이름으로 보이게 한 것이다.
- `@Transactional(readOnly = true)` → 클래스 전체를 기본으로 "읽기만 하는 트랜잭션"으로 묶는다. 조회 메서드는 이걸로 충분하다.
- 메서드 위 `@Transactional` → 등록, 수정, 삭제처럼 쓰는 메서드에만 다시 붙여서 쓰기를 허락한다. 메서드에 붙인 게 우선이다.
- `@RequiredArgsConstructor` + `private final` → 롬복이 생성자를 만들고 스프링이 BookRepository를 넣어 준다.

#### 원리 : ErrorCode로 예외 던지기

2-2에서는 `new BusinessException("도서를 찾을 수 없습니다.", HttpStatus.NOT_FOUND)`처럼 문장을 직접 썼다. 이번엔 ErrorCode 메뉴판에서 이름을 부르고 빈칸에 들어갈 값만 넘긴다.

| ErrorCode | 메시지 틀 | 넘긴 값 | 나온 메시지 | 상태 |
|---|---|---|---|---|
| `RESOURCE_NOT_FOUND` | `%s not found with %s: %s` | `"Book", "id", id` | `Book not found with id: 8` | 404 |
| `RESOURCE_NOT_FOUND` | 위와 같음 | `"Book", "isbn", isbn` | `Book not found with isbn: 9788956746433` | 404 |
| `ISBN_DUPLICATE` | `Book already exists with ISBN: %s` | `isbn` | `Book already exists with ISBN: 9788956746425` | 409 |

빈칸 `%s` 개수만큼 값을 순서대로 넘긴다. 이렇게 하면 같은 오류는 어디서 던지든 같은 문장, 같은 상태로 나간다.

#### 원리 : 목록은 Stream으로 바꾼다

책이 여러 권이라 한 권씩 영수증으로 바꿔야 한다. 컨베이어 벨트로 보면 네 단계다.

1. `findAll()` → 장부 목록 `List<Book>`
2. `.stream()` → 목록을 벨트에 올린다. 한 권씩 흘러간다.
3. `.map(BookDTO.BookResponse::fromEntity)` → 벨트 위 기계. 흘러오는 책을 하나씩 영수증으로 바꾼다. `book -> BookDTO.BookResponse.fromEntity(book)` 람다를 줄여 쓴 것이다(메서드 참조).
4. `.toList()` → 벨트 끝에서 영수증들을 다시 목록으로 담는다.

`getBooksByAuthor`도 1단계만 `findByAuthor(author)`로 바뀌고 나머지는 같다.

#### 원리 : 수정은 보낸 칸만, save 없이

- 칸마다 `if(... != null)`로 감싸서 보낸 칸만 바꾼다. 가격만 보내면 가격만 바뀌고 나머지는 그대로다.
- `save()`를 안 부른다. Service 메서드에 `@Transactional`이 있어서, set만 해도 끝날 때 하이버네이트가 처음 모습과 비교해 바뀐 칸만 update를 보낸다(더티 체킹). 2-2 컨트롤러는 트랜잭션이 없어서 `save()`를 꼭 불러야 했다.

#### 원리 : 삭제는 있는지 먼저 확인

- `existsById(id)`로 먼저 확인하고, `!`(없으면) 404 예외를 던진다. 통과했으면 있는 게 확실하니까 `deleteById(id)`로 지운다.
- `deleteById`만 쓰면 번호가 없어도 조용히 넘어가서 404를 줄 수 없다. 2-2에서는 `findById` + `delete(책)`로 같은 문제를 풀었다.

#### 헷갈렸던 것

- 클래스 위에 `@RequiredArgsConstructor`를 빠뜨렸었다. `private final` 칸을 채워 줄 생성자가 없어서 "초기화되지 않았다"는 빨간 줄이 났다.
- 영수증 이름을 수업 그대로 `BookDTO.Response`로 썼었다. 내 상자 이름은 `BookResponse`다.
- `request.getToEntity()`로 불렀었다. `getIsbn()`은 `@Data`가 칸 이름 앞에 `get`을 붙여 자동으로 만든 것이고, `toEntity()`는 내가 이 이름으로 직접 만든 메서드다. 직접 만든 메서드는 만든 이름 그대로 부른다.
- `findByAuthor()`를 괄호를 비운 채 불렀었다. 어느 저자를 찾을지 넘겨야 한다.
- 수정에서 찾아온 책 변수를 `book`으로 받고 아래에서는 `existBook`이라고 불렀었다. 한 이름으로 맞춰야 한다.
- 수정의 `if` 네 개가 다 `request.getTitle() != null`이었다. 이러면 제목만 보내도 나머지 칸이 `null`로 덮인다. 각 `if`는 바로 아래에서 꺼내는 그 칸을 검사해야 한다.
- 가격과 날짜를 `setTitle(...)`에 넣었었다. 꺼낸 칸과 같은 칸의 setter를 써야 한다.
- 수정에는 수업처럼 isbn 중복 검사가 필요 없다. 수정 신청서에 isbn 칸이 없어서 isbn은 바꿀 수 없다.

---

#### 5. BookController

```java
@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    //전체 도서 조회
    @GetMapping
    public ResponseEntity<List<BookDTO.BookResponse>> getAllBooks() {
        List<BookDTO.BookResponse> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }
    // id로 도서 조회
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO.BookResponse> getBookById(@PathVariable Long id) {
        BookDTO.BookResponse book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }
    //isbn 조회
    @GetMapping("/isbn/{isbn}/")
    public ResponseEntity<BookDTO.BookResponse> getBookByIsbn(@PathVariable String isbn) {
        BookDTO.BookResponse book = bookService.getBookByIsbn(isbn);
        return ResponseEntity.ok(book);
    }
    //저자로 도서 조회
    @GetMapping("/author/{author}")
    public ResponseEntity<List<BookDTO.BookResponse>> getBooksByAuthor(@PathVariable String author) {
        List<BookDTO.BookResponse> books = bookService.getBooksByAuthor(author);
        return ResponseEntity.ok(books);
    }
    // 도서등록
    @PostMapping
    public ResponseEntity<BookDTO.BookResponse> createBook(
            @Valid @RequestBody BookDTO.BookCreateRequest createRequest) {
        BookDTO.BookResponse createBook = bookService.createBook(createRequest);
        return new ResponseEntity<>(createBook, HttpStatus.CREATED);
    }
    // 도서 수정
    @PutMapping("/{id}")
    public ResponseEntity<BookDTO.BookResponse> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookDTO.BookUpdateRequest updateRequest) {
        BookDTO.BookResponse updatedBook = bookService.updateBook(id, updateRequest);
        return ResponseEntity.ok(updatedBook);
    }
    // 도서 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
```

#### 원리

- 컨트롤러는 이제 BookRepository를 모른다. `private final BookService`만 받아서, 요청을 넘기고 받은 결과를 포장만 한다.
- `@Valid` → 이게 붙어야 신청서의 검사 도장이 실제로 돌아간다. 안 붙이면 도장만 있고 아무 검사도 안 한다.
- 검사에 걸리면 스프링이 `MethodArgumentNotValidException`을 던지고, 민원실(DefaultExceptionAdvice)의 입력값 검사 처리기가 400과 칸별 메시지로 답한다.
- 없는 책은 Service가 예외를 던지고 민원실이 404로 답한다. 그래서 컨트롤러에는 `if`나 `orElse`가 하나도 없다.

| 응답 | 쓴 곳 | 상태 | 뜻 |
|---|---|---|---|
| `new ResponseEntity<>(영수증, HttpStatus.CREATED)` | 등록 | 201 | 새로 만들어졌다 |
| `ResponseEntity.ok(영수증)` | 조회, 수정 | 200 | 성공 + 몸통 |
| `ResponseEntity.noContent().build()` | 삭제 | 204 | 성공했는데 돌려줄 내용이 없다. `ResponseEntity<Void>`의 `Void`가 "몸통 없음" 표시다 |

- 2-2의 BookRestController도 주소가 `/api/books`라서, 둘 다 있으면 같은 주소에 메서드가 두 개라 앱이 켜질 때 `Ambiguous mapping` 에러가 난다. 그래서 지웠다.

#### 헷갈렸던 것

- 수업 주소 `/api/students`가 그대로 남았었다.
- 처음 메서드에 등록과 수정이 섞였었다. `@PostMapping`, `createBook` 호출, 201은 등록인데, 메서드 이름은 `updateBook`, 받는 상자는 수정 신청서였다. Service의 `createBook`은 등록 신청서만 받아서 타입이 안 맞는다는 빨간 줄이 났다.
- 서비스 칸을 `public final`로 썼었다. 다른 클래스가 마음대로 건드리지 못하게 `private final`로 둔다.
- 수정과 삭제 머리를 `@PostMapping`으로 미리 써 뒀었다. 등록과 주소 · 방식이 겹친다. 수정은 `@PutMapping("/{id}")`, 삭제는 `@DeleteMapping("/{id}")`다.
- 매개변수 `Long id`에 `@PathVariable`을 빠뜨렸었다. 없으면 스프링이 주소에서 번호를 안 꺼내서 `null`이 들어온다.
- 수정 메서드를 복사해서 삭제를 만들다 보니 `@RequestBody` 신청서가 남았었다. 삭제는 보낼 내용이 없어서 번호만 받는다. Service의 `deleteBook`은 `void`라 변수에 받지 않고 부르기만 한다.

---

#### 6. Postman 확인

DB에는 2-2 마지막에 남은 홍길동 책(isbn …425)이 있는 상태에서 시작했다.

![등록 isbn 중복](./images/lab2-3/01-post-duplicate-isbn-409.png)

- 사진 설명 : 이미 있는 홍길동 책을 다시 등록 → **409 Conflict**. Service의 `existsByIsbn`이 `true`라 `ISBN_DUPLICATE`를 던졌다. 2-2에서는 같은 상황이 DB 에러라 500이었는데, 이번엔 Service가 미리 검사해서 "충돌"이라는 정확한 상태로 답한다.

![등록 성공](./images/lab2-3/02-post-create-201.png)

- 사진 설명 : 박둘리 책 등록 → **201 Created** + 영수증. 2-2에서는 200이었다.

![등록 입력 검사](./images/lab2-3/03-post-blank-title-400.png)

- 사진 설명 : 제목을 비워서 보냄 → **400 Bad Request**. `@NotBlank`에 걸렸고, `errors` 안에 어느 칸이 왜 틀렸는지 칸 이름별로 나온다.
  - 이 응답은 ErrorObject가 아니라 Advice 안의 `ValidationErrorResponse` 모양이라 칸 이름이 다르다(`statusCode` 대신 `status`, 그리고 `errors`).
  - `timestamp`도 `LocalDateTime` 그대로라 `2026-12-04T01:26:58...` 모양이다.

![번호 조회](./images/lab2-3/04-get-book-by-id-5.png)

![번호 조회 404](./images/lab2-3/05-get-book-by-id-8-404.png)

- 사진 설명 : 5번은 200 + 영수증, 없는 8번은 404 + `Book not found with id: 8`. 2-2에서는 같은 404여도 몸통이 비어 있었는데, 이번엔 ErrorCode 메시지가 온다.

![isbn 조회](./images/lab2-3/06-get-book-by-isbn.png)

![isbn 조회 404](./images/lab2-3/09-get-book-by-isbn-404.png)

- 사진 설명 : 매핑에 끝 `/`를 붙여서 Postman 주소 끝에도 `/`를 붙였다. 없는 isbn은 404 + `Book not found with isbn: ...`.

![저자 조회](./images/lab2-3/07-get-books-by-author.png)

![저자 일부만](./images/lab2-3/08-get-books-by-author-partial-empty.png)

- 사진 설명 : `박둘리` → 대괄호 안에 한 권. `박`만 보내면 빈 목록 `[]`.
  - `findByAuthor`는 `where author = ?`라서 글자가 똑같은 것만 찾는다. 일부만 맞아도 찾으려면 수업 `findByCustomerNameContains`처럼 `Containing` 같은 말을 붙여야 한다.
  - List는 못 찾아도 404가 아니라 빈 목록을 준다.

![부분 수정](./images/lab2-3/10-put-partial-price-only.png)

- 사진 설명 : PUT에 `{"price": 33000}`만 보냄 → 200. 가격만 바뀌고 나머지 칸은 그대로다. 2-2의 PUT은 다섯 칸을 다 보내야 했다.

![삭제](./images/lab2-3/11-delete-204.png)

![다시 삭제](./images/lab2-3/12-delete-again-404.png)

- 사진 설명 : 삭제 → **204 No Content**, 몸통 없음. 같은 번호를 다시 지우면 `existsById`에서 걸려 404.

---

#### 정리 : 2-2와 2-3 비교

| | 2-2 | 2-3 |
|---|---|---|
| 컨트롤러가 받는 것 | Book 엔티티 | 신청서 DTO |
| 돌려주는 것 | Book 엔티티 | 영수증 DTO |
| 업무 로직 | 컨트롤러 | Service |
| 입력 검사 | 없음 | `@Valid` → 400 + 칸별 메시지 |
| isbn 중복 등록 | DB 에러 → 500 | Service가 미리 검사 → 409 |
| 없는 번호 조회 | 404, 몸통 없음 (map / orElse) | 404 + ErrorCode 메시지 |
| 등록 성공 | 200 | 201 |
| 수정 | 다섯 칸 통째, `save()` 필요 | 보낸 칸만, 더티 체킹이라 `save()` 없음 |
| 삭제 성공 | 200 + 안내 글 | 204, 몸통 없음 |
| 예외 문장 | 던질 때마다 직접 씀 | ErrorCode 메뉴판에서 이름만 부름 |

</details>

---

### 2026-12-06 ~ 12-08 ::: [Spring Boot 실습2-4] Book과 BookDetail (1:1 연관관계)

<details>
<summary>실습2-4 펼쳐 보기</summary>

- 브랜치 : `lab_2-4` (`lab_2-3`에서 갈라져 나옴)
- 파일
  - 새로 만듦 : `entity/BookDetail.java`, `repository/BookDetailRepository.java`
  - 고침 : `entity/Book.java` (`bookDetail` 칸), `repository/BookRepository.java` (검색 메서드, 페치 조인), `service/BookService.java`, `controller/BookController.java`
  - 통째로 바꿈 : `controller/dto/BookDTO.java` (과제 gist 복사 + PATCH용 상자 두 개 추가), `src/test/.../repository/BookRepositoryTest.java` (과제 gist 복사. 2-1 버전은 `lab_2-1` 브랜치에 그대로 있음)
- 소요시간 : 약 __시간
- 참고한 예제 (수업 레포 SpringBoot4_Project의 `student_department_2-3` 브랜치)
  - `entity/Student.java`, `entity/StudentDetail.java` : 1:1, 주인, `mappedBy`
  - `repository/StudentRepository.java`, `repository/StudentDetailRepository.java` : 페치 조인 `@Query`
  - `controller/dto/StudentDTO.java` : 상자 안에 상자 (중첩 DTO)
  - `service/StudentService.java` : 양쪽 연결, 수정할 때 상세 새로 만들기
  - `controller/StudentController.java`
  - TIL 2026-11-30 (`@DataJpaTest`), 12-03 (`@OneToOne`, 주인, cascade, 양방향), 12-04 (JOIN FETCH, N+1, 중첩 DTO, 순환 참조, NPE)

#### 핵심 하나 : 책 한 권에 상세 정보 카드 한 장을 붙였다

지금까지 Book 하나에 다 넣던 걸 둘로 나눴다. 자주 보는 기본 정보(제목, 저자, isbn, 가격, 출간일)는 Book에, 가끔 보는 상세 정보(설명, 언어, 쪽수, 출판사, 표지, 판)는 BookDetail에 둔다. 책 한 권에 상세 카드는 딱 한 장이라 1:1이다.

```
books                              book_details
+----+----------------+            +----------------+--------------+---------+
| id | title          |            | book_detail_id | description  | book_id |
+----+----------------+            +----------------+--------------+---------+
| 17 | Clean Code     | ◀────────  | 9              | A handbook…  | 17      |
| 18 | Effective Java | ◀────────  | 10             | The defini…  | 18      |
+----+----------------+            +----------------+--------------+---------+
```

- 두 표를 잇는 끈(외래키 `book_id`)은 상세 쪽 표에 있다. 끈을 가진 쪽을 **주인**이라고 한다. 그래서 BookDetail이 주인이다.
- Book 쪽 표에는 끈이 없다. 자바 코드에서만 `bookDetail` 칸으로 "내 상세는 저쪽 `book` 칸을 보면 된다"고 가리킨다.

#### 만든 API

| 하는 일 | 메서드 · 주소 | 성공 | 실패 |
|---|---|---|---|
| 등록 (상세도 같이) | POST `/api/books` | 201 | 400 (입력 검사), 409 (isbn 중복) |
| 목록 | GET `/api/books` | 200 | - |
| 번호로 하나 | GET `/api/books/{id}` | 200 | 404 |
| isbn으로 하나 | GET `/api/books/isbn/{isbn}` | 200 | 404 |
| 저자 검색 (일부만, 대소문자 무시) | GET `/api/books/search/author?author=…` | 200 | 없으면 `[]` |
| 제목 검색 (일부만, 대소문자 무시) | GET `/api/books/search/title?title=…` | 200 | 없으면 `[]` |
| 전체 수정 | PUT `/api/books/{id}` | 200 | 400, 404, 409 |
| 부분 수정 (선택 과제) | PATCH `/api/books/{id}` | 200 | 404, 409 |
| 상세만 부분 수정 (선택 과제) | PATCH `/api/books/{id}/detail` | 200 | 404 |
| 삭제 (상세도 같이) | DELETE `/api/books/{id}` | 204 | 404 |

---

#### 1. 엔티티 : Book과 BookDetail

```java
@Entity
@Table(name = "books")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@DynamicUpdate
@Getter @Setter
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false, unique = true)
    private String isbn;

    @Column(nullable = false)
    private LocalDate publishDate;

    @Column(nullable = false)
    private Integer price;

    @OneToOne(fetch = FetchType.LAZY,
            mappedBy = "book",
            cascade = CascadeType.ALL)
    private BookDetail bookDetail;
}
```

```java
@Entity
@Table(name = "book_details")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
// 외래키 가진쪽. 주인
public class BookDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_detail_id")
    private Long id;

    @Column
    private String description;

    @Column
    private String language;

    @Column
    private Integer pageCount;

    @Column
    private String publisher;

    @Column
    private String coverImageUrl;

    @Column
    private String edition;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", unique = true)
    private Book book;
}
```

#### 원리 : 주인 쪽 (BookDetail)

- `@OneToOne` → 이 칸은 상대 엔티티 하나와 1:1로 이어진다는 표시.
- `@JoinColumn(name = "book_id", unique = true)` → book_details 표에 `book_id` 칸(끈)을 만든다. `unique = true`라서 같은 책 번호가 두 번 못 들어간다. 그래서 "책 한 권에 상세 한 장"이 DB에서도 지켜진다.
- `fetch = FetchType.LAZY` → 상세를 꺼낼 때 책은 바로 안 가져오고, 진짜 필요할 때 가져온다.

#### 원리 : 주인 아닌 쪽 (Book)

- `mappedBy = "book"` → "끈은 BookDetail의 `book` 칸에 있다"는 뜻. 그래서 books 표에는 칸이 안 생긴다. 따옴표 안 글자는 BookDetail 클래스의 칸 이름과 똑같아야 한다.
- `cascade = CascadeType.ALL` → 책을 저장하거나 지우면 붙어 있는 상세도 같이 저장하고 지운다. 책과 상세는 같이 태어나고 같이 사라진다.
- `fetch = FetchType.LAZY`를 붙였지만 이쪽에서는 잘 안 먹는다. 끈이 상대 표에 있어서, Book만 봐서는 상세가 있는지 없는지 모른다. 그래서 결국 확인하러 SELECT를 한 번 더 한다. 책이 10권이면 상세 확인 SELECT가 10번 더 나간다(N+1). 이걸 막는 게 2번의 페치 조인 메서드다(TIL 12/04).
- 과제 다이어그램 메모에는 `@Data`라고 돼 있지만 `@Getter @Setter`를 그대로 뒀다. 양쪽이 서로를 칸으로 가진 상태에서 `@Data`의 `toString()`을 부르면, Book이 BookDetail을 찍고 BookDetail이 다시 Book을 찍고… 끝없이 서로 불러서 `StackOverflowError`가 난다.

![book_details 표 생성](./images/lab2-4/01-entity-create-table-book-details.png)

- 사진 설명 : 앱을 켜니 `ddl-auto=update`가 book_details 표를 만들었다. 콘솔에 세 줄이 보인다.
  - `create table book_details (book_detail_id … , book_id …)` → 표 만들기
  - `add constraint UK… unique (book_id)` → `unique = true`
  - `add constraint FK… foreign key (book_id) references books (id)` → 끈이 books의 id를 가리킨다

#### 헷갈렸던 것

- BookDetail 처음 버전에 `@GeneratedValue`만 쓰고 `strategy = GenerationType.IDENTITY`를 빠뜨렸었다. MariaDB 자동 증가 번호를 쓰려면 IDENTITY를 적어야 한다.
- 칸 이름을 수업 그대로 `student_detail_id`, `student_id`로 썼었다. 책이니까 `book_detail_id`, `book_id`다.
- 주인 쪽 `@OneToOne`에 `fetch = FetchType.LAZY`를 빠뜨렸었다. `@OneToOne`은 기본이 즉시 가져오기(EAGER)라서 적어 줘야 한다.

---

#### 2. Repository

```java
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);
    boolean existsByIsbn(String isbn);
    List<Book> findByAuthorContainingIgnoreCase(String author);
    List<Book> findByTitleContainingIgnoreCase(String title);

    @Query("SELECT b FROM Book b LEFT JOIN FETCH b.bookDetail WHERE b.isbn = :isbn")
    Optional<Book> findByIsbnWithBookDetail(@Param("isbn") String isbn);

    @Query("SELECT b FROM Book b LEFT JOIN FETCH b.bookDetail WHERE b.id = :id")
    Optional<Book> findByIdWithBookDetail(@Param("id") Long id);
}
```

```java
@Repository
public interface BookDetailRepository extends JpaRepository<BookDetail, Long> {

    //특정 책의 상세 정보를 조회
    Optional<BookDetail> findByBookId(Long bookId);

    //상세 정보와 함께 책 정보를 로드
    @Query("SELECT bd FROM BookDetail bd JOIN FETCH bd.book WHERE bd.id = :id")
    Optional<BookDetail> findByIdWithBook(@Param("id") Long id);

    // 특정 출판사의 책 상세 정보를 조회
    List<BookDetail> findByPublisher(String publisher);
}
```

#### 원리 : 이름으로 만드는 검색

- `findByAuthorContainingIgnoreCase` → `Containing`은 "이 글자가 들어 있으면", `IgnoreCase`는 "대문자 소문자 상관없이". 그래서 `robert`나 `Robert`만 넣어도 `Robert C. Martin`이 나온다. 2-3의 `findByAuthor`는 글자가 똑같아야만 찾았다. 다이어그램에 이 이름으로 바뀌어 있어서 `findByAuthor`는 지웠다.
- `findByBookId` → BookDetail에는 `bookId` 칸이 없다. 스프링이 이름을 `book` + `Id`로 끊어 읽고, `book` 칸 안의 `id`를 따라간다. 그래서 "책 번호로 상세 찾기"가 된다.

#### 원리 : 페치 조인 (`@Query`)

- 이름 규칙으로 못 만드는 쿼리는 `@Query`에 직접 적는다. 안에 쓰는 건 SQL이 아니라 JPQL이라, 표 이름(`books`) 대신 엔티티 이름(`Book`)과 칸 이름(`b.bookDetail`)을 쓴다.
- `JOIN FETCH b.bookDetail` → 책을 가져올 때 상세까지 한 번에 붙여 가져온다. 1번에서 말한 "확인용 SELECT 한 번 더"가 없어진다.
- `LEFT` → 상세가 없는 책도 결과에 나온다. `LEFT` 없이 쓰면 상세 없는 책은 아예 안 나온다.
- BookDetail 쪽 `findByIdWithBook`은 `LEFT`가 없다. 상세는 언제나 책에 붙어 있어서 짝이 없는 경우가 없다.
- `:isbn`은 빈칸이고, `@Param("isbn")`이 매개변수 값을 그 빈칸에 넣는다. 이름이 같아야 짝이 맞는다.

---

#### 3. BookRepositoryTest (gist 복사)

과제 문서 "3. 레포지토리 테스트"에 "구현하지 않고 위의 링크에서 복사해서 실행만 해보시면 됩니다"라고 돼 있다. 그래서 테스트는 gist 코드를 붙여 넣었고, 고친 곳은 세 군데다. 맨 위 `package` 줄, `@AutoConfigureTestDatabase` 한 줄, `findBooksByAuthor`의 테스트 데이터다.

```java
package com.inspirecamp7.myspringboot4lab.repository;

import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
// (나머지 import 생략)

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookDetailRepository bookDetailRepository;

    @Test
    public void createBookWithBookDetail() {
        // Given
        Book book = Book.builder()
                .title("Clean Code")
                .author("Robert C. Martin")
                .isbn("9780132350884")
                .price(45)
                .publishDate(LocalDate.of(2008, 8, 1))
                .build();

        BookDetail bookDetail = BookDetail.builder()
                .description("A handbook of agile software craftsmanship")
                .language("English")
                .pageCount(464)
                .publisher("Prentice Hall")
                .coverImageUrl("https://example.com/cleancode.jpg")
                .edition("1st")
                .book(book)
                .build();

        book.setBookDetail(bookDetail);

        // When
        Book savedBook = bookRepository.save(book);

        // Then
        assertThat(savedBook).isNotNull();
        assertThat(savedBook.getId()).isNotNull();
        assertThat(savedBook.getTitle()).isEqualTo("Clean Code");
        assertThat(savedBook.getIsbn()).isEqualTo("9780132350884");
        assertThat(savedBook.getBookDetail()).isNotNull();
        assertThat(savedBook.getBookDetail().getPublisher()).isEqualTo("Prentice Hall");
        assertThat(savedBook.getBookDetail().getPageCount()).isEqualTo(464);
    }

    // (findBookByIsbn, findByIdWithBookDetail, findBookDetailByBookId 생략)

    @Test
    public void findBooksByAuthor() {
        // Given
        Book book1 = Book.builder()
                .title("Clean Code")
                .author("Robert C. Martin")
                .isbn("9780132350884")
                .price(30000)                              // 추가
                .publishDate(LocalDate.of(2008, 8, 1))     // 추가
                .build();
        // book2 (Clean Architecture), book3 (Effective Java)도 같은 두 줄 추가

        bookRepository.saveAll(List.of(book1, book2, book3));

        // When
        List<Book> martinBooks = bookRepository.findByAuthorContainingIgnoreCase("martin");

        // Then
        assertThat(martinBooks).hasSize(2);
        assertThat(martinBooks).extracting(Book::getTitle)
                .containsExactlyInAnyOrder("Clean Code", "Clean Architecture");
    }
}
```

| 테스트 | 확인하는 것 |
|---|---|
| `createBookWithBookDetail` | 책 하나만 `save` 했는데 상세까지 같이 저장되는지 (cascade) |
| `findBookByIsbn` | isbn으로 책 찾기 |
| `findByIdWithBookDetail` | 페치 조인으로 책과 상세를 한 번에 가져오는지 |
| `findBooksByAuthor` | 소문자 `martin`으로 `Robert C. Martin` 책 두 권이 나오는지 (ContainingIgnoreCase) |
| `findBookDetailByBookId` | 책 번호로 상세 찾기 |

#### 원리 : `@DataJpaTest`

- `@SpringBootTest`는 앱 전체를 띄우는데, `@DataJpaTest`는 엔티티와 레포지토리만 띄워서 빠르다.
- 안에 `@Transactional`이 들어 있어서 테스트 하나가 끝날 때마다 롤백된다. 그래서 테스트를 몇 번을 돌려도 lab_db에 남는 게 없다.
- 기본으로 DB를 내장 메모리 DB(H2)로 바꿔서 시험한다. MariaDB를 그대로 쓰려면 `@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)`를 같이 붙인다(TIL 11/30 208번 줄, 강사님 설명).
- 테스트 안에서 상세를 `.book(book)`으로 이어 주고, 다시 `book.setBookDetail(bookDetail)`로 책 쪽에도 이어 준다. 이 모양은 5번 Service의 등록과 똑같다.

#### 헷갈렸던 것 : 테스트를 돌리기까지

1. **붙여 넣자마자 빨간 줄 25개.**
   - gist의 `package` 줄을 고치다가 줄째로 지웠었다. 맨 위에 내 패키지 줄을 다시 넣었다.
   - `@DataJpaTest` import 줄이 없었다. Spring Boot 4에서는 위치가 `org.springframework.boot.data.jpa.test.autoconfigure`로 바뀌었다. 3 버전 주소로는 못 찾는다.
   - `@Test`, `Assertions`까지 빨갰다. 테스트 전용 라이브러리를 IntelliJ가 못 읽은 상태였다. 오른쪽 Maven 창에서 "모든 Maven 프로젝트 다시 로드"를 누르니 풀렸다.
2. **테스트는 main 코드가 다 컴파일돼야 시작한다.** DTO를 gist로 바꾸니 Service와 Controller에 옛 이름(`BookCreateRequest`, `BookResponse`)이 남아 빨간 줄이 났다. 그래서 DTO, Service, Controller를 다 고친 뒤에 테스트를 돌렸다.
3. **5개가 전부 실패했다.** 에러 맨 아래 `Caused by:`에 `org.h2…Table "BOOKS" not found (this database is empty)`가 있었다.
   - `@DataJpaTest`가 DB를 빈 H2로 바꿨다. 그런데 `application-prod.properties`에 `database-platform=…MariaDBDialect`가 박혀 있어서, Hibernate가 H2에게도 MariaDB 말투로 CREATE TABLE을 보냈다. H2가 못 알아들어서 표가 안 만들어졌고, INSERT하다 "표가 없다"가 났다.
   - 고치는 방법은 두 가지였다. 테스트만 MariaDB로 돌리기(`replace = NONE`), 아니면 `database-platform` 줄을 지워서 Hibernate가 DB를 보고 말투를 알아서 고르게 하기. 강사님이 수업에서 직접 짚은 첫 번째로 했다.
4. **4개 통과, `findBooksByAuthor`만 실패.** 이 테스트는 책 세 권을 title, author, isbn만 넣고 저장한다. 그런데 내 Book은 2-1 문서대로 price, publishDate가 `nullable = false`라 DB가 저장을 거부했다. 이 테스트가 보려는 건 "저자 이름 일부로 찾기"라서, 세 권에 가격과 출간일만 채워 넣었다.
   - 엔티티에서 `nullable = false`를 빼는 건 소용없다. `ddl-auto=update`는 없는 표와 칸을 추가만 하고, 이미 만든 NOT NULL은 풀지 않는다.

![테스트 전부 실패](./images/lab2-4/02-test-all-fail-h2.png)

- 사진 설명 : H2로 돌았을 때. 다섯 개가 다 빨갛고, 첫 테스트만 391ms, 나머지는 10ms대다. 같은 이유로 줄줄이 떨어졌다는 뜻이다.

![replace NONE과 lab_db 표](./images/lab2-4/03-test-autoconfigure-mariadb-tables.png)

- 사진 설명 : `@AutoConfigureTestDatabase(replace = NONE)`를 붙였다. 아래 터미널은 lab_db에 `books`, `book_details` 두 표가 다 있는지 확인한 것.

![4개 통과 1개 실패](./images/lab2-4/04-test-result-4pass-1fail.png)

![5개 통과](./images/lab2-4/05-test-result-5pass.png)

- 사진 설명 : MariaDB로 바꾸니 4개 통과, `findBooksByAuthor`만 실패. 테스트 데이터에 가격과 출간일을 채우니 5개 다 통과했다.

---

#### 4. BookDTO

```java
public class BookDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {
        @NotBlank(message = "Book title is required")
        private String title;

        @NotBlank(message = "Author name is required")
        private String author;

        @NotBlank(message = "ISBN is required")
        @Pattern(regexp = "^(?=(?:\\D*\\d){10}(?:(?:\\D*\\d){3})?$)[\\d-]+$",
                message = "ISBN must be valid (10 or 13 digits, with or without hyphens)")
        private String isbn;

        @PositiveOrZero(message = "Price must be positive or zero")
        private Integer price;

        @Past(message = "Publish date must be in the past")
        private LocalDate publishDate;

        @Valid
        private BookDetailDTO detailRequest;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookDetailDTO {
        private String description;
        private String language;
        private Integer pageCount;
        private String publisher;
        private String coverImageUrl;
        private String edition;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;
        private BookDetailResponse detail;

        public static Response fromEntity(Book book) {
            BookDetailResponse detailResponse = book.getBookDetail() != null
                    ? BookDetailResponse.builder()
                    .id(book.getBookDetail().getId())
                    .description(book.getBookDetail().getDescription())
                    .language(book.getBookDetail().getLanguage())
                    .pageCount(book.getBookDetail().getPageCount())
                    .publisher(book.getBookDetail().getPublisher())
                    .coverImageUrl(book.getBookDetail().getCoverImageUrl())
                    .edition(book.getBookDetail().getEdition())
                    .build()
                    : null;

            return Response.builder()
                    .id(book.getId())
                    .title(book.getTitle())
                    .author(book.getAuthor())
                    .isbn(book.getIsbn())
                    .price(book.getPrice())
                    .publishDate(book.getPublishDate())
                    .detail(detailResponse)
                    .build();
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookDetailResponse {
        private Long id;
        private String description;
        private String language;
        private Integer pageCount;
        private String publisher;
        private String coverImageUrl;
        private String edition;
    }

    // 여기부터 선택 과제 (PATCH)
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PatchRequest {
        private String title;
        private String author;

        @Pattern(regexp = "^(?=(?:\\D*\\d){10}(?:(?:\\D*\\d){3})?$)[\\d-]+$",
                message = "ISBN must be valid (10 or 13 digits, with or without hyphens)")
        private String isbn;

        @PositiveOrZero(message = "Price must be positive or zero")
        private Integer price;

        @Past(message = "Publish date must be in the past")
        private LocalDate publishDate;

        @Valid
        private BookDetailPatchRequest detailRequest;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookDetailPatchRequest {
        private String description;
        private String language;
        private Integer pageCount;
        private String publisher;
        private String coverImageUrl;
        private String edition;
    }
}
```

| 상자 | 언제 | 특징 |
|---|---|---|
| Request | 등록, 전체 수정(PUT) 신청서 | title, author, isbn 필수. 안에 상세 상자 `detailRequest` |
| BookDetailDTO | Request 안의 상세 상자 | 상세 여섯 칸. id, book 없음 |
| Response | 영수증 | 기본 칸 + `detail` (상세 없으면 `null`) |
| BookDetailResponse | 영수증 안의 상세 | id 있음, book 없음 |
| PatchRequest | 부분 수정(PATCH) 신청서 | `@NotBlank` 없음. 모든 칸 선택 |
| BookDetailPatchRequest | PatchRequest 안의 상세, `/detail` 신청서 | 상세 여섯 칸, 모두 선택 |

#### 원리 : 상자 안의 상자

- 신청서 안에 상세 신청서가 통째로 들어 있다. Postman에서 보내는 JSON도 `"detailRequest": { … }`처럼 괄호 안에 괄호가 들어간다.
- 칸 이름 `detailRequest`가 곧 JSON 키 이름이다. 키 이름이 다르면 스프링이 짝을 못 찾아서 상세가 조용히 버려진다(TIL 12/04).
- `@Valid` → 바깥 상자만 검사하지 말고 안쪽 상자도 열어서 검사하라는 표시. 지금 상세 상자에는 검사 도장이 없어서 실제로 걸리는 건 없다.

#### 원리 : 새 검사 도장

| 어노테이션 | 막는 것 | 예 |
|---|---|---|
| `@Pattern(regexp = …)` | 정해진 모양이 아닌 글자 | 숫자와 `-`만, 숫자 개수 10개 또는 13개. `9780132350884` 통과, `12345` 400 |
| `@PositiveOrZero` | 음수 | `-100`이면 400 |
| `@Past` | 오늘 이후 날짜 | 내년 날짜면 400 |

- 셋 다 값이 아예 없으면(`null`) 통과다. 2-3의 `@Size`와 같다. 그래서 이 도장들은 PatchRequest에 그대로 붙여도 된다. 안 보낸 칸은 통과하고, 보낸 값만 검사한다.
- 반대로 Request에서 price, publishDate를 빼고 보내면 도장은 통과하는데 DB의 NOT NULL에 막혀 500이 난다. 이 두 칸에는 `@NotNull`이 없어서다.

#### 원리 : fromEntity의 `? :`

- `조건 ? A : B`는 삼항 연산자다. 조건이 참이면 A, 거짓이면 B가 된다.
- 책에 상세가 있으면(`getBookDetail() != null`) 상세 영수증을 만들고, 없으면 `null`을 넣는다.
- 이렇게 나누는 이유가 있다. 상세 없는 책에서 `getBookDetail().getId()`를 부르면 `null`에게 일을 시키는 거라 `NullPointerException`이 나고 500이 된다.

#### 원리 : 영수증 상세에 book 칸이 없는 이유

상세 영수증에 book 칸이 있으면 Book → BookDetail → Book → BookDetail…로 JSON이 끝없이 이어진다(순환 참조). 엔티티를 그대로 내보내지 않고 DTO에 필요한 칸만 옮겨 담는 이유 중 하나가 이거다.

#### 원리 : toEntity가 없다

2-3에서는 신청서 안에 `toEntity()`가 있었다. 이번 Request에는 없다. Book과 BookDetail 두 개를 만들고 서로 이어 줘야 해서, 그 일은 Service가 맡는다. 수업 StudentDTO도 같다.

#### 헷갈렸던 것

- PatchRequest의 `detailRequest` 타입을 처음에 `BookDetailDTO`로 뒀었다. 칸이 같아서 돌아가긴 하지만, 부분 수정용으로 따로 만든 `BookDetailPatchRequest`를 써야 맞다.

---

#### 5. BookService

```java
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    private final BookDetailRepository bookDetailRepository;

    public List<BookDTO.Response> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(BookDTO.Response::fromEntity)
                .toList();
    }

    public BookDTO.Response getBookById(Long id) {
        Book book = bookRepository.findByIdWithBookDetail(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));
        return BookDTO.Response.fromEntity(book);
    }

    public BookDTO.Response getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbnWithBookDetail(isbn)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "isbn", isbn));
        return BookDTO.Response.fromEntity(book);
    }

    public List<BookDTO.Response> getBooksByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author)
                .stream()
                .map(BookDTO.Response::fromEntity)
                .toList();
    }

    public List<BookDTO.Response> getBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(BookDTO.Response::fromEntity)
                .toList();
    }

    @Transactional
    public BookDTO.Response createBook(BookDTO.Request request) {
        //ISBN이 중복되는지 체크. 중복이면 익셉션이 발생하게 한다.
        if(bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessException(ErrorCode.ISBN_DUPLICATE,request.getIsbn());
        }

        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .isbn(request.getIsbn())
                .price(request.getPrice())
                .publishDate(request.getPublishDate())
                .build();

        if (request.getDetailRequest() != null) {
            BookDetail bookDetail = BookDetail.builder()
                    .description(request.getDetailRequest().getDescription())
                    .language(request.getDetailRequest().getLanguage())
                    .pageCount(request.getDetailRequest().getPageCount())
                    .publisher(request.getDetailRequest().getPublisher())
                    .coverImageUrl(request.getDetailRequest().getCoverImageUrl())
                    .edition(request.getDetailRequest().getEdition())
                    .book(book)
                    .build();
            book.setBookDetail(bookDetail);
        }
        Book savedBook = bookRepository.save(book);
        return BookDTO.Response.fromEntity(savedBook);
    }

    @Transactional
    public BookDTO.Response updateBook(Long id, BookDTO.Request request) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));
        // 저장된 정보가 일치하지 않는 경우
        if (!book.getIsbn().equals(request.getIsbn()) &&
                bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessException(ErrorCode.ISBN_DUPLICATE, request.getIsbn());
        }

        // 기본정보
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setIsbn(request.getIsbn());
        book.setPrice(request.getPrice());
        book.setPublishDate(request.getPublishDate());

        // 추가정보
        if (request.getDetailRequest() != null) {
            BookDetail bookDetail = book.getBookDetail();

            // 추가정보가 없는 경우 생성
            if (bookDetail == null) {
                bookDetail = new BookDetail();
                bookDetail.setBook(book);
                book.setBookDetail(bookDetail);
            }

            // 추가정보 업데이트
            bookDetail.setDescription(request.getDetailRequest().getDescription());
            bookDetail.setLanguage(request.getDetailRequest().getLanguage());
            bookDetail.setPageCount(request.getDetailRequest().getPageCount());
            bookDetail.setPublisher(request.getDetailRequest().getPublisher());
            bookDetail.setCoverImageUrl(request.getDetailRequest().getCoverImageUrl());
            bookDetail.setEdition(request.getDetailRequest().getEdition());
        }

        Book updatedBook = bookRepository.save(book);
        return BookDTO.Response.fromEntity(updatedBook);
    }

    @Transactional
    public void deleteBook(Long id) {
        if(!bookRepository.existsById(id)) {
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                    "Book", "id", id);
        }
        bookRepository.deleteById(id);
    }

    // 여기부터 선택 과제 (PATCH)
    @Transactional
    public BookDTO.Response patchBook(Long id, BookDTO.PatchRequest request) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        // 기본정보
        if (request.getTitle() != null) {
            book.setTitle(request.getTitle());
        }
        if (request.getAuthor() != null) {
            book.setAuthor(request.getAuthor());
        }
        if (request.getIsbn() != null) {
            if (!book.getIsbn().equals(request.getIsbn()) &&
                    bookRepository.existsByIsbn(request.getIsbn())) {
                throw new BusinessException(ErrorCode.ISBN_DUPLICATE, request.getIsbn());
            }
            book.setIsbn(request.getIsbn());
        }
        if (request.getPrice() != null) {
            book.setPrice(request.getPrice());
        }
        if (request.getPublishDate() != null) {
            book.setPublishDate(request.getPublishDate());
        }

        // 추가정보
        if (request.getDetailRequest() != null) {
            BookDetail bookDetail = book.getBookDetail();

            // 추가정보가 없는 경우 생성
            if (bookDetail == null) {
                bookDetail = new BookDetail();
                bookDetail.setBook(book);
                book.setBookDetail(bookDetail);
            }

            // 추가정보 업데이트
            if (request.getDetailRequest().getDescription() != null) {
                bookDetail.setDescription(request.getDetailRequest().getDescription());
            }
            if (request.getDetailRequest().getLanguage() != null) {
                bookDetail.setLanguage(request.getDetailRequest().getLanguage());
            }
            if (request.getDetailRequest().getPageCount() != null) {
                bookDetail.setPageCount(request.getDetailRequest().getPageCount());
            }
            if (request.getDetailRequest().getPublisher() != null) {
                bookDetail.setPublisher(request.getDetailRequest().getPublisher());
            }
            if (request.getDetailRequest().getCoverImageUrl() != null) {
                bookDetail.setCoverImageUrl(request.getDetailRequest().getCoverImageUrl());
            }
            if (request.getDetailRequest().getEdition() != null) {
                bookDetail.setEdition(request.getDetailRequest().getEdition());
            }
        }

        Book patchBook = bookRepository.save(book);
        return BookDTO.Response.fromEntity(patchBook);
    }

    @Transactional
    public BookDTO.Response patchBookDetail(Long id, BookDTO.BookDetailPatchRequest request) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        BookDetail bookDetail = book.getBookDetail();

        // 추가정보가 없는 경우 생성
        if (bookDetail == null) {
            bookDetail = new BookDetail();
            bookDetail.setBook(book);
            book.setBookDetail(bookDetail);
        }

        // 추가정보 업데이트
        if (request.getDescription() != null) {
            bookDetail.setDescription(request.getDescription());
        }
        if (request.getLanguage() != null) {
            bookDetail.setLanguage(request.getLanguage());
        }
        if (request.getPageCount() != null) {
            bookDetail.setPageCount(request.getPageCount());
        }
        if (request.getPublisher() != null) {
            bookDetail.setPublisher(request.getPublisher());
        }
        if (request.getCoverImageUrl() != null) {
            bookDetail.setCoverImageUrl(request.getCoverImageUrl());
        }
        if (request.getEdition() != null) {
            bookDetail.setEdition(request.getEdition());
        }

        Book patchBook = bookRepository.save(book);
        return BookDTO.Response.fromEntity(patchBook);
    }
}
```

#### 원리 : 조회는 페치 조인

- 번호와 isbn으로 하나 찾을 때는 2번의 `…WithBookDetail` 메서드를 쓴다. 책과 상세가 쿼리 한 번에 온다.
- 목록(`getAllBooks`)은 `findAll()` 그대로 뒀다. 과제 다이어그램에 "전체 + 상세" 페치 조인 메서드가 없어서다. 대신 책 수만큼 상세 확인 SELECT가 더 나간다(N+1). 수업은 `findAllWithStudentDetail`을 새로 만들어서 이걸 막았다.

#### 원리 : 등록은 양쪽을 다 잇는다

1. `Book.builder()`로 책을 만든다. 신청서에 `toEntity()`가 없어서 Service가 칸마다 직접 넣는다.
2. 상세 신청서를 보냈으면(`getDetailRequest() != null`) `BookDetail.builder()`로 상세를 만든다. 값은 안쪽 상자에서 꺼내서 `request.getDetailRequest().getXxx()`처럼 두 번 들어간다.
3. `.book(book)` → 상세(주인) 쪽에 "나는 이 책 거"라고 적는다. 이게 DB의 `book_id` 값이 된다.
4. `book.setBookDetail(bookDetail)` → 책 쪽에도 "내 상세는 이거"라고 적는다. cascade는 책의 `bookDetail` 칸을 따라가서 같이 저장하는 거라, 이 줄이 빠지면 상세가 아예 저장되지 않는다.
5. `bookRepository.save(book)` → 책 하나만 저장해도 cascade 덕분에 상세까지 INSERT된다.

#### 원리 : 전체 수정(PUT)과 부분 수정(PATCH)

| | PUT | PATCH |
|---|---|---|
| 받는 상자 | Request (title, author, isbn 필수) | PatchRequest (모두 선택) |
| 기본 칸 | if 없이 다 덮어쓴다 | `if (… != null)`로 보낸 칸만 바꾼다 |
| isbn 검사 | 늘 한다 | isbn을 보냈을 때만 한다 |
| 상세 칸 | 여섯 칸 다 덮어쓴다 | 보낸 칸만 바꾼다 |

- 과제 문서의 "null 체크를 통해 제공된 필드만 업데이트"는 이 뜻이다. `{"title": "새로운 제목"}`만 보내면 PatchRequest의 나머지 칸은 다 `null`이다. 칸마다 "보냈나?"(`null`이 아닌가?)를 묻고 보낸 칸만 setter로 바꾼다. if 없이 바로 넣으면 안 보낸 칸이 `null`로 덮여서 원래 값이 지워지고, `nullable = false` 칸이면 500이 난다.
- ISBN 검사(과제 문서 "4. ISBN 체크 로직")는 `!원래isbn.equals(새isbn) && existsByIsbn(새isbn)`이다. 앞 조건이 "바꾸려는 거냐"라서, isbn을 그대로 보내면 검사를 건너뛴다(시나리오 1). 다른 책이 쓰는 isbn으로 바꾸면 409(시나리오 2), 새 isbn이면 통과(시나리오 3).
- 원래 상세가 없던 책이면 빈 상세를 `new BookDetail()`로 만들고 등록 때처럼 양쪽을 다 잇는다.
- 상세만 수정하는 `patchBookDetail`은 신청서 자체가 상세 상자라서 `request.getXxx()`로 바로 꺼낸다.
- 마지막 `save(book)`은 안 불러도 된다. `@Transactional` 안이라 변경 감지(더티 체킹)로 저장된다. 수업 코드를 따라 남겨 뒀다.

#### 원리 : 삭제는 그대로

`deleteBook`은 2-3과 똑같다. 책의 `bookDetail` 칸에 `cascade = ALL`이 있어서, 책을 지우면 끈을 가진 상세가 먼저 DELETE되고 그다음 책이 DELETE된다.

#### 헷갈렸던 것

- 과제 문서 12쪽 PATCH 설명에는 "Service"라는 말이 없다. 그래도 문서의 예시 코드가 `book.setTitle(…)`, `bookRepository.existsByIsbn(…)`처럼 엔티티와 레포지토리를 직접 쓴다. 내 구조에서 `bookRepository`를 가진 건 Service뿐이라 Service에 넣었다. 2-3 문서의 "비즈니스 로직이 서비스 계층에 캡슐화"와도 맞다.
- 문서 순서(1. PATCH 메서드, 2. DTO, 3. 로직)는 "무엇이 추가되나" 목록이지 작업 순서가 아니었다. Controller는 DTO와 Service 메서드를 불러야 해서 DTO → Service → Controller 순으로 만들었다.
- PATCH 상세 여섯 줄을 `if (request.getDetailRequest() != null)` 하나로 통째로 감쌌었다. 바로 위에서 이미 확인한 조건이라 아무 역할을 안 했다. `language`만 보내면 나머지 다섯 칸이 `null`로 지워진다. 한 줄씩 따로 감쌌다.
- ISBN 검사를 isbn null 체크 밖에 뒀었다. isbn을 안 보내도 매번 중복 조회가 나간다. `if (request.getIsbn() != null)` 안으로 옮겼다.
- `patchBookDetail`을 복사해서 고치다가 엉뚱한 `}`를 지웠었다. 상세 여섯 칸 if가 전부 "상세가 없을 때만" 블록 안에 들어갔다. 괄호 개수는 맞아서 빨간 줄이 안 났고, 상세가 이미 있는 책은 아무것도 안 바뀌었다.
- `bookDetailRepository` 칸은 다이어그램대로 넣었지만 지금 Service에서 쓰는 곳은 없다. BookDetail에는 중복 검사할 칸이 없어서다. 수업 StudentService는 이메일, 전화번호 중복 검사에 썼다.

---

#### 6. BookController

```java
@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    //전체 도서 조회
    @GetMapping
    public ResponseEntity<List<BookDTO.Response>> getAllBooks() {
        List<BookDTO.Response> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }
    // id로 도서 조회
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO.Response> getBookById(@PathVariable Long id) {
        BookDTO.Response book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }
    //isbn 조회
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<BookDTO.Response> getBookByIsbn(@PathVariable String isbn) {
        BookDTO.Response book = bookService.getBookByIsbn(isbn);
        return ResponseEntity.ok(book);
    }
    //저자로 도서 조회
    @GetMapping("/search/author")
    public ResponseEntity<List<BookDTO.Response>> searchByAuthor(@RequestParam String author) {
        List<BookDTO.Response> books = bookService.getBooksByAuthor(author);
        return ResponseEntity.ok(books);
    }
    // 제목으로 도서 조회
    @GetMapping("/search/title")
    public ResponseEntity<List<BookDTO.Response>> searchByTitle(@RequestParam String title) {
        List<BookDTO.Response> books = bookService.getBooksByTitle(title);
        return ResponseEntity.ok(books);
    }
    // 도서등록
    @PostMapping
    public ResponseEntity<BookDTO.Response> createBook(
            @Valid @RequestBody BookDTO.Request createRequest) {
        BookDTO.Response createBook = bookService.createBook(createRequest);
        return new ResponseEntity<>(createBook, HttpStatus.CREATED);
    }
    // 전체 수정
    @PutMapping("/{id}")
    public ResponseEntity<BookDTO.Response> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookDTO.Request updateRequest) {
        BookDTO.Response updatedBook = bookService.updateBook(id, updateRequest);
        return ResponseEntity.ok(updatedBook);
    }
    // 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
    // 부분 수정 (선택 과제)
    @PatchMapping("/{id}")
    public ResponseEntity<BookDTO.Response> patchBook(
            @PathVariable Long id,
            @Valid @RequestBody BookDTO.PatchRequest updateRequest) {
        BookDTO.Response updatedBook = bookService.patchBook(id, updateRequest);
        return ResponseEntity.ok(updatedBook);
    }
    // 상세만 부분 수정 (선택 과제)
    @PatchMapping("/{id}/detail")
    public ResponseEntity<BookDTO.Response> patchBookDetail(
            @PathVariable Long id,
            @Valid @RequestBody BookDTO.BookDetailPatchRequest updateRequest) {
        BookDTO.Response updatedBook = bookService.patchBookDetail(id, updateRequest);
        return ResponseEntity.ok(updatedBook);
    }
}
```

#### 원리 : `@PathVariable`과 `@RequestParam`

| | 값이 있는 곳 | 예 | 매핑에 적는 것 |
|---|---|---|---|
| `@PathVariable` | 주소 길 안 | `/api/books/isbn/9780132350884` | `"/isbn/{isbn}"` |
| `@RequestParam` | `?` 뒤 | `/api/books/search/author?author=Robert` | `"/search/author"` (`?` 앞까지만) |

- 스프링은 요청 주소를 `?` 앞(길)과 `?` 뒤(쿼리)로 나눈다. `@GetMapping`은 길만 비교하고, `?` 뒤의 `author=Robert`는 떼어서 `@RequestParam String author`에 넣는다. 쿼리 이름(`author`)과 변수 이름이 같아야 짝이 맞는다.
- 그래서 문서 엔드포인트가 `/search/author?author={author}`로 적혀 있어도 매핑에는 `"/search/author"`까지만 적는다.

#### 원리 : PATCH 두 개

- `@PatchMapping`은 "일부만 바꾼다"는 요청을 받는다. PUT과 모양은 같고, 받는 상자와 부르는 Service 메서드만 다르다.
- 같은 `/api/books/{id}`라도 PUT과 PATCH는 방식이 달라서 겹치지 않는다. 하지만 PATCH 두 개가 같은 주소면 겹친다. 그래서 상세용은 `/{id}/detail`이다.

#### 헷갈렸던 것

- 처음에 `@GetMapping("/search/author?author={author}")`처럼 `?` 뒤까지 매핑에 적었었다. 실제로 들어온 길 `/search/author`와 안 맞아서 404가 난다.
- 그다음 `?` 뒤만 지우고 `"/search/author?"`로 뒀었다. 스프링 주소 패턴에서 `?`는 "아무 글자 하나"라는 기호라서, `/search/author` 뒤에 글자가 하나 더 있어야만 맞는다. `?`까지 지웠다.
- 2-3 때 isbn 매핑이 `"/isbn/{isbn}/"`로 끝에 `/`가 있었다. 지금 스프링은 끝 `/`를 맞춰 주지 않아서, 문서 주소(끝 `/` 없음)로 보내면 404다. 끝 `/`를 지웠다.
- PATCH 두 번째를 복사하고 주소를 안 바꿔서 둘 다 `"/{id}"`였다. 같은 주소, 같은 방식의 메서드가 두 개면 앱이 켜질 때 `Ambiguous mapping` 에러가 난다(2-3 때 BookRestController와 같은 종류).

---

#### 7. Postman 확인

시작할 때 lab_db에는 2-1 때 넣은 홍길동 책(id 3, 상세 없음)만 있었다.

![등록](./images/lab2-4/06-post-effective-java-201.png)

- 사진 설명 : 과제 문서 예시 두 권(Clean Code, Effective Java)을 상세 정보와 함께 등록 → **201 Created**. 응답에 `"detail": { "id": 10, … }`까지 채워져서 나온다.
  - 콘솔에는 `insert into books` 다음에 `insert into book_details`가 이어서 찍힌다. 책 하나만 `save` 했는데 상세도 들어간 게 cascade다.
  - 처음엔 JSON 맨 끝 `}`를 빠뜨려서 400 `JSON parse error: Unexpected end-of-input`이 났다. 2-2 때 가져온 Advice의 `HttpMessageNotReadableException` 처리가 잡은 것이다.

![books 표](./images/lab2-4/07-mariadb-select-books.png)

- 사진 설명 : 새 책 번호가 4, 5가 아니라 17, 18이다. 테스트가 lab_db에 저장할 때마다 자동 증가 번호를 하나씩 썼기 때문이다. 롤백으로 데이터는 지워져도, 한 번 쓴 번호는 돌려받지 않는다. 상세 번호가 9, 10인 것도 같은 이유다.

![book_details 표](./images/lab2-4/08-mariadb-select-book-details.png)

- 사진 설명 : 상세 표의 `book_id` 칸에 17, 18이 들어 있다. Service의 `.book(book)` 연결이 외래키 값으로 저장된 것이다.

![isbn 조회](./images/lab2-4/09-get-isbn-200.png)

- 사진 설명 : `GET /api/books/isbn/9780132350884` → 200. 상세까지 한 번에 나온다(`findByIsbnWithBookDetail`).

![저자 검색](./images/lab2-4/10-search-author-200.png)

- 사진 설명 : `GET /api/books/search/author?author=Robert` → 200 + 대괄호 목록 안에 Clean Code. `Robert`만 적어도 나온다(ContainingIgnoreCase). 2-3 때는 `박`만 보내면 빈 목록이었다.

![전체 목록](./images/lab2-4/11-get-all-detail-null.png)

- 사진 설명 : 문서 테스트 목록에는 없지만 확인해 봤다. 홍길동 책은 상세 없이 만든 책이라 `"detail": null`이다. `fromEntity` 삼항 연산자의 "상세 없음" 쪽이다.

![전체 수정](./images/lab2-4/12-put-17-200.png)

- 사진 설명 : 문서 12~13쪽 "4. 수정 (put) - 전체수정". 문서 주소는 `/1`인데 내 Clean Code는 17번이라 `/17`로 보냈다. 문서 JSON 그대로 보내면 DB 값과 똑같아서 바뀌는 게 없다. 그래서 price를 50, edition을 2nd로 바꿔서 보냈다 → 200.

![PUT에 일부만](./images/lab2-4/13-put-partial-400.png)

- 사진 설명 : PATCH 예시를 보내다가 메서드가 PUT으로 돼 있었다. `{"title": "새로운 제목"}`만 보내니 **400**, `author`, `isbn` is required. PUT은 Request로 받아서 필수 칸을 다 보내야 한다. PUT과 PATCH의 차이가 그대로 보이는 화면이다.

![PATCH 제목만](./images/lab2-4/14-patch-title-200.png)

- 사진 설명 : `PATCH /api/books/17`에 `{"title": "새로운 제목"}` → 200. 제목만 바뀌고 저자, 가격(50), 상세는 그대로다.
  - 이 전에 405 `Request method 'PATCH' is not supported`가 한 번 났다. 코드는 고쳤는데 앱을 다시 안 켜서, 떠 있던 앱에 PATCH 메서드가 없었다. 2-2 때 405와 같은 경우다.

![PATCH 없는 번호](./images/lab2-4/15-patch-id1-404.png)

- 사진 설명 : 문서 주소 `/1`을 그대로 붙여 넣었다 → 404 `Book not found with id: 1`. lab_db에 1번 책이 없어서 `orElseThrow`가 던진 것이다.

![PATCH 가격과 언어](./images/lab2-4/16-patch-price-language-200.png)

- 사진 설명 : `{"price": 15000, "detailRequest": {"language": "Korean"}}` → 200. 가격과 언어만 바뀌고 description, pageCount는 그대로다. 상세 여섯 칸을 한 줄씩 따로 null 체크해서 된다.

![PATCH 주소 끝 줄바꿈](./images/lab2-4/17-patch-detail-newline-404.png)

- 사진 설명 : `/17/detail`로 보냈는데 404 `No static resource api/books/17/detail%0A`. 문서에서 주소를 복사할 때 끝에 줄바꿈이 같이 들어왔다. `%0A`가 줄바꿈 글자다. 그래서 스프링이 `/detail`이 아니라 `/detail+줄바꿈`이라는 주소로 받아서 못 찾았다. 주소창 끝의 `↵`를 지웠다.

![PATCH 상세만](./images/lab2-4/18-patch-detail-description-200.png)

- 사진 설명 : `PATCH /api/books/17/detail`에 `{"description": "새로운 책 설명"}` → 200. 설명만 바뀌고, 앞에서 바꾼 새로운 제목, 15000, Korean은 그대로 남아 있다.

---

#### 정리 : 2-3과 2-4 비교

| | 2-3 | 2-4 |
|---|---|---|
| 엔티티 | Book 하나 | Book + BookDetail (1:1, 주인은 BookDetail) |
| 등록 | 신청서 `toEntity()` → save | Service가 Book, BookDetail을 만들고 양쪽 연결 → Book만 save (cascade) |
| 하나 조회 | `findById` | 페치 조인 (책과 상세를 쿼리 한 번에) |
| 저자 검색 | `/author/{author}`, 글자가 똑같아야 | `/search/author?author=`, 일부만 · 대소문자 무시 |
| 제목 검색 | 없음 | `/search/title?title=` |
| 신청서 | Create, Update 따로 | Request 하나 (등록 · 전체 수정) + PatchRequest |
| PUT | 보낸 칸만 | 전체 수정 (필수 칸 다 보내야) |
| PATCH | 없음 | 보낸 칸만, 상세만 따로도 가능 |
| 영수증 | BookResponse | Response + `detail` (상세 없으면 `null`) |
| 삭제 | 책만 | 책 + 상세 (cascade) |
| 테스트 | `@SpringBootTest` + MariaDB | `@DataJpaTest` + `replace = NONE`(MariaDB), 테스트마다 롤백 |

</details>

---

### 2026-12-09 ~ 12-13 ::: [Spring Boot 실습2-5] Publisher와 Book (1:N 연관관계)

<details>
<summary>실습2-5 펼쳐 보기</summary>

- 브랜치 : `lab_2-5` (`lab_2-4`에서 갈라져 나옴)
- 파일
  - 새로 만듦 : `entity/Publisher.java`, `repository/PublisherRepository.java`, `service/PublisherService.java`, `controller/PublisherController.java`
  - 과제 gist 복사 : `controller/dto/PublisherDTO.java`, `controller/dto/BookDTO.java`(통째로 바꾸고 2-4 PATCH 상자를 다시 붙임), `exception/ErrorCode.java`, `runner/BookDataInitRunner.java`, 테스트 `BookRepositoryTest.java`, `PublisherRepositoryTest.java`
  - 고침 : `entity/Book.java`(`publisher` 칸), `repository/BookRepository.java`(메서드 3개), `service/BookService.java`(출판사 연결), `application-prod.properties`(`database-platform` 줄 삭제)
  - 이름 바꿈 : 2-4의 `BookRepositoryTest.java` → `BookDetailRepositoryTest.java`
- 소요시간 : 약 __시간
- 참고한 예제
  - 수업 레포 SpringBoot4_Project `student_department_2-3` 브랜치 : `entity/Department.java`, `entity/Student.java`, `repository/DepartmentRepository.java`, `repository/StudentRepository.java`, `service/DepartmentService.java`, `controller/DepartmentController.java`
  - 강사님 레포 `vega2k8s/MySpringBootProject` `student1toN` 브랜치 : `controller/StudentDetailController.java` (컨트롤러 이름 바꾸기가 무슨 뜻인지 확인)
  - TIL 12/04 (1:N, `@Builder.Default`, 연관관계 편의 메서드)

#### 핵심 하나 : 출판사 한 곳이 책 여러 권을 낸다

```
publishers                                books
+--------------+------------------+       +----+------------------------------+--------------+
| publisher_id | name             |       | id | title                        | publisher_id |
+--------------+------------------+       +----+------------------------------+--------------+
| 1            | Penguin Random…  | ◀──── | 7  | Atomic Habits                | 1            |
|              |                  | ◀──── | 8  | The Pragmatic Programmer     | 1            |
| 2            | O'Reilly Media   | ◀──── | 1  | Effective Java               | 2            |
|              |                  | ◀──── | 2  | Java: The Complete Reference | 2            |
+--------------+------------------+       +----+------------------------------+--------------+
```

- 출판사 하나가 책 여러 권을 내고, 책은 출판사 하나에서 나온다. 그래서 1:N이다.
- 끈(`publisher_id`)은 **책 표**에 있다. 출판사 한 줄에 책 번호 100개를 적을 칸은 만들 수 없지만, 책마다 "내 출판사는 2번"이라고 한 칸씩 적는 건 된다. 출석부 표지에 30명 이름을 다 적는 대신, 학생 이름표마다 "3반"이라고 적는 것과 같다.
- 끈을 가진 쪽이 주인이니까 **Book이 주인**이다. Book은 상세와의 1:1에서는 주인이 아니었는데, 출판사와의 1:N에서는 주인이다.

| | 2-4 (1:1) 책 - 상세 | 2-5 (1:N) 출판사 - 책 |
|---|---|---|
| 끈이 있는 표 | `book_details.book_id` | `books.publisher_id` |
| 주인 | BookDetail | **Book** |
| 주인 쪽 | `@OneToOne` + `@JoinColumn(unique = true)` | `@ManyToOne` + `@JoinColumn` |
| 반대쪽 | `@OneToOne(mappedBy = "book")` | `@OneToMany(mappedBy = "publisher")` + `List` |

#### 만든 API (출판사 쪽, 새로 만든 7개)

| 하는 일 | 메서드 · 주소 | 성공 | 실패 |
|---|---|---|---|
| 출판사 목록 (책 수 포함) | GET `/api/publishers` | 200 | - |
| 번호로 하나 (책 목록 포함) | GET `/api/publishers/{id}` | 200 | 404 |
| 이름으로 하나 | GET `/api/publishers/name/{name}` | 200 | 404 |
| 출판사별 책 목록 | GET `/api/publishers/{id}/books` | 200 | 404 |
| 등록 | POST `/api/publishers` | 201 | 400, 409 (이름 중복) |
| 수정 | PUT `/api/publishers/{id}` | 200 | 400, 404, 409 |
| 삭제 | DELETE `/api/publishers/{id}` | 204 | 404, 409 (책이 있음) |

책 쪽 주소는 2-4 BookController 그대로다. 책을 등록·수정할 때 `publisherId`를 받아 출판사를 연결하는 건 Service가 한다.

---

#### 1. 엔티티 : Publisher 만들기 + Book에 칸 하나

```java
@Entity
@Table(name = "publishers")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class Publisher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "publisher_id")
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private LocalDate establishedDate;

    private String address;

    // 1:N 에서 1 을 담당함.
    @OneToMany(mappedBy = "publisher", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    @Builder.Default
    private List<Book> books = new ArrayList<>();

    // 연관관계 편의 메서드 : 양쪽을 한 번에 맞춤
    public void addBook(Book book) {
        books.add(book);
        book.setPublisher(this);
    }

    public void removeBook(Book book) {
        books.remove(book);
        book.setPublisher(null);
    }
}
```

`Book.java`의 `bookDetail` 칸 아래에 추가한 것

```java
    // N:1 에서 N쪽
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "publisher_id")
    private Publisher publisher;
```

#### 원리 : 줄마다 왜 이렇게 생겼나

- `@ManyToOne(fetch = FetchType.LAZY)` (Book) → "책 여러 권(Many)이 출판사 하나(One)에". 이름 앞쪽이 지금 클래스다. `@ManyToOne`은 기본이 즉시 가져오기라서, 그대로 두면 책을 꺼낼 때마다 출판사 SELECT가 따라 나간다. 그래서 LAZY를 직접 적는다.
- `@JoinColumn(name = "publisher_id")` (Book) → books 표에 끈 칸을 만든다. 2-4와 달리 `unique`가 없다. 같은 출판사 번호가 여러 책에 들어가야 하니까.
- `@OneToMany(mappedBy = "publisher")` (Publisher) → 출판사는 끈이 없어서 "끈은 Book의 `publisher` 칸이 관리한다"고 가리키기만 한다. 그래서 publishers 표에는 책 관련 칸이 안 생긴다. `books` 목록은 자바에서만 쓰는 것이다.
- `cascade = CascadeType.ALL` (Publisher) → 출판사를 저장하거나 지우면 목록의 책도 같이 저장되고 지워진다. 그래서 "책이 있는 출판사는 삭제 거부(409)"를 Service에서 꼭 막아야 한다. 안 막으면 출판사 하나 지우다가 책이 다 날아간다.
- `@JsonIgnore` (Publisher) → Publisher를 JSON으로 바꿀 때 `books` 칸은 건너뛴다. 없으면 출판사 → 책들 → 각 책의 출판사 → 그 출판사의 책들… 끝없이 돈다(순환 참조). DTO로 내보내니 실제로 걸릴 일은 거의 없지만 다이어그램대로 안전장치를 둔다.
- `@Builder.Default` + `= new ArrayList<>()` (Publisher) → 빌더로 만들면 안 넣은 칸은 `null`이다. 그러면 `addBook`에서 `books.add(…)` 하는 순간 NullPointerException이다. 이걸 붙이면 빌더로 만들어도 빈 목록으로 시작한다.
- `addBook` / `removeBook` → DB에 실제로 저장되는 건 **주인 쪽 `book.setPublisher(…)`**다. 출판사 목록에만 넣으면 끈이 안 채워진다. 반대로 책 쪽만 바꾸면 DB는 맞지만 같은 트랜잭션 안에서 `publisher.getBooks()`에 그 책이 안 보인다. 그래서 두 줄을 한 메서드로 묶었다. 2-4 Service에서 `.book(book)`과 `book.setBookDetail(…)`을 따로 쓰던 걸 엔티티 안으로 옮긴 셈이다.

![publishers 표 생성](./images/lab2-5/01-entity-create-table-publishers.png)

- 사진 설명 : 앱을 켜니 `create table publishers (publisher_id … auto_increment, … name … not null …)`, `unique (name)`, 그리고 `foreign key (publisher_id) references publishers (publisher_id)`가 찍혔다. 책 표의 끈이 출판사 번호를 가리킨다.

#### 헷갈렸던 것

- Book의 `publisher`에는 `nullable = false`를 안 붙였다. lab_db에 출판사 없는 옛날 책(2-4의 3, 17, 18번)이 있어서, 붙이면 칸을 추가하다가 에러가 난다.

---

#### 2. Repository

```java
public interface PublisherRepository extends JpaRepository<Publisher, Long> {

    Optional<Publisher> findByName(String name);

    // 출판사 + 그 출판사의 책들 + 각 책의 상세까지 쿼리 한 번에 가져온다
    @Query("SELECT p FROM Publisher p " + "LEFT JOIN FETCH p.books b "
            + "LEFT JOIN FETCH b.bookDetail " + "Where p.id = :id")
    Optional<Publisher> findByIdWithBooks(@Param("id") Long id);

    boolean existsByName(String name);
}
```

`BookRepository.java`에 추가한 것

```java
    // 특정 출판사의 모든 도서를 조회 (상세, 출판사까지 한 번에)
    @Query("SELECT b FROM Book b " + "LEFT JOIN FETCH b.bookDetail "
            + "LEFT JOIN FETCH b.publisher " + "WHERE b.publisher.id = :publisherId")
    List<Book> findByPublisherId(@Param("publisherId") Long publisherId);

    // 특정 출판사의 도서 수를 계산 (출판사를 지우기 전에 확인)
    Long countByPublisherId(Long publisherId);

    // ID로 도서를 조회하면서 BookDetail과 Publisher를 모두 즉시 로딩
    @Query("SELECT b FROM Book b " + "LEFT JOIN FETCH b.bookDetail "
            + "LEFT JOIN FETCH b.publisher " + "WHERE b.id = :id")
    Optional<Book> findByIdWithAllDetails(@Param("id") Long id);
```

#### 원리 : 페치 조인이 두 번인 이유

- 출판사 하나를 조회하면 책 목록까지 보여 준다. 페치 조인 없이 꺼내면 출판사 SELECT 1번 → `getBooks()` 할 때 책 SELECT 1번 → 책마다 상세 SELECT 1번씩이다. Book의 `bookDetail`은 `mappedBy` 쪽 1:1이라 LAZY가 안 먹어서다(2-4). 책 5권이면 7번이다. 두 줄로 묶으면 1번이다.
- `p.books b`의 `b`는 "책들을 b라고 부르자"는 별명이다. 그 별명으로 다음 줄에서 `b.bookDetail`을 이어서 가져온다.
- **`LEFT`가 중요하다.** 방금 만든, 책이 0권인 출판사도 조회돼야 한다. `LEFT` 없이 쓰면 책 없는 출판사는 결과가 비어서 있는데도 404가 난다.
- `countByPublisherId`는 이름 규칙만으로 `SELECT COUNT(…) … WHERE publisher_id = ?`가 된다. 책을 다 꺼내서 세지 않고 DB가 숫자만 준다. 출판사 목록의 `bookCount`와, 삭제 전 "책 있나?" 확인에 쓴다.
- `b.publisher.id`는 "책의 출판사 칸 → 그 출판사의 id"로 따라가는 길이다. 2-4의 `findByBookId`와 같은 원리다.

![Repository 넣고 실행](./images/lab2-5/02-repository-app-started.png)

- 사진 설명 : `@Query` 안의 JPQL은 앱이 켜질 때 미리 검사한다. 오타가 있으면 여기서 바로 에러가 나는데, 끝까지 떴다. `Where`처럼 대소문자가 섞여도 JPQL 키워드는 상관없다.

---

#### 3. DTO, ErrorCode (과제 gist)

`PublisherDTO.java`

```java
public class PublisherDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {
        @NotBlank(message = "Publisher name is required")
        @Size(max = 100, message = "Publisher name cannot exceed 100 characters")
        private String name;

        @PastOrPresent(message = "Established date cannot be in the future")
        private LocalDate establishedDate;

        @Size(max = 200, message = "Address cannot exceed 200 characters")
        private String address;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String name;
        private LocalDate establishedDate;
        private String address;
        private Long bookCount;
        private List<BookDTO.SimpleResponse> books;

        public static Response fromEntity(Publisher publisher) {
            return Response.builder()
                    .id(publisher.getId())
                    .name(publisher.getName())
                    .establishedDate(publisher.getEstablishedDate())
                    .address(publisher.getAddress())
                    .bookCount((long) publisher.getBooks().size())
                    .books(publisher.getBooks().stream()
                            .map(BookDTO.SimpleResponse::fromEntity)
                            .collect(Collectors.toList()))
                    .build();
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SimpleResponse {
        private Long id;
        private String name;
        private LocalDate establishedDate;
        private String address;
        private Long bookCount;

        public static SimpleResponse fromEntity(Publisher publisher) {
            return SimpleResponse.builder()
                    .id(publisher.getId())
                    .name(publisher.getName())
                    .establishedDate(publisher.getEstablishedDate())
                    .address(publisher.getAddress())
                    .build();
        }

        public static SimpleResponse fromEntityWithCount(Publisher publisher, Long bookCount) {
            return SimpleResponse.builder()
                    .id(publisher.getId())
                    .name(publisher.getName())
                    .establishedDate(publisher.getEstablishedDate())
                    .address(publisher.getAddress())
                    .bookCount(bookCount)
                    .build();
        }
    }
}
```

`BookDTO.java`에서 2-4와 달라진 곳

```java
    public static class Request {
        // … title, author, isbn, price 는 2-4와 같음
        @PastOrPresent(message = "Publish date cannot be in the future")   // @Past → @PastOrPresent
        private LocalDate publishDate;

        @NotNull(message = "Publisher ID is required")                      // 2-5 추가
        private Long publisherId;

        @Valid
        private BookDetailDTO detailRequest;
    }

    public static class Response {
        // … 2-4 칸들
        private PublisherDTO.SimpleResponse publisher;                       // 2-5 추가
        private BookDetailResponse detail;

        public static Response fromEntity(Book book) {
            PublisherDTO.SimpleResponse publisherResponse = book.getPublisher() != null
                    ? PublisherDTO.SimpleResponse.fromEntity(book.getPublisher())
                    : null;
            // … 상세 처리는 2-4와 같음
        }
    }

    // 2-5 추가 : 출판사 영수증 안에 들어가는 짧은 책 영수증
    public static class SimpleResponse {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        // fromEntity 생략
    }
```

`ErrorCode.java`에서 새로 쓰는 두 줄

```java
    PUBLISHER_NAME_DUPLICATE("Publisher already exists with name: %s", HttpStatus.CONFLICT),
    PUBLISHER_HAS_BOOKS("Cannot delete publisher with id: %s. It has %s books", HttpStatus.CONFLICT),
```

#### 원리 : 영수증이 두 종류인 이유

| 상자 | 언제 | 들어 있는 것 |
|---|---|---|
| `PublisherDTO.Request` | 출판사 등록 · 수정 신청서 | name 필수, 설립일 미래 X |
| `PublisherDTO.Response` | 출판사 **하나** 조회 | 기본 칸 + `bookCount` + **`books` 목록** |
| `PublisherDTO.SimpleResponse` | 출판사 **목록**, 책 영수증 안의 출판사 칸 | 기본 칸 + `bookCount`. 책 목록 없음 |
| `BookDTO.SimpleResponse` | 출판사 영수증 안의 책 목록 | id, title, author, isbn. 출판사 칸 없음 |

- 출판사 하나를 볼 때는 책 목록까지 보여 준다. `Response.fromEntity`가 `getBooks()`를 꺼내니까, Service는 페치 조인 메서드로 꺼내야 한다.
- 출판사 **목록**에서 출판사마다 책을 다 꺼내면 낭비다. 그래서 목록은 책 없는 `SimpleResponse`를 쓰고, 책 수는 `countByPublisherId`로 숫자만 받아 `fromEntityWithCount`로 넣는다.
- 책 영수증 안에 출판사를 넣을 때는 count 없는 `fromEntity`를 쓴다. 그래서 책 응답 안의 출판사는 `"bookCount": null`이다.
- **순환 참조를 끊는 법** : 책 영수증 → 출판사 짧은 영수증(책 목록 없음), 출판사 영수증 → 책 짧은 영수증(출판사 칸 없음). 양쪽 다 짧은 영수증에서 고리가 끊긴다. 2-4에서 상세 영수증에 book 칸을 안 둔 것과 같은 생각이다.
- 책 신청서는 출판사를 통째로 받지 않고 **번호(`publisherId`)만** 받는다. Service가 그 번호로 진짜 출판사를 찾아 연결한다. `@NotNull`이라 이제 출판사 없는 책은 등록할 수 없다.
- `PUBLISHER_HAS_BOOKS`는 `%s`가 두 개라 Service에서 출판사 번호와 책 수, 두 값을 넘긴다.

![DTO 넣고 실행](./images/lab2-5/03-dto-app-started.png)

#### 헷갈렸던 것

- **gist에는 `package` 줄과 import 줄이 아예 없다.** 클래스 본문만 있다. 그래서 PublisherDTO의 `List`, `Publisher` import를 직접 넣었다. 처음에 `import myspringboot4lab.entity.Publisher;`처럼 앞의 `com.inspirecamp7.`을 빠뜨려서 빨간 줄이 났다. 패키지 이름은 처음부터 끝까지 다 써야 한다.
- **BookDTO를 gist로 통째로 바꾸니 2-4 PATCH 상자가 사라졌다.** PATCH는 2-4 선택 과제라 강사님 gist에는 처음부터 없다. 그래서 BookService, BookController의 PATCH 메서드가 빨개졌고, `PatchRequest`, `BookDetailPatchRequest`를 BookDTO 맨 아래에 다시 붙였다(날짜 검사는 `@PastOrPresent`로 맞춤).

---

#### 4. BookDataInitRunner (과제 gist) : 샘플 데이터

```java
@Component
@Order(2) // After DataInitRunner
@RequiredArgsConstructor
@Slf4j
public class BookDataInitRunner implements CommandLineRunner {

    private final PublisherRepository publisherRepository;
    private final BookRepository bookRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        log.info("Starting book data initialization...");

        // Check if data already exists
        if (publisherRepository.count() > 0) {
            log.info("Publisher data already exists, skipping book initialization");
            return;
        }

        // Create publishers
        List<Publisher> publishers = createPublishers();

        // Create books
        createBooks(publishers);

        log.info("Book data initialization completed successfully");
    }

    // createPublishers() : 출판사 4곳을 builder로 만들어 saveAll
    // createBooks()      : 책 8권을 만들어 saveAll (출판사마다 2권, 마지막 1권은 상세 없음)

    private Book createBookWithDetail(String title, String author, String isbn, Integer price,
                                      LocalDate publishDate, Publisher publisher,
                                      String description, String language, Integer pageCount,
                                      String detailPublisher, String coverImageUrl, String edition) {
        BookDetail detail = BookDetail.builder()
                .description(description)
                .language(language)
                .pageCount(pageCount)
                .publisher(detailPublisher)
                .coverImageUrl(coverImageUrl)
                .edition(edition)
                .build();

        Book book = Book.builder()
                .title(title)
                .author(author)
                .isbn(isbn)
                .price(price)
                .publishDate(publishDate)
                .publisher(publisher)
                .bookDetail(detail)
                .build();

        detail.setBook(book);
        return book;
    }
}
```

#### 원리

- `CommandLineRunner` → 실습1의 MyPropRunner처럼 앱이 다 뜬 뒤 `run()`이 한 번 실행된다. `@Order(2)`는 러너가 여러 개일 때의 순서다. 주석의 DataInitRunner는 강사님 학생 데이터용이라 내 프로젝트에는 없다.
- `@Transactional` → 안에서 하는 저장 전부를 한 묶음으로 처리한다. 중간에 하나라도 실패하면 전부 취소된다.
- `count() > 0`이면 `return` → 러너는 앱을 켤 때마다 돈다. 이미 출판사가 있으면 건너뛴다. 이게 없으면 두 번째 실행부터 출판사 이름 unique에 걸려 앱이 안 뜬다.
- **출판사를 먼저 저장**한다. 저장해야 출판사 번호가 생기고, 책이 그 번호를 끈으로 가진다. Book의 `publisher` 칸에는 cascade가 없어서 저장 안 된 출판사를 가리키면 에러다.
- `createBookWithDetail` → `.bookDetail(detail)`과 `detail.setBook(book)`으로 책과 상세를 양쪽 다 잇는다. 2-4 Service 등록과 같다. 책만 `saveAll` 하면 cascade로 상세도 들어간다.
- 책에는 `.publisher(…)`만 하고 `addBook`은 안 쓴다. DB의 끈은 주인(Book) 쪽 값으로 저장되니까 DB는 맞다. 출판사의 자바 목록은 안 맞지만 러너가 끝나면 버려지는 객체라 상관없다.
- 샘플 결과 : 출판사 1 Penguin Random House, 2 O'Reilly Media, 3 Prentice Hall, 4 Manning Publications. 책 1~8번(출판사마다 2권). 8번 The Pragmatic Programmer는 상세가 없다(`"detail": null` 확인용).

#### 헷갈렸던 것

- gist에 import가 없어서 `@Transactional`이 빨갰다. `import org.springframework.transaction.annotation.Transactional;`을 넣었다.
- **lab_db를 비우고 시작했다.** 그대로 두면 출판사는 1번부터지만 책은 2-4 데이터 뒤로 번호가 붙어서, 문서 Postman 예시의 `/api/books/1` 같은 번호와 안 맞는다. 끈으로 엮인 쪽부터 `DROP TABLE book_details; DROP TABLE books; DROP TABLE publishers;` 순서로 지웠다. 앱을 다시 켜면 `ddl-auto=update`가 표를 새로 만들고 러너가 1번부터 넣는다.

![표 다시 만들기](./images/lab2-5/05-app-recreate-tables.png)

- 사진 설명 : 표를 지운 뒤 앱을 켜니 `create table book_details`, `create table books`, `create table publishers`가 다시 찍혔다.

---

#### 5. 테스트 : 세 개 다 H2로

- 2-4의 `BookRepositoryTest`는 `BookDetailRepositoryTest`로 이름을 바꿨다(문서 6번).
- 새 `BookRepositoryTest`, `PublisherRepositoryTest`는 gist 복사다. `@BeforeEach`로 테스트마다 출판사 "Penguin Random House"와 isbn `978-0132350884` 책을 먼저 넣고 시험한다.

```java
@DataJpaTest
public class PublisherRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private PublisherRepository publisherRepository;

    private Publisher publisher;

    @BeforeEach
    void setUp() {
        publisher = Publisher.builder()
                .name("Penguin Random House")
                .establishedDate(LocalDate.of(2013, 7, 1))
                .address("1745 Broadway, New York, NY")
                .build();
        entityManager.persistAndFlush(publisher);
    }
    // findByName, existsByName, findByIdWithBooks 테스트 5개
}
```

#### 원리

- `@BeforeEach` → 테스트 메서드 하나하나 **직전마다** 실행된다. 테스트끼리 같은 출발점에서 시작하게 해 준다.
- `TestEntityManager.persistAndFlush` → 레포지토리를 거치지 않고 테스트용 데이터를 바로 DB에 넣는다. 레포지토리 메서드를 시험하면서 그 레포지토리로 준비까지 하면 무엇이 맞는지 헷갈리니까, 준비는 따로 한다.

#### 헷갈렸던 것 : 왜 H2로 바꿨나

- 2-4에서는 `@AutoConfigureTestDatabase(replace = NONE)`로 테스트를 MariaDB(lab_db)에서 돌렸다.
- 그런데 새 테스트가 넣는 출판사 이름과 isbn이 **러너 샘플과 똑같다.** lab_db로 돌리면 unique에 걸려서 다 실패한다. `martin` 저자 검색이 1권이라는 검사도 샘플 때문에 틀어진다.
- 새 테스트에는 `@AutoConfigureTestDatabase`가 없다. 즉 강사님은 테스트마다 **빈 H2**에서 도는 걸 생각하고 만들었다.
- 2-4 때 고를 수 있던 다른 방법으로 맞췄다.
  - `application-prod.properties`에서 `spring.jpa.database-platform=…MariaDBDialect` 줄을 지웠다. 이 줄이 있으면 H2에게도 MariaDB 말투로 CREATE TABLE을 보내서 표가 안 만들어진다(2-4 때 `Table "BOOKS" not found`). 지우면 Hibernate가 붙은 DB를 보고 말투를 알아서 고른다.
  - `BookDetailRepositoryTest`의 `@AutoConfigureTestDatabase(replace = NONE)`도 주석 처리했다.
- 이제 세 테스트 모두 매번 빈 H2에서 자기 데이터만 넣고 시험한다. lab_db 상태와 상관없다. `@DataJpaTest`는 `CommandLineRunner`를 띄우지 않아서 러너 샘플도 안 들어간다.

![테스트 19개 통과](./images/lab2-5/04-tests-19-pass.png)

- 사진 설명 : `repository` 폴더 우클릭 → 테스트 실행. PublisherRepositoryTest 5개, BookDetailRepositoryTest 5개, BookRepositoryTest 9개, 합쳐서 19개 통과.

---

#### 6. PublisherService

```java
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PublisherService {

    private final PublisherRepository publisherRepository;
    private final BookRepository bookRepository;

    // 모든 출판사 조회 - 출판사마다 책 수를 세어서 넣는다
    public List<PublisherDTO.SimpleResponse> getAllPublishers() {
        return publisherRepository.findAll()
                .stream()
                .map(publisher -> PublisherDTO.SimpleResponse.fromEntityWithCount(
                        publisher, bookRepository.countByPublisherId(publisher.getId())))
                .toList();
    }

    // ID로 출판사 조회 - 책 목록까지 한 번에
    public PublisherDTO.Response getPublisherById(Long id) {
        Publisher publisher = publisherRepository.findByIdWithBooks(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Publisher", "id", id));
        return PublisherDTO.Response.fromEntity(publisher);
    }

    // 이름으로 출판사 조회
    public PublisherDTO.Response getPublisherByName(String name) {
        Publisher publisher = publisherRepository.findByName(name)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Publisher", "name", name));
        return PublisherDTO.Response.fromEntity(publisher);
    }

    // 출판사 등록 - 이름 중복이면 409
    @Transactional
    public PublisherDTO.Response createPublisher(PublisherDTO.Request request) {
        if (publisherRepository.existsByName(request.getName())) {
            throw new BusinessException(ErrorCode.PUBLISHER_NAME_DUPLICATE, request.getName());
        }

        Publisher publisher = Publisher.builder()
                .name(request.getName())
                .establishedDate(request.getEstablishedDate())
                .address(request.getAddress())
                .build();

        Publisher savedPublisher = publisherRepository.save(publisher);
        return PublisherDTO.Response.fromEntity(savedPublisher);
    }

    // 출판사 수정 - 이름을 바꾸는데 다른 출판사가 쓰고 있으면 409
    @Transactional
    public PublisherDTO.Response updatePublisher(Long id, PublisherDTO.Request request) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Publisher", "id", id));

        if (!publisher.getName().equals(request.getName()) &&
                publisherRepository.existsByName(request.getName())) {
            throw new BusinessException(ErrorCode.PUBLISHER_NAME_DUPLICATE, request.getName());
        }

        publisher.setName(request.getName());
        publisher.setEstablishedDate(request.getEstablishedDate());
        publisher.setAddress(request.getAddress());

        Publisher updatedPublisher = publisherRepository.save(publisher);
        return PublisherDTO.Response.fromEntity(updatedPublisher);
    }

    // 출판사 삭제 - 책이 있으면 409
    @Transactional
    public void deletePublisher(Long id) {
        if (!publisherRepository.existsById(id)) {
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                    "Publisher", "id", id);
        }

        Long bookCount = bookRepository.countByPublisherId(id);
        if (bookCount > 0) {
            throw new BusinessException(ErrorCode.PUBLISHER_HAS_BOOKS, id, bookCount);
        }

        publisherRepository.deleteById(id);
    }
}
```

#### 원리 : 메서드마다 볼 점

- `getAllPublishers` → 목록에는 책 수만 필요하다. `getBooks().size()`로 책을 다 꺼내 세지 않고 `countByPublisherId`로 숫자만 받는다. 다만 출판사마다 count 쿼리가 1번씩 나간다(4곳이면 1 + 4번). 수업 `DepartmentService`는 이것도 줄이려고 `GROUP BY` 쿼리 한 번으로 학과와 학생 수를 같이 가져왔다. 과제 DTO에는 그 방식용 메서드가 없어서 `fromEntityWithCount`를 그대로 썼다.
- `getPublisherById` → `Response.fromEntity`가 `getBooks()`를 꺼내니까, 출판사 + 책 + 상세를 쿼리 한 번에 가져오는 `findByIdWithBooks`로 꺼낸다.
- `getPublisherByName` → `findByName`은 페치 조인이 아니라서 `getBooks()` 할 때 SELECT가 따로 나간다. 동작은 한다. 수업처럼 `findByNameWithBooks`를 만들면 줄일 수 있지만 다이어그램에 없어서 그냥 뒀다.
- `updatePublisher`의 "이름 중복(자신 제외)" → 앞 조건 `!원래이름.equals(새이름)`이 "이름을 바꾸려는 거냐"다. 이름을 그대로 두고 주소만 고치면 검사를 건너뛴다. 그래서 자기 이름에 걸려 409가 나는 일이 없다. 2-4 ISBN 검사와 같은 모양이다.
- `deletePublisher` → `cascade = ALL` 때문에 그냥 지우면 책과 상세까지 다 지워진다. 지우기 전에 `countByPublisherId`로 세서 1권이라도 있으면 409다. `%s` 두 자리에 `id`와 `bookCount`가 들어가 "Cannot delete publisher with id: 1. It has 2 books"가 된다.

---

#### 7. BookService : 출판사 연결

2-4 BookService에서 바뀐 곳만

```java
    private final PublisherRepository publisherRepository;   // 필드 추가

    // getBookById : 상세 + 출판사까지 한 번에
    Book book = bookRepository.findByIdWithAllDetails(id)

    // 새 메서드 : 출판사별 도서 목록. 출판사가 없으면 404
    public List<BookDTO.Response> getBooksByPublisherId(Long publisherId) {
        if (!publisherRepository.existsById(publisherId)) {
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                    "Publisher", "id", publisherId);
        }
        return bookRepository.findByPublisherId(publisherId)
                .stream()
                .map(BookDTO.Response::fromEntity)
                .toList();
    }

    // createBook : ISBN 검사 다음에
    Publisher publisher = publisherRepository.findById(request.getPublisherId())
            .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                    "Publisher", "id", request.getPublisherId()));

    Book book = Book.builder()
            // … title, author, isbn, price, publishDate
            .publisher(publisher)          // 끈 연결
            .build();

    // updateBook : 기본 칸 setter 다음에
    Publisher publisher = publisherRepository.findById(request.getPublisherId())
            .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                    "Publisher", "id", request.getPublisherId()));
    book.setPublisher(publisher);          // 출판사 바꾸기
```

#### 원리

- 신청서에는 출판사 번호만 온다. `publisherRepository.findById(번호)`로 진짜 출판사 엔티티를 꺼낸다. 없으면 404 "Publisher not found with id: 999"(문서 3.5).
- builder에서 `.publisher(publisher)`로 이으면 끝이다. 책이 주인이라 이것만으로 DB의 `publisher_id`가 채워진다. `publisher.addBook(book)`을 써도 결과는 같다. 그건 출판사 쪽 자바 목록까지 맞추는 거라, 저장하고 끝나는 흐름에서는 없어도 된다.
- 수정은 `publisherId`가 `@NotNull`이라 늘 들어온다. 찾아서 `setPublisher`로 바꿔 끼우면 DB에서도 바뀐다.
- `getBooksByPublisherId`는 출판사가 없으면 빈 목록 `[]` 대신 404를 낸다. "그 출판사에 책이 0권"과 "그런 출판사가 없음"을 구별하려고.
- `getAllBooks`는 그대로다. 문서 2.1 예시처럼 책 안의 출판사 `bookCount`가 `null`로 나온다.

![BookService 바꾸고 실행](./images/lab2-5/06-bookservice-app-started.png)

- 사진 설명 : 이번에는 러너가 `select count(*) from publishers`로 세 보고, 이미 데이터가 있어서 건너뛰었다.

#### 헷갈렸던 것

- `createBook`에 `.publisher(publisher)`만 넣고, 그 위에서 `publisher` 변수를 만드는 `findById` 줄을 빠뜨렸었다. 없는 변수라 빨간 줄이 났다.

---

#### 8. Controller

```java
@RestController
@RequestMapping("/api/publishers")
@RequiredArgsConstructor
public class PublisherController {

    private final PublisherService publisherService;
    private final BookService bookService;

    // 모든 출판사 (책 수 포함)
    @GetMapping
    public ResponseEntity<List<PublisherDTO.SimpleResponse>> getAllPublishers() {
        List<PublisherDTO.SimpleResponse> publishers = publisherService.getAllPublishers();
        return ResponseEntity.ok(publishers);
    }

    // ID로 출판사 (책 목록 포함)
    @GetMapping("/{id}")
    public ResponseEntity<PublisherDTO.Response> getPublisherById(@PathVariable Long id) {
        PublisherDTO.Response publisher = publisherService.getPublisherById(id);
        return ResponseEntity.ok(publisher);
    }

    // 이름으로 출판사
    @GetMapping("/name/{name}")
    public ResponseEntity<PublisherDTO.Response> getPublisherByName(@PathVariable String name) {
        PublisherDTO.Response publisher = publisherService.getPublisherByName(name);
        return ResponseEntity.ok(publisher);
    }

    // 출판사별 도서 목록
    @GetMapping("/{id}/books")
    public ResponseEntity<List<BookDTO.Response>> getBooksByPublisherId(@PathVariable Long id) {
        List<BookDTO.Response> books = bookService.getBooksByPublisherId(id);
        return ResponseEntity.ok(books);
    }

    // 출판사 등록
    @PostMapping
    public ResponseEntity<PublisherDTO.Response> createPublisher(
            @Valid @RequestBody PublisherDTO.Request request) {
        PublisherDTO.Response createdPublisher = publisherService.createPublisher(request);
        return new ResponseEntity<>(createdPublisher, HttpStatus.CREATED);
    }

    // 출판사 수정
    @PutMapping("/{id}")
    public ResponseEntity<PublisherDTO.Response> updatePublisher(
            @PathVariable Long id,
            @Valid @RequestBody PublisherDTO.Request request) {
        PublisherDTO.Response updatedPublisher = publisherService.updatePublisher(id, request);
        return ResponseEntity.ok(updatedPublisher);
    }

    // 출판사 삭제 (책이 있으면 409)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublisher(@PathVariable Long id) {
        publisherService.deletePublisher(id);
        return ResponseEntity.noContent().build();
    }
}
```

#### 원리

- **Service가 두 개** → `/api/publishers/{id}/books`는 주소는 출판사 쪽이지만 돌려주는 건 책 목록이다. 책 목록 만드는 일은 BookService 담당이라 그쪽을 부른다. 수업 DepartmentController의 `/{id}/students`와 같다.
- `/{id}`와 `/name/{name}`은 안 부딪힌다. `/name/O'Reilly Media`는 칸이 두 개이고 `/{id}`는 칸이 하나다. 스프링이 칸 수와 고정 글자(`name`)로 구별한다.
- 이름에 띄어쓰기가 있어도 Postman이 공백을 `%20`으로 바꿔 보내고 `@PathVariable`이 원래 글자로 풀어 받는다.

#### 헷갈렸던 것 : "BookController를 BookDetailController로 Rename"

- 강사님 레포의 `StudentDetailController`는 주소가 `@RequestMapping("/api/students/detail")`이다. 1:1까지 만든 옛 컨트롤러를 이름과 주소만 바꿔 남겨 두고, `/api/students`에는 새 StudentController를 따로 둔 것이다.
- 수업 레포 `student_department_2-3`는 그렇게 안 하고 `StudentController` 하나를 고쳐 썼다.
- 2-5에서 필요한 책 주소는 2-4 BookController에 이미 다 있고, 출판사 연결은 Service와 DTO가 한다. 그래서 수업 레포처럼 **BookController는 그대로 두고 PublisherController만 새로** 만들었다. 문서대로 하면 같은 기능이 `/api/books`와 `/api/books/detail` 두 주소로 생길 뿐이다.

![PublisherController 넣고 실행](./images/lab2-5/07-publishercontroller-app-started.png)

---

#### 9. Postman 확인 (문서 23개 + 덤 2개)

문서 예상 응답과 하나씩 맞춰 봤다. 상태 코드와 메시지는 전부 같고, 다른 곳은 아래 표의 "다른 점"뿐이다.

| 문서 | 메서드 · 주소 | 결과 | 다른 점 |
|---|---|---|---|
| 1.1 | GET `/api/publishers` | 200, 4곳, `bookCount` 모두 2 | - |
| 1.2 | GET `/api/publishers/1` | 200, 책 7, 8번 | - |
| 1.3 | GET `/api/publishers/name/O'Reilly Media` | 200, 책 1, 2번 | - |
| 1.4 | GET `/api/publishers/2/books` | 200, 2권 | 책 안 출판사에 `"bookCount": null` 줄이 있음 |
| 1.5 | POST `/api/publishers` (Wiley) | 201, id 5, `books: []` | - |
| 1.6 | PUT `/api/publishers/5` | 200, John Wiley & Sons | - |
| 1.7 | DELETE `/api/publishers/5` | 204 | - |
| (덤) | DELETE `/api/publishers/5` 다시 | 404 | 문서에 없음 |
| 1.8 | DELETE `/api/publishers/1` | 409, "… It has 2 books" | - |
| 2.1 | GET `/api/books` | 200, 8권 | - |
| 2.2 | GET `/api/books/1` | 200 | `"bookCount": null` 줄 |
| 2.3 | GET `/api/books/isbn/978-0134685991` | 200 | `"bookCount": null` 줄 |
| 2.4 | GET `/api/books/search/author?author=Joshua` | 200, 1권 | `"bookCount": null` 줄 |
| 2.5 | GET `/api/books/search/title?title=Complete` | 200, 1권 | `"bookCount": null` 줄 |
| 2.6 | POST `/api/books` (상세 포함) | 201, 책 id 9 | 상세 id 8 (문서는 9) |
| 2.7 | POST `/api/books` (상세 제외) | 201, 책 id 10, `detail: null` | - |
| 2.8 | PUT `/api/books/9` | 200, (Updated), 48000 | 상세 id 8 (문서는 9) |
| 2.9 | DELETE `/api/books/9` | 204 | - |
| (덤) | DELETE `/api/books/9` 다시 | 404 | 문서에 없음 |
| 3.1 | GET `/api/publishers/999` | 404 | - |
| 3.2 | GET `/api/books/999` | 404 | - |
| 3.3 | POST `/api/publishers` (O'Reilly Media) | 409 | - |
| 3.4 | POST `/api/books` (isbn 중복) | 409 | - |
| 3.5 | POST `/api/books` (`publisherId` 999) | 404 | - |
| 3.6 | POST `/api/books` (빈 값들) | 400, 에러 5개 | publishDate 에러 없음, message 문구 다름 |

#### 다른 점이 생긴 이유

- **`"bookCount": null` 줄** : 책 영수증 안의 출판사는 count 없는 `fromEntity`로 만들어서 늘 `null`이다. 문서 2.1 예시에는 이 줄이 찍혀 있는데, 1.4와 2.2~2.8 예시에는 아예 없다. 문서 예시끼리 서로 안 맞는 것이고, 내 응답은 gist 코드가 만드는 그대로다. 문서처럼 숨기려면 `@JsonInclude(JsonInclude.Include.NON_NULL)`을 붙이면 되지만, 그러면 이번엔 2.1 예시와 달라져서 그대로 뒀다.
- **상세 id 8** : 러너 샘플 8권 중 마지막 The Pragmatic Programmer는 상세가 없다. 그래서 상세 표에는 1~7번만 있었고, 새 상세는 자동 증가로 8번을 받았다. 문서 예시는 상세 번호를 책 번호와 같게 적어 둔 것이다. DB가 붙이는 번호라 틀린 게 아니다.
- **3.6 publishDate 에러 없음** : 문서의 `"2025-12-31"`은 문서를 만든 2024년에는 미래였지만 지금(2026-12)은 과거라 `@PastOrPresent`를 통과한다. 미래 날짜(예: `"2027-12-31"`)로 보내면 문서처럼 6개가 다 나온다.
- **3.6 message** : 문서는 `"Validation Failed"`, 내 것은 `"입력항목 검증 오류"`. 2-2 때 가져온 수업 Advice의 문구라서다. `errors` 안 문구는 같다.

#### 강사님 추천 테스트 시퀀스와 비교

| 추천 순서 | 내가 한 순서 |
|---|---|
| 1. 기존 데이터 확인 (1.1, 2.1) | 1.1은 처음, 2.1은 출판사 쪽을 다 하고 나서 |
| 2. 출판사 생성 후 조회 (1.5 → 1.2, 1.3) | 기존 출판사 1.2, 1.3을 먼저 조회하고 1.5 생성 |
| 3. 도서 생성 후 조회 (2.6, 2.7 → 2.2, 2.3) | 기존 책 2.2, 2.3을 먼저 조회하고 2.6, 2.7 생성 |
| 4. 검색 (2.4, 2.5, 1.4) | 1.4는 출판사 쪽에서, 2.4, 2.5는 도서 쪽에서 |
| 5. 수정 (1.6, 2.8) | 각각 생성 바로 뒤 |
| 6. 오류 (3.1~3.6, 1.8) | 3.1, 3.2 → 1.8 → 3.3~3.6 |
| 7. 삭제 (2.9, 1.7) | 각각 수정 바로 뒤 |

- 나는 문서 번호 순서(출판사 → 도서 → 오류)로 했고, 추천 순서는 작업 종류(조회 → 생성 → 검색 → 수정 → 오류 → 삭제)로 묶여 있다.
- 결과에는 영향이 없었다. 새로 만든 것마다 생성 → 수정 → 삭제 순서는 지켜서 번호가 문서와 같게(출판사 5, 책 9, 10) 붙었고, 오류 테스트는 지운 데이터를 안 쓴다. 끝난 뒤 DB도 똑같이 출판사 1~4, 책 1~8과 10이 남는다.
- 추천 순서의 장점은 삭제를 맨 뒤로 미뤄서, 새로 만든 데이터를 검색·수정·오류 테스트에 끝까지 쓸 수 있다는 것이다. 예를 들어 검색 단계에서 방금 만든 Spring Boot in Action이 저자 검색에 같이 나오는지 볼 수 있다. 나는 그걸 보기 전에 지웠다.

#### 사진

![1.1 출판사 목록](./images/lab2-5/08-pm01-get-publishers.png)

- 사진 설명 : 1.1. 4곳, `bookCount` 모두 2. 목록용 짧은 영수증이라 `books` 칸이 없다.

![1.2 출판사 1번](./images/lab2-5/09-pm-1.2-get-publisher-1.png)

![1.3 이름으로 조회](./images/lab2-5/10-pm-1.3-get-publisher-by-name.png)

- 사진 설명 : 1.2, 1.3. 출판사 하나 조회는 `books` 목록(짧은 책 영수증)까지 나온다. 이름의 띄어쓰기와 `'`도 그대로 보냈다.

![1.4 출판사별 책](./images/lab2-5/11-pm-1.4-publisher-2-books.png)

- 사진 설명 : 1.4. 출판사 주소인데 돌려주는 건 책 영수증 목록이다(BookService). 책 안 출판사에 `"bookCount": null`.

![1.5 출판사 등록](./images/lab2-5/12-pm-1.5-post-publisher-201.png)

![1.6 출판사 수정](./images/lab2-5/13-pm-1.6-put-publisher-200.png)

![1.7 출판사 삭제](./images/lab2-5/14-pm-1.7-delete-publisher-204.png)

![지운 출판사 다시 삭제](./images/lab2-5/15-pm-delete-again-404.png)

- 사진 설명 : 1.5 → 1.6 → 1.7. 새 출판사는 책 0권이라 `bookCount: 0`, `books: []`이고, 지울 때도 책이 없어서 204다. 한 번 더 지우니 `existsById`가 막아서 404.

![1.8 책 있는 출판사 삭제](./images/lab2-5/28-pm-1.8-delete-publisher-1-409.png)

- 사진 설명 : 1.8. 책 2권이 있는 출판사 1번은 409. cascade로 책이 날아가는 걸 Service가 막았다.

![2.1 책 목록](./images/lab2-5/16-pm-2.1-get-books.png)

![2.2 책 1번](./images/lab2-5/17-pm-2.2-get-book-1.png)

![2.3 ISBN](./images/lab2-5/18-pm-2.3-get-isbn.png)

![2.4 저자 검색](./images/lab2-5/19-pm-2.4-search-author.png)

![2.5 제목 검색](./images/lab2-5/20-pm-2.5-search-title.png)

- 사진 설명 : 2.1~2.5. 책 영수증마다 `publisher`(짧은 출판사 영수증)와 `detail`이 같이 나온다.

![2.6 책 등록 (상세 포함)](./images/lab2-5/21-pm-2.6-post-book-detail-201.png)

![2.7 책 등록 (상세 제외)](./images/lab2-5/22-pm-2.7-post-book-no-detail-201.png)

- 사진 설명 : 2.6은 `publisherId: 4`로 Manning에 연결되고 상세 id는 8. 2.7은 상세를 안 보내서 `"detail": null`.

![2.8 책 수정](./images/lab2-5/23-pm-2.8-put-book-9-200.png)

![2.9 책 삭제](./images/lab2-5/24-pm-2.9-delete-book-9-204.png)

![지운 책 다시 삭제](./images/lab2-5/25-pm-delete-book-again-404.png)

- 사진 설명 : 2.8 → 2.9. 책 9번을 지우면 cascade로 상세 8번도 같이 지워진다. 한 번 더 지우면 404.

![3.1 없는 출판사](./images/lab2-5/26-pm-3.1-publisher-999-404.png)

![3.2 없는 책](./images/lab2-5/27-pm-3.2-book-999-404.png)

![3.3 출판사 이름 중복](./images/lab2-5/29-pm-3.3-dup-publisher-409.png)

![3.4 ISBN 중복](./images/lab2-5/30-pm-3.4-dup-isbn-409.png)

![3.5 없는 출판사로 책 등록](./images/lab2-5/31-pm-3.5-wrong-publisher-404.png)

- 사진 설명 : 3.5는 ISBN 검사(통과) → 출판사 찾기(999번 없음) 순서로 가다가 404에서 멈췄다. 책은 저장되지 않았다.

![3.6 입력 검사](./images/lab2-5/32-pm-3.6-validation-400.png)

- 사진 설명 : 3.6. 빈 제목, 빈 저자, 이상한 isbn, 음수 가격, `publisherId: null`에 각각 에러 문구가 붙어 400. 날짜는 지금 기준 과거라 통과했다.

---

#### 정리 : 2-4와 2-5 비교

| | 2-4 | 2-5 |
|---|---|---|
| 관계 | Book - BookDetail (1:1) | Publisher - Book (1:N), 1:1은 그대로 |
| 주인 | BookDetail (`book_id`) | Book (`publisher_id`) |
| 반대쪽 칸 | `BookDetail bookDetail` 하나 | `List<Book> books` 목록 |
| 엔티티 메서드 | 없음 (Service가 양쪽 연결) | `addBook`, `removeBook` (연관관계 편의 메서드) |
| 책 등록 | 상세만 연결 | 출판사 번호로 출판사를 찾아 연결 (없으면 404) |
| 영수증 | Response 하나 + 상세 | 하나 조회용 Response, 목록용 SimpleResponse로 나눔 |
| 삭제 | 책 지우면 상세도 같이 (cascade) | 책 있는 출판사는 삭제 거부 (409) |
| 샘플 데이터 | Postman으로 직접 등록 | CommandLineRunner가 앱 켤 때 자동 등록 |
| 테스트 DB | MariaDB (`replace = NONE`) | H2 (`database-platform` 줄 삭제) |

</details>
