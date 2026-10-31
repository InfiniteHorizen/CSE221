import java.io.*;
import java.util.*;

public class task7 {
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
        splitFinder(array,bw,target);
        bw.flush();
    }

    public static void splitFinder(int[] array, BufferedWriter bw,Long target)throws IOException{
        long maxValue=Long.MIN_VALUE;
        long sum=0;
        long possible=-1;

        for(int i=0;i<array.length;i++){
            if(array[i]>maxValue){
                maxValue=array[i];
            }
            sum+=array[i];
        }

        long low=maxValue;
        long high=sum;
        long mid=low+(high-low)/2;

        while(low<=high){
            long total=0;
            int groups=1;
            for(int i=0;i<array.length;i++){
                if((total+array[i])<=mid){
                    total+=array[i];
                }
                else{
                    total=array[i];
                    groups++;
                } 
            }
            if(groups<=target){
                possible=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
            mid=low+(high-low)/2;
        }
        bw.write(possible+" ");
    }
    
}

