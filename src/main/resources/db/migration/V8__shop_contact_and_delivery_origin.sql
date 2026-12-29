ALTER TABLE shop
    ADD COLUMN latitude DOUBLE PRECISION,
    ADD COLUMN longitude DOUBLE PRECISION;

UPDATE shop
SET phone = '+998 90 050 06 04',
    address = 'Namangan viloyati, To‘raqo‘rg‘on tumani, Begovot qishlog‘i. Mo‘ljal: Begovot masjidi.'
WHERE slug = 'qoy-katak';
