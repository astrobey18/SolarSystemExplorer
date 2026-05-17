# ☀️ Solar System Explorer
### Güneş Sistemi Gezegen Bilgi Sistemi

Java Swing ile geliştirilmiş masaüstü gezegen bilgi uygulaması.  
NetBeans IDE kullanılarak geliştirilmiştir.

---

## 📁 Proje Yapısı

```
SolarSystemExplorer/
├── src/
│   └── solarsystemexplorer/
│       ├── MainMenuFrame.java    (Ana menü ekranı - JFrame #1)
│       └── PlanetDetailFrame.java (Gezegen detay ekranı - JFrame #2)
├── nbproject/                    (NetBeans proje dosyaları)
├── build.xml                     (Ant build dosyası)
├── manifest.mf
└── README.md
```

---

## 🚀 Nasıl Çalıştırılır?

### NetBeans ile:
1. NetBeans'te **File → Open Project** ile `SolarSystemExplorer` klasörünü açın
2. Projeye sağ tıklayıp **Run** seçin
3. Veya `MainMenuFrame.java` üzerine sağ tıklayıp **Run File** seçin

### Komut satırı ile:
```bash
cd SolarSystemExplorer
javac -encoding UTF-8 -d build/classes src/solarsystemexplorer/*.java
java -cp build/classes solarsystemexplorer.MainMenuFrame
```

---

## 🌍 Özellikler

- 8 gezegen için detaylı bilgi (uzaklık, sıcaklık, çap, uydu sayısı)
- Animasyonlu yıldız arka planı (titreme efekti)
- Her gezegen için özel renk temalı görsel
- Satürn için halka animasyonu
- **2 adet JFrame:** `MainMenuFrame` + `PlanetDetailFrame`
- Koyu uzay teması, gradient butonlar
- Hover efektleri ve interaktif butonlar

---

## 📸 Ekranlar

- **Ana Menü (JFrame #1):** 8 gezegen butonu, animasyonlu uzay arka planı, hakkında/çıkış butonları
- **Detay Ekranı (JFrame #2):** Gezegen görseli + 5 bilgi satırı + açıklama + geri dönüş butonu

---

## 🛠️ Geliştirme Ortamı

- **IDE:** NetBeans
- **Dil:** Java
- **Kütüphane:** Java Swing (javax.swing)
- **Uyumluluk:** Java SE 8+
- Harici kütüphane gerekmez.
