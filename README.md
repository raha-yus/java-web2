# Java Web 2 실습 기록

Spring Boot로 웹 애플리케이션을 만들며 주차별 수업 코드와 연습문제를 정리한 저장소입니다. 아래 파일 목록은 Git 커밋 기록에서 확인한 추가·수정 파일을 기준으로 작성했습니다. **추가**는 해당 주차에 새로 들어온 파일, **수정**은 기존 파일의 기능이나 코드를 보완한 파일입니다.

## 프로젝트 기술 스택

- Java 25, Spring Boot 4.1.1, Maven
- Spring MVC, Thymeleaf
- Spring Data JPA, MySQL
- Spring Security
- WebSocket, STOMP

## 주차별 학습 기록

### 2주차 — 개발 환경 설정, Spring Boot 실행, URL 매핑

- **실습 내용:** VS Code에 Java 및 Spring Boot 확장을 설치하고 Spring Initializr로 Maven 기반 Spring Boot 프로젝트를 생성했습니다. JAR 패키징과 Java 25를 선택하고, 프로젝트 구조와 pom.xml 의존성 설정을 살펴본 뒤 Spring Boot 앱을 내장 Tomcat의 8080 포트로 실행했습니다. 이후 Thymeleaf 템플릿과 MVC 컨트롤러를 연결해 URL에 따라 화면을 반환하고, Model에 담은 값을 화면에 출력했습니다. 마지막으로 README를 작성하고 GitHub에 commit/push하는 흐름도 다뤘습니다.
- **주요 파일**

  **추가한 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | DemoController.java | @Controller와 @GetMapping으로 /hello 및 /hello2 요청을 처리 |
  | hello2.html | Thymeleaf로 컨트롤러가 전달한 다섯 속성을 출력 |
  | DemoApplication.java | Spring Initializr가 만든 애플리케이션 실행 진입점 |

  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | index.html | 기본 화면을 만들고 두 번째 Hello 페이지로 가는 /hello2 링크 추가 |
  | DemoController.java | /hello2 매핑에서 data1~data5를 Model에 담아 hello2 뷰로 전달 |
  | pom.xml | 프로젝트 의존성을 설정. DB 미설정 상태에서 실행할 때는 자료 안내에 따라 JPA 의존성을 임시로 비활성화하고, DB 연동 실습에서는 다시 활성화 |

- **연습 문제:** 기존 Hello 링크를 두 번째 Hello 페이지로 연결하고, URL 매핑을 /hello2로 통일합니다. 컨트롤러에 hello2 메서드를 추가해 Model에 다섯 속성을 담고, hello2.html에서 속성 다섯 개를 모두 출력합니다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 링크를 /hello.html로 지정했을 때 템플릿 파일로 연결되지 않아 404가 발생했습니다. templates 안의 HTML은 정적 파일 URL로 직접 접근하는 대신 컨트롤러를 거쳐야 하므로, 링크를 /hello2로 바꾸고 DemoController에 @GetMapping("/hello2")를 추가했습니다. 메서드에서 뷰 이름 hello2를 반환하고 Model의 data1~data5를 채운 다음, hello2.html에서 각 값을 th:text로 출력해 화면과 매핑을 연결했습니다.

### 3주차 — 정적 웹 페이지와 포트폴리오 화면

- **실습 내용:** 포트폴리오 메인 화면을 구성했습니다. 소개·기술·프로젝트 섹션과 내비게이션을 HTML로 배치하고, 테마 CSS·아이콘·이미지·JavaScript 정적 파일을 연결했습니다.
- **주요 파일**

  **추가한 파일**

  | 종류 | 파일 이름 |
  |---|---|
  | HTML | `3주차 detailed_web.html`, `index copy.html` |
  | CSS | `bootstrap-icons.css`, `bootstrap.min.css`, `magnific-popup.css`, `templatemo-first-portfolio-style.css` |
  | JavaScript | `bootstrap.min.js`, `click-scroll.js`, `custom.js`, `jquery.magnific-popup.min.js`, `jquery.min.js`, `jquery.sticky.js`, `magnific-popup-options.js` |
  | 폰트 | `bootstrap-icons.woff`, `bootstrap-icons.woff2` |
  | 이미지 | `aerial-view-man-using-computer-laptop-wooden-table.jpg`, `couple-working-from-home-together-sofa.jpg`, `handshake-man-woman-after-signing-business-contract-closeup.jpg` |
  | 이미지 | `happy-bearded-young-man.jpg`, `portrait-happy-excited-man-holding-laptop-computer.png`, `profile.png`, `white-desk-work-study-aesthetics.jpg` |
  | 프로젝트 이미지 | `nikhil-KO4io-eCAXA-unsplash.jpg`, `the-5th-IQYR7N67dhM-unsplash.jpg`, `true-agency-9Bjog5FZ-oc-unsplash.jpg` |
  | 로고 | `cachet.svg`, `guitar-center.svg`, `profil-rejser.svg`, `shopify.svg`, `tokico.svg` |

  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | `index.html` | Thymeleaf 메인 화면 구성 |
  | `pom.xml` | 웹 화면 구현 의존성 반영 |

