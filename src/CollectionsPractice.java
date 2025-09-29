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

        // Array biasa (ukuran tetap)
        int[] arr = new int[3];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        System.out.println("Array panjang tetap: " + arr.length);

        // ArrayList dinamis
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            list.add(i);
        }
        System.out.println("ArrayList dinamis, size: " + list.size());

        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ===");

        ArrayList rawList = new ArrayList(); // tanpa generics
        rawList.add("Teks");
        rawList.add(123);
        rawList.add(3.14);

        ArrayList<String> strList = new ArrayList<>();
        strList.add("Alice");
        strList.add("Bob");

        ArrayList<Double> dblList = new ArrayList<>();
        dblList.add(10.5);
        dblList.add(20.75);

        System.out.println("Raw List: " + rawList);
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

        System.out.println("Daftar: " + daftarMahasiswa);
        System.out.println("Mahasiswa pertama: " + daftarMahasiswa.get(0));
        System.out.println("Mahasiswa terakhir: " + daftarMahasiswa.get(daftarMahasiswa.size() - 1));
        System.out.println("Ada Bob? " + daftarMahasiswa.contains("Bob"));
        System.out.println("Index Charlie: " + daftarMahasiswa.indexOf("Charlie"));
        System.out.println("Size: " + daftarMahasiswa.size());

        daftarMahasiswa.set(1, "Bobby");
        System.out.println("Update daftar: " + daftarMahasiswa);

        daftarMahasiswa.remove(0);
        daftarMahasiswa.remove("Eva");
        System.out.println("Setelah remove: " + daftarMahasiswa);

        daftarMahasiswa.clear();
        System.out.println("Kosong? " + daftarMahasiswa.isEmpty());

        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ===");
        ArrayList<Integer> angka = new ArrayList<>();
        Collections.addAll(angka, 10, 20, 30, 40, 50);

        System.out.println("For loop:");
        for (int i = 0; i < angka.size(); i++) System.out.print(angka.get(i) + " ");
        System.out.println();

        System.out.println("For-each:");
        for (int x : angka) System.out.print(x + " ");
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
        while (it.hasNext()) System.out.print(it.next() + " ");
        System.out.println();

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();
        dataMahasiswa.add(new String[]{"Alice", "123", "TI"});
        dataMahasiswa.add(new String[]{"Bob", "456", "SI"});
        dataMahasiswa.add(new String[]{"Charlie", "789", "MI"});

        System.out.printf("%-10s %-10s %-10s\n", "Nama", "NIM", "Jurusan");
        for (String[] m : dataMahasiswa) {
            System.out.printf("%-10s %-10s %-10s\n", m[0], m[1], m[2]);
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
        System.out.println("Sorted buah: " + buah);

        int idx = Collections.binarySearch(buah, "Mangga");
        System.out.println("Binary search Mangga: index " + idx);

        System.out.println("Linear search Pisang: index " + linearSearch(buah, "Pisang"));

        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ===");
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();
        matrix2D.add(new ArrayList<>());
        matrix2D.add(new ArrayList<>());
        matrix2D.add(new ArrayList<>());

        matrix2D.get(0).add(1);
        matrix2D.get(0).add(2);
        matrix2D.get(1).add(3);
        matrix2D.get(1).add(4);
        matrix2D.get(1).add(5);
        matrix2D.get(2).add(6);

        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");
        ArrayList<String[]> daftarBuku = new ArrayList<>();
        daftarBuku.add(new String[]{"Java Basics", "Andi", "2020", "tersedia"});
        daftarBuku.add(new String[]{"Python Intro", "Budi", "2021", "tersedia"});
        daftarBuku.add(new String[]{"C++ Guide", "Cici", "2019", "dipinjam"});
        daftarBuku.add(new String[]{"Web Dev", "Doni", "2022", "tersedia"});
        daftarBuku.add(new String[]{"AI Handbook", "Eka", "2023", "tersedia"});

        pinjamBuku(daftarBuku, "Java Basics");
        kembalikanBuku(daftarBuku, "C++ Guide");

        String[] buku = cariBuku(daftarBuku, "AI Handbook");
        if (buku != null) {
            System.out.println("Buku ditemukan: " + buku[0] + " (" + buku[3] + ")");
        }

        System.out.println("Buku tersedia:");
        for (String[] b : daftarBuku) {
            if (b[3].equals("tersedia")) {
                System.out.println("- " + b[0]);
            }
        }

        // Latihan 13 bisa dikembangkan jadi input dinamis mahasiswa + nilai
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
            System.out.println(row);
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku) {
            if (b[0].equalsIgnoreCase(judul) && b[3].equals("tersedia")) {
                b[3] = "dipinjam";
                return true;
            }
        }
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku) {
            if (b[0].equalsIgnoreCase(judul) && b[3].equals("dipinjam")) {
                b[3] = "tersedia";
                return true;
            }
        }
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku) {
            if (b[0].equalsIgnoreCase(judul)) return b;
        }
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        if (values.isEmpty()) return 0;
        int sum = 0;
        for (int v : values) sum += v;
        return (double) sum / values.size();
    }
}

