-- 对已有数据库安全补充演示图片，不覆盖管理员已上传的真实照片。
SET NAMES utf8mb4;
USE pet_adoption;
UPDATE pet SET photo = '/static/img/demo-cat-orange.jpg' WHERE pet_no = 'PET-2026-001' AND (photo IS NULL OR photo = '');
UPDATE pet SET photo = '/static/img/demo-corgi.jpg' WHERE pet_no = 'PET-2026-002' AND (photo IS NULL OR photo = '' OR photo = '/static/img/demo-dog-corgi.jpg');
UPDATE pet SET photo = '/static/img/demo-persian.jpg' WHERE pet_no = 'PET-2026-003' AND (photo IS NULL OR photo = '' OR photo = '/static/img/demo-cat-senior.jpg');
