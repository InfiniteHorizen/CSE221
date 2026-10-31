import java.io.*;
import java.util.*;

public class task5 {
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
        int[] subArray=new int[array.length+1];

        int start=0;
        int end=0;
        int number=0; 
        int max=0;
        int distinct=0;

        while(end<array.length){
            int current=array[end];

            if(subArray[current]>0 || distinct<target){
                subArray[current]++;

                if(subArray[current]==1){
                    distinct++;
                }
                end++;
                number++;
            }
            else{
                int remove=array[start];
                subArray[remove]--;

                if(subArray[remove]==0){
                    distinct--;
                }
                start++;
                number--;
            }
            if(number>max){
            max=number;
            }
        }
        bw.write(max+" ");
    }
}
