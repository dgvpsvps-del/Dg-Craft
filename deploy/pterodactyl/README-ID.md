# Deploy DG-Craft di Pterodactyl

## Profil yang dipakai repo ini
- Minecraft Java: Paper 1.21.4
- Java runtime: Java 21
- Plugin: DG-Craft 1.0.0 (dibangun oleh GitHub Actions)
- World plugin: `openworld`
- Port Java default: TCP 25565
- Port Geyser Bedrock default: UDP 19132 (opsional)

> Paket ini bukan server Minecraft lengkap yang berisi file server Paper dan world siap unduh. Paper harus dipasang melalui Egg Pterodactyl, lalu plugin JAR dibangun dari source repo ini.

## Buat server
1. Di Pterodactyl, buat server baru memakai Egg Paper yang mendukung Java 21.
2. Set startup jar ke `server.jar` (ikuti nama file yang dipakai Egg).
3. Alokasikan minimal 3-4 GB RAM untuk uji awal komunitas kecil; sesuaikan dengan kapasitas node dan jumlah pemain.
4. Tambahkan allocation TCP 25565. Jangan menganggap port allocation otomatis tersedia; pastikan port benar-benar ditambahkan di node.
5. Upload Paper 1.21.4 ke root server sesuai petunjuk Egg.
6. Start sekali untuk membuat file EULA, baca EULA resmi, lalu setujui hanya jika kamu menerima ketentuannya.
7. Stop server, upload JAR DG-Craft dari artifact GitHub Actions ke `plugins/DG-Craft-1.0.0.jar`.
8. Upload `deploy/pterodactyl/server.properties` ke root sebagai `server.properties`.
9. Start lagi. Plugin membuat/memuat dunia `openworld`.

## Build plugin
1. Buka tab Actions di GitHub.
2. Jalankan workflow **Build DG Craft** atau push perubahan ke main.
3. Unduh artifact bernama `DG-Craft-Pterodactyl` atau `DG-Craft-1.0.0` dari workflow run.
4. Ambil `DG-Craft-1.0.0.jar` dari folder `plugin/` di ZIP deploy.

## Jadikan owner
Di console Pterodactyl (bukan chat pemain), jalankan:
```
admin NatStore123
op NatStore123
```
Perintah `admin` memberi akses admin DG-Craft; `op` memberi operator Minecraft. Berikan OP hanya kepada akun owner yang benar.

## Catatan fitur
Yang sudah ada di plugin saat ini: world openworld, perintah /dg dan /coins, HUD action-bar, koin dari mining ore tertentu dan membunuh hostile mob, serta perintah admin console.
Land claim, GUI shop/medali, achievement lengkap, dan panel web belum termasuk implementasi plugin saat ini. Jangan mengiklankan fitur yang belum ada.

## Backup
Stop server dengan normal sebelum backup manual. Backup minimal folder `openworld/`, `plugins/`, `server.properties`, dan konfigurasi server. Simpan salinan di luar node.
