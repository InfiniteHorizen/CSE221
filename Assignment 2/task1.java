import java.io.*;
import java.util.*;

public class task1{
    public static void main(String[] args)throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st=new StringTokenizer(br.readLine());

        int length=Integer.parseInt(st.nextToken());
        int target=Integer.parseInt(st.nextToken());

        int [] array=new int[length];
        StringTokenizer arr=new StringTokenizer(br.readLine());

        for(int i=0;i<length;i++){
            array[i]=Integer.parseInt(arr.nextToken());
        }
        targetFinder(array,target,bw);
        bw.flush();
    }

    public static void targetFinder(int[]array, int target,BufferedWriter bw)throws IOException{
        int start=0;
        int end=array.length-1;

        for(int i=0;i<array.length;i++){
            if(array[start]+array[end]==target){
                bw.write((start+1)+" "+(end+1));
                return ;
            }
            else if(array[start]+array[end]>target){
                end-=1;
            }
            else if(array[start]+array[end]<target){
                start+=1;
            }
            if(start>=end){
                break;
            }
                
        }
        bw.write("-1");
    }
}