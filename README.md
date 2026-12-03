# Program Kasir Toko Sederhana

# Studi kasus
Studi kasus yang digunakan dalam program ini adalah pembuatan Program Kasir Toko Sederhana Berbasis Menu menggunakan bahasa pemrograman Java. Program ini dirancang untuk membantu proses transaksi penjualan, mulai dari memasukkan data barang, menghitung subtotal dan total belanja, menentukan diskon berdasarkan jumlah pembelian, hingga menghitung total pembayaran dan kembalian. Selain itu, program ini menyediakan fitur pembagian tagihan untuk beberapa orang, pengecekan diskon, serta informasi mengenai program. Dalam penerapannya, digunakan konsep algoritma pemrograman seperti input dan output, variabel, percabangan, perulangan, array, serta fungsi untuk menjalankan setiap fitur yang tersedia.

# Latar Belakang
Transaksi jual beli di toko kecil setiap hari melibatkan perhitungan yang sama, yaitu menjumlahkan harga barang, menentukan apakah pembeli berhak mendapat diskon, menghitung total yang harus dibayar, lalu menghitung uang kembalian. Jika semua itu dilakukan secara manual atau dengan kalkulator, kesalahan mudah terjadi, terutama ketika jenis barang yang dibeli banyak dan aturan diskon berlaku bertingkat sesuai besar total belanja. Selain pembayaran individu, pembayaran bersama atau patungan juga sering terjadi, misalnya ketika sekelompok orang makan bersama dan tagihan harus dibagi rata. Hasil pembagian tidak selalu bulat sehingga menyisakan beberapa rupiah yang harus ditangani dengan jelas agar tidak menimbulkan selisih. Di samping itu, pembeli sering ingin mengetahui lebih dahulu berapa diskon yang akan diperoleh dan berapa tambahan belanja yang diperlukan untuk mencapai tingkat diskon berikutnya.

Berdasarkan kebutuhan tersebut, dibuatlah program kasir toko sederhana berbasis menu dalam bahasa Java yang berjalan pada console. Program ini mengotomatiskan perhitungan belanja, diskon, kembalian, dan pembagian tagihan, serta dilengkapi validasi input supaya tidak berhenti ketika pengguna salah memasukkan data, misalnya mengetik huruf pada kolom angka, memasukkan nilai negatif, atau membagi tagihan dengan nol orang. Dari sisi pembelajaran, pembuatan program ini menjadi sarana menerapkan konsep dasar Algoritma Pemrograman pada kasus yang nyata dan dekat dengan kehidupan sehari-hari. Konsep yang diterapkan meliputi percabangan, perulangan, array, fungsi, serta penanganan kesalahan. Dengan menyusunnya dalam bentuk menu dan fungsi-fungsi yang terpisah, program menjadi lebih terstruktur, mudah dibaca, dan mudah dikembangkan.


# Algoritma Program Utama
1. Mulai.
2. Inisialisasi variabel pilihan dengan nilai 0.
3. Tampilkan menu utama yang terdiri dari:
   - Menu 1: Hitung belanja.
   - Menu 2: Bagi tagihan.
   - Menu 3: Cek diskon.
   - Menu 4: Informasi program.
   - Menu 5: Keluar.
4. Masukkan pilihan menu.
5. Periksa pilihan yang dimasukkan.
6. Jika pilihan 1, jalankan proses hitung belanja dan tampilkan output hitung belanja.
7. Jika pilihan 2, jalankan proses bagi tagihan dan tampilkan output tagihan.
8. Jika pilihan 3, jalankan proses cek diskon dan tampilkan output cek diskon.
9. Jika pilihan 4, tampilkan informasi program.
10. Jika pilihan 5, tampilkan pesan program selesai.
11. Jika pilihan tidak sesuai, tampilkan pesan kesalahan.
12. Jika pilihan bukan 5, kembali ke menu utama.
13. Jika pilihan 5, program berakhir.

# Flowchart Prorgram Utama
<img width="873" height="991" alt="image" src="https://github.com/user-attachments/assets/90d285ff-8de1-4e5a-9fbb-2fccce15477c" />

