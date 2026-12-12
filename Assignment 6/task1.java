import java.io.*;
import java.util.*;

public class task1 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());
        int casses=Integer.parseInt(st.nextToken());

        for(int i=0;i<casses;i++){
            StringTokenizer input=new StringTokenizer(br.readLine());
            int courses=Integer.parseInt(input.nextToken());
            int requirements=Integer.parseInt(input.nextToken());

            ArrayList<ArrayList<Integer>> list= new ArrayList<>();

            for(int j=0;j<=courses;j++){
                list.add(new ArrayList<>());
            }

            int[] inDegree=new int[courses+1];

            for(int k=0;k<requirements;k++){
                StringTokenizer sum= new StringTokenizer(br.readLine());
                int start=Integer.parseInt(sum.nextToken());
                int end=Integer.parseInt(sum.nextToken());

                list.get(start).add(end);
                inDegree[end]++;
            }

            ArrayList<Integer> sol= topoSort(courses,list,inDegree);

            if(sol.size()<courses){
                bw.write("-1\n");
            }
            else{
                for(int m=0;m<sol.size();m++){
                    bw.write(sol.get(m)+" ");
                }
                bw.write("\n");
            }
        }
        bw.flush();     
    }
    public static ArrayList<Integer> topoSort(int casses,ArrayList<ArrayList<Integer>> list,int[] inDegree){
        Queue <Integer> q= new LinkedList<>();
        ArrayList<Integer> sol= new ArrayList<>();

        for(int i=1;i<inDegree.length;i++){
            if(inDegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int curr=q.poll();
            sol.add(curr);

            for(int i=0;i<list.get(curr).size();i++){
                int unlocks=list.get(curr).get(i);
                inDegree[unlocks]--;
                if(inDegree[unlocks]==0){
                    q.add(unlocks);
                }
            }
        }
        return sol;
    }
}