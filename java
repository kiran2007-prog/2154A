import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            String s = scanner.next();
            int last = -1;
            int count = 0;
            for (int i = 0;i <n;i++) {
                char ch = s.charAt(i);

                if (ch == '1') {
                    if (last == -1 || i - last >= k) {
                        count++;
                    }
                    last = i;
                }
            }
            System.out.println(count);
        }
    }
}
