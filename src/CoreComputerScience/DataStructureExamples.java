package CoreComputerScience;

import java.util.*;

public class DataStructureExamples {

    // 1. STACK 
    public void stackExample() {
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        Integer top = stack.peek();      // Get top element
        stack.pop();                     // Remove top

        System.out.println("Top in Stack is: " + top);
        System.out.println("Pop in Stack is: " + stack);
    }

    // 2. QUEUE     
    public void queueExample() {
        Queue<String> queue = new LinkedList<>();

        queue.add("Task1");
        queue.add("Task2");
        queue.add("Task3");

        String front = queue.peek();     // First element
        queue.remove();                  // Remove first

        System.out.println("Front was: " + front);
        System.out.println("Queue after removal: " + queue);
    }

    // 3. LINKED LIST 
    public void linkedListExample() {
        LinkedList<String> list = new LinkedList<>();

        list.add("Apple");
        list.add("Banana");
        list.addFirst("Mango");         

        list.remove("Apple");

        System.out.println("LinkedList content: " + list);
    }

    // 4. HASHMAP 
    public void hashMapExample() {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(101, "Marina");
        map.put(102, "Nabil");
        map.put(103, "Cookie");

        String name = map.get(102);       // Retrieve by key
        map.remove(101);                  // Remove entry

        System.out.println("Retrieved Name: " + name);
        System.out.println("HashMap after removal: " + map);
    }

    // 5. TREE (Binary Search Tree (BST) that keeps itself balanced automatically)
    public void treeExample() {
        TreeSet<Integer> tree = new TreeSet<>();

        tree.add(60);
        tree.add(20);
        tree.add(90);
        tree.add(10);

        boolean exists = tree.contains(20);
        Integer smallest = tree.first();
        Integer largest = tree.last();

        System.out.println("Tree elements (sorted): " + tree);
        System.out.println("Contains 20? " + exists);
        System.out.println("Smallest: " + smallest);
        System.out.println("Largest: " + largest);
    }
}
