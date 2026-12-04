# Cozy Tavern Master (`cozytavernmaster`)

Minecraft **1.21.1** | **NeoForge 21.1.128** | **Java 21** | **ModDevGradle 2.0**

## GitHub Üzerinden Otomatik `.jar` Alma
1. Bu ZIP arşivini çıkarıp içeriğini yeni bir GitHub deposuna yükleyin (`main` dalına).
2. GitHub deponuzda **Actions** sekmesine tıklayın; **Build Cozy Tavern Master (.jar)** iş akışı otomatik olarak çalışacaktır (veya **Run workflow** düğmesiyle elle tetikleyebilirsiniz).
3. Derleme tamamlandığında sayfanın altındaki **Artifacts** bölümünden `cozytavernmaster-neoforge-1.21.1-jar` paketini indirip `.jar` dosyasını Minecraft `mods/` klasörüne atabilirsiniz.
4. Yerel bilgisayarda derlemek için Java 21 ve Gradle 8.11+ ile `gradle build` çalıştırmanız yeterlidir.

## Blockbench Modelleri ve Dokular
- Tüm 16x16 eşya dokuları `src/main/resources/assets/cozytavernmaster/textures/item/` altındadır.
- `wooden_tankard` için 3D Minecraft modeli (`models/item/wooden_tankard.json`) ve doğrudan Blockbench'te açılıp düzenlenebilecek kaynak dosyası (`blockbench/wooden_tankard.bbmodel`) projeye dahildir.
