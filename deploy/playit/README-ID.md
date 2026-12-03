# Playit.gg untuk DG-Craft

Playit agent sebaiknya berjalan di host/node Pterodactyl (bukan di container Minecraft), agar bisa menjangkau port allocation yang dipublikasikan Docker ke host. Gunakan hanya installer resmi dari https://playit.gg/download atau dokumentasi resmi.

## Tunnel Java
1. Jalankan server Minecraft dan pastikan bisa diakses dari node pada port allocation yang dipilih.
2. Pasang dan jalankan Playit agent pada host/node.
3. Login/claim agent melalui tautan yang ditampilkan agent.
4. Di dashboard Playit, buat tunnel **Minecraft Java**.
5. Set local address ke `127.0.0.1` dan local port ke port TCP allocation Pterodactyl (contoh `25565`).
6. Simpan hostname:port publik yang diberikan Playit. Itulah alamat yang dibagikan ke pemain Java.

## Tunnel Bedrock (opsional)
Untuk pemain Bedrock, pasang Geyser-Spigot dan Floodgate versi yang kompatibel dengan Paper 1.21.4. Tambahkan allocation UDP untuk Geyser (default `19132/UDP`) pada server Pterodactyl.
Buat tunnel **Minecraft Bedrock** di Playit dan arahkan ke `127.0.0.1:19132` menggunakan UDP. Ikuti petunjuk konfigurasi yang ditampilkan dashboard Playit untuk tunnel yang dibuat. Jangan memilih NetherNet kecuali memang mengonfigurasi transport NetherNet eksperimental.

## Penting
- Java memakai TCP; Bedrock RakNet memakai UDP. Jangan membuat tunnel Bedrock sebagai TCP.
- Jika Pterodactyl node berada di VPS, Playit agent harus berjalan pada VPS/node yang sama atau memiliki rute jaringan ke allocation server.
- Jangan menaruh secret Playit di repository GitHub, file publik, screenshot, atau chat. Simpan di konfigurasi lokal/secret environment.
- Jangan mengaktifkan Proxy Protocol kecuali konfigurasi Paper/Geyser juga diatur sesuai panduan resmi Playit.
- Jika local port bukan 25565/19132, gunakan port allocation sebenarnya.
- Referensi: https://playit.gg/download dan https://playit.gg/support/
