import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class CollectionsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Collections
         */

        // ===== PERBEDAAN ARRAY VS ARRAYLIST =====
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");
        int[] arr = new int[3]; // ukuran tetap
        arr[0] = 1; arr[1] = 2; arr[2] = 3;

        ArrayList<Integer> arrList = new ArrayList<>();
        arrList.add(1);
        arrList.add(2);
        arrList.add(3);
        arrList.add(4);
        arrList.add(5);

        System.out.println("Array length: " + arr.length);
        System.out.println("ArrayList size: " + arrList.size());
        // Perbedaan: Array fixed size, ArrayList dinamis

        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ===");
        ArrayList rawList = new ArrayList(); // raw type
        rawList.add("String");
        rawList.add(123);
        rawList.add(45.6);

        ArrayList<String> strList = new ArrayList<>();
        strList.add("Satu");
        strList.add("Dua");
        // strList.add(123); // error karena type safety

        ArrayList<Double> dblList = new ArrayList<>();
        dblList.add(3.14);
        dblList.add(2.71);

        System.out.println("RawList: " + rawList);
        System.out.println("String List: " + strList);
        System.out.println("Double List: " + dblList);

        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");
        ArrayList<String> daftarMahasiswa = new ArrayList<>();
        daftarMahasiswa.add("Alice");
        daftarMahasiswa.add("Bob");
        daftarMahasiswa.add("Charlie");
        daftarMahasiswa.add("Diana");
        daftarMahasiswa.add("Eva");
        daftarMahasiswa.add(2, "Frank");

        System.out.println("Daftar mahasiswa: " + daftarMahasiswa);

        // Read
        System.out.println("Pertama: " + daftarMahasiswa.get(0));
        System.out.println("Terakhir: " + daftarMahasiswa.get(daftarMahasiswa.size()-1));
        System.out.println("Contains 'Charlie'? " + daftarMahasiswa.contains("Charlie"));
        System.out.println("Index 'Diana': " + daftarMahasiswa.indexOf("Diana"));
        System.out.println("Size: " + daftarMahasiswa.size());

        // Update
        daftarMahasiswa.set(1, "Bobby");
        System.out.println("Update index 1 -> " + daftarMahasiswa);

        // Delete
        daftarMahasiswa.remove(0);
        daftarMahasiswa.remove("Eva");
        System.out.println("Setelah remove: " + daftarMahasiswa);
        daftarMahasiswa.clear();
        System.out.println("Clear all. Empty? " + daftarMahasiswa.isEmpty());

        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ===");
        ArrayList<Integer> angka = new ArrayList<>();
        Collections.addAll(angka, 10, 20, 30, 40, 50);

        System.out.println("For loop:");
        for (int i = 0; i < angka.size(); i++) {
            System.out.print(angka.get(i) + " ");
        }
        System.out.println();

        System.out.println("For-each:");
        for (int x : angka) {
            System.out.print(x + " ");
        }
        System.out.println();

        System.out.println("While loop:");
        int i = 0;
        while (i < angka.size()) {
            System.out.print(angka.get(i) + " ");
            i++;
        }
        System.out.println();

        System.out.println("Iterator:");
        Iterator<Integer> it = angka.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();
        dataMahasiswa.add(new String[]{"Alice", "123", "Informatika"});
        dataMahasiswa.add(new String[]{"Bob", "124", "Sistem Informasi"});
        dataMahasiswa.add(new String[]{"Charlie", "125", "Teknik Komputer"});

        System.out.printf("%-10s %-10s %-20s\n", "Nama", "NIM", "Jurusan");
        for (String[] mhs : dataMahasiswa) {
            System.out.printf("%-10s %-10s %-20s\n", mhs[0], mhs[1], mhs[2]);
        }

        // ===== UTILITY METHODS COLLECTIONS =====
        System.out.println("\n=== UTILITY METHODS COLLECTIONS ===");
        ArrayList<Integer> numbers = new ArrayList<>();
        Collections.addAll(numbers, 64, 34, 25, 12, 22, 11, 90);

        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);

        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);

        Collections.shuffle(numbers);
        System.out.println("Shuffled: " + numbers);

        System.out.println("Max: " + Collections.max(numbers));
        System.out.println("Min: " + Collections.min(numbers));
        System.out.println("Frequency of 22: " + Collections.frequency(numbers, 22));

        // ===== SEARCHING DAN SORTING =====
        System.out.println("\n=== SEARCHING DAN SORTING ===");
        ArrayList<String> buah = new ArrayList<>();
        Collections.addAll(buah, "Apel", "Jeruk", "Mangga", "Pisang", "Anggur");

        Collections.sort(buah);
        System.out.println("Sorted: " + buah);

        int idx = Collections.binarySearch(buah, "Mangga");
        System.out.println("Binary search Mangga: index " + idx);

        int idxLinear = linearSearch(buah, "Jeruk");
        System.out.println("Linear search Jeruk: index " + idxLinear);

        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ===");
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();
        for (int r = 0; r < 3; r++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int c = 0; c < r + 2; c++) {
                row.add((r+1) * (c+1));
            }
            matrix2D.add(row);
        }
        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");
        ArrayList<String[]> daftarBuku = new ArrayList<>();
        daftarBuku.add(new String[]{"Buku A", "Penulis A", "2020", "tersedia"});
        daftarBuku.add(new String[]{"Buku B", "Penulis B", "2019", "tersedia"});
        daftarBuku.add(new String[]{"Buku C", "Penulis C", "2021", "tersedia"});
        daftarBuku.add(new String[]{"Buku D", "Penulis D", "2022", "tersedia"});
        daftarBuku.add(new String[]{"Buku E", "Penulis E", "2018", "tersedia"});

        pinjamBuku(daftarBuku, "Buku C");
        kembalikanBuku(daftarBuku, "Buku C");

        String[] cari = cariBuku(daftarBuku, "Buku D");
        if (cari != null) {
            System.out.println("Ketemu: " + cari[0] + " - " + cari[3]);
        }

        System.out.println("Buku tersedia:");
        for (String[] b : daftarBuku) {
            if (b[3].equals("tersedia")) {
                System.out.println(b[0] + " (" + b[3] + ")");
            }
        }

        // Latihan 13 (contoh singkat): Sistem nilai dinamis
        ArrayList<Integer> nilai = new ArrayList<>();
        Collections.addAll(nilai, 80, 90, 70, 85);
        System.out.println("Rata-rata nilai: " + hitungRataRata(nilai));
    }

    // ===== HELPER METHODS =====
    public static void printArrayList(ArrayList<?> list, String title) {
        System.out.println(title + ": " + list);
    }

    public static int linearSearch(ArrayList<String> list, String target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) return i;
        }
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        for (ArrayList<Integer> row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku) {
            if (b[0].equals(judul) && b[3].equals("tersedia")) {
                b[3] = "dipinjam";
                return true;
            }
        }
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku) {
            if (b[0].equals(judul) && b[3].equals("dipinjam")) {
                b[3] = "tersedia";
                return true;
            }
        }
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku) {
            if (b[0].equals(judul)) return b;
        }
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        int sum = 0;
        for (int v : values) sum += v;
        return (double) sum / values.size();
    }
}

