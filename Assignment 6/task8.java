import java.io.*;
import java.util.*;

public class task8 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());
        int start=Integer.parseInt(st.nextToken());
        int target=Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        for(int i=0;i<10000;i++){
            list.add(new ArrayList<>());
        }

        for(int i=0;i<10000;i++){
            int[] d={i/1000,(i/100)%10,(i/10)%10,i%10};

            for(int j=0;j<4;j++){
                int old=d[j];

                d[j]=(old+1)%10;
                int up=d[0]*1000+d[1]*100+d[2]*10+d[3];
                list.get(i).add(up);

                d[j]=(old+9)%10;
                int down=d[0]*1000+d[1]*100+d[2]*10+d[3];
                list.get(i).add(down);

                d[j]=old;
            }
        }

        int n=Integer.parseInt(br.readLine().trim());
        int[] colours=new int[10000];
        int[] dist=new int[10000];

        for(int i=0;i<n;i++){
            int f=Integer.parseInt(br.readLine().trim());
            colours[f]=2;
        }

        bfs(start,list,colours,dist);

        if(colours[target]!=1){
            bw.write("-1\n");
        }
        else{
            bw.write(dist[target]+"\n");
        }
        bw.flush();
    }

    public static void bfs(int start,ArrayList<ArrayList<Integer>> list,int[] colours,int[] dist){
        Queue<Integer> q=new LinkedList<>();
        colours[start]=1;
        q.add(start);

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