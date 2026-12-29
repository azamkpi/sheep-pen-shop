INSERT INTO shop (slug, title, welcome_text, currency)
VALUES ('qoy-katak', 'Qo‘y kataklari', 'Qo‘y kataklari va fermalar uchun buyurtma', 'UZS');

INSERT INTO category(shop_id, name, slug, sort_order) VALUES
            (1, 'Bir xonali', 'bir-xonali', 1),
            (1, 'Ko‘p xonali', 'kop-xonali', 2),
            (1, 'Maxsus buyurtma', 'maxsus-buyurtma', 3);
