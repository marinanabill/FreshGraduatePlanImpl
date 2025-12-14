package ProgrammingBasics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ArraysCollectionsDemo {

    // ARRAYS 
    private int[] numbersArray;

    public void setNumbersArray(int[] numbers) {
        this.numbersArray = numbers;
    }

    public int sumArray() {
        int sum = 0;
        for (int n : numbersArray) {
            sum += n;
        }
        return sum;
    }

    public int maxArray() {
        int max = numbersArray[0];
        for (int n : numbersArray) {
            if (n > max) max = n;
        }
        return max;
    }

    public int minArray() {
        int min = numbersArray[0];
        for (int n : numbersArray) {
            if (n < min) min = n;
        }
        return min;
    }


    // LIST 
    private List<String> itemsList = new ArrayList<>();

    public void addItem(String item) {
        itemsList.add(item);
    }

    public void removeItem(String item) {
        itemsList.remove(item);
    }

    public List<String> getItems() {
        return itemsList;
    }

    public boolean containsItem(String item) {
        return itemsList.contains(item);
    }


    // SET 
    private Set<String> itemsSet = new HashSet<>();

    public void addSetItem(String item) {
        itemsSet.add(item); // duplicates ignored
    }

    public Set<String> getSetItems() {
        return itemsSet;
    }

    
    // MAP 
    private Map<String, Integer> scoresMap = new HashMap<>();

    public void addScore(String name, int score) {
        scoresMap.put(name, score); // overwrites if key exists
    }

    public Integer getScore(String name) {
        return scoresMap.get(name);
    }

    public Map<String, Integer> getAllScores() {
        return scoresMap;
    }
}
