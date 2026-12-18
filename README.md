Nama: Lutfi Khoifafatuzahro

NIM: 25183207042

cara menjalankan program:
Cara Menjalankan
Menggunakan Apache NetBeans
Persyaratan: Apache NetBeans IDE dan JDK (Java Development Kit) sudah terpasang. 
1. Unduh repository ini (Code > Download ZIP) lalu ekstrak, atau lakukan git clone.
Buka Apache NetBeans.
2. Pilih menu File > Open Project...
3. Pilih folder project Mainclass_13 (folder yang memiliki ikon project NetBeans), lalu klik Open Project.
4. Pada panel Projects di sisi kiri, pastikan project Mainclass_13 muncul. Buka Source Packages > mainclass_13 untuk melihat file Kendaraan.java, Mobil.java, Motor.java, dan Mainclass_13.java.
5. Klik kanan project Mainclass_13, lalu pilih Run (atau tekan F6).
7. Hasil program tampil pada jendela Output di bagian bawah NetBeans.
   
screenshot output:

<img width="313" height="95" alt="Screenshot 2026-12-18 094824" src="https://github.com/user-attachments/assets/d1e8afd4-9717-4865-bc77-c65a966f5055" />

1. Apa fungsi interface Pembayaran pada program ini?
 
Interface  Pembayaran  berfungsi sebagai kontrak perjanjian atau kerangka aturan. Yang  mewajibkan setiap class yang mengimplementasikannya untuk memiliki method  bayar() . Dengan begitu, class  Tunai  dan  EWallet  memiliki struktur method yang sama, meskipun isi aturannya berbeda.
 
2. Apa yang terjadi jika class Tunai tidak membuat method bayar?
 
Program akan gagal dikompilasi. Karena class  Tunai  mengimplementasikan interface  Pembayaran , ia wajib mengimplementasikan semua method yang ada di dalam interface tersebut. Jika method  bayar()  tidak dibuat, muncul pesan error dan program tidak bisa berjalan seperti gambar dibawah:

<img width="537" height="121" alt="Screenshot 2026-12-18 140243" src="https://github.com/user-attachments/assets/b2200e9e-6813-46e7-be84-190b2af74c9d" />

