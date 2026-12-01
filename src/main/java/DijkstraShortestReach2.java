import java.io.*;
import java.util.*;

public class DijkstraShortestReach2 {

    static class Node implements Comparable<Node> {
        int v; //
        int w; //

        Node(int v, int w) {
            this.v = v;
            this.w = w;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.w, other.w);
        }
    }

    static final int INF = Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            List<List<Node>> adj = new ArrayList<>(n + 1);
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());

                adj.get(u).add(new Node(v, w));
                adj.get(v).add(new Node(u, w));
            }

            int s = Integer.parseInt(br.readLine().trim());

            int[] dist = new int[n + 1];
            Arrays.fill(dist, INF);
            boolean[] visited = new boolean[n + 1];
            PriorityQueue<Node> pq = new PriorityQueue<>();

            dist[s] = 0;
            pq.add(new Node(s, 0));

            while (!pq.isEmpty()) {
                Node curr = pq.poll();
                int u = curr.v;

                if (visited[u]) continue;
                visited[u] = true;

                for (Node edge : adj.get(u)) {
                    int v = edge.v;
                    int w = edge.w;

                    if (!visited[v] && dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                        pq.add(new Node(v, dist[v]));
                    }
                }
            }

            for (int i = 1; i <= n; i++) {
                if (i == s) continue;
                if (dist[i] == INF) {
                    sb.append(-1);
                } else {
                    sb.append(dist[i]);
                }
                sb.append(" ");
            }
            sb.append("\n");
        }

        System.out.print(sb.toString());
    }
}
