import java.util.*;
import java.io.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    // 1. 특정색의 배양액의 이동이 끝나면 종료
    // 10C5 = 252

    // 1.각 지점으로 부터 펴지는 시간 계산 O(4^(G+R))
    // 2. 이후 조합들 활용해서 -> 최단 시간 기준으로 합친 후 -> 같은 시간 + 공유 = 꽃
    public static void main(String[] args) throws Exception{
        String input = br.readLine();
        int[] inputs = Arrays.stream(input.split(" ")).mapToInt(s -> Integer.parseInt(s)).toArray();
        solution(inputs[0], inputs[1], inputs[2], inputs[3]);
    }

    public static ArrayList<int[]> fluidsPos;
    public static int[][] matrix;
    static int answer = 0;
    public static void solution(int N, int M, int G, int R) throws Exception{
        // create matrix
        // 0: 호수, 1: 배양액 불가, 2. 배양액 가능
        matrix = new int[N][M];
        fluidsPos = new ArrayList<>(); // 배양액 가능 좌표 (y, x)
        for(int i=0; i<N; i++){
            int[] inputs = Arrays.stream(br.readLine().split(" ")).mapToInt(s -> Integer.parseInt(s)).toArray();
            for(int j=0; j<M; j++){
                matrix[i][j] = inputs[j];
                if(inputs[j] == 2){
                    fluidsPos.add(new int[]{i, j});
                }
            }
        }


        // idx와 G, R 의 combination
        int[] picked = new int[fluidsPos.size()]; // green:1, red:2
        pickGreen(picked, G, R, 0, 0);

        bw.write(answer + "");
        bw.flush();
    }

    static int[] dy = {-1,1,0,0};
    static int[] dx = {0,0,-1,1};



    public static void saveFlowerCnt(int[] picked, int N, int M) throws Exception{
        int cnt = 0;
        // matrix가 더 작은 경우로 갱신되는 것
        int[][] timeMatrix = new int[N][M];
        int[][] stateMatrix = new int[N][M]; // 1: green, 2: red, 3: flower

        Queue<int[]> q = new ArrayDeque<>();

        // 초기 배양액 위치 삽입
        for(int i=0; i<picked.length; i++){
            if(picked[i] == 0) continue;
            int[] pos = fluidsPos.get(i);
            stateMatrix[pos[0]][pos[1]] = picked[i];
            q.add(new int[]{pos[0], pos[1]});
        }

        // bfs
        while(!q.isEmpty()){
            int[] cur =q.poll();
            int y = cur[0];
            int x = cur[1];
            if(stateMatrix[y][x] == 3) continue;

            for(int dir=0; dir<4; dir++){
                int ny = y + dy[dir];
                int nx = x + dx[dir];
                if(ny < 0 || nx < 0 || ny >= N || nx >= M || matrix[ny][nx] == 0) continue;

                if(stateMatrix[ny][nx] == 0){
                    stateMatrix[ny][nx] = stateMatrix[y][x];
                    timeMatrix[ny][nx] = timeMatrix[y][x] + 1;
                    q.add(new int[]{ny, nx});
                }
                // 같은 시간 + green 이동 위치에 red가 있는 경우
                if(stateMatrix[y][x] == 1 && stateMatrix[ny][nx] == 2 && timeMatrix[ny][nx] == timeMatrix[y][x] + 1){
                    stateMatrix[ny][nx] = 3;
                    cnt++;
                }

                // 같은 시간 + red 이동 위치에 green 있는 경우
                if(stateMatrix[y][x] == 2 && stateMatrix[ny][nx] == 1 && timeMatrix[ny][nx] == timeMatrix[y][x] + 1){
                    stateMatrix[ny][nx] = 3;
                    cnt++;
                }
            }
        }

        answer = Math.max(answer, cnt);
    }

    public static void pickGreen(int[] picked, int G, int R, int depth, int start) throws Exception{
        if(depth == G) {
            pickRed(picked, R, 0, 0);
            return;
        }

        for(int i=start; i < picked.length; i++){
            picked[i] = 1;
            pickGreen(picked, G, R, depth+1, i + 1);
            picked[i] = 0; // 복구
        }
    }

    public static void pickRed(int[] picked, int R, int depth, int start) throws Exception{
        if(depth == R){
            // 이때의 picked로 solution
            saveFlowerCnt(picked, matrix.length, matrix[0].length);
            return;
        }

        for(int i = start; i < picked.length; i++){
            if(picked[i] == 1) continue;
            picked[i] = 2;
            pickRed(picked, R, depth+1, i+1);
            picked[i] = 0;
        }
    }
}
