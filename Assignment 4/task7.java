
import java.io.*;
import java.util.*;

public class task7 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());

        int rows=Integer.parseInt(st.nextToken());
        int cols=Integer.parseInt(st.nextToken());
        int knights=Integer.parseInt(st.nextToken());

        boolean[][] board=new boolean[rows+1][cols+1];
        boolean isPossible=false;

        for(int i=0;i<knights;i++){
            StringTokenizer position=new StringTokenizer(br.readLine());

            int x=Integer.parseInt(position.nextToken());
            int y=Integer.parseInt(position.nextToken());

            if(checkKnight(board,x,y,rows,cols)){
                isPossible=true;
            }

            board[x][y]=true;
        }

        if(isPossible){
            bw.write("YES");
        }
        else{
            bw.write("NO");
        }

        bw.flush();
    }

    public static boolean checkKnight(boolean[][] board,int x,int y,int rows,int cols){

        if(x-2>=1 && y-1>=1 && board[x-2][y-1]){
            return true;
        }

        if(x-2>=1 && y+1<=cols && board[x-2][y+1]){
            return true;
        }

        if(x-1>=1 && y-2>=1 && board[x-1][y-2]){
            return true;
        }

        if(x-1>=1 && y+2<=cols && board[x-1][y+2]){
            return true;
        }

        if(x+1<=rows && y-2>=1 && board[x+1][y-2]){
            return true;
        }

        if(x+1<=rows && y+2<=cols && board[x+1][y+2]){
            return true;
        }

        if(x+2<=rows && y-1>=1 && board[x+2][y-1]){
            return true;
        }

        if(x+2<=rows && y+1<=cols && board[x+2][y+1]){
            return true;
        }

        return false;
    }
}
