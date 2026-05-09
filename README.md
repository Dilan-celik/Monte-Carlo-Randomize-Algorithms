# Monte-Carlo Algoritması: Rastgeleleştirilmiş Veri Analizi

## 1. Proje Özeti
Bu proje, büyük veri setleri içerisinde belirli koşulları sağlayan elemanların tespiti için **Monte Carlo** yaklaşımını uygulamaktadır. Monte Carlo algoritmaları, deterministik bir çözüm yerine sınırlı iterasyonlarla olasılıksal bir doğruluk sunar. Bu çalışma, iterasyon sayısı ile hata payı arasındaki ilişkiyi deneysel olarak kanıtlamayı amaçlar.

## 2. Problem Tanımı ve Parametreler
* **Algoritma Tipi:** Monte Carlo (Olasılıksal Yaklaşım)
* **Veri Hacmi (n):** 10^6 (Öğrenci numarasına göre belirlenen ölçek)
* **Koşul:** `arr[i] % 7 == 0` (Dizideki 7'nin katı olan elemanların tespiti)
* **Seed:** `ÖĞRENCİ_NUMARAN` (Rastgele sayı üreticisinin tekrarlanabilirliği için kullanılmıştır.)

## 3. Teorik Analiz (Monte Carlo)
Monte Carlo algoritmalarında doğruluk, yapılan iterasyon (k) sayısına bağlıdır.
* **Hata Payı Formülü:** $P(error) = (1 - p)^k$
  * Burada $p$, bir elemanın koşulu sağlama olasılığını temsil eder.
* **Beklenti:** k iterasyon sayısı arttıkça, $P(error)$ değerinin üstel (exponential) olarak azaldığı ve sonucun hedef değere yakınsadığı teorik olarak hesaplanmıştır.

## 4. Deneysel Metodoloji
Algoritmanın başarısını ve performansını ölçmek için:
1. **İstatistiksel Tekrar:** Algoritma 100 kez farklı seed/iterasyon değerleriyle çalıştırılmıştır.
2. **Performans Ölçümü:** Her iterasyonun çalışma süresi (ms cinsinden) kaydedilmiş, bu verilerin aritmetik ortalaması ve standart sapması alınmıştır.
3. **Doğrulama:** Elde edilen deneysel hata oranları, yukarıdaki $P(error)$ formülü ile elde edilen teorik sonuçlarla karşılaştırılmıştır.

## 5. Analiz ve Gözlemler
* **Zaman Karmaşıklığı:** Monte Carlo yönteminin, deterministik bir arama algoritmasına göre büyük verilerde sunduğu zaman tasarrufu analiz edilmiştir.
* **Rastgeleliğin Etkisi:** Rastgele seçimin, en kötü durum senaryolarındaki (worst-case) çalışma süresi üzerindeki stabiliteye etkisi (standart sapma analizi ile) değerlendirilmiştir.

## 6. Proje Yapısı
```text
/src
  ├── Main.java          # Monte Carlo döngüsü ve ana mantık
  ├── Calculator.java    # Olasılık ve hata payı hesaplama birimi
/data
  ├── analysis.csv       # 100 çalıştırmalık test sonuçları
