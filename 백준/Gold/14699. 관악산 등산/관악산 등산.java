import java.util.*;
import java.io.*;

public class Main{

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    // 가장 높은 depth = 0 , 커지는 방향으로 이동 가능하면 depth -1
    public static void main(String[] args) throws Exception{
        // 1~N 쉼터와, M개의 길
        // n <= 5000,  m <= 100000
        // 조건1. 무조건 높아지는 방향으로 진행

        StringTokenizer st = new StringTokenizer(br.readLine());
        String[] line = br.readLine().split(" ");
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] heights = new int[n+1];

        for(int i=1; i<=n; i++){
            heights[i] = Integer.parseInt(line[i-1]);
        }

        // 1 = true, 0 = false
        Set<Integer>[] adj = new HashSet[n+1];
        for(int i=0; i<=n; i++){
            adj[i] = new HashSet<>();
        }

        // 낮은곳에서 높은곳으로만 이동 가능
        for(int i=1; i<=m; i++){
            line = br.readLine().split(" ");
            int u = Integer.parseInt(line[0]);
            int v = Integer.parseInt(line[1]);
            if(heights[u] < heights[v]){
                adj[u].add(v);
            }

            if(heights[v] < heights[u]){
                adj[v].add(u);
            }
        }

        int[] answer = solution(n, m, heights, adj);

        for(int i=1; i<=n; i++){
            bw.write(answer[i] + "\n");
        }

        bw.flush();
    }


    // 쉼터 높이가 제일 높은곳 부터 순회하면서 체크
    public static int[] solution(int n, int m, int[] heights, Set<Integer>[] adj) throws Exception{
        boolean[] visited = new boolean[n+1]; // 방문 체크 여부

        // 처리할 쉼터
        ArrayList<int[]> nodes = new ArrayList<>();
        for(int i=1; i<=n; i++){
           nodes.add(new int[]{i, heights[i]});
        }
        nodes.sort((int[] a, int[] b) -> {return Integer.compare(b[1], a[1]);}); // 높이 높은 순


        // 높은 곳부터 누적
        // answer[i] = max(answer[i], answer[i + 1] +1)
        int[] answer = new int[n+1];
        Arrays.fill(answer, 1); // 자기 자신 가능 
        
        for(int[] node: nodes){
            int cur = node[0];
            for(int next: adj[cur]){
                answer[cur] = Math.max(answer[cur], answer[next] + 1);
            }
        }

        return answer;
    }
}
