import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Main {


    public static void main(String[] args) {
        List<char[]> array = new ArrayList<>();

        try (Scanner s = new Scanner(System.in)){
            while (true){
                System.out.println("Pilih Metode Input: ");
                System.out.println("[1] Input Manual (CLI)");
                System.out.println("[2] Input File txt");
                System.out.println("[3] Keluar dari Program");
                System.out.print("> ");
                int pilihanInput = s.nextInt();
                
                while (pilihanInput != 1 && pilihanInput != 2 && pilihanInput != 3) { 
                    System.out.println("Input Tidak Valid (Pilih [1] atau [2])");
                    pilihanInput = s.nextInt();
                    if (pilihanInput == 1 || pilihanInput == 2){
                        break;
                    }
                }
                if (pilihanInput == 1){
                    array.clear();
                    s.nextLine();
                    manualInputParse(array, s);
                    while (array.size() != array.get(0).length){
                        System.out.println("Input Anda Tidak Berukuran NxN");
                        System.out.println("Masukan Input Kembali: ");
                        array.clear();
                        s.nextLine();
                        manualInputParse(array, s);
                    }
                    while (array.size() < 4 || array.get(0).length < 4) {
                        System.out.println("Input Anda lebih kecil dari 4x4");
                        System.out.println("Masukan Input Kembali: ");
                        array.clear();
                        s.nextLine();
                        manualInputParse(array, s);
                    } 
                    System.out.print("Row = ");
                    System.out.println(array.size());
                    System.out.print("Col = ");
                    System.out.println(array.get(0).length);
                    System.out.println("");

                }else if (pilihanInput == 2){
                    array.clear();
                    s.nextLine();
                    txtInputParse(array, s);

                    while (array.size() != array.get(0).length) {
                        System.out.println("File Input Anda Tidak Berukuran NxN");
                        System.out.println("Masukan Input Kembali");
                        array.clear();
                        s.nextLine();
                        txtInputParse(array, s);
                    }
                    while (array.size() < 4 || array.get(0).length < 4) {
                        System.out.println("File Input Anda lebih kecil dari 4x4");
                        System.out.println("Masukan Input Kembali");
                        array.clear();
                        s.nextLine();
                        txtInputParse(array, s);
                    }
                    System.out.print("Row = ");
                    System.out.println(array.size());
                    System.out.print("Col = ");
                    System.out.println(array.get(0).length);
                    System.out.println("");

                }else if (pilihanInput == 3){
                    break;
                }

                if (pilihanInput == 1 || pilihanInput == 2){
                
                    List<char[]> arrayCopy = copyArray(array);

                    System.out.println("Masukan Pilihan Algoritma: ");
                    System.out.println("[1] Backtracking [2] Pure Brute Force");
                    System.out.print("> ");
                    int pilihanAlgo = s.nextInt();
                    while (pilihanAlgo != 1 && pilihanAlgo != 2) { 
                        System.out.println("Input Tidak Valid (Pilih [1] atau [2])");
                        pilihanAlgo = s.nextInt();
                    }
                    s.nextLine();

                    System.out.println("Apakah ingin menampilkan setiap iterasi? ");
                    System.out.println("Saran: Untuk N besar disarankan untuk tidak melakukan print setiap iterasi");
                    System.out.println("[1] Ya [2] Tidak");
                    System.out.print("> ");
                    int pilihanLiveUpdate = s.nextInt();
                    while (pilihanLiveUpdate != 1 && pilihanLiveUpdate != 2) { 
                        System.out.println("Input Tidak Valid (Pilih [1] atau [2])");
                        pilihanAlgo = s.nextInt();
                    }
                    s.nextLine();
                    long waktuMulai = System.nanoTime();
                    long result; 
                    List<Point> queens = new ArrayList<>();

                    if (pilihanAlgo == 1){
                        result = solverBacktrack(arrayCopy, queens, pilihanLiveUpdate);
                    } else {
                        result = solverBruteForce(arrayCopy, queens, pilihanLiveUpdate);
                    }
                    long waktuSelesai = System.nanoTime();
                    long durasi = waktuSelesai - waktuMulai;
                    double durasiMili = durasi / 1_000_000.0;

                    
                    System.out.println("\nHasil Akhir:");
                    arrayWithQueens(arrayCopy, queens);
                    printArray(arrayCopy);

                    System.out.printf("Waktu pencarian: %.2f ms%n", durasiMili);
                    System.out.println("Banyak kasus yang ditinjau: " + result + " kasus");

                    
                    System.out.print("Apakah Anda ingin menyimpan solusi? (Ya/Tidak): ");
                    String jawaban = s.nextLine().trim();
                    if (jawaban.equalsIgnoreCase("Ya") || jawaban.equalsIgnoreCase("y")){
                        System.out.print("Masukan nama file output (contoh: solusi.txt): ");
                        String namaFile = s.nextLine().trim();
                        saveSolution(arrayCopy, queens, durasiMili, result, namaFile);
                    }
                }
            }
        } 
    }

     public static long solverBacktrack(List<char[]> array, List<Point> queens, int pilihanLiveUpdate){
        int nRow = array.size();
        int nCol = array.get(0).length;
        int row = 0;
        int col = 0;
        boolean backtrack = false;
        long counter = 0;
    
        while(row < nRow){
            Point pNow = new Point();
            boolean valid = false;
            pNow.x = row;
            pNow.y = col;
            pNow.z = array.get(row)[col];
            
            while (col < nCol){
                pNow.z = array.get(row)[col];
                counter++;
            
                if (validPointPositionBacktrack(pNow, queens, nRow, nCol) && !backtrack){
                    valid = true;
                    break;
                } else {
                    pNow.y++;
                    col++;
                    backtrack = false;
                }
                if (pilihanLiveUpdate == 1){
                    arrayWithQueensPrint(array, queens);
                }
            }
            if (valid){
                row++;
                col = 0;
                queens.add(pNow);
            } else {
                if (row == 0){
                    System.out.println("\nSistem tidak punya solusi");
                    return counter;
                }
                row -= 1;
                col = queens.get(row).y;
                queens.removeLast();
                backtrack = true;
            }
        }
         
        return counter;
    }

    public static long solverBruteForce(List<char[]> array, List<Point> queensResult, int pilihanLiveUpdate){
        int nRow = array.size();
        int nCol = array.get(0).length;
        long[] counter = {0};
        int currentRow = 0;
        List<Point> queens = new ArrayList<>();
        
        for (int i = 0; i < nRow; i++){
            Point pNow = new Point();
            pNow.x = i;
            pNow.y = 0;
            pNow.z = array.get(i)[0];
            queens.add(pNow);
        }

        while(currentRow < nRow){
            if (currentRow == 0){
                currentRow++;
            }
            while (queens.get(currentRow).y < nCol){
                if (queens.get(currentRow).y == 0){
                    queens.get(currentRow).y++;
                    queens.get(currentRow).z = array.get(currentRow)[queens.get(currentRow).y];
                    continue;
                }
                    if (iterateRows(0, currentRow, nCol, array, queens, counter, pilihanLiveUpdate)) {
                        queensResult.addAll(queens);
                        return counter[0];
                    }
                queens.get(currentRow).y++;
                if (queens.get(currentRow).y != nCol){
                    queens.get(currentRow).z = array.get(currentRow)[queens.get(currentRow).y];
                }
                
            }
            
            queens.get(currentRow).y--;
            if (currentRow < nRow){
                currentRow++;
            }
        }
        System.out.println("\nSistem tidak punya solusi");
        return counter[0];
    }
    


    public static boolean iterateRows(int row, int currentRow, int nCol, List<char[]> array, List<Point> queens, long[] counter, int pilihanLiveUpdate) {
        if (row == currentRow) {
            counter[0]++;
            if (pilihanLiveUpdate == 1){
                arrayWithQueensPrint(array, queens);
            }
            return validQueensBruteForce(queens);
        }
        for (int col = 0; col < nCol; col++) {
            queens.get(row).y = col;
            queens.get(row).z = array.get(row)[col];
            if (iterateRows(row + 1, currentRow, nCol, array, queens, counter, pilihanLiveUpdate)) {
                return true;
            }
        }
        return false;
    }

    public static List<char[]> copyArray(List<char[]> array){
        List<char[]> copy = new ArrayList<>();
        for (char[] row : array){
            copy.add(row.clone());
        }
        return copy;
    }

    public static void saveSolution(List<char[]> array, List<Point> queens, double durasiMili, long kasus, String filename){
        try (FileWriter fw = new FileWriter("../test/" + filename)){
            for (char[] row : array){
                fw.write(new String(row));
                fw.write("\n");
            }
            fw.write(String.format("Waktu pencarian: %.2f ms\n", durasiMili));
            fw.write("Banyak kasus yang ditinjau: " + kasus + " kasus\n");
            System.out.println("Solusi berhasil disimpan ke: ../test/" + filename);
        } catch (IOException e){
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }
    }
        

    public static boolean validPointPositionBacktrack (Point a, List<Point> b, int row, int col){
        for (int i = 0; i < b.size(); i++){
            if (a.x == b.get(i).x || a.y == b.get(i).y || a.z == b.get(i).z){
                return false;
            }
                
            if (a.x == b.get(i).x + 1 && a.y == b.get(i).y + 1 || a.x == b.get(i).x - 1 && a.y == b.get(i).y - 1 || a.x == b.get(i).x + 1 && a.y == b.get(i).y - 1 || a.x == b.get(i).x - 1 && a.y == b.get(i).y + 1){
                return false;
            }

        } 
        return true;
    }

    public static boolean validQueensBruteForce (List<Point> a){
        int row = a.size();
        for (int i = 0; i < row; i++){
            for (int j = i + 1; j < row; j++){
                if (a.get(i).x == a.get(j).x || a.get(i).y == a.get(j).y || a.get(i).z == a.get(j).z){
                    return false;
                }
                
                if (a.get(i).x == a.get(j).x + 1 && a.get(i).y == a.get(j).y + 1 || a.get(i).x == a.get(j).x - 1 && a.get(i).y == a.get(j).y - 1 || a.get(i).x == a.get(j).x + 1 && a.get(i).y == a.get(j).y - 1 || a.get(i).x == a.get(j).x - 1 && a.get(i).y == a.get(j).y + 1){
                    return false;
                }
            }
        }
        return true;
    }


    public static void arrayWithQueens (List<char[]> array, List<Point> p){
        for (int i = 0; i < p.size(); i++){
            array.get(i)[p.get(i).y] = '#';
        }
    }

    public static void arrayWithQueensPrint (List<char[]> array, List<Point> p){
        List<char[]> copy = new ArrayList<>();
        for (char[] row : array){
            copy.add(row.clone());
        }
        for (int i = 0; i < p.size() && i < copy.size(); i++){
            if (p.get(i).y >= 0 && p.get(i).y < copy.get(i).length){
                copy.get(i)[p.get(i).y] = '#';
            }
        }
        printArray(copy);
    }

    public static void manualInputParse(List<char[]> array, Scanner s) {
        System.out.println("Masukan Inputan:");
        
        while (s.hasNextLine()) {
            String line = s.nextLine();
            if (line.isEmpty()){
                break;
            }
            array.add(line.toCharArray());
        }
        System.out.println("Inputan yang diberikan: ");
        printArray(array);

    }

    public static void txtInputParse(List<char[]> array, Scanner s) {
        System.out.print("Masukan nama file (Misal: Test.txt): ");
        String filename = s.nextLine();

        File file = new File("../test/" + filename);
        System.out.println(file);

        try (Scanner fileScan = new Scanner(file)){
            while (fileScan.hasNextLine()){
                String line = fileScan.nextLine().trim();

                if (line.isEmpty()){
                    break;
                }
                array.add(line.toCharArray());
            }
            System.out.println("Selesai Membaca File, isi dari file: ");
            printArray(array);

        }catch (FileNotFoundException e){
            System.out.println("File tidak ditemukan!");
        }
    }

    public static void printArray(List<char[]> array){
        for (int i = 0; i < array.size(); i++){
            System.out.println(array.get(i));
        }
        System.out.println("");
    }

    public static boolean existInArray (char a, List<Character> b){
        for (int i = 0; i < b.size(); i++){
            if (a == b.get(i)){
                return true;
            }
        }
        return false;
    }

    public static List<Character> nColor (List<char[]> array){
        int nRow = array.size();
        int nCol = array.get(0).length;
        List<Character> color = new ArrayList<>();

        for (int i = 0; i < nRow; i++){
            for (int j = 0; j < nCol; j++){
                if (!existInArray(array.get(i)[j], color)){
                    color.add(array.get(i)[j]);
                }
            }
        }
        return color;
    }
}
