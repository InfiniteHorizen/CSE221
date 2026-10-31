import java.io.*;
import java.util.*;

public class task6 {
    public static void main(String [] args)throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());
        int length=Integer.parseInt(st.nextToken());
        int numRange=Integer.parseInt(st.nextToken());

        StringTokenizer arr= new StringTokenizer(br.readLine());
        int[] array= new int[length];

        for(int i=0;i<length;i++){
            array[i]=Integer.parseInt(arr.nextToken());
        }
        for(int i=0;i<numRange;i++){
            StringTokenizer range= new StringTokenizer(br.readLine());
            int start=Integer.parseInt(range.nextToken());
            int end=Integer.parseInt(range.nextToken());

            rangeFinder(array,start,end,bw);
        }
        bw.flush();

    }

    public static void rangeFinder(int [] array, int start, int end,BufferedWriter bw)throws IOException{
        int low=0;
        int high=array.length-1;
        int mid=low+(high-low)/2;
        int found=-1;

        while(low<=high){
            mid=low+(high-low)/2;
            
            if(array[mid]<start){
                low=mid+1;
            }
            else if(array[mid]>end){
                high=mid-1;
            }
            else{
                found=mid;
                break;
            }
        }

        if(found==-1){
            bw.write("0");
            bw.newLine();
            return ;
        }

        low=0;
        high=found;
        int left=found;
        while(low<=high){
            mid=low+(high-low)/2;
            
            if(array[mid]>=start){
                left=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }

        low=found;
        high=array.length-1;
        int right=found;
        while(low<=high){
            mid=low+(high-low)/2;

            if(array[mid]<=end){
                right=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        bw.write((right-left+1)+"");
        bw.newLine();
        
    }
    
}
