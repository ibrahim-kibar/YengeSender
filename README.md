# Yenge Sender

Bugünkü ekran süresini okuyup her 5 dakikada bir **KLWP**, **KWGT** ve **KLCK** uygulamalarına gönderen hafif Android aracı.

- İnternet kullanmaz; veriler yalnızca cihazda tutulur.
- En çok kullanılan ilk 10 uygulama, toplam süre ve simge/grafik PNG dosyaları üretir.
- Hızlı Ayarlar (Quick Settings) kutucuğu ve sade simge modu içerir.

## Kurulum

1. Güncel APK dosyasını **Releases** bölümünden indirip kurun.
2. Uygulamayı açıp **Kullanım izni** verin.
3. Kustom öğelerinize ilgili formülü yapıştırın:
   - `$br(yenge, total)$` — Toplam süre
   - `$br(yenge, min)$` — Toplam dakika
   - `$br(yenge, hr)$` — Saat kısmı

## Derleme

APK, GitHub Actions ile otomatik olarak derlenir ve **Releases** sekmesine yüklenir.

- Android 8.0+ (`minSdk 26`, `targetSdk 34`, `compileSdk 35`)
