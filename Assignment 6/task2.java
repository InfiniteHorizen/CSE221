import java.io.*;
import java.util.*;

public class task2 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer input=new StringTokenizer(br.readLine());
        int players=Integer.parseInt(input.nextToken());
        int tackles=Integer.parseInt(input.nextToken());

        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        for(int i=0;i<=players;i++){
            list.add(new ArrayList<>());
        }

        for(int i=0;i<tackles;i++){
            StringTokenizer match=new StringTokenizer(br.readLine());
            int player1=Integer.parseInt(match.nextToken());
            int player2=Integer.parseInt(match.nextToken());
            list.get(player1).add(player2);
            list.get(player2).add(player1);
        }

        int[] colours=new int[players+1];
        int sol=0;

        for(int i=1;i<=players;i++){
            if(colours[i]==0){
                sol+=bfs(i,list,colours);
            }
        }

        bw.write(sol+"\n");
        bw.flush();
    }

    public static int bfs(int start,ArrayList<ArrayList<Integer>> list,int[] colours){
        Queue<Integer> q=new LinkedList<>();
        q.add(start);
        colours[start]=1;

        int robots=1;
        int humans=0;

        while(!q.isEmpty()){
            int curr=q.poll();

            for(int i=0;i<list.get(curr).size();i++){
                int opponent=list.get(curr).get(i);

                if(colours[opponent]==0){
                    if(colours[curr]==1){
                        colours[opponent]=2;
                        humans++;
                    }
                    else{
                        colours[opponent]=1;
                        robots++;
                    }
                    q.add(opponent);
                }
            }
        }

        return Math.max(robots,humans);
    }
}