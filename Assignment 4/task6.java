
import java.io.*;
import java.util.*;

public class task6 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());

        int size=Integer.parseInt(st.nextToken());

        StringTokenizer position=new StringTokenizer(br.readLine());

        int x=Integer.parseInt(position.nextToken());
        int y=Integer.parseInt(position.nextToken());

        int count=0;
        String result="";

        if(x-1>=1 && y-1>=1){
            count++;
            result+=(x-1)+" "+(y-1)+"\n";
        }

        if(x-1>=1){
            count++;
            result+=(x-1)+" "+y+"\n";
        }

        if(x-1>=1 && y+1<=size){
            count++;
            result+=(x-1)+" "+(y+1)+"\n";
        }

        if(y-1>=1){
            count++;
            result+=x+" "+(y-1)+"\n";
        }

        if(y+1<=size){
            count++;
            result+=x+" "+(y+1)+"\n";
        }

        if(x+1<=size && y-1>=1){
            count++;
            result+=(x+1)+" "+(y-1)+"\n";
        }

        if(x+1<=size){
            count++;
            result+=(x+1)+" "+y+"\n";
        }

        if(x+1<=size && y+1<=size){
            count++;
            result+=(x+1)+" "+(y+1)+"\n";
        }

        bw.write(count+"\n");
        bw.write(result);
        bw.flush();
    }
}
