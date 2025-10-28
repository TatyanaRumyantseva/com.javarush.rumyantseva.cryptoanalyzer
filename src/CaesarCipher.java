import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class CaesarCipher {
    private static final ArrayList<Character> ALPHABET = new ArrayList<>(Arrays.asList(
            'а', 'б', 'в', 'г', 'д', 'е', 'ё', 'ж', 'з', 'и', 'й', 'к', 'л', 'м', 'н', 'о',
            'п', 'р', 'с', 'т', 'у', 'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я',
            '.', ',', '"', '\'', ':', '-', '!', '?', ' '));

    public static void main(String[] args) {
        boolean isActive = true;
        while (isActive) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Если хотите зашифровать файл, введите 1.");
            System.out.println("Если хотите расшифровать файл, введите 2.");
            System.out.println("Если хотите взломать шифр, введите 3.");
            System.out.println("Если хотите выйти из программы, введите 4.");

            String choice = scanner.nextLine();
            switch (Integer.parseInt(choice)) {
                case 1:
                    System.out.println("Введите путь к файлу, который нужно зашифровать.");
                    String inputPathEncrypt = removeQuotes(scanner.nextLine());
                    System.out.println("Введите ключ для шифрования (от 1 до " + (ALPHABET.size() - 1) + ")");

                    int encryptKey = scanner.nextInt();
                    scanner.nextLine();
                    if (encryptKey <= 0 || encryptKey >= ALPHABET.size()) {
                        System.out.println("Некорректный ключ!");
                        return;
                    }
                    encrypt(inputPathEncrypt, encryptKey);

                    System.out.println("Зашифрованный файл сохранён в папке с исходным файлом");
                    break;
                case 2:
                    System.out.println("Введите путь к файлу, который нужно расшифровать.");
                    String inputPathDecrypt = removeQuotes(scanner.nextLine());
                    System.out.println("Введите ключ дешифровки (от 1 до " + (ALPHABET.size() - 1) + ")");

                    int decryptKey = scanner.nextInt();
                    scanner.nextLine();
                    if (decryptKey <= 0 || decryptKey >= ALPHABET.size()) {
                        System.out.println("Некорректный ключ!");
                        return;
                    }
                    decrypt(inputPathDecrypt, decryptKey);

                    System.out.println("Расшифрованный файл сохранён в папке с исходным файлом");
                    break;
                case 3:
                    System.out.println("Введите путь к файлу, который будем взламывать.");

                    String inputPathBF = removeQuotes(scanner.nextLine());
                    for (int i = 1; i < ALPHABET.size(); i++) {
                        bruteForce(inputPathBF, i);
                    }
                    System.out.println("Файлы со всеми вариантами расшифровки сохранены в папке с исходным файлом");
                    break;
                case 4:
                    isActive = false;
            }

        }
    }

    public static void encrypt(String inputPathEncrypt, int encryptKey) {
        Path path = Paths.get(inputPathEncrypt);
        String directory = path.getParent().toString();
        String fileName = path.getFileName().toString();

        try (BufferedReader reader = new BufferedReader(new FileReader(inputPathEncrypt));
             BufferedWriter writer = new BufferedWriter(new FileWriter(directory + "\\encrypted_" + fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                StringBuilder requiredChar = new StringBuilder();
                for (Character c : line.toLowerCase().toCharArray()) {
                    int index = ALPHABET.indexOf(c);
                    char actualChar = ALPHABET.get((index + encryptKey) % ALPHABET.size());
                    requiredChar.append(actualChar);
                }
                writer.write(requiredChar + "\n");
            }


        } catch (IOException io) {
            System.out.println("Введён некорректный путь к файлу :(");
        }
    }

    public static void decrypt(String inputPathDecrypt, int decryptKey) {
        Path path = Paths.get(inputPathDecrypt);
        String directory = path.getParent().toString();
        String fileName = path.getFileName().toString();

        try (BufferedReader reader = new BufferedReader(new FileReader(inputPathDecrypt));
             BufferedWriter writer = new BufferedWriter(new FileWriter(directory + "\\decrypted_" + fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                StringBuilder currentLine = new StringBuilder();
                for (Character c : line.toLowerCase().toCharArray()) {
                    int index = ALPHABET.indexOf(c);
                    char requiredChar = ALPHABET.get(Math.floorMod(index - decryptKey, ALPHABET.size()));
                    currentLine.append(requiredChar);
                }
                writer.write(currentLine + "\n");
            }

        } catch (IOException io) {
            System.out.println("Введён некорректный путь к файлу :(");
        }
    }

    public static void bruteForce(String inputPathBF, int count) {
        Path path = Paths.get(inputPathBF);
        String directory = path.getParent().toString();
        String fileName = path.getFileName().toString();

        try (BufferedReader reader = new BufferedReader(new FileReader(inputPathBF));
             BufferedWriter writer = new BufferedWriter(new FileWriter(directory + "\\bruteForced_" + count + fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                StringBuilder currentLine = new StringBuilder();
                for (Character c : line.toLowerCase().toCharArray()) {
                    int index = ALPHABET.indexOf(c);
                    char requiredChar = ALPHABET.get(Math.floorMod(index - count, ALPHABET.size()));
                    currentLine.append(requiredChar);
                }
                writer.write(currentLine + "\n");
            }

        } catch (IOException io) {
            System.out.println("Введён некорректный путь к файлу :(");
        }

    }

    public static String removeQuotes(String inputPath) {
        if (inputPath.startsWith("\"") && inputPath.endsWith("\"")) {
            inputPath = inputPath.substring(1, inputPath.length() - 1);

        }
        return inputPath;

    }
}
