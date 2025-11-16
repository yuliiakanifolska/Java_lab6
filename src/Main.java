import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Translator translator = new Translator();

        translator.addWord("i", "я");
        translator.addWord("you", "ти");
        translator.addWord("we", "ми");
        translator.addWord("they", "вони");
        translator.addWord("cat", "кіт");
        translator.addWord("dog", "собака");
        translator.addWord("hello", "привіт");
        translator.addWord("world", "світ");
        translator.addWord("love", "люблю");
        translator.addWord("java", "джава");

        boolean running = true;

        System.out.println("Простий перекладач (англійська -> українська).");

        while (running) {
            System.out.println();
            System.out.println("МЕНЮ");
            System.out.println("1 - Додати слова до словника");
            System.out.println("2 - Перекласти фразу");
            System.out.println("3 - Вивести поточний словник");
            System.out.println("0 - Вихід");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println();
                    System.out.println("Додавання слів до словника.");
                    System.out.println("Вводьте пари слів у форматі: english ukrainian");
                    System.out.println("Щоб повернутися в меню, введіть: stop");
                    while (true) {
                        String line = scanner.nextLine().trim();

                        if (line.equalsIgnoreCase("stop")) {
                            break;
                        }

                        String[] parts = line.split("\\s+");
                        if (parts.length < 2) {
                            System.out.println("Потрібно ввести два слова через пробіл (english ukrainian)!");
                            continue;
                        }

                        String english = parts[0];
                        String ukrainian = parts[1];

                        translator.addWord(english, ukrainian);
                        System.out.println("Додано: " + english + " -> " + ukrainian);
                    }
                    break;

                case "2":
                    System.out.println();
                    System.out.println("Переклад фраз.");
                    System.out.println("Введіть фразу англійською для перекладу.");
                    System.out.println("Щоб повернутися в меню, введіть: back");
                    while (true) {
                        String phrase = scanner.nextLine();

                        if (phrase.equalsIgnoreCase("back")) {
                            break;
                        }

                        String translated = translator.translatePhrase(phrase);
                        System.out.println("Переклад:");
                        System.out.println(translated);
                        System.out.println("(Можете ввести ще одну фразу або 'back' для повернення в меню)");
                    }
                    break;

                case "3":
                    System.out.println();
                    translator.printDictionary();
                    break;

                case "0":
                    running = false;
                    System.out.println("Програма завершена. До побачення!");
                    break;

                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
                    break;
            }
        }

        scanner.close();
    }
}
