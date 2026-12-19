import java.util.*;
import java.io.*;

public class task4 {
    public static void main(String[] args) throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st= new StringTokenizer(br.readLine());

        int nodes=Integer.parseInt(st.nextToken());
        int edges=Integer.parseInt(st.nextToken());
        int start=Integer.parseInt(st.nextToken());
        int end=Integer.parseInt(st.nextToken());

        int[] weights= new int[nodes+1];
        st=new StringTokenizer(br.readLine());
        for(int i=1;i<=nodes;i++){
            weights[i]=Integer.parseInt(st.nextToken());
        }

        ArrayList<ArrayList<Integer>> list= new ArrayList<>();

        for(int i=0;i<=nodes;i++){
            list.add(new ArrayList<>());
        }

        for(int i=0;i<edges;i++){
            st=new StringTokenizer(br.readLine());
            int knot=Integer.parseInt(st.nextToken());
            int rim=Integer.parseInt(st.nextToken());

            list.get(knot).add(rim);
        }

        dihstra(list,weights,nodes,start,end,bw);
        bw.flush();
    }

    public static void dihstra(ArrayList<ArrayList<Integer>> list,int[] weights,int nodes,int start,int end,BufferedWriter bw) throws IOException {
        long[] distance= new long[nodes+1];
        Arrays.fill(distance, Long.MAX_VALUE);

        PriorityQueue<long[]> pq=new PriorityQueue<>((a,b)->Long.compare(a[1], b[1]));

        distance[start]=weights[start];
        pq.offer(new long[]{start,distance[start]});

        while(!pq.isEmpty()){
            long[] curr=pq.poll();
            int node=(int)curr[0];
            long dist= curr[1];

            if(dist>distance[node])continue;
            if(node==end)break;

            for(int i=0;i<list.get(node).size();i++){
                int next=list.get(node).get(i);

                if(dist+weights[next]<distance[next]){
                    distance[next]=dist+weights[next];
                    pq.offer(new long[]{next,distance[next]});
                }
            }
        }

        if(distance[end]==Long.MAX_VALUE){
            bw.write("-1\n");
        }
        else{
            bw.write(distance[end]+"\n");
        }
    }
}