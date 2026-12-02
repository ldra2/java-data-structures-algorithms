/*
 * Name: Luis Reyes Arias
 * Project: Word Frequency & Sentiment Analysis Program
 * DATE: 2026-07-06
 * Description: [Main/NLPUtility] class that implements NLP functions for tokenization, 
 * frequency counting, sentiment analysis, and sorting.
 */
import java.util.*;

public class NLPUtility {

    public static String[] splitTextIntoTokens(String text) {
        // Usa el regex proporcionado para dividir por espacios o puntuaciÃ³n
        return text.split("[\\s\\p{P}]+");
    }

    public static TreeMap<String, Integer> countFilteredWords(String[] words, Set<String> stopWords) {
        TreeMap<String, Integer> map = new TreeMap<>();
        for (String word : words) {
            String lower = word.toLowerCase();
            // Verifica que no sea un stop word y que contenga caracteres vÃ¡lidos
            if (!stopWords.contains(lower) && !lower.isEmpty()) {
                map.put(lower, map.getOrDefault(lower, 0) + 1);
            }
        }
        return map;
    }

    public static LinkedHashMap<String, Integer> sortByValueDescending(Map<String, Integer> map) {
        List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());
        // Ordena por valor descendente
        list.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        
        LinkedHashMap<String, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }

    public static String getSentiment(Map<String, Integer> wordMap, Set<String> positiveWords, Set<String> negativeWords) {
        int pos = 0, neg = 0;
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            if (positiveWords.contains(entry.getKey())) pos += entry.getValue();
            if (negativeWords.contains(entry.getKey())) neg += entry.getValue();
        }
        return "Positive: " + pos + ", Negative: " + neg;
    }

    public static Map<String, Object> getWordsWithMaxFrequency(Map<String, Integer> wordMap) {
        int max = 0;
        for (int freq : wordMap.values()) if (freq > max) max = freq;

        List<String> words = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            if (entry.getValue() == max) words.add(entry.getKey());
        }
        Collections.sort(words);

        Map<String, Object> result = new HashMap<>();
        result.put("words", words);
        result.put("frequency", max);
        return result;
    }
}
