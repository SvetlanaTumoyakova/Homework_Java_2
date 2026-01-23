import java.lang.reflect.Array;
import java.util.Scanner;

class Main {
    void main() {
        int size = 5;
        int countChar = 3;
        char ch1 = '*';
        char ch2 = ' ';

        Scanner scan = new Scanner(System.in);
        System.out.print("Введите размер поля: ");
        size = scan.nextInt();

        System.out.print("Введите количество символов: ");
        countChar = scan.nextInt();

        System.out.println("Вариант 1");
        for (int i = 0; i < size; i++) {
            for (int row = 0; row < countChar; row++) {
                for (int j = 0; j < size; j++) {
                    char symbol = ((i + j) % 2 == 0) ? ch1 : ch2;
                    for (int col = 0; col < countChar; col++) {
                        System.out.print(symbol);
                    }
                }
                System.out.println();
            }
        }
        System.out.println();

        //с использованием массива
        System.out.println("Вариант 2");
        char[][] arr = new char[size*countChar][size*countChar];
        for (int i = 0; i < size; i++){
            for (int row = 0; row < countChar; row++){
                for (int j = 0; j < size; j++){
                    char symbol = ((i + j) % 2 == 0) ? ch1 : ch2;
                    for (int col = 0; col < countChar; col++) {
                        int arrayRow = i * countChar + row;
                        int arrayCol = j * countChar + col;
                        arr[arrayRow][arrayCol] = symbol;
                    }
                }
            }
        }

        for (int i = 0; i < size; i++){
            for (int row = 0; row < countChar; row++){
                for (int j = 0; j < size; j++){
                    char symbol = ((i + j) % 2 == 0) ? ch1 : ch2;
                    for (int col = 0; col < countChar; col++) {
                        int arrayRow = i * countChar + row;
                        int arrayCol = j * countChar + col;
                        System.out.print(arr[arrayRow][arrayCol]);
                    }
                }
                System.out.println();
            }
        }

    }
}