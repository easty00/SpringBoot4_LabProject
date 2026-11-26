# LG CNS InspireCamp 7기 백엔드 수업 - Spring Boot 실습 과제

## 폴더 구성

| 경로 | 내용 |
|---|---|
| `src/main/java/com/inspirecamp7/myspringboot4lab` | 메인 클래스 (MySpringBoot4LabProjectApplication) |
| `src/main/java/.../myspringboot4lab/properties` | MyPropProperties - 설정값을 한 번에 묶어 받는 클래스 |
| `src/main/java/.../myspringboot4lab/runner` | MyPropRunner - 앱이 켜진 직후 설정값을 로그로 찍는 러너 |
| `src/main/java/.../myspringboot4lab/config` | MyEnvironment, ProdConfig, TestConfig - 빌더와 프로파일 |
| `src/main/resources/application.properties` | 공통 설정 (myprop 값, 켤 프로파일) |
| `src/main/resources/application-prod.properties` | prod 프로파일용 설정 (로그 레벨 INFO) |
| `src/main/resources/application-test.properties` | test 프로파일용 설정 (로그 레벨 DEBUG) |
| `src/main/resources/banner.txt` | 실행할 때 나오는 배너 |
| `.mvn/wrapper/maven-wrapper.properties` | 메이븐 버전을 3.9.11로 바꾼 파일 |
| `images/lab1` | 실습1 캡처 (실습마다 폴더를 나눔) |

## 실습 진행 현황

| 실습 | 주제 | 상태 |
|---|---|---|
| 실습1 | 프로젝트 생성, 설정값, 프로파일, 로깅, jar 실행 (1-1 ~ 1-9) | 완료 |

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
