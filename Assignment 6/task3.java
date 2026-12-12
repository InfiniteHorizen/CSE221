import java.io.*;
import java.util.*;

public class task3 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());
        int size=Integer.parseInt(st.nextToken());

        StringTokenizer pos=new StringTokenizer(br.readLine());
        int startX=Integer.parseInt(pos.nextToken());
        int startY=Integer.parseInt(pos.nextToken());
        int targetX=Integer.parseInt(pos.nextToken());
        int targetY=Integer.parseInt(pos.nextToken());

        int sol=bfs(size,startX,startY,targetX,targetY);

        bw.write(sol+"\n");
        bw.flush();
    }

    public static int bfs(int size,int startX,int startY,int targetX,int targetY){
        if(startX==targetX && startY==targetY){
            return 0;
        }

        int[][] colours=new int[size+1][size+1];
        int[][] moves=new int[size+1][size+1];

        int[] dx={-2,-2,-1,-1,1,1,2,2};
        int[] dy={-1,1,-2,2,-2,2,-1,1};

        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{startX,startY});
        colours[startX][startY]=1;

        while(!q.isEmpty()){
            int[] curr=q.poll();
            int currX=curr[0];
            int currY=curr[1];

            for(int i=0;i<8;i++){
                int nextX=currX+dx[i];
                int nextY=currY+dy[i];

                if(nextX>=1 && nextX<=size && nextY>=1 && nextY<=size && colours[nextX][nextY]==0){
                    colours[nextX][nextY]=1;
                    moves[nextX][nextY]=moves[currX][currY]+1;

                    if(nextX==targetX && nextY==targetY){
                        return moves[nextX][nextY];
                    }

                    q.add(new int[]{nextX,nextY});
                }
            }
        }

        return -1;
    }
}