- **연습 문제:** 메인 페이지의 프로젝트 카드를 누르면 각 프로젝트 설명 페이지로 이동하게 구성합니다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 화면에서 정적 리소스를 찾지 못하는 문제가 생기면 파일의 실제 위치와 HTML의 참조 경로를 맞춥니다. 후속 보완에서는 상세 페이지를 `detailed_web.html`로 정리하고 `detailed_ai.html`, `detailed_game.html`, `detailed_security.html`을 추가했습니다.

### 4주차 — Spring MVC, 계층 분리, JPA 조회

- **실습 내용:** 요청을 받는 컨트롤러, 데이터 처리 서비스, JPA 리포지토리, 엔티티를 분리하고 MySQL의 테스트 데이터를 Thymeleaf 화면에 표시했습니다.
- **주요 파일**

  **추가한 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | DemoController.java | 화면 요청 처리 및 Model 전달 |
  | TestDB.java | 테스트 테이블 엔티티 |
  | TestRepository.java | JPA 데이터 조회 |
  | TestService.java | 조회 로직 처리 |
  | testdb.html | 조회 결과 표시 |

  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | application.properties | MySQL 및 JPA 설정 |
  | pom.xml | 데이터베이스/JPA 의존성 조정 |

  **삭제한 파일**

  | 파일 이름 | 삭제 내용 |
  |---|---|
  | DemoController.java | 루트 패키지에 있던 초기 컨트롤러 |

- **연습 문제:** 테스트 데이터를 추가하고 목록을 읽어 화면에 출력합니다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** DB 조회가 되지 않으면 접속 설정, 엔티티의 테이블·컬럼 매핑, 리포지토리와 엔티티가 애플리케이션의 스캔 범위 안에 있는지 확인합니다. 화면에 값이 전달되지 않으면 컨트롤러에서 Model에 넣은 이름과 Thymeleaf에서 참조하는 이름을 맞춥니다.

### 5주차 — 회원가입, 로그인, 비밀번호 처리

- **실습 내용:** 회원 엔티티와 폼 DTO, 저장소와 서비스를 만들고 회원가입 및 로그인 흐름을 Spring Security에 연결했습니다.
- **주요 파일**

  **추가한 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | SecurityConfig.java | 로그인 경로, 인증·인가 및 비밀번호 인코더 설정 |
  | MemberController.java | 회원가입/로그인 요청 처리 |
  | Member.java | 회원 엔티티 |
  | MemberForm.java | 회원 입력 폼 |
  | MemberRepository.java | 회원 조회·저장 |
  | MemberService.java | 회원가입 검증과 인증용 사용자 조회 |
  | login.html, signup.html | 로그인·회원가입 화면 |

  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | index.html | 로그인 상태에 따른 메뉴 표시 |
  | application.properties, pom.xml | DB 및 Security 설정/의존성 |

- **연습 문제:** 비밀번호 확인 입력을 추가하고, 사용 중인 아이디의 중복 가입을 막습니다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 입력한 비밀번호와 확인 값이 다른데도 가입되거나 중복 아이디가 저장되는 문제는 MemberService의 회원가입 처리에서 먼저 검증하도록 했습니다. 실제 구현 보완에서 MemberForm의 필수 값과 비밀번호 확인을 검사하고, MemberRepository.existsByUsername으로 중복 여부를 확인한 뒤 저장합니다. 비밀번호는 PasswordEncoder로 인코딩해 저장하고 로그인 때 검증합니다.

