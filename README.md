# Java Web 2 실습 기록

Spring Boot로 웹 애플리케이션을 만들며 주차별 수업 코드와 연습문제를 정리한 저장소이다. 아래 파일 목록은 Git 커밋 기록에서 확인한 추가·수정 파일을 기준으로 작성한다. **추가**는 해당 주차에 새로 들어온 파일, **수정**은 기존 파일의 기능이나 코드를 보완한 파일이다.

[GitHub 저장소](https://github.com/raha-yus/java-web2)

## 프로젝트 기술 스택

- Java 25, Spring Boot 4.1.1, Maven
- Spring MVC, Thymeleaf
- Spring Data JPA, MySQL
- Spring Security
- WebSocket, STOMP

## 주차별 학습 기록

### 2주차 — 개발 환경 설정, Spring Boot 실행, URL 매핑

- **실습 내용:** VS Code에 Java 및 Spring Boot 확장을 설치하고 Spring Initializr로 Maven 기반 Spring Boot 프로젝트를 생성한다. JAR 패키징과 Java 25를 선택하고, 프로젝트 구조와 pom.xml 의존성 설정을 살펴본 뒤 Spring Boot 앱을 내장 Tomcat의 8080 포트로 실행한다. 이후 Thymeleaf 템플릿과 MVC 컨트롤러를 연결해 URL에 따라 화면을 반환하고, Model에 담은 값을 화면에 출력한다. 마지막으로 README를 작성하고 GitHub에 commit/push하는 흐름도 다룬다.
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

- **연습 문제:** 기존 Hello 링크를 두 번째 Hello 페이지로 연결하고, URL 매핑을 /hello2로 통일한다. 컨트롤러에 hello2 메서드를 추가해 Model에 다섯 속성을 담고, hello2.html에서 속성 다섯 개를 모두 출력한다. 출력 값은 Java, Spring Boot, Thymeleaf, MySQL, 웹 개발 실습이다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 링크를 /hello.html로 지정했을 때 템플릿 파일로 연결되지 않아 404가 발생한다. templates 안의 HTML은 정적 파일 URL로 직접 접근하는 대신 컨트롤러를 거쳐야 하므로, 링크를 /hello2로 바꾸고 DemoController에 @GetMapping("/hello2")를 추가한다. 메서드에서 뷰 이름 hello2를 반환하고 Model의 data1~data5를 채운 다음, hello2.html에서 각 값을 th:text로 출력해 화면과 매핑을 연결한다.

### 3주차 — 정적 웹 페이지와 포트폴리오 화면

- **실습 내용:** 포트폴리오 메인 화면을 구성한다. 소개·기술·프로젝트 섹션과 내비게이션을 HTML로 배치하고, 테마 CSS·아이콘·이미지·JavaScript 정적 파일을 연결한다.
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

- **연습 문제:** index.html의 네 프로젝트 카드를 눌러 각각의 설명 페이지로 이동한다. 웹 개발은 detailed_web.html, AI는 detailed_ai.html, 보안은 detailed_security.html, 게임은 detailed_game.html로 연결한다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 화면에서 정적 리소스를 찾지 못하는 문제가 생기면 파일의 실제 위치와 HTML의 참조 경로를 맞춘다. 상세 페이지가 열리지 않으면 index.html의 카드 링크와 실제 파일명을 대조한다. 상세 페이지는 public의 HTML 파일명으로 직접 연결한다. 후속 보완에서는 기존 3주차 detailed_web.html의 파일명을 정리하고 detailed_ai.html, detailed_game.html, detailed_security.html을 추가한다.

### 4주차 — Spring MVC, 계층 분리, JPA 조회

- **실습 내용:** 요청을 받는 컨트롤러, 데이터 처리 서비스, JPA 리포지토리, 엔티티를 분리하고 MySQL의 테스트 데이터를 Thymeleaf 화면에 표시한다.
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

- **연습 문제:** application.properties에 MySQL 연결 정보를 설정하고 테스트 데이터를 넣은 뒤 GET /testdb에서 목록을 조회한다. 화면에서 Model의 users 목록이 표시되는지 확인한다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** DB 조회가 되지 않으면 application.properties의 URL·드라이버 설정, 엔티티 매핑, 리포지토리 스캔 범위를 확인한다. 화면에 값이 전달되지 않으면 컨트롤러가 Model에 넣는 users와 testdb.html이 참조하는 이름을 맞춘다. DB 접속 비밀번호는 별도 로컬 설정으로 관리하고 README에는 기록하지 않는다.

### 5주차 — 회원가입, 로그인, 비밀번호 처리

- **실습 내용:** 회원 엔티티와 폼 DTO, 저장소와 서비스를 만들고 회원가입 및 로그인 흐름을 Spring Security에 연결한다.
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

- **연습 문제:** 비밀번호 확인 입력과 아이디 중복 검사를 구현한다. 필수값 누락, 비밀번호 불일치, 중복 아이디는 거부하고 정상 가입 후 로그인은 성공하는지 각각 확인한다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 비밀번호 확인과 아이디 중복 검사를 저장 전에 수행한다. MemberForm의 필수 값과 비밀번호 확인을 검사하고 MemberRepository.existsByUsername으로 중복 여부를 확인한다. 비밀번호는 PasswordEncoder로 인코딩해 저장한다. 확인 기준은 정상 가입·정상 로그인 성공, 비밀번호 불일치·중복 아이디·잘못된 비밀번호 거부이다.

### 6주차 — 관리자 화면과 권한 검증

- **실습 내용:** 사용자 역할을 구분하고 관리자 회원 목록, 마이페이지, 접근 거부 화면을 추가한다. 관리자 기능은 화면 노출뿐 아니라 서버에서도 권한을 검사한다.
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

- **연습 문제:** 관리자가 회원의 역할을 변경하고 회원을 삭제할 수 있게 하되, 현재 로그인한 관리자 본인은 자기 권한을 내리거나 삭제하지 못하게 한다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 관리자 메뉴를 숨겨도 URL 직접 호출은 가능하므로 SecurityConfig와 서비스에서 권한을 함께 검사한다. /admin/**와 /api/admin/**는 ADMIN만, /testdb는 ADMIN 또는 MANAGER만 접근 가능하다. MemberService의 checkNotMe로 자기 권한 변경·자기 삭제를 거부하고, 게시글·댓글·신청 내역이 남은 회원 삭제도 거부한다. 확인 기준은 USER의 관리자 URL 접근 거부, ADMIN의 관리 기능 허용, 자기 자신에 대한 역할 변경·삭제 거부이다.

### 7주차 — 관리자 JSON API와 fetch

- **실습 내용:** 관리자 회원 목록과 권한 변경 기능을 JSON API로 분리하고 화면에서 JavaScript fetch로 호출한다.
- **주요 파일**

  **추가한 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | AdminApiController.java | 관리자 회원 목록·관리 API |
  | MemberApiController.java | 회원 API |
  | MemberResponse.java | API 응답 DTO |
  | RoleRequest.java | 역할 변경 요청 DTO |


  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | SecurityConfig.java | API 접근 권한 |
  | AdminController.java | 기존 관리자 화면과 API 연동 |
  | MemberService.java, MemberRepository.java | 아이디·이름 검색과 역할 변경 처리 |

- **연습 문제:** 아이디 또는 이름으로 회원을 검색하고, 선택한 회원의 권한을 변경한다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 서버의 Member 엔티티를 그대로 반환하지 않고 MemberResponse DTO로 필요한 필드만 제공한다. fetch 요청 필드와 RoleRequest를 일치시킨다. API 경로는 /api/admin/members이며 GET은 목록·단건 조회, POST는 등록, PATCH /{id}/role은 권한 변경, DELETE /{id}는 삭제이다. 확인 기준은 검색 결과, 권한 변경 응답, 접근 거부·오류 상태 코드이다.

### 9주차 — 게시판 CRUD와 작성자 권한

- **실습 내용:** 게시글 등록·수정·삭제·상세 조회 흐름과 목록 화면을 만든다. 로그인 사용자와 작성자를 비교해 수정·삭제 대상을 제한한다.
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

- **연습 문제:** GET /board와 GET /board/{id}의 목록·상세 조회, POST /board/write의 작성, /board/{id}/edit의 수정, /board/{id}/delete의 삭제를 확인한다. 작성자는 본인 글만 수정·삭제하고 관리자는 다른 글도 관리하게 한다. 상세 조회 때 조회수가 증가하는지 확인한다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 화면에서 수정 버튼을 숨기는 것만으로는 직접 POST 요청을 막을 수 없다. PostService에서 로그인 사용자와 작성자를 비교하고 관리자 권한은 별도로 허용한다. 상세 조회와 조회수 증가를 PostService.read에서 함께 처리한다. 확인 기준은 비로그인 조회 허용, 타인 글 수정·삭제 거부, 관리자 관리 허용, 상세 조회 시 조회수 증가이다.

### 10주차 — 페이징, 검색, 댓글

- **실습 내용:** 게시글 페이지 이동, 제목·내용 검색, 댓글 등록·삭제를 구현한다. 테스트 게시글을 만들 SQL 파일도 추가한다.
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

- **연습 문제:** 105개 테스트 글로 페이지 이동을 확인하고, 제목·내용 또는 작성자로 검색하며, 댓글을 등록·삭제한다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 다음 페이지에서 검색어가 사라지지 않도록 페이지 링크에 검색어와 검색 범위를 함께 전달한다. 현재 댓글 기능은 등록·삭제만 지원하며 수정 기능은 구현하지 않는다. CommentService에서 댓글 작성자 또는 ADMIN만 삭제하게 하고, 댓글 내용은 1~500자로 제한한다. 게시글·회원 삭제 때 남은 댓글 참조도 확인한다.

### 11주차 — 모집글, 포스터 업로드, 신청 처리

- **실습 내용:** 일반 게시글에 정원·포스터를 추가해 모집글로 확장하고, 세션 기반 신청 바구니와 신청 내역을 구현한다. 업로드 파일은 프로젝트 외부 저장 폴더에 저장하고 크기 제한을 설정한다.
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

- **연습 문제:** 포스터를 올린 모집글을 작성하고 신청 바구니를 통해 신청한다. 모집글이나 회원을 삭제할 때 연결된 신청 내역과 포스터 파일을 안전하게 처리한다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 게시글 삭제 때 DB 레코드뿐 아니라 FileStore의 업로드 파일도 삭제한다. 신청자가 있는 모집글은 삭제를 거부하고, 신청 내역·게시글·댓글을 작성한 회원도 삭제를 거부한다. 허용 이미지 형식은 JPG, PNG, GIF, WebP이며 단일 파일 제한은 5MB, 전체 요청 제한은 10MB이다. 확인 기준은 3MB 테스트 이미지 업로드 성공, 7MB 파일의 제한 거부, 글 삭제 후 파일 정리이다.

### 12주차 — WebSocket·STOMP 실시간 갱신

- **실습 내용:** 신청 처리 결과를 WebSocket 메시지로 보내 모집글 잔여석을 갱신하고, 글 작성자에게 개인 알림을 전달한다.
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

- **연습 문제:** 신청 또는 신청 취소 후 여러 브라우저에 남은 자리 수를 전파하고, 모집글 작성자에게 상황을 알린다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 서버와 브라우저의 연결·구독 경로가 다르면 화면이 갱신되지 않는다. 접속 주소 /ws, 좌석 구독 /topic/seats, 개인 알림 구독 /user/queue/notifications를 WebSocketConfig·RealtimeNotifier·realtime.js에서 일치시킨다. 신청 취소에도 좌석 이벤트를 발행한다. 확인 기준은 두 브라우저에서 한쪽의 신청·취소가 잔여석에 반영되고 알림은 해당 사용자에게만 표시되는 것이다.

### 13주차 — 동시 신청과 비관적 잠금

- **실습 내용:** 신청 API와 동시 요청 실험 페이지를 추가한다. DB 행 잠금으로 여러 요청이 동시에 들어와도 정원 초과와 신청 인원 불일치를 막도록 한다.
- **주요 파일**

  **추가한 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | 13주차_동시성테스트.sql | 실험용 사용자·모집글 및 결과 확인 쿼리 |
  | EnrollmentApiController.java | 신청 API |
  | rush.html, rush.js | 여러 계정의 동시 요청 실행 |


  **수정한 파일**

  | 파일 이름 | 변경 내용 |
  |---|---|
  | Enrollment.java | 중복 신청 방지 제약 |
  | PostRepository.java | PESSIMISTIC_WRITE 잠금 조회 |
  | EnrollmentService.java | 트랜잭션, 정원 검사, 신청 저장 |

- **연습 문제:** 30개 테스트 계정으로 D·E 모집글의 정원 경쟁과 F·G 모집글의 동시·역순 신청을 실험한다. SQL ③에서 정원, applied_count, 실제 신청 수와 중복 수를 확인한다.
- **연습문제 해결 중 겪은 문제와 해결 방법:** 동시에 정원을 확인하면 같은 잔여석에 여러 요청이 신청해 정원을 넘길 수 있다. EnrollmentService는 트랜잭션 안에서 비관적 잠금 조회 후 중복·정원을 검사한다. F·G처럼 여러 모집글을 한 요청에서 잠글 때는 TreeSet으로 ID 순서를 통일해 교착을 막는다. PDF에 제시된 실험 결과는 순서가 섞인 30건 중 7~13건 서버 오류, 정렬 후 30건 성공·서버 오류 0건이다. SQL ③에서 F·G의 신청 인원과 실제 신청 수가 각각 30인지 확인한다.

- **연습문제 오류 점검:** 404·405는 API 주소 /api/enrollments와 POST 메서드를 확인한다. 401은 SQL ① 테스트 회원 생성 여부를 확인한다. 정원 마감이 500으로 보이면 IllegalStateException을 409로 바꾸는 예외 처리를 확인한다. 잠금이 적용되지 않으면 @Transactional과 findByIdForUpdate 사용을 확인하고, @Query의 :id와 @Param("id") 이름을 맞춘다. 중복 신청이 500으로 나타나면 DataIntegrityViolationException을 신청 충돌 409로 바꾸는 예외 처리를 확인한다. UNIQUE 제약이 만들어지지 않으면 SQL ④로 초기화하고 재시작한 뒤 SQL ⑤로 인덱스를 확인한다.

  **후속 보완 파일**

  | 파일 이름 | 구현 내용 |
  |---|---|
  | ApiExceptionHandler.java | 입력 오류 400과 신청 상태 충돌 409를 JSON으로 반환 |

## 실행 참고

MySQL 접속 정보는 각자 실행 환경에 맞게 설정해야 한다. 계정·비밀번호 등 개인 접속 정보는 저장소에 올리지 말고 환경 변수나 별도 로컬 설정으로 관리한다.
