import java.io.*;
import java.util.*;

public class task3 {
    public static void main(String [] args)throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        int length1=Integer.parseInt(br.readLine());
        int [] array1=new int[length1];
        StringTokenizer arr1=new StringTokenizer(br.readLine());

        for(int i=0;i<length1;i++){
            array1[i]=Integer.parseInt(arr1.nextToken());
        }

        int length2=Integer.parseInt(br.readLine());
        int [] array2=new int[length2];
        StringTokenizer arr2=new StringTokenizer(br.readLine());

        for(int i=0;i<length2;i++){
            array2[i]=Integer.parseInt(arr2.nextToken());
        }

        kindaMergeSort(array1,array2,bw);
        bw.flush();
    }

    public static void kindaMergeSort(int[] array1, int[] array2,BufferedWriter bw)throws IOException{
        int start1=0;
        int start2=0;
        int pointer=0;
        int[] mergedArray=new int[array1.length+array2.length];

        while(start1<array1.length && start2<array2.length){
            if(array1[start1]<=array2[start2]){
                mergedArray[pointer++]=array1[start1++];
            }
            else if(array2[start2]<array1[start1]){
                mergedArray[pointer++]=array2[start2++];
            }
        }
        while(start1<array1.length){
            mergedArray[pointer++]=array1[start1++];
        }
        while(start2<array2.length){
            mergedArray[pointer++]=array2[start2++];
        }

        for(int i=0;i<mergedArray.length;i++){
            bw.write(mergedArray[i]+" ");
        }
    }
    
}