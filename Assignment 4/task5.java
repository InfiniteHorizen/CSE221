import java.io.*;
import java.util.*;

public class task5 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());

        int nodes=Integer.parseInt(st.nextToken());
        int edges=Integer.parseInt(st.nextToken());

        StringTokenizer rows=new StringTokenizer(br.readLine());
        StringTokenizer cols=new StringTokenizer(br.readLine());

        int[] inDegree=new int[nodes+1];
        int[] outDegree=new int[nodes+1];

        for(int i=0;i<edges;i++){
            int row=Integer.parseInt(rows.nextToken());
            int col=Integer.parseInt(cols.nextToken());

            inDegree[col]++;
            outDegree[row]++;
        }

        for(int i=1;i<inDegree.length;i++){
            bw.write(inDegree[i]-outDegree[i]+" ");
        }
        bw.flush();
    }
}