# Derleme ve imzalama

1. GitHub → **Actions** → son "Derle" çalışması → `dayly-imzasiz` (ya da `ci-ciktilari` dalı) dosyasını indir.
2. İmzala (anahtar şifresini kendin gir):

```bash
# Play'e yüklenecek paket
jarsigner -sigalg SHA256withRSA -digestalg SHA-256 -keystore imza-anahtari.jks app-release.aab ozelgunler

# Telefona doğrudan kurulacak APK
zipalign -f -p 4 app-release-unsigned.apk hizali.apk
apksigner sign --ks imza-anahtari.jks --ks-key-alias ozelgunler --out Dayly.apk hizali.apk
```

Sürüm yükseltirken `app/build.gradle` içinde `versionCode`'u bir artır.
