import java.io.*;
import java.util.*;

public class task8 {
    public static void main(String [] args)throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st= new StringTokenizer(br.readLine());
        int length=Integer.parseInt(st.nextToken());
        long target=Long.parseLong(st.nextToken());
        
        StringTokenizer arr=new StringTokenizer(br.readLine());
        int[] array=new int[length];

        for(int i=0;i<length;i++){
            array[i]=Integer.parseInt(arr.nextToken());
        }

        ropeFinder(array,bw,target);
        bw.flush();
    }

    public static void ropeFinder(int[] array,BufferedWriter bw,Long target)throws IOException{
        int max=Integer.MIN_VALUE;
        int possible=-1;
        int low=1;
        
        for(int i=0;i<array.length;i++){
            if(array[i]>max){
                max=array[i];
            }
        }
        int mid=low+(max-low)/2;

        while(low<=max){
            long sum=0;

            for(int i=0;i<array.length;i++){
                sum+=array[i]/mid;
            }
            if(sum>=target){
                possible=mid;
                low=mid+1;
            } 
            else if(sum<target){
                max=mid-1;
            }
            mid=low+(max-low)/2;
        }
        bw.write(possible+" ");
    }
    
}