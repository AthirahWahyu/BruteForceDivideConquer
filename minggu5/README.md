# JOBSHEET 5

# PERCOBAAN 

## - Percobaan 1 : Menghitung Nilai Faktorial dengan Algoritma Brute Force dan Divide and Conquer

## - Percobaan 1 : Verifikasi Hasil Percobaan 

![Verifikasi1](./Verifikasi1.png)

_Pertanyaan:_

1.  Pada base line Algoritma Divide Conquer untuk melakukan pencarian nilai faktorial, jelaskan perbedaan bagian kode pada penggunaan if dan else!
2.  Apakah memungkinkan perulangan pada method faktorialBF() diubah selain menggunakan for? Buktikan!
3.  Jelaskan perbedaan antara fakto *= i; dan int fakto = n * faktorialDC(n-1); !
4.  Buat Kesimpulan tentang perbedaan cara kerja method faktorialBF()  dan faktorialDC()!

_Jawaban:_

1.  Penjelasan : 
    - if : kondisi dasar (base case) untuk menghentikan rekursi ketika n = 1
    - else : proses rekursif yang memecah masalah menjadi lebih kecil dengan menghitung n * faktorialDC(n-1) sampai mencapai base case
