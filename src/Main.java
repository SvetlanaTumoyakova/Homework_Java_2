import java.util.Scanner;

class Main {
    void main() {
        int size = 5;
        int countChar = 3;
        char ch1 = '*';
        char ch2 = ' ';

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
    }
}