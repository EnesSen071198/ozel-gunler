# Uygulama içeriği formları – cevaplar

## Gizlilik politikası
URL: `https://enessen071198.github.io/ozel-gunler/gizlilik.html`
(Önce rehberdeki 0. adımla GitHub Pages'ı aç ve linkin tarayıcıda açıldığını kontrol et.)

## Uygulama erişimi
**Tüm işlevler özel erişim gerekmeden kullanılabilir.** (Giriş/hesap yok.)

## Reklamlar
**Hayır**, uygulamam reklam içermiyor.

## İçerik derecelendirmesi (IARC anketi)
- E-posta: iletişim e-postan
- Kategori: **Diğer tüm uygulama türleri** (Yardımcı program, Verimlilik, İletişim veya Diğer)
- Şiddet, cinsellik, küfür, uyuşturucu/alkol/tütün, kumar: **Hayır**
- Kullanıcılar birbiriyle etkileşim kurabilir / içerik paylaşabilir mi: **Hayır** (WhatsApp düğmesi yalnızca kullanıcının kendi WhatsApp'ını açar; uygulama içinde kullanıcılar arası iletişim yok)
- Kullanıcının konumunu paylaşır mı: **Hayır**
- Dijital ürün satın alma: **Hayır**
- İnternet tarayıcısı / arama motoru mu: **Hayır**
- Beklenen sonuç: **3+ / PEGI 3 / Genel izleyici**

## Hedef kitle ve içerik
- Hedef yaş grupları: **18 ve üzeri** (önerilen; 13 yaş altı seçilirse Aile politikası şartları devreye girer)
- Uygulama çocukların ilgisini çekebilir mi: **Hayır**

## Veri güvenliği (Data safety)
- Uygulamanız gerekli kullanıcı verisi türlerinden herhangi birini **topluyor veya paylaşıyor mu?** → **Hayır**
  - Gerekçe: Uygulamanın internet izni yok. Tüm veriler (regl kayıtları dahil) yalnızca cihazda işlenir ve saklanır; geliştiriciye veya üçüncü taraflara aktarılmaz. Google'ın tanımına göre yalnızca cihazda işlenen veri “toplanmış” sayılmaz.
- Bu cevapla güvenlik uygulamaları (şifreleme, silme talebi) bölümleri sorulmaz. Mağazada “Veri toplanmıyor / Üçüncü taraflarla paylaşılmıyor” görünür.

## Sağlık uygulamaları beyanı
- Uygulama sağlıkla ilgili özellik içeriyor: **Evet**
- Seçilecek özellik: regl / döngü takibi (listede “Period tracking”, “Menstrual health” veya “Women's health” benzeri ifade hangisiyse)
- Tıbbi cihaz değil, teşhis/tedavi sunmuyor. Uygulama içinde “tıbbi doğum kontrol yöntemi değildir” uyarısı var.

## Devlet uygulaması
**Hayır.**

## Finansal özellikler
**Uygulamam finansal özellik sunmuyor.** (Hediye harcaması yalnızca kişisel not.)

## Haber uygulaması
**Hayır.**

## İzinler (sorulursa)
| İzin | Neden |
|---|---|
| `POST_NOTIFICATIONS` | Kullanıcının seçtiği özel günleri hatırlatmak |
| `RECEIVE_BOOT_COMPLETED` | Telefon yeniden başlayınca günlük hatırlatma saatini yeniden kurmak |

Uygulama tam zamanlı alarm (`SCHEDULE_EXACT_ALARM`), konum, kişiler, internet veya depolama izni **kullanmıyor**, bu yüzden ek izin beyanı gerekmez.
