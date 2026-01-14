import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    public static int divide(String fileName) throws OperationAttemptException {
        Scanner sc = null;
        try {
            File f = new File(fileName);
            sc = new Scanner(f);
            int a = sc.nextInt();
            int b = sc.nextInt();
            return a / b;

        } catch (FileNotFoundException e) {
            throw new OperationAttemptException("Файл не найден", e);
        } catch (InputMismatchException e) {
            throw new OperationAttemptException("В файле не числа", e);
        } catch (NoSuchElementException e) {
            throw new OperationAttemptException("В файле меньше двух чисел", e);
        } catch (ArithmeticException e) {
            throw new OperationAttemptException("Деление на ноль", e);
        } finally {
            if (sc != null) {
                sc.close();
            }
        }
    }

    public static void main(String[] args) {
        String fileName = "numbers.txt";

        try {
            int result = divide(fileName);
            System.out.println("Результат деления: " + result);
        } catch (OperationAttemptException e) {
            System.out.println(0);
        }
    }
}