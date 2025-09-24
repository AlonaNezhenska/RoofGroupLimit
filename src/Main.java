import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int limit = scanner.nextInt();
        int events = scanner.nextInt();
        scanner.nextLine();

        Stack<Integer> terrace = new Stack<>();
        int groupNotAllowed = 0;

        for (int i = 0; i < events; i++) {
            String[] input = scanner.nextLine().split(" ");
            String action = input[0];
            int count = Integer.parseInt(input[1]);

            if (action.equals("enter")) {
                //  count push entries as it is  1 person each
                int successfulPushes = 0;

                for (int j = 0; j < count; j++) {
                    if (terrace.size() < limit) {
                        terrace.push(1); // push 1 for each person
                        successfulPushes++;
                    } else {
                        break; // Stack overflow - can't push more
                    }
                }

                // if we couldn't push all people ->count as not allowed
                if (successfulPushes < count) {
                    groupNotAllowed++;

                    // remove any people we did manage to push (they shouldn't have entered)
                    for (int j = 0; j < successfulPushes; j++) {
                        terrace.pop();
                    }
                }
            } else if (action.equals("leave")) {
                // Pop 'count' times
                for (int j = 0; j < count; j++) {
                    if (!terrace.isEmpty()) {
                        terrace.pop();
                    } else {
                        break; // No more people to remove
                    }
                }
            }
        }

        System.out.println(groupNotAllowed);
        scanner.close();
    }
}