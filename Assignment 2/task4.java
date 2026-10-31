
import java.io.*;
import java.util.*;

public class task4 {
    public static void main(String [] args)throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer stn=new StringTokenizer(br.readLine());
        int length=Integer.parseInt(stn.nextToken());
        int target=Integer.parseInt(stn.nextToken());

        StringTokenizer st=new StringTokenizer(br.readLine());
        int[] array=new int[length];
        
        for(int i=0;i<length;i++){
            array[i]=Integer.parseInt(st.nextToken());
        }

        subArrayFinder(array,bw,target);
        bw.flush();
    }
    public static void subArrayFinder(int[] array, BufferedWriter bw,int target)throws IOException{
        int start=0;
        int end=0;
        int number=0; 
        int max=0;
        int sum=0;

        while(end<array.length){

            if(sum+array[end]<=target){
                sum+=array[end];
                end++;
                number++;
            }
            else if(start<end){
                sum-=array[start];
                start++;
                number--;
            }
            else{
                end++;
                start++;
            }
            if(number>max){
                max=number;
            }
        }
        bw.write(max+" ");
    }
    
}
