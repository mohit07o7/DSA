import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] prices = new int[n];

        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        // Separate even and odd indexed hoodies
        List<Integer> even = new ArrayList<>();
        List<Integer> odd = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                even.add(prices[i]);
            } else {
                odd.add(prices[i]);
            }
        }

        List<List<Integer>> trios = new ArrayList<>();
        trios.addAll(formTrioPreserveOrder(even));
        trios.addAll(formTrioPreserveOrder(odd));

        int totalCost = 0;

        for (List<Integer> trio : trios) {
            int max = Collections.max(trio);
            int sum = trio.get(0) + trio.get(1) + trio.get(2);
            totalCost += sum - max / 2;
            System.out.println(trio.get(0) + " " + trio.get(1) + " " + trio.get(2));
        }

        if (trios.isEmpty()) {
            System.out.println(0);
        } else {
            System.out.println(totalCost);
        }
    }

    static List<List<Integer>> formTrioPreserveOrder(List<Integer> group) {
        List<List<Integer>> trios = new ArrayList<>();
        for (int i = 0; i + 2 < group.size(); i += 3) {
            List<Integer> trio = new ArrayList<>();
            trio.add(group.get(i));
            trio.add(group.get(i + 1));
            trio.add(group.get(i + 2));
            trios.add(trio);
        }
        return trios;
    }
}