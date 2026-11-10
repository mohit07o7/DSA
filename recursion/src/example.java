package recursion.src;


import java.util.*;

class example {
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        generate(0, nums, new ArrayList<>(), result);
        return result;
    }

    private static void generate(int index, int[] nums, List<Integer> current, List<List<Integer>> result) {
        // Add the current subset
        result.add(new ArrayList<>(current));

        // Try adding each element from index to end
        for (int i = index; i < nums.length; i++) {
            current.add(nums[i]);
            generate(i + 1, nums, current, result); // Recurse
            current.remove(current.size() - 1);     // Backtrack
        }
    }

    // ✅ Main function to run in VS Code
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] nums = new int[n];

        System.out.println("Enter the elements (space-separated): ");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        List<List<Integer>> subsets = subsets(nums);
        System.out.println("Subsets are:");
        for (List<Integer> subset : subsets) {
            System.out.println(subset);
        }

        sc.close();
    }
}
//We wholeheartedly acknowledge and appreciate his invaluable contribution to community development and social welfare. His service stands as a remarkable example of youth leadership and civic responsibility, and we wish him continued success in all future endeavors.