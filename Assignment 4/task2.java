import java.io.*;
import java.util.*;

public class task2 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());

        int nodes=Integer.parseInt(st.nextToken());
        int edges=Integer.parseInt(st.nextToken());

        ArrayList<LinkedList<int[]>> list=new ArrayList<>();

        for(int i=0;i<=nodes;i++){
            list.add(new LinkedList<>());
        }

        StringTokenizer rows=new StringTokenizer(br.readLine());
        StringTokenizer cols=new StringTokenizer(br.readLine());
        StringTokenizer weights=new StringTokenizer(br.readLine());
        
        for(int i=0;i<edges;i++){
            int row=Integer.parseInt(rows.nextToken());
            int col=Integer.parseInt(cols.nextToken());
            int weight=Integer.parseInt(weights.nextToken());

            list.get(row).add(new int[]{col,weight});
        }
        printList(bw,list);
        bw.flush();
    }
    public static void printList(BufferedWriter bw, ArrayList<LinkedList<int[]>> list)throws IOException{
        for(int i=1;i<list.size();i++){
            bw.write(i+":");
            
            for(int j=0;j<list.get(i).size();j++){
                
                int []edge=list.get(i).get(j);
                bw.write(" ("+edge[0]+","+edge[1]+")");
            }
            bw.newLine();
        }
    }

}