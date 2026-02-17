import java.io.File;
import java.io.FileNotFoundException;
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
                    s.nextLine();
                    manualInputParse(array, s);
                    while (array.size() != array.get(0).length){
                        System.out.println("Input Anda Tidak Berukuran NxN");
                        System.out.println("Masukan Input Kembali: ");
                        s.nextLine();
                        manualInputParse(array, s);
                    }
                    while (array.size() < 4 || array.get(0).length < 4) {
                        System.out.println("Input Anda lebih kecil dari 4x4");
                        System.out.println("Masukan Input Kembali: ");
                        s.nextLine();
                        manualInputParse(array, s);
                    } 

                    System.out.print("Row = ");
                    System.out.println(array.size());
                    System.out.print("Col = ");
                    System.out.println(array.get(0).length);
                    System.out.println("");
                    solverBruteForce(array);

                }else if (pilihanInput == 2){
                    s.nextLine();
                    txtInputParse(array, s);

                    while (array.size() != array.get(0).length) {
                        System.out.println("File Input Anda Tidak Berukuran NxN");
                        System.out.println("Masukan Input Kembali");
                        s.nextLine();
                        txtInputParse(array, s);
                    }
                    while (array.size() < 4 || array.get(0).length < 4) {
                        System.out.println("File Input Anda lebih kecil dari 4x4");
                        System.out.println("Masukan Input Kembali");
                        s.nextLine();
                        txtInputParse(array, s);
                    }
                    System.out.print("Row = ");
                    System.out.println(array.size());
                    System.out.print("Col = ");
                    System.out.println(array.get(0).length);
                    System.out.println("");
                    
                    long waktuMulai = System.nanoTime();
                    solverBruteForce(array);
                    long waktuSelesai = System.nanoTime();
                    long durasi = waktuSelesai - waktuMulai;
                    double durasiMili = durasi / 1000000;
                    System.out.print("Waktu eksekusi: ");
                    System.out.print(durasiMili);
                    System.out.println("ms");
                   

                }else if (pilihanInput == 3){
                    break;
                }
            }
        } 
    }

    public static void solverBacktrack(List<char[]> array){
        int nRow = array.size();
        int nCol = array.get(0).length;
        int row = 0;
        int col = 0;
        boolean backtrack = false;
        int counter = 0;
        
        List<Point> queens = new ArrayList<>();
    
        while(row < nRow){
            Point pNow = new Point();
            boolean valid = false;
            pNow.x = row;
            pNow.y = col;
            pNow.z = array.get(row)[col];
            
            while (col < nCol){
                pNow.z = array.get(row)[col];
                if (validPointPositionBacktrack(pNow, queens, nRow, nCol) && !backtrack){
                    valid = true;
                    break;
                }
                else{
                    pNow.y++;
                    col++;
                    backtrack = false;
                }
            }
            if (valid){
                row++;
                col = 0;
                queens.add(pNow);
            }else{
                row -= 1;
                col = queens.get(row).y;
                queens.removeLast();
                backtrack = true;
            }
            counter++;
            
        }
         
        System.out.println("Hasil: ");
        arrayWithQueens(array, queens);
        printArray(array);
    }

    public static void solverBruteForce (List<char[]> array){
        int nRow = array.size();
        int nCol = array.get(0).length;
        int row = 0;
        int col = 0;
        int currentRow = 0;
        
        boolean solve = false;

        List<Point> queens = new ArrayList<>();
        
        // 1. Queens berada pada kolom pertama pada semua row sebagai state awal (pasti tidak valid)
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
            row = 0;
            while (queens.get(currentRow).y < nCol){
                for (int i = 0; i < currentRow; i++){
                    queens.get(i).y = 0;
                    queens.get(i).z = array.get(i)[0];
                }
                if (queens.get(currentRow).y == 0){
                    queens.get(currentRow).y++;
                    queens.get(currentRow).z = array.get(currentRow)[queens.get(currentRow).y];
                    continue;
                }
                while (row != currentRow){
                    if (row == 0){
                        for (int i = 0; i < nCol; i++){
                            if (validQueensBruteForce(queens)){
                                arrayWithQueens(array, queens);
                                printArray(array);
                                return;
                            }
                            queens.get(row).y++;
                            if (queens.get(row).y == nCol){
                                queens.get(row).y--;
                            }
                            queens.get(row).z = array.get(row)[queens.get(row).y];
                            arrayWithQueensPrint(array, queens);
                            
                        }
                        row++;
                    }else{
                        queens.get(row).y++;
                        if (queens.get(row).y != nCol){
                            queens.get(row).z = array.get(row)[queens.get(row).y];
                            row = 0;
                            
                        }else{
                            queens.get(row).y--;
                            row++;
                        }
                    }
                    
                }
                queens.get(currentRow).y++;
                if (queens.get(currentRow).y != nCol){
                    queens.get(currentRow).z = array.get(currentRow)[queens.get(currentRow).y];
                    row = 0;
                    
                }
                
                
            

            }
            if (currentRow == 8){
                System.out.println("Apa aja");
            }
            
            queens.get(currentRow).y--;
            if (currentRow < nRow){
                currentRow++;
            }
        }
        System.out.println("Sistem tidak punya solusi");
            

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
        for (int i = 0; i < p.size(); i++){
            copy.get(i)[p.get(i).y] = '#';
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
        System.out.print("Masukan nama file (Misal: Test.ffsfstxt): ");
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
