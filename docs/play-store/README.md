# Google Play'e yükleme rehberi

Bu klasörde Play Console'a girmen gereken her şey var:

| Dosya | Ne için |
|---|---|
| `magaza-metinleri.md` | Uygulama adı, kısa ve tam açıklama, kategori |
| `form-cevaplari.md` | Uygulama içeriği formlarının cevapları (Veri güvenliği, İçerik derecelendirmesi, Hedef kitle, Sağlık uygulamaları…) |
| `gorseller/` | 512 ikon, 1024×500 öne çıkan grafik, 7 telefon ekran görüntüsü |
| `../gizlilik.html` | Gizlilik politikası (Play'e bunun herkese açık linkini vereceksin) |

**Yüklenecek paket:** `releases/Dayly-1.2.aab` (imzalı, sürüm kodu 3, hedef API 36, Türkçe + İngilizce)
**Paket adı:** `com.enessen.dayly` (Play'de yayımlandıktan sonra **asla değiştirilemez**)

---

## 0. Başlamadan önce (bir kerelik)

1. **Gizlilik politikası sayfasını aç:** GitHub deposu → **Settings → Pages** → Source: *Deploy from a branch* → Branch: `main`, klasör: `/docs` → **Save**. Birkaç dakika sonra şu adres açılır:
   `https://enessen071198.github.io/ozel-gunler/gizlilik.html`
2. **İmza anahtarını (imza-anahtari.jks) en az iki yerde sakla** (ör. bilgisayar + bulut sürücü). Bu anahtar Play'de “yükleme anahtarı” olur; kaybedersen Play Console'dan sıfırlama talebi gerekir.
3. Play'de herkese açık görünecek bir **iletişim e-postası** belirle.

## 1. Geliştirici hesabı

1. https://play.google.com/console adresinden **Kişisel** hesap aç.
2. 25 USD tek seferlik ücreti öde.
3. Kimlik doğrulamasını tamamla (kimlik kartı + adres).
4. Android telefonundan **Play Console** uygulamasını kurup cihaz doğrulamasını yap.
5. Doğrulama birkaç gün sürebilir.

## 2. Uygulamayı oluştur

**Tüm uygulamalar → Uygulama oluştur**
- Uygulama adı: `Dayly: Özel Gün Hatırlatıcı`
- Varsayılan dil: Türkçe – tr-TR
- Uygulama / oyun: **Uygulama**
- Ücretsiz / ücretli: **Ücretsiz** (sonradan ücretliye çevrilemez)
- Beyanlar: Geliştirici Program Politikaları ve ABD ihracat yasaları kutularını işaretle

## 3. Uygulama içeriği formları

**Politika → Uygulama içeriği** altındaki her kartı `form-cevaplari.md`'deki cevaplarla doldur:
Gizlilik politikası · Uygulama erişimi · Reklamlar · İçerik derecelendirmesi · Hedef kitle · Veri güvenliği · Sağlık uygulamaları · Devlet uygulaması · Finansal özellikler · Haber uygulaması

## 4. Mağaza girişi

**Büyüme → Mağaza varlığı → Ana mağaza girişi**: `magaza-metinleri.md` ve `gorseller/` klasörü.

## 5. Kapalı test (yeni kişisel hesaplarda zorunlu)

Kasım 2023'ten sonra açılan kişisel hesaplar, uygulamayı herkese yayımlamadan önce **en az 12 test kullanıcısıyla, 14 gün kesintisiz** kapalı test yapmak zorunda.

1. **Test → Kapalı test → Kanal oluştur** (ör. “Aile ve arkadaşlar”).
2. **Test kullanıcıları:** e-posta listesi oluştur, en az 12–15 Gmail adresi ekle (fazlası iyi: biri çıkarsa 12'nin altına düşme).
3. **Yeni sürüm oluştur:**
   - İlk seferde **Play Uygulama İmzalama** sorulur → *Google tarafından oluşturulan anahtarı kullan* (varsayılan) → devam.
   - `Dayly-1.2.aab` dosyasını yükle.
   - Sürüm adı: `1.2`, sürüm notu: “İlk sürüm”.
4. **İncelemeye gönder.** Onaylanınca “katılım bağlantısı”nı test kullanıcılarına gönder.
5. Her test kullanıcısı bağlantıdan **teste katılmalı** ve uygulamayı Play'den kurmalı. 14 gün boyunca katılımda kalmalılar; ara ara açıp kullanmaları ve geri bildirim vermeleri başvuruyu güçlendirir.
6. Bu sürede bir hata düzeltip yeni sürüm yükleyebilirsin (`versionCode` artırılarak). 14 günlük süre sıfırlanmaz.

## 6. Üretime (herkese açık) geçiş

1. 14 gün dolunca **Pano → Üretim erişimi için başvur**.
2. Soruları cevapla: testi nasıl yaptın, ne geri bildirim aldın, neyi düzelttin, uygulama kime hitap ediyor. Kısa ve dürüst yaz.
3. Onay (genelde birkaç gün) sonrası **Üretim → Yeni sürüm** → aynı `.aab`'yi (ya da daha yenisini) seç → **Ülkeler:** Türkiye (ve istediğin diğerleri) → incelemeye gönder.
4. İlk inceleme birkaç gün sürebilir.

## 7. Sonraki güncellemeler

1. `app/build.gradle` içinde `versionCode`'u 1 artır, `versionName`'i değiştir.
2. GitHub Actions imzasız paketi üretir; `docs/DERLEME.md`'deki komutla imzala.
3. Play Console → ilgili kanal → yeni sürüm → yükle.

## Sık yapılan hatalar ⚠️
- Gizlilik politikası linki açılmıyorsa form reddedilir: önce Pages'ın açıldığını tarayıcıda kontrol et.
- Veri güvenliği formunda “veri toplamıyor” dedikten sonra uygulamaya analiz/reklam SDK'sı eklenirse form da güncellenmeli.
- Test kullanıcıları sadece e-postası listede olan değil, **bağlantıdan katılan** kişiler sayılır.
- Paket adı (`com.enessen.dayly`) ve ücretsiz seçimi sonradan değiştirilemez.
