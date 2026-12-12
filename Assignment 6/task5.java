import java.io.*;
import java.util.*;

public class task5 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());
        int nodes=Integer.parseInt(st.nextToken());
        int edges=Integer.parseInt(st.nextToken());
        int numStarts=Integer.parseInt(st.nextToken());
        int numTargets=Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        for(int i=0;i<=nodes;i++){
            list.add(new ArrayList<>());
        }

        for(int i=0;i<edges;i++){
            StringTokenizer road=new StringTokenizer(br.readLine());
            int u=Integer.parseInt(road.nextToken());
            int v=Integer.parseInt(road.nextToken());
            list.get(u).add(v);
            list.get(v).add(u);
        }

        int[] starts=new int[numStarts];
        StringTokenizer startInput=new StringTokenizer(br.readLine());
        for(int i=0;i<numStarts;i++){
            starts[i]=Integer.parseInt(startInput.nextToken());
        }

        int[] colours=new int[nodes+1];
        int[] dist=new int[nodes+1];

        bfs(starts,list,colours,dist);

        StringTokenizer targetInput=new StringTokenizer(br.readLine());
        for(int i=0;i<numTargets;i++){
            int t=Integer.parseInt(targetInput.nextToken());
            if(colours[t]==0){
                bw.write("-1 ");
            }
            else{
                bw.write(dist[t]+" ");
            }
        }
        bw.write("\n");
        bw.flush();
    }

    public static void bfs(int[] starts,ArrayList<ArrayList<Integer>> list,int[] colours,int[] dist){
        Queue<Integer> q=new LinkedList<>();

        for(int i=0;i<starts.length;i++){
            int s=starts[i];
            if(colours[s]==0){
                colours[s]=1;
                q.add(s);
            }
        }

        while(!q.isEmpty()){
            int curr=q.poll();

            for(int i=0;i<list.get(curr).size();i++){
                int next=list.get(curr).get(i);

                if(colours[next]==0){
                    colours[next]=1;
                    dist[next]=dist[curr]+1;
                    q.add(next);
                }
            }
        }
    }
}