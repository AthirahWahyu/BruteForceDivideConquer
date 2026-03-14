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

## - Percobaan 2 : Menghitung Hasil Pangkat dengan Algoritma Brute Force dan Divide and Conquer 

## - Percobaan 2 : Verifikasi Hasil Percobaan 

![Verifikasi2](./Verifikasi2.png)

_Pertanyaan:_

1.  Jelaskan mengenai perbedaan 2 method yang dibuat yaitu pangkatBF() dan pangkatDC()!
2.	Apakah tahap combine sudah termasuk dalam kode tersebut?Tunjukkan!
3.	Pada method pangkatBF()terdapat parameter untuk melewatkan nilai yang akan dipangkatkan dan pangkat berapa, padahal di sisi lain di class Pangkat telah ada atribut nilai dan pangkat, apakah menurut Anda method tersebut tetap relevan untuk memiliki parameter? Apakah bisa jika method tersebut dibuat dengan tanpa parameter? Jika bisa, seperti apa method pangkatBF() yang tanpa parameter?
4.	Tarik tentang cara kerja method pangkatBF() dan pangkatDC()!

_Jawaban:_

1.  Method pangkatBF() menghitung pangkat menggunakan perulangan (iteratif) dengan mengalikan basis berulang kali, sedangkan pangkatDC() menghitung pangkat menggunakan rekursi dengan metode Divide and Conquer yang memecah perhitungan menjadi bagian yang lebih kecil sehingga lebih efisien.
2.  Ya termasuk, tahap combine sudah termasuk dalam kode tersebut, khususnya pada method pangkatDC(). Tahap combine pada kode pangkatDC() terdapat pada bagian perkalian hasil pemanggilan rekursif, yaitu saat hasil pangkatDC(a, n/2) digabungkan (dikalikan) untuk menghasilkan nilai pangkat yang benar.
3.  Method pangkatBF() bisa dibuat tanpa parameter karena nilai yang dibutuhkan sudah tersedia dalam atribut class Pangkat, sehingga method dapat langsung menggunakan nilai dan pangkat untuk menghitung hasil perpangkatan.

    - Method pangkatBF() tanpa parameter : 
    ```java 
        int pangkatBF(){
            int hasil = 1;
            for(int i = 0; i < pangkat; i++){
                hasil = hasil * nilai;
            }
            return hasil;
        }
    ```

    Penjelasan :
    - Method tidak lagi menerima parameter a dan n
    - Variabel nilai digunakan sebagai basis
    - Variabel pangkat digunakan sebagai jumlah perulangan
    - Perulangan akan mengalikan nilai sebanyak pangkat kali untuk mendapatkan hasil perpangkatan.

    Jadi, method ini langsung menggunakan atribut yang sudah ada pada class Pangkat untuk menghitung nilai pangkat tanpa perlu menerima parameter lagi.
4.  - Method pangkatBF() menghitung nilai perpangkatan menggunakan perulangan (iterasi). Basis akan dikalikan secara berulang sebanyak nilai pangkat menggunakan perulangan for sampai jumlah perulangan terpenuhi. Cara ini sederhana tetapi jumlah operasi perkaliannya bertambah sesuai besar nilai pangkat.
    - Sedangkan method pangkatDC() menggunakan algoritma Divide and Conquer (rekursi). Method ini memecah perhitungan pangkat menjadi masalah yang lebih kecil dengan memanggil method yang sama menggunakan n/2, kemudian hasilnya digabungkan kembali unutuk mendapatkan hasil akhir. Cara ini lebih efisien karena jumlah perhitungannya lebih sedikit dibandingkan metode perulangan.

    Jadi, perbedaan utama keduannya adalah pangkatBF() menggunakan iterasi (Brute Force) sedangkan pangkatDC() menggunakan rekursi dengan pendekatan Divide and Conquer.

## - Percobaan 3 : Menghitung Sum Array dengan Algoritma Brute Force dan Divide and Conquer 

## - Percobaan 3 : Verifikasi Hasil Percobaan 

![Verifikasi3](./Verifikasi3.png)

_Pertanyaan:_

1.  Kenapa dibutuhkan variable mid pada method TotalDC()?
2.	Untuk apakah statement di bawah ini dilakukan dalam TotalDC()?
    ```java
        double lsum = totalDC(arr,l, mid);
        double rsum = totalDC(arr, mid+1, r);
    ```
3.	Kenapa diperlukan penjumlahan hasil lsum dan rsum seperti di bawah ini?
    ```java
        return lsum+rsum;
    ```
4.	Apakah base case dari totalDC()?
5.	Tarik Kesimpulan tentang cara kerja totalDC()

_Jawaban:_

