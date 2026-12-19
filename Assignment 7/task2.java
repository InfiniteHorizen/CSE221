import java.util.*;
import java.io.*;

public class task2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st= new StringTokenizer(br.readLine());

        int nodes=Integer.parseInt(st.nextToken());
        int edges=Integer.parseInt(st.nextToken());
        int alice=Integer.parseInt(st.nextToken());
        int bob=Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<int[]>> list= new ArrayList<>();

        for(int i=0;i<=nodes;i++){
            list.add(new ArrayList<>());
        }

        for(int i=0;i<edges;i++){
            st=new StringTokenizer(br.readLine());
            int knot=Integer.parseInt(st.nextToken());
            int rim=Integer.parseInt(st.nextToken());
            int mass=Integer.parseInt(st.nextToken());

            list.get(knot).add(new int[]{rim,mass});
        }

        long[] distAlice=dihstra(list,nodes,alice);
        long[] distBob=dihstra(list,nodes,bob);

        long minTime=Long.MAX_VALUE;
        int meetNode=-1;

        for(int i=1;i<=nodes;i++){
            if(distAlice[i]!=Long.MAX_VALUE && distBob[i]!=Long.MAX_VALUE){
                long time=Math.max(distAlice[i],distBob[i]);
                if(time<minTime){
                    minTime=time;
                    meetNode=i;
                }
            }
        }

        if(meetNode==-1){
            bw.write("-1\n");
        }
        else{
            bw.write(minTime+" "+meetNode+"\n");
        }
        bw.flush();
    }

    public static long[] dihstra(ArrayList<ArrayList<int[]>> list,int nodes,int start){
        long[] distance= new long[nodes+1];
        Arrays.fill(distance, Long.MAX_VALUE);

        PriorityQueue<long[]> pq=new PriorityQueue<>((a,b)->Long.compare(a[1], b[1]));

        distance[start]=0;
        pq.offer(new long[]{start,0});

        while(!pq.isEmpty()){
            long[] curr=pq.poll();
            int node=(int)curr[0];
            long dist= curr[1];

            if(dist>distance[node])continue;

            for(int i=0;i<list.get(node).size();i++){
                int[] edge=list.get(node).get(i);

                int next=edge[0];
                int weight=edge[1];

                if(dist+weight<distance[next]){
                    distance[next]=dist+weight;
                    pq.offer(new long[]{next,distance[next]});
                }
            }
        }

        return distance;
    }
}