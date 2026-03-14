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
