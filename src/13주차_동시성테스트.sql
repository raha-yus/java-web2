-- [13주차 제공] 동시 신청 실험 (단계 0 에서 한 번 실행) — MySQL 확장에서 실행

-- ① 테스트 회원 30명 : user01 ~ user30 (비밀번호 모두 1234, 이미 있으면 건너뜀)
INSERT IGNORE INTO member (username, password, name, role)
WITH RECURSIVE n AS (SELECT 1 AS i UNION ALL SELECT i + 1 FROM n WHERE i < 30)
SELECT CONCAT('user', LPAD(i, 2, '0')),
       '$2a$10$NVoiGbQTms7n8bJ2PZszWuUg7c333QXBefQL7fyD4EoslBooOBS4m',
       CONCAT('테스트', LPAD(i, 2, '0')), 'USER'
FROM n;

-- ② 실험용 모집글 4개 : 관리자(admin) 이름으로 D (정원 1명), E (정원 5명), F · G (정원 30명, 연습문제 1)
INSERT INTO posts (title, content, member_id, created_at, view_count, capacity, applied_count)
SELECT t.title, t.content, m.id, NOW(), 0, t.capacity, 0
FROM member m
JOIN (
    SELECT '[13주차] 모집글 D - 선착순 1명 특강' AS title, '단 1명만 모집합니다. 30명이 동시에 신청하면?' AS content, 1 AS capacity
    UNION ALL SELECT '[13주차] 모집글 E - 선착순 5명 스터디', '5명까지 모집합니다. 30명이 동시에 신청하면?', 5
    UNION ALL SELECT '[13주차] 모집글 F - 연습 (정원 30명)', '연습문제 1 : G 와 함께 신청합니다.', 30
    UNION ALL SELECT '[13주차] 모집글 G - 연습 (정원 30명)', '연습문제 1 : F 와 함께 신청합니다.', 30
) t
WHERE m.username = 'admin';

-- ③ 확인 : 정원 · 신청 인원(applied_count) · 실제 신청 내역 수 · 중복 신청 수
SELECT p.id, p.title, p.capacity AS 정원, p.applied_count AS 신청인원,
       (SELECT COUNT(*) FROM enrollments e WHERE e.post_id = p.id) AS 실제신청,
       (SELECT COUNT(*) - COUNT(DISTINCT e.member_id) FROM enrollments e WHERE e.post_id = p.id) AS 중복
FROM posts p
WHERE p.title LIKE '[13주차]%';

-- ④ 초기화 (실험을 다시 할 때) : 13주차 모집글의 신청 내역을 지우고 신청 인원을 0 으로
--    아래 두 줄의 주석(--)을 지우고 실행한다.
-- DELETE FROM enrollments WHERE id > 0 AND post_id IN (SELECT id FROM posts WHERE title LIKE '[13주차]%');
-- UPDATE posts SET applied_count = 0 WHERE id > 0 AND title LIKE '[13주차]%';

-- ⑤ (단계 4) UNIQUE 제약이 생겼는지 : Column_name 에 member_id, post_id 두 줄이 나오면 성공 (안 나오면 ④ 초기화 → 재시작)
SHOW INDEX FROM enrollments WHERE Non_unique = 0 AND Key_name <> 'PRIMARY';