### 6주차 — 관리자 화면과 권한 검증

- **실습 내용:** 사용자 역할을 구분하고 관리자 회원 목록, 마이페이지, 접근 거부 화면을 추가했습니다. 관리자 기능은 화면 노출뿐 아니라 서버에서도 권한을 검사합니다.
- **주요 파일**

  **추가한 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | AdminController.java | 관리자 화면 요청 처리 |
  | members.html | 회원 목록과 관리자 기능 화면 |
  | 403.html | 권한이 없는 요청의 안내 화면 |
  | mypage.html | 로그인 사용자 마이페이지 |

  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | SecurityConfig.java | 관리자 URL 보호 |
  | MemberController.java | 마이페이지 등 회원 요청 보완 |
  | MemberService.java | 역할 변경·회원 삭제 규칙 |
  | index.html, application.properties | 관리자 메뉴 및 설정 보완 |

- **연습 문제:** 관리자가 회원의 역할을 변경하고 회원을 삭제할 수 있게 하되, 현재 로그인한 관리자 본인은 자기 권한을 내리거나 삭제하지 못하게 합니다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 관리자 메뉴를 숨기는 것만으로 URL 직접 호출을 막을 수 없어서 SecurityConfig와 서비스 권한 검사를 함께 사용합니다. MemberService의 checkNotMe 검사를 역할 변경과 회원 삭제에 적용해 자기 자신에 대한 작업을 거부합니다. 게시글·댓글·신청 내역이 연결된 회원을 삭제할 때 참조 데이터가 남는 문제는 해당 레코드 존재 여부를 확인한 뒤 삭제를 거부하도록 보완했습니다.

### 7주차 — 관리자 JSON API와 fetch

- **실습 내용:** 관리자 회원 목록과 권한 변경 기능을 JSON API로 분리하고 화면에서 JavaScript fetch로 호출했습니다.
- **주요 파일**

  **추가한 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | AdminApiController.java | 관리자 회원 목록·관리 API |
  | MemberApiController.java | 회원 API |
  | MemberResponse.java | API 응답 DTO |
  | RoleRequest.java | 역할 변경 요청 DTO |
  | members-api.html | fetch 기반 관리자 화면 |

  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | SecurityConfig.java | API 접근 권한 |
  | AdminController.java, MemberService.java | 기존 관리자/회원 서비스 연동 |

- **연습 문제:** 아이디 또는 이름으로 회원을 검색하고, 선택한 회원의 권한을 변경합니다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 서버의 Member 엔티티를 그대로 JSON으로 반환하면 화면에 필요하지 않은 값이나 내부 연관 관계까지 응답에 섞일 수 있습니다. MemberResponse DTO에 필요한 필드만 옮겨 반환하도록 하고, fetch 요청의 JSON 필드명과 RoleRequest 필드명을 일치시킵니다. API 오류는 응답 상태 코드와 JSON 본문을 확인해 화면에 표시합니다.

### 9주차 — 게시판 CRUD와 작성자 권한

- **실습 내용:** 게시글 등록·수정·삭제·상세 조회 흐름과 목록 화면을 만들었습니다. 로그인 사용자와 작성자를 비교해 수정·삭제 대상을 제한했습니다.
- **주요 파일**

  **추가한 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | BoardController.java | 게시판 URL 처리 |
  | Post.java | 게시글 엔티티 |
  | PostForm.java | 게시글 입력 폼 |
  | PostRepository.java | 게시글 조회·저장 |
  | PostService.java | 게시글 등록·수정·삭제와 작성자 검사 |
  | list.html, detail.html, form.html | 게시판 목록·상세·작성 화면 |
  | members-api.html | 관리자 회원 API 화면 |
  | board.css | 게시판 공통 스타일 |
  | 404.html | 페이지를 찾을 수 없을 때의 오류 화면 |

  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | SecurityConfig.java | 게시판 접근 권한 |
  | members.html | 관리자 화면에 게시판 기능 연동 |

