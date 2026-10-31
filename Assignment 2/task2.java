import java.io.*;
import java.util.*;

public class task2 {
    public static void main(String [] args)throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());
        int length1=Integer.parseInt(st.nextToken());
        int length2=Integer.parseInt(st.nextToken());
        int target= Integer.parseInt(st.nextToken());

        int[] array1=new int[length1];
        int[] array2=new int[length2];

        StringTokenizer arr1=new StringTokenizer(br.readLine());
        
        for(int i=0;i<length1;i++){
            array1[i]=Integer.parseInt(arr1.nextToken());
        }

        StringTokenizer arr2=new StringTokenizer(br.readLine());

        for(int i=0;i<length2;i++){
            array2[i]=Integer.parseInt(arr2.nextToken());
        }
        targetFinder(array1,array2,target,bw);
        bw.flush();
    }

    public static void targetFinder(int [] array1,int[] array2, int target,BufferedWriter bw)throws IOException{
        int start=0;
        int end=array2.length-1;
        int difference=Integer.MAX_VALUE;
        String closeCall="";

        while(true){

            int change=Math.abs(((array1[start]+array2[end])-target));
            
            if(change<difference){
                difference=change;
                closeCall=((start+1)+" "+(end+1));
            }

            if(array1[start]+array2[end]==target){
                bw.write((start+1)+" "+(end+1));
                return ;
            }
            else if(array1[start]+array2[end]<target){
                start+=1;
            }
            else if(array1[start]+array2[end]>target){
                end-=1;
            }

            if((start>=array1.length)||(end<0)){
                break;
            }
        }
        bw.write(closeCall);
    }
    
}
