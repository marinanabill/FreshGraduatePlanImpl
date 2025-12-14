package ProgrammingBasics;

import java.util.ArrayList;
import java.util.List;

public class LoopsDemo {

    public List<Integer> numbersForLoop(int n) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) list.add(i);
        return list;
    }

    public List<Integer> oddNumbers(int n) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) if (i % 2 != 0) list.add(i);
        return list;
    }

    public List<Integer> breakAtNumber(int n, int stopAt) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i == stopAt) break;
            list.add(i);
        }
        return list;
    }
}
