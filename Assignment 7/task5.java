import java.util.*;
import java.io.*;

public class task5 {
    public static void main(String[] args) throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st= new StringTokenizer(br.readLine());

        int nodes=Integer.parseInt(st.nextToken());
        int edges=Integer.parseInt(st.nextToken());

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

        dihstra(list,nodes,1,nodes,bw);
        bw.flush();
    }

    public static void dihstra(ArrayList<ArrayList<int[]>> list,int nodes,int start,int end,BufferedWriter bw) throws IOException {
        long[][] distance= new long[nodes+1][2];
        for(int i=0;i<=nodes;i++){
            distance[i][0]=Long.MAX_VALUE;
            distance[i][1]=Long.MAX_VALUE;
        }

        PriorityQueue<long[]> pq=new PriorityQueue<>((a,b)->Long.compare(a[1], b[1]));

        distance[start][0]=0;
        distance[start][1]=0;
        pq.offer(new long[]{start,0,0});
        pq.offer(new long[]{start,0,1});

        while(!pq.isEmpty()){
            long[] curr=pq.poll();
            int node=(int)curr[0];
            long dist= curr[1];
            int parity=(int)curr[2];

            if(dist>distance[node][parity])continue;
            if(node==end)break;

            for(int i=0;i<list.get(node).size();i++){
                int[] edge=list.get(node).get(i);

                int next=edge[0];
                int weight=edge[1];
                int nextParity=weight%2;

                if(nextParity==parity)continue;

                if(dist+weight<distance[next][nextParity]){
                    distance[next][nextParity]=dist+weight;
                    pq.offer(new long[]{next,distance[next][nextParity],nextParity});
                }
            }
        }

        long ans=Math.min(distance[end][0],distance[end][1]);
        if(ans==Long.MAX_VALUE){
            bw.write("-1\n");
        }
        else{
            bw.write(ans+"\n");
        }
    }
}