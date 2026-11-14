import java.io.*;
import java.util.*;

public class task8 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());

        int nodes=Integer.parseInt(st.nextToken());
        int queries=Integer.parseInt(st.nextToken());

        int[][] graph=new int[nodes+1][nodes];
        int[] count=new int[nodes+1];

        for(int i=1;i<=nodes;i++){
            for(int j=1;j<=nodes;j++){
                if(i!=j && gcd(i,j)==1){
                    graph[i][count[i]]=j;
                    count[i]++;
                }
            }
        }

        for(int i=0;i<queries;i++){
            StringTokenizer input=new StringTokenizer(br.readLine());
            
            int node=Integer.parseInt(input.nextToken());
            int target=Integer.parseInt(input.nextToken());

            if(target>count[node]){
                bw.write(-1+"");
                bw.newLine();
            }
            else{
                bw.write(graph[node][target-1]+"");
                bw.newLine();
            }
            bw.flush();
        }
    }
    public static int gcd(int i,int j){
        while(j!=0){
            int temp=j;
            j=i%j;
            i=temp;
        }
        return i;
    }
}