- **연습 문제:** 로그인 사용자가 글을 작성하고 본인의 글만 수정·삭제하게 합니다. 상세 페이지 조회수를 올리고, 관리자는 다른 사람의 글도 관리할 수 있게 합니다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 화면에서 수정 버튼을 감추는 것만으로는 다른 사용자의 글에 대한 POST 요청을 막을 수 없습니다. PostService에서 현재 인증 사용자와 게시글 작성자를 비교해 수정·삭제를 거부하고 관리자 권한을 별도로 허용합니다. 조회수 문제는 상세 조회를 PostService.read에서 처리해 조회와 카운트 증가를 한 경로에서 수행합니다.

### 10주차 — 페이징, 검색, 댓글

- **실습 내용:** 게시글 페이지 이동, 제목·내용 검색, 댓글 등록·삭제를 구현했습니다. 테스트 게시글을 만들 SQL 파일도 추가했습니다.
- **주요 파일**

  **추가한 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | 10주차_테스트글_105개.sql | 페이징·검색용 게시글 데이터 |
  | CommentController.java | 댓글 요청 처리 |
  | Comment.java | 댓글 엔티티 |
  | CommentRepository.java | 댓글 데이터 조회·저장 |
  | CommentService.java | 댓글 작성·삭제와 권한 처리 |

  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | BoardController.java | 페이지·검색 파라미터 전달 |
  | Post.java, PostRepository.java | 댓글 연관 관계와 검색 쿼리 |
  | PostService.java, MemberService.java | 게시글 목록 및 회원 참조 처리 |
  | list.html, detail.html, board.css | 검색·페이징·댓글 화면 |

- **연습 문제:** 105개 테스트 글로 페이지 이동을 확인하고, 제목·내용 또는 작성자로 검색하며, 댓글을 등록·삭제합니다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 검색 후 다음 페이지로 이동하면 검색어가 사라지는 문제는 페이지 링크에 검색어와 검색 범위를 함께 전달해 해결합니다. 댓글 수정·삭제 권한 문제는 CommentService에서 작성자를 확인하고, 게시글 삭제나 회원 삭제에서 연관 댓글이 남지 않도록 서비스의 삭제 규칙을 보완합니다.

### 11주차 — 모집글, 포스터 업로드, 신청 처리

- **실습 내용:** 일반 게시글에 정원·포스터를 추가해 모집글로 확장하고, 세션 기반 신청 바구니와 신청 내역을 구현했습니다. 업로드 파일은 프로젝트 외부 저장 폴더에 저장하고 크기 제한을 설정했습니다.
- **주요 파일**

  **추가한 파일**

  | 종류 | 파일 이름 | 구현 내용 |
  |---|---|---|
  | SQL | 11주차_신청테스트.sql | 신청 테스트 데이터 |
  | Java | WebConfig.java | 업로드 파일 접근 경로 설정 |
  | Java | CartController.java | 바구니와 신청 화면 요청 |
  | Java | Enrollment.java | 신청 엔티티 |
  | Java | EnrollmentRepository.java | 신청 내역 조회·저장 |
  | Java | EnrollmentService.java | 신청·정원·중복 여부 처리 |
  | Java | FileStore.java | 파일명 생성·저장·삭제 |
  | HTML | cart.html, 413.html | 신청 바구니와 업로드 용량 초과 화면 |
  | 테스트 이미지 | 가짜이미지.png, 큰사진_3MB.jpg, 큰사진_7MB.jpg | 파일 형식·용량 테스트 |
  | 포스터 이미지 | 포스터_AI특강.png, 포스터_면접스터디.png, 포스터_스프링스터디.png | 모집글 포스터 예시 |
  | 업로드 예시 | 421b17d8-e51b-4e47-9156-5eaeab18e8a6.png, ab8a08ba-5130-480b-9ff6-c32ca34a6bc2.png | 저장된 업로드 파일 예시 |

  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | Post.java, PostForm.java, PostService.java | 모집 정원·포스터 및 게시글 삭제 연동 |
  | SecurityConfig.java, application.properties, board.css | 업로드 접근·크기 제한·화면 스타일 |
  | form.html, detail.html, list.html | 모집글 작성·상세·목록 표시 |

