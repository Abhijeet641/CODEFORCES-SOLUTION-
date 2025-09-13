import java.io.*;
import java.util.*;

public class ToTheInfinity {
    static List<Integer>[] children;
    static List<Integer> order;

    static void postOrder(int u) {
        for (int v : children[u]) {
            postOrder(v);
        }
        order.add(u);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());
            children = new ArrayList[n + 1]; // 1-based indexing
            for (int i = 1; i <= n; i++) {
                children[i] = new ArrayList<>();
            }
            for (int i = 1; i <= n; i++) {
                String[] parts = br.readLine().split(" ");
                int l = Integer.parseInt(parts[0]);
                int r = Integer.parseInt(parts[1]);
                if (l != 0) children[i].add(l);
                if (r != 0) children[i].add(r);
            }
            order = new ArrayList<>();
            postOrder(1);
            for (int i = 0; i < order.size(); i++) {
                System.out.print(order.get(i));
                if (i + 1 < order.size()) System.out.print(" ");
            }
            System.out.println();
        }
    }
}

