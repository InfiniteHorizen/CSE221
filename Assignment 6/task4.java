import java.io.*;
import java.util.*;

public class task4 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());
        int nodes=Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        for(int i=0;i<=nodes;i++){
            list.add(new ArrayList<>());
        }

        for(int i=0;i<nodes-1;i++){
            StringTokenizer road=new StringTokenizer(br.readLine());
            int start=Integer.parseInt(road.nextToken());
            int end=Integer.parseInt(road.nextToken());
            list.get(start).add(end);
            list.get(end).add(start);
        }

        int[] dist1=new int[nodes+1];
        int end1=bfs(1,nodes,list,dist1);

        int[] dist2=new int[nodes+1];
        int end2=bfs(end1,nodes,list,dist2);

        bw.write(dist2[end2]+"\n");
        bw.write(end1+" "+end2+"\n");
        bw.flush();
    }

    public static int bfs(int start,int nodes,ArrayList<ArrayList<Integer>> list,int[] dist){
        int[] colours=new int[nodes+1];
        Queue<Integer> q=new LinkedList<>();

        q.add(start);
        colours[start]=1;

        int farthest=start;

        while(!q.isEmpty()){
            int curr=q.poll();

            for(int i=0;i<list.get(curr).size();i++){
                int next=list.get(curr).get(i);

                if(colours[next]==0){
                    colours[next]=1;
                    dist[next]=dist[curr]+1;
                    q.add(next);

                    if(dist[next]>dist[farthest]){
                        farthest=next;
                    }
                }
            }
        }

        return farthest;
    }
}