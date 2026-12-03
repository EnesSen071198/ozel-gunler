#!/usr/bin/env bash
# Özel Günler APK derleme betiği (Android Studio / Gradle gerektirmez).
# Gerekenler: JDK 17+, aapt, dalvik-exchange (dx), zipalign, apksigner (Ubuntu: apt install aapt dalvik-exchange zipalign apksigner)
# ve API 34 android.jar (ANDROID_JAR ile yolu ver).
# İmza: KEYSTORE, KS_PASS, KS_ALIAS ortam değişkenleri. Güncellemelerde hep AYNI anahtarı kullan.
set -euo pipefail
cd "$(dirname "$0")"
: "${ANDROID_JAR:?ANDROID_JAR=/yol/android.jar ver}"
: "${KEYSTORE:?KEYSTORE=/yol/anahtar.jks ver}"; : "${KS_PASS:?}"; : "${KS_ALIAS:=ozelgunler}"
rm -rf build && mkdir -p build/gen build/classes
aapt package -f -m -J build/gen -M AndroidManifest.xml -S res -I "$ANDROID_JAR"
javac -source 8 -target 8 -bootclasspath "$ANDROID_JAR" -classpath "$ANDROID_JAR" -encoding UTF-8 -d build/classes build/gen/com/ozelgunler/app/R.java src/com/ozelgunler/app/*.java
dalvik-exchange --dex --min-sdk-version=24 --output=build/classes.dex build/classes
aapt package -f -M AndroidManifest.xml -S res -A assets -I "$ANDROID_JAR" -F build/app.unaligned.apk -0 arsc
(cd build && aapt add app.unaligned.apk classes.dex >/dev/null)
zipalign -f -p 4 build/app.unaligned.apk build/app.aligned.apk
apksigner sign --ks "$KEYSTORE" --ks-pass "pass:$KS_PASS" --ks-key-alias "$KS_ALIAS" --min-sdk-version 24 --out build/OzelGunler.apk build/app.aligned.apk
apksigner verify build/OzelGunler.apk && echo "Hazır: build/OzelGunler.apk"