- **연습 문제:** 포스터를 올린 모집글을 작성하고 신청 바구니를 통해 신청합니다. 모집글이나 회원을 삭제할 때 연결된 신청 내역과 포스터 파일을 안전하게 처리합니다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 게시글만 DB에서 삭제하면 디스크의 포스터 파일이 남는 문제는 PostService.delete에서 파일명을 얻어 FileStore.delete를 호출하도록 해결합니다. 신청자가 있는 모집글을 삭제하면 신청 데이터가 고아로 남을 수 있어 삭제를 거부합니다. 회원 삭제도 신청 내역이 남아 있으면 거부하도록 MemberService에서 EnrollmentRepository를 확인합니다. 파일 업로드가 제한을 넘을 때는 설정의 요청·파일 크기 제한과 413 오류 화면을 함께 맞춥니다.

### 12주차 — WebSocket·STOMP 실시간 갱신

- **실습 내용:** 신청 처리 결과를 WebSocket 메시지로 보내 모집글 잔여석을 갱신하고, 글 작성자에게 개인 알림을 전달했습니다.
- **주요 파일**

  **추가한 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | WebSocketConfig.java | STOMP endpoint와 메시지 경로 설정 |
  | Notification.java, SeatMessage.java | 알림 및 좌석 변경 메시지 DTO |
  | RealtimeNotifier.java | 이벤트를 WebSocket 목적지로 전송 |
  | realtime.js | 브라우저 연결·구독·화면 갱신 |
  | stomp.umd.min.js | STOMP 클라이언트 라이브러리 |

  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | pom.xml | spring-boot-starter-websocket 의존성 |
  | SecurityConfig.java, EnrollmentService.java | WebSocket 접근과 신청 이벤트 처리 |
  | list.html, detail.html, cart.html, board.css | 연결 상태·실시간 잔여석·알림 화면 |

- **연습 문제:** 신청 또는 신청 취소 후 여러 브라우저에 남은 자리 수를 전파하고, 모집글 작성자에게 상황을 알립니다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 서버는 메시지를 보내지만 브라우저 화면이 바뀌지 않는 문제는 endpoint, 구독 destination, 발행 destination이 서로 다를 때 생깁니다. WebSocketConfig, RealtimeNotifier, realtime.js의 경로를 일치시키고 연결·구독 상태를 확인합니다. 신청 취소에도 좌석 수가 갱신되어야 하므로 취소 처리에서 좌석 이벤트를 발행하고 신청자와 작성자에게 필요한 알림을 전송하도록 보완합니다.

### 13주차 — 동시 신청과 비관적 잠금

- **실습 내용:** 신청 API와 동시 요청 실험 페이지를 추가했습니다. DB 행 잠금으로 여러 요청이 동시에 들어와도 정원 초과와 신청 인원 불일치를 막도록 했습니다.
- **주요 파일**

  **추가한 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | 13주차_동시성테스트.sql | 실험용 사용자·모집글 및 결과 확인 쿼리 |
  | EnrollmentApiController.java | 신청 API |
  | rush.html, rush.js | 여러 계정의 동시 요청 실행 |
  | ApiExceptionHandler.java | API 입력 오류·충돌 응답 처리 |

  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | Enrollment.java | 중복 신청 방지 제약 |
  | PostRepository.java | PESSIMISTIC_WRITE 잠금 조회 |
  | EnrollmentService.java | 트랜잭션, 정원 검사, 신청 저장 |

- **연습 문제:** 테스트 계정 여러 개에서 같은 모집글로 동시에 신청을 보내고 정원·신청 인원·중복 신청 결과를 DB에서 확인합니다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 동시에 정원을 확인하고 신청 인원을 올리면 두 요청이 같은 잔여석을 읽어 정원을 초과할 수 있습니다. EnrollmentService가 트랜잭션 안에서 잠금 조회를 먼저 하고, 그 뒤 중복과 정원을 검사해 저장하도록 처리합니다. 한 사용자가 여러 모집글을 동시에 신청할 때 잠금 순서가 달라져 교착 상태가 생기는 위험은 모집글 ID를 TreeSet으로 정렬해 같은 순서로 잠그도록 완화합니다. API 예외는 ApiExceptionHandler에서 입력 오류 400과 신청 충돌 409 JSON으로 응답하도록 보완합니다.

## 실행 참고

MySQL 접속 정보는 각자 실행 환경에 맞게 설정해야 합니다. 계정·비밀번호 등 개인 접속 정보는 저장소에 올리지 말고 환경 변수나 별도 로컬 설정으로 관리합니다.
