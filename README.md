# Who Am I? - Animal Guessing Game
### Android - Jetpack Compose

**"Who Am I?"**, kullanıcıların hayvanları verilen ipuçlarına dayanarak tahmin etmeye çalıştığı, eğlenceli ve eğitici bir Android tahmin oyunudur. Modern Android geliştirme araçları olan **Kotlin** ve **Jetpack Compose** kullanılarak geliştirilmiştir.

---

## 🚀 Projenin Amacı
Bu uygulama, Jetpack Compose'un sunduğu modern **UI (Kullanıcı Arayüzü)** yeteneklerini, **state (durum)** yönetimini ve **animasyon** sistemlerini uygulamalı olarak göstermek amacıyla geliştirilmiştir.

---

## ✨ Öne Çıkan Özellikler

* **Dinamik İpucu Sistemi:** Her hayvan için 3 kademeli ipucu bulunur.
* **Zaman Yarışı:** Her soru için 20 saniyelik geri sayım sayacı.
* **Can Sistemi:** Yanlış cevaplarda azalan 3 adet kalp (❤️).
* **Gelişmiş Animasyonlar:**
    * Yanlış cevaplarda ekran **sarsılma (Shake)** efekti.
    * Süre azalırken **kalp atışı (Pulse)** efekti.
    * Sorular arası **yumuşak geçiş (Crossfade)**.
    * Doğru cevaplarda **kart büyüme** animasyonu.
* **Ses Efektleri:** Doğru, yanlış, oyun sonu ve galibiyet durumları için ses desteği.
* **Responsive Tasarım:** `LazyVerticalGrid` kullanılarak oluşturulan, her ekrana uyumlu görsel ızgarası.

---

## 🛠 Kullanılan Teknolojiler ve Kütüphaneler
Bu proje geliştirilirken aşağıdaki modern kütüphanelerden yararlanılmıştır:

* **Kotlin:** Modern ve güvenli programlama dili.
* **Jetpack Compose:** Bildirime dayalı (declarative) modern UI kütüphanesi.
    * **Material3:** En güncel tasarım standartları.
    * **Compose Animation:** `Animatable`, `infiniteTransition` ve `animateFloatAsState` ile akıcı görseller.
* **Coroutines:** Zamanlayıcı (Timer) ve geciktirme işlemleri için asenkron programlama.
* **MediaPlayer:** Oyun içi ses efektlerinin yönetimi.
* **State Management:** `remember`, `mutableStateOf` ve `derivedStateOf` ile performanslı durum yönetimi.

---

## 📁 Proje Yapısı
* `GameItem`: Hayvanın adını, resmini ve ipuçlarını tutan veri sınıfı.
* `WhoAmIGame`: Oyunun ana mantığının ve UI akışının yönetildiği ana bileşen.
* `ImageCard`: Hayvan resimlerini içeren ve animasyonlu etkileşim sunan bileşen.
* `OverlayScreen`: Oyun bittiğinde veya kazanıldığında çıkan bilgilendirme ekranı.

---

## 🎮 Nasıl Oynanır?
1. Uygulama başladığında size bir hayvan hakkında **ilk ipucu** verilir.
2. Ekrandaki 10 resim arasından doğru hayvanı seçmeye çalışın.
3. Zorlanırsanız **"Next Hint"** butonuna basarak yeni bir ipucu alabilirsiniz. *(Dikkat: Her ipucu süreyi veya şansınızı zorlaştırabilir!)*
4. **20 saniye** içinde doğru cevabı vermezseniz veya tüm canlarınız biterse oyun sona erer.
5. Tüm hayvanları doğru bildiğinizde şampiyon olursunuz!

---

## 📸 Ekran Görüntüleri
<img width="600" height="1326" alt="WhatsApp Image 2026-04-20 at 20 58 43" src="https://github.com/user-attachments/assets/f4542671-8e16-4974-afc3-c7eee4e1010d" />


