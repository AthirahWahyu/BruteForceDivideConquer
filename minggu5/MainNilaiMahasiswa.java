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
