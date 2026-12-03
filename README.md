# Dayly

Telefon diline göre Türkçe veya İngilizce açılır (Ayarlar’dan elle de seçilebilir).

Doğum günleri, yıldönümleri, regl döngüsü tahmini, dini bayramlar, kandiller ve resmi tatilleri tek takvimde takip eden kişisel uygulama.

- **Android uygulaması** (`app/`): WebView içinde çalışan arayüz, ana ekran widget'ı ve günlük hatırlatma bildirimleri.
- **Web sürümü** (`web-dayly.html`): tarayıcıda tek dosya olarak açılır.

## Gizlilik
Bütün veriler yalnızca cihazda (WebView/tarayıcı localStorage ve SharedPreferences) tutulur, hiçbir sunucuya gönderilmez. Uygulama içinden JSON yedek alınabilir.

## Özellikler
- Takvim, yaklaşanlar listesi, kategoriler, yıllık/aylık tekrar, yaş ve yıl hesabı
- Regl döngüsü: son 6 döngünün ortalamasıyla sonraki regl ve doğurgan dönem tahmini
- Ramazan/Kurban bayramları (2026–2027 Diyanet takvimiyle kontrol edildi, diğer yıllar Ümmü'l-Kura hesabı, ±1 gün), kandiller, resmi tatiller
- Widget: sıradaki gün + sonraki 3 gün; regl tahmini varsayılan olarak widget'ta gizli
- Bildirim: her gün seçilen saatte (varsayılan 09:00)
- Hediye ve bütçe notları, WhatsApp tebrik şablonları
- Döngü günlüğü: akış, ağrı, ruh hali, belirtiler ve aylık grafik

## Derleme
Standart bir Android Gradle projesidir; Android Studio ile açılabilir.

- Her `main` gönderiminde GitHub Actions (`.github/workflows/build.yml`) **imzasız** `.aab` ve `.apk` üretir.
- İmza yerelde, depoda olmayan anahtarla atılır: `docs/DERLEME.md`.
- Google Play'e yükleme rehberi ve mağaza materyalleri: `docs/play-store/`.

> İmza anahtarı (`.jks`) bu depoda **yoktur** ve olmamalıdır. Kaybedilirse yeni sürümler eski uygulamanın üstüne kurulamaz.