1.  Variabel mid digunakan untuk menentukan titik tengah array agar data dapat dibagi menjadi dua bagian (kiri dan kanan) dalam proses Divide and Conquer, sehingga perhitungan total dapat dilakukan secara rekursif dan bagian yang lebih kecil.
2.  Kedua statement tersebut berfungsi untuk menghitung total nilai pada bagian kiri dan kanan array secara rekursif, sesuai dengan konsep Divide and Conquer, kemudian hasilnya digabungkan untuk mendapatkan total keseluruhan.
    - Penjelasan : 
    1.  double lsum = totalDC(arr, l, mid);
    Statement ini digunakan untuk menghitung total nilai pada bagian kiri array, yaitu dari indeks 1 sampai mid. Method totalDC() dipanggil kembali untuk memproses bagian tersebut hingga mencapai kondisi dasar.
    2.  double rsum = totalDC(arr, mid+1, r);
    Statement ini digunakan untuk menghihtung total nilai pada bagian kanan array, yaitu dari indeks mid+1 sampai r. Sama seperti sebelumnya, method dipanggil kembali secara rekursif sampai tersisa satu elemen.

    Setelah kedua bagian tersebut dihitung, hasilnya akan digabungkan (combine) dengan cara dijumlahkan : 
    ```java 
        return lsum + rsum;
    ```
3.  Penjumlahan lsum + rsum dilakukan untuk menggabungkan hasil perhitungan dari submasalah kiri dan kanan, sehingga diperoleh total keuntungan seluruh elemen array sesuai dengan konsep combine dalam algoritma Divide and Conquer.
4.  Ya, ada. Base case dari method totalDC() adalah saat l == r. Base case pada method totalDC() adalah l == r, yang menandakan bahwa proses pembagian array sudah mencapai satu elemen sehingga nilai tersebut langsung dikembalikan tanpa rekursi lagi.
5.  Method totalDC() bekerja menggunakan algoritma Divide and Conquer, yaitu dengan membagi array menjadi dua bagian sampai mencapai kondisi dasar (base case) ketika hanya tersisa satu elemen (l == r). Setiap bagian array kemudian dihitung jumlahnya secara rekursif untuk bagian kiri dan kanan. Setelah itu, hasil dari kedua bagian tersebut digabungkan dengan cara dijumlahkan sehingga diperoleh total seluruh elemen dalam array. Dengan cara ini, perhitungan total dilakukan dengan membagi masalah menjadi bagian yang lebih kecil lalu menggabungkan hasilnya kembali.

# Latihan Praktikum

1.  - Code pada class Mahasiswa :
    ```java
        package minggu5;

        public class Mahasiswa {
            String nama;
            String nim;
            int tahunMasuk;
            int uts;
            int uas;

            Mahasiswa(String nama, String nim, int tahunMasuk, int uts, int uas){
                this.nama = nama;
                this.nim = nim;
                this.tahunMasuk = tahunMasuk;
                this.uts = uts;
                this.uas = uas;
            }
            
        }
    ```
    - Code pada class NilaiMahasiswa :
    ```java
        package minggu5;

        public class NilaiMahasiswa {

            // Divide and Conquer mencari nilai UTS tertinggi
            int maxUTS(int arr[], int l, int r){
                if (l == r) {
                    return arr[l];
                }
                int mid = (l + r) / 2;
                int lmax = maxUTS(arr, l, mid);
                int rmax = maxUTS(arr, mid+1, r);

                return (lmax > rmax) ? lmax : rmax;
            }

            // Divide and Conquer mencari nilai UTS terendah
            int minUTS(int arr[], int l, int r){
                if (l == r) {
                    return arr[l];
                }
                int mid = (l + r) / 2;
                int lmin = minUTS(arr, l, mid);
                int rmin = minUTS(arr, mid+1, r);

                return (lmin < rmin) ? lmin : rmin;
            }

            // Brute Force menghitung rata-rata nilai UAS
            double rataUAS(int arr[]){
                int total = 0;

                for(int i = 0; i < arr.length; i++){
                    total += arr[i];
                }
                return (double) total / arr.length;
            }
        }
    ```
    - Code pada class MainNilaiMahasiswa :
    ```java 
        package minggu5;

        public class MainNilaiMahasiswa {
            public static void main(String[] args) {
                
                Mahasiswa[] mhs = {
                    new Mahasiswa("Ahmad", "220101001", 2022, 78, 82),
                    new Mahasiswa("Budi", "220101002", 2022, 85, 88),
                    new Mahasiswa("Cindy", "220101003", 2021, 90, 87),
                    new Mahasiswa("Dian", "220101004", 2021, 76, 79),
                    new Mahasiswa("Eko", "220101005", 2023, 92, 95),
                    new Mahasiswa("Fajar", "220101006", 2020, 88, 85),
                    new Mahasiswa("Gina", "220101007", 2023, 80, 83),
                    new Mahasiswa("Hadi", "220101008", 2020, 82, 84)
                };

                int uts[] = new int[mhs.length];
                int uas[] = new int[mhs.length];

                for(int i = 0; i < mhs.length; i++){
                    uts[i] = mhs[i].uts;
                    uas[i] = mhs[i].uas;
                }

                NilaiMahasiswa nm = new NilaiMahasiswa();

                int maxUTS = nm.maxUTS(uts, 0, uts.length-1);
                int minUTS = nm.minUTS(uts, 0, uts.length-1);
                double rataUAS = nm.rataUAS(uas);

                System.out.println("Nilai UTS Tertinggi (DC): " + maxUTS);
                System.out.println("Nilai UTS Terendah (DC): " + minUTS);
                System.out.println("Rata-rata Nilai UAS (BF): " + rataUAS);
            }
            
        }
    ```

    Output : 

    ![OutputLatihan](./OutputLatihan.png)



