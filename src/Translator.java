import java.util.HashMap;
import java.util.Map;

public class Translator {

    private Map<String, String> dictionary = new HashMap<>();

    public void addWord(String english, String ukrainian) {
        if (english == null || ukrainian == null) {
            return;
        }
        dictionary.put(english.toLowerCase(), ukrainian.toLowerCase());
    }

    public String translatePhrase(String phrase) {
        if (phrase == null || phrase.isEmpty()) {
            return "";
        }

        String[] words = phrase.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            String key = word.toLowerCase();
            String translated = dictionary.get(key);

            if (translated != null) {
                result.append(translated);
            } else {
                result.append(word);
            }

            result.append(" ");
        }

        return result.toString().trim();
    }

    public void printDictionary() {
        System.out.println("Поточний словник:");
        for (Map.Entry<String, String> entry : dictionary.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
