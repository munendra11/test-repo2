package dsa;

import java.util.HashSet;

public class DuplicateElement {

    public static void main(String[] args) {

        int[] arr = {1,2,3,3,2,5};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {

            if (set.contains(num)) {
                System.out.println("Duplicate: " + num);
            }

            set.add(num);
        }
    }
}
