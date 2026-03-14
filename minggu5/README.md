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
2.  Perulangan pada method faktorialBF() dapat diubah dari for menjadi while, dan hasil perhitungan faktorial yang diperoleh tetap sama.

    Code pada class Faktorial : 
    ```java
        package minggu5;
        public class Faktorial {

            int faktorialBF(int n){
                int faktor = 1;
                int i = 1;

                while (i <= n) {
                    faktor = faktor * i;
                    i++;
                }
                return faktor;
            }
            
            int faktorialDC(int n){
                if (n == 1) {
                    return 1;
                } else {
                    int faktor = n * faktorialDC(n-1);
                    return faktor;
                }
            }  
        }
    ```
3.  Penjelasan : 
    - Faktor *= i; digunakan pada perulangan (iteratif) untuk menghitung faktorial secara bertahap.
    - int faktor = n * faktorialDC(n-1); digunakan pada rekursi (Divide and Conquer) dengan memanggil method yang sama hingga mencapai kondisi dasar.
4.  Method faktorialBF() dan faktorialDC() memiliki tujuan yang sama yaitu menghitung nilai faktorial, tetapi cara kerjanya berbeda. Method faktorialBF() menggunakan perulangan (iterasi) seperti for atau while untuk mengalikan angka secara bertahap dari 1 sampai n. Sedangkan mathod faktorialDC() menggunakan rekursi (Divide dan Conquer), yaitu method memaggil dirinya sendiri dengan nilai yang lebih kecil (n-1) hingga mencapai kondisi dasar (n = 1). Jadi, perbedaan utamanya terletak pada cara proses perhitungannya, yaitu iterasi pada BF dan rekursi pada DC.
