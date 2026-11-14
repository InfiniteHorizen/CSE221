import java.io.*;
import java.util.*;

public class task1 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());

        int nodes=Integer.parseInt(st.nextToken());
        int edges=Integer.parseInt(st.nextToken());

        int[][] matrix=new int[nodes][nodes];

        for(int i=0;i<edges;i++){
            StringTokenizer input=new StringTokenizer(br.readLine());
            int row=Integer.parseInt(input.nextToken());
            int col=Integer.parseInt(input.nextToken());
            int weight=Integer.parseInt(input.nextToken());

            matrix[row-1][col-1]=weight;
        }
        printMatrix(bw,matrix);
        bw.flush();
    }

    public static void printMatrix(BufferedWriter bw, int[][] matrix)throws IOException{
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                bw.write(matrix[i][j] + " ");
            }
            bw.newLine();
        }
    }
}
