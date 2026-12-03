# Özel Günler

Doğum günleri, yıldönümleri, regl döngüsü tahmini, dini bayramlar, kandiller ve resmi tatilleri tek takvimde takip eden kişisel uygulama.

- **Android uygulaması** (`AndroidManifest.xml`, `src/`, `res/`, `assets/index.html`): WebView içinde çalışan arayüz, ana ekran widget'ı ve günlük hatırlatma bildirimleri.
- **Web sürümü** (`web-ozel-gunler.html`): tarayıcıda tek dosya olarak açılır.

## Gizlilik
Bütün veriler yalnızca cihazda (WebView/tarayıcı localStorage ve SharedPreferences) tutulur, hiçbir sunucuya gönderilmez. Uygulama içinden JSON yedek alınabilir.

## Özellikler
- Takvim, yaklaşanlar listesi, kategoriler, yıllık/aylık tekrar, yaş ve yıl hesabı
- Regl döngüsü: son 6 döngünün ortalamasıyla sonraki regl ve doğurgan dönem tahmini
- Ramazan/Kurban bayramları (2026–2027 Diyanet takvimiyle kontrol edildi, diğer yıllar Ümmü'l-Kura hesabı, ±1 gün), kandiller, resmi tatiller
- Widget: sıradaki gün + sonraki 3 gün; regl tahmini varsayılan olarak widget'ta gizli
- Bildirim: her gün seçilen saatte (varsayılan 09:00)

## Derleme
`build.sh` içindeki açıklamaya bak. Hazır APK: [`releases/OzelGunler-1.0.apk`](releases/OzelGunler-1.0.apk) (dosyayı açıp **Download raw file** ile indir).

> İmza anahtarı (`.jks`) bu depoda **yoktur** ve olmamalıdır. Kaybedilirse yeni sürümler eski uygulamanın üstüne kurulamaz.
