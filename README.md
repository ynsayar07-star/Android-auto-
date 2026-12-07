# Auto Asistan — başlangıç projesi

Bu, Auto Asistan'ın ilk telefon uygulaması prototipidir (v0.1.0).

## Bu sürümde
- Premium koyu temalı ana ekran
- Google Maps'i açma
- Telefonda video dosyası seçicisini açma
- YouTube Music'i açma (yüklü değilse web sürümü)
- Hava durumu araması

## Önemli sınır
Bu ilk sürüm henüz Android Auto araç ekranında özel bir uygulama arayüzü göstermez.
Android Auto, rastgele telefon uygulamalarının kendi ekranını araç ekranına yansıtmasına izin vermez.
Sonraki aşamada desteklenen medya uygulaması entegrasyonu eklenecektir. Video, Android Auto'da
sürüş sırasında görüntülenmek üzere tasarlanmamıştır; telefon uygulamasındaki video seçimi ayrı
bir telefon işlemi olarak kalır.

## Telefonda APK oluşturma
En kolay yol GitHub Actions kullanmaktır:
1. GitHub'da yeni, boş bir repository oluştur.
2. Bu ZIP içindeki dosyaları repository'nin kök dizinine yükle.
3. Repository'de Actions sekmesini aç.
4. "Build Auto Asistan APK" iş akışını çalıştır.
5. İşlem tamamlanınca workflow sayfasındaki Artifacts bölümünden
   `Auto-Asistan-debug-apk` dosyasını indir.
6. ZIP içindeki `app-debug.apk` dosyasını telefona kur.

İlk kurulumda Android, tarayıcıya veya dosya yöneticisine "bilinmeyen uygulama yükleme"
izni vermeni isteyebilir. Yalnızca kendi oluşturduğun APK'yı yükle.

## Teknik
- Kotlin
- Jetpack Compose
- Android Gradle Plugin 8.7.3
- Gradle 8.9
- Java 17
- compileSdk 35
