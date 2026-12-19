import java.util.*;
import java.io.*;

public class task1 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st= new StringTokenizer(br.readLine());

        int nodes=Integer.parseInt(st.nextToken());
        int edges=Integer.parseInt(st.nextToken());
        int start=Integer.parseInt(st.nextToken());
        int end=Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<int[]>> list= new ArrayList<>();

        for(int i=0;i<=nodes;i++){
            list.add(new ArrayList<>());
        }

        StringTokenizer stNodes=new StringTokenizer(br.readLine());
        StringTokenizer stEdges=new StringTokenizer(br.readLine());
        StringTokenizer stWeights=new StringTokenizer(br.readLine());

        for(int i=0;i<edges;i++){
            int knot=Integer.parseInt(stNodes.nextToken());
            int rim=Integer.parseInt(stEdges.nextToken());
            int mass=Integer.parseInt(stWeights.nextToken());

            list.get(knot).add(new int[]{rim,mass});
        }
        dihstra(list,nodes,start,end,bw);
        bw.flush();
    }
    
    public static void dihstra( ArrayList<ArrayList<int[]>> list,int nodes,int start,int end,BufferedWriter bw)throws IOException{
        long[] distance= new long[nodes+1];
        int[] colours= new int[nodes+1];
        Arrays.fill(distance, Long.MAX_VALUE);
        Arrays.fill(colours, -1);

        PriorityQueue<long[]> pq=new PriorityQueue<>((a,b)->Long.compare(a[1], b[1]));

        distance[start]=0;
        pq.offer(new long[]{start,0});

        while(!pq.isEmpty()){
            long[] curr=pq.poll();
            int node=(int)curr[0];
            long dist= curr[1];

            if(dist>distance[node])continue;
            if(node==end)break;

            for(int i=0;i<list.get(node).size();i++){
                int[] edge=list.get(node).get(i);

                int next=edge[0];
                int weight=edge[1];

                if(dist+weight<distance[next]){
                    distance[next]=dist+weight;
                    colours[next]=node;
                    pq.offer(new long[]{next,distance[next]});
                }
            }
        }
        if(distance[end]==Long.MAX_VALUE){
            bw.write("-1\n");
        }
        else{
            bw.write(distance[end]+"\n");

            ArrayList<Integer>path= new ArrayList<>();
            int curr=end;
            while(curr!=-1){
                path.add(curr);
                curr= colours[curr];
            }

            Collections.reverse(path);

            for(int num: path){
                bw.write(num+" ");
            }
            
        }
    }
}
