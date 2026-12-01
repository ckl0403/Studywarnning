INSERT INTO student(student_no,name,grade,major,class_name)
VALUES
('2025001','张三','大一','计算机科学与技术','计科 1 班'),
('2025002','李四','大一','计算机科学与技术','计科 1 班'),
('2025003','王五','大一','计算机科学与技术','计科 1 班');

INSERT INTO score(student_id,course_name,credit,score_value,semester,is_fail)
VALUES
(1,'高等数学',4,42.5,'2025-2026 上',true),
(1,'C 语言程序设计',4,48,'2025-2026 上',true),
(2,'高等数学',4,78,'2025-2026 上',false),
(3,'高等数学',4,90,'2025-2026 上',false);

INSERT INTO attendance(student_id,absent_date,reason)
VALUES
(1,'2026-10-10','无故缺勤'),
(1,'2026-10-15','无故缺勤')