-- ============================================
-- V3: DONG BO MAT KHAU MAC DINH (123456) CHO TAI KHOAN MAU
-- ============================================

UPDATE users
SET password = '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi'
WHERE username IN (
    'admin', 'testadmin',
    'student01', 'student02', 'student03', 'student04', 'student05',
    'student06', 'student07', 'student08', 'student09', 'student10',
    'student11', 'student12', 'student13', 'student14', 'student15'
);
