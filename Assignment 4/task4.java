import java.io.*;
import java.util.*;

public class task4 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());

        int nodes=Integer.parseInt(st.nextToken());
        int edges=Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> list=new ArrayList<>();

        for(int i=0;i<=nodes;i++){
            list.add(new ArrayList<>());
        }

        int [] degree=new int[nodes+1];

        StringTokenizer rows=new StringTokenizer(br.readLine());
        StringTokenizer cols=new StringTokenizer(br.readLine());

        for(int i=0;i<edges;i++){
            int row=Integer.parseInt(rows.nextToken());
            int col=Integer.parseInt(cols.nextToken());

            list.get(row).add(col);
            list.get(col).add(row);

            degree[row]++;
            degree[col]++;
        }

        int odd=0;

        for(int i=1;i<=nodes;i++){
            if(degree[i]%2==1){
                odd++;
            }
        }

        boolean isPossible=true;

        if(odd!=0 && odd!=2){
            isPossible=false;
        }

        if(isPossible){
            int start=-1;

            for(int i=1;i<=nodes;i++){
                if(list.get(i).size()>0){
                    start=i;
                }
            }
            isPossible=bfs(list,start,nodes,edges);
        }
        if(isPossible){
            bw.write("YES");
        }
        else{
            bw.write("NO");
        }

        bw.flush();

    }

    public static boolean bfs(ArrayList <ArrayList<Integer>> list, int start,int nodes,int edges){
        if(start==-1){
            return true;
        }

        boolean [] isVisited=new boolean[nodes+1];

        Queue<Integer> q= new LinkedList<>();

        q.add(start);
        isVisited[start]=true;
        int count=0;

        while(!q.isEmpty()){
            int current=q.remove();
            count+=list.get(current).size();

            for(int i=0;i<list.get(current).size();i++){
                int next=list.get(current).get(i);

                if(!isVisited[next]){
                    isVisited[next]=true;
                    q.add(next);
                }
            }
        }
        return (count==2*edges);
        
    }
}