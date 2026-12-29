# Qo‘y kataklari — Telegram Mini App

Bu alohida Spring Boot ilova qo‘y kataklarini katalogda ko‘rsatish, buyurtma so‘rovi olish va keyinchalik 3D konfigurator qo‘shish uchun. Asl `shopfront` loyihasi o‘zgartirilmagan.

## Hozirgi boshlang‘ich imkoniyatlar

- Java 21, Spring Boot, PostgreSQL va Flyway.
- Telegram bot orqali katalog va buyurtma oqimi.
- Admin chatni `/admin` bilan belgilash.
- Admin mahsulot qo‘shayotganda o‘lcham va boshqa xususiyatlarni `Nomi: qiymati` shaklida kiritishi mumkin. Ular saqlanib, mahsulot tafsilotida ko‘rsatiladi.

## Katak MVP rejasi

1. Admin har bir modelga xonalar soni, eni, uzunligi, balandligi, material, yechiladigan qismlar va narxni kiritadi. Maydonlar har bir mahsulotda farq qilishi mumkin.
2. Mini App’da 3D ko‘ruvchi modelni aylantirish, yaqinlashtirish va yechiladigan detallarni alohida ko‘rsatish/yashirish imkonini beradi.
3. Narx hisoblash model narxi, o‘lcham/opsiyalar va yetkazishga bog‘lanadi. Narx qoidalarini do‘stingiz belgilaydi.
4. Buyurtmada ism, telefon, manzil yoki lokatsiya olinib, botga yuboriladi.
5. Admin boshqaruvida mahsulot, narx, opsiya, kontakt va yetkazish sozlamalari tahrirlanadi.

Mini App mahsulotning admin yuborgan rasmlarini asosiy viewer’da ko‘rsatadi. Mijoz surish yoki strelkalar bilan albomdagi burchaklar orasida o‘tadi; pastdagi thumbnail’dan aniq ko‘rinishni tanlaydi. Bu eskiz karkasdan ko‘ra mahsulotning haqiqiy ko‘rinishini aniqroq beradi, lekin to‘liq geometriyali 3D model emas.

## Ishga tushirish

IntelliJ IDEA’da ushbu papkani Maven project sifatida oching. JDK 21 va PostgreSQL kerak. `src/main/resources/application.yaml` dagi sozlamalarni muhit o‘zgaruvchilari orqali bering:

```text
DB_HOST=localhost
DB_PORT=5432
DB_NAME=sheep_pen_shop
DB_USER=postgres
DB_PASS=<local database password>
BOT_TOKEN=<BotFather token>
BOT_USERNAME=<bot username>
BOT_WEBAPP_URL=<public HTTPS URL when deployed>
SHOP_SLUG=qoy-katak
```

Windows PowerShell’da ishga tushirish:

```powershell
$env:DB_NAME = "sheep_pen_shop"
$env:DB_USER = "postgres"
$env:DB_PASS = "your-local-database-password"
$env:BOT_TOKEN = "your-telegram-bot-token"
$env:BOT_USERNAME = "your_bot_username"
$env:SHOP_SLUG = "qoy-katak"
.\mvnw.cmd spring-boot:run
```

Bot tokenini Git’ga kiritmang. Birinchi deploy uchun alohida PostgreSQL bazasidan foydalaning; bu loyihaning Flyway migratsiyalari `shopfront` bazasiga ulanmasligi kerak.

## Admin mahsulotni qanday kiritadi

Botga bitta Telegram albomida bir nechta rasmni va albom izohida mahsulot ma’lumotlarini yuboradi. Rasmlarni tartib bilan joylaydi: old tomoni, o‘ng yoni, orqasi, chap yoni, tepadan. Istasa avval kamroq rasm bilan boshlashi mumkin. Masalan:

```text
4 xonali katak
2500000
#kop-xonali
Eni: 2.4 m
Uzunligi: 4.8 m
Balandligi: 1.7 m
Xonalar soni: 4
Yechiladigan qismlar: oxur, eshiklar
Material: profil truba
Yetkazish: alohida kelishiladi
Qisqa tavsif
```

Bu qiymatlar faqat format namunasi, haqiqiy katakning o‘lchami yoki narxi sifatida qabul qilinmasin. Admin har yangi mahsulotda o‘zining aniq qiymatlarini kiritadi. Narx kelishiladigan bo‘lsa, narx qatoriga `kelishiladi` deb yozadi. `#teg` — kategoriya, `Nomi: qiymati` qatorlari — mahsulot xususiyatlari, qolgan matn — tavsif.