# Algoritma Menu Hitung Belanja
1. Mulai.
2. Masukkan jumlah jenis barang antara 1 sampai 10.
3. Siapkan variabel nama, harga, jumlah, dan subtotal barang.
4. Masukkan nama barang.
5. Masukkan harga satuan barang.
6. Masukkan jumlah barang antara 1 sampai 100.
7. Hitung subtotal setiap barang dengan rumus: Subtotal = harga x jumlah
8. Ulangi proses input sampai seluruh barang selesai dimasukkan.
9. Hitung total seluruh subtotal barang.
10. Tentukan barang dengan subtotal terbesar.
11. Tentukan persentase diskon berdasarkan total belanja:
    - Total minimal Rp500.000 mendapat diskon 10%.
    - Total minimal Rp200.000 mendapat diskon 5%.
    - Total minimal Rp100.000 mendapat diskon 2%.
    - Selain itu tidak mendapat diskon.
12. Hitung nominal diskon.
13. Hitung total pembayaran setelah diskon.
14. Tampilkan struk belanja.
15. Masukkan jumlah uang yang dibayarkan.
16. Jika uang kurang dari total pembayaran, tampilkan kekurangan uang dan ulangi input.
17. Jika uang mencukupi, hitung kembalian.
18. Tampilkan jumlah kembalian dan pesan terima kasih.
19. Selesai.

# Flowchart menu hitung belanja
<img width="640" height="2249" alt="image" src="https://github.com/user-attachments/assets/b76a137f-471d-4c19-bbf8-f61ec5621d66" />

# Algoritma Menu Bagi Tagihan
1. Mulai.
2. Masukkan total tagihan.
3. Masukkan jumlah orang yang akan membayar.
4. Periksa jumlah orang.
5. Jika jumlah orang sama dengan 0, tampilkan pesan kesalahan dan batalkan perhitungan.
6. Jika jumlah orang lebih dari 0, bulatkan total tagihan menjadi bilangan bulat.
7. Hitung pembayaran setiap orang menggunakan pembagian.
8. Hitung sisa pembayaran menggunakan operasi modulo.
9. Tampilkan total tagihan, jumlah orang, pembayaran per orang, dan sisa pembayaran.
10. Jika terdapat sisa pembayaran, tampilkan keterangan bahwa sisa dapat dibayar salah satu orang.
11. Jika tidak terdapat sisa pembayaran, tampilkan keterangan bahwa tagihan terbagi rata.
12. Selesai.

# Flowchart menu bagi tagihan
<img width="697" height="1636" alt="image" src="https://github.com/user-attachments/assets/f2a4b646-f1a9-4a51-a0dc-39f409a342bf" />

# Algoritma Menu Cek Diskon
1. Mulai.
2. Masukkan total belanja.
3. Periksa total belanja.
4. Jika total minimal Rp500.000, berikan diskon 10%.
5. Jika tidak, periksa apakah total minimal Rp200.000.
6. Jika ya, berikan diskon 5%.
7. Jika tidak, periksa apakah total minimal Rp100.000.
8. Jika ya, berikan diskon 2%.
9. Jika tidak, berikan diskon 0%.
10. Hitung nominal diskon.
11. Hitung total pembayaran setelah diskon.
12. Tampilkan persentase diskon, nominal diskon, dan total pembayaran.
13. Tampilkan informasi tambahan belanja untuk mencapai tingkat diskon berikutnya atau informasi bahwa diskon tertinggi sudah diperoleh.
14. Selesai.

# Flowchart menu cek diskon
<img width="664" height="1636" alt="image" src="https://github.com/user-attachments/assets/8271ee27-85f2-4e94-96dc-659919967686" />

# Algoritma Menu Informasi Program
1. Mulai.
2. Tampilkan judul program kasir.
3. Tampilkan bahasa pemrograman yang digunakan.
4. Tampilkan ketentuan persentase diskon.
5. Tampilkan batas jumlah jenis barang dan jumlah barang.
6. Tampilkan batas jumlah orang untuk pembagian tagihan.
7. Tampilkan catatan penggunaan format harga.
8. Selesai.

# Flowchart menu informasi program
<img width="191" height="1417" alt="image" src="https://github.com/user-attachments/assets/973e4678-cd2b-4f06-89b0-b671591b5ae4" />
