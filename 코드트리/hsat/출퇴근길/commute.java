import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        // 인접 이동 리스트 , 역방향도 필요 
        ArrayList<Integer>[] adj = new ArrayList[n+1]; 
        ArrayList<Integer>[] revAdj = new ArrayList[n+1];
        for(int i=0; i<=n; i++){
            adj[i] = new ArrayList<>();
            revAdj[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            adj[x].add(y);
            revAdj[y].add(x);
        }
        int S = sc.nextInt();
        int T = sc.nextInt();
        // Please write your code here.
        int answer = solution(n, S, T, adj, revAdj);
        System.out.println(answer);
    }

    // S -> T -> S  조건을 만족하는 이동중에 중복해서 밟은 점 
    // 특정 점 x로부터 
    // n <= 100,000 ,  m <= 200,000


    // S -> T 구성하면서  정점 a 지나가는 여부 확인  
    // T -> S 구성하면서  
    
    // 출근길에 S -> X -> S -> T 는 가능 
    // 이때의 최대 겹치는 노드 수의 max (비교 위해서 정렬하면 좋음)
    public static int solution(int n, int S, int T, ArrayList<Integer>[] adj, ArrayList<Integer>[] revAdj){
        // 정방향, 역방향 2개의 arr를 유지

        // 정방향: s -> x 가능하면, 역방향에서 x -> s 가능 
        int[] fromS = new int[n+1];
        int[] toT = new int[n+1];

        int[] fromT = new int[n+1]; 
        int[] toS = new int[n+1];
        
        // init 
        fromS[T] = 1; // 정방향에서 T에 도달하면 더이상 탐색하면 안된다.
        fromT[S] = 1;  // 역방향에서 S 도달하면 더이상 탐색 x  
        // 총 4번의 bfs 

        Queue<Integer> q = new ArrayDeque<>();

        doBFS(S, fromS, q, adj); // s -> x
        doBFS(T, fromT, q, adj); // t -> x
        doBFS(T, toT, q, revAdj); // x -> t: rev T
        doBFS(S, toS, q, revAdj); // x -> s: rev S

        
        // fromS[x] == 1, toT[x] == 1, fromT[x] == 1, toS[x] == 1 이면 answer++ 
        int answer = 0;
        for(int i=1; i<=n; i++){
            if(i == S || i == T) continue;
            if(fromS[i] == 1 && toT[i] == 1 && fromT[i] == 1 && toS[i] == 1){
                answer++;
            }
        }

        return answer;
    }

    // 정방향 기준, 역방향은 param 변경
    // 정방향에서 T에 도달하면 더이상 탐색하면 안된다.
    // 역방향에서 S 도달하면 더이상 탐색 x  
    public static void doBFS(int start, int[] res, Queue<Integer> q, ArrayList<Integer>[] adj){
        q.add(start);
        res[start] = 1;

        while(!q.isEmpty()){
            int cur = q.poll();

            for(int next: adj[cur]){
                if(res[next] == 1) continue;
                q.add(next);
                res[next] = 1;
            }
        }

        return;        
    }
}