import java.io.*;
import java.util.*;

public class task6 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        int n=Integer.parseInt(br.readLine().trim());
        String[] words=new String[n];
        int[] present=new int[26];

        for(int i=0;i<n;i++){
            words[i]=br.readLine().trim();
            for(int j=0;j<words[i].length();j++){
                present[words[i].charAt(j)-'a']=1;
            }
        }

        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        for(int i=0;i<26;i++){
            list.add(new ArrayList<>());
        }
        int[] inDegree=new int[26];

        for(int i=0;i<n-1;i++){
            String w1=words[i];
            String w2=words[i+1];
            int len=Math.min(w1.length(),w2.length());
            boolean found=false;

            for(int j=0;j<len;j++){
                if(w1.charAt(j)!=w2.charAt(j)){
                    int u=w1.charAt(j)-'a';
                    int v=w2.charAt(j)-'a';
                    list.get(u).add(v);
                    inDegree[v]++;
                    found=true;
                    break;
                }
            }

            if(!found && w1.length()>w2.length()){
                bw.write("-1\n");
                bw.flush();
                return;
            }
        }

        String sol=topoSort(list,inDegree,present);
        bw.write(sol+"\n");
        bw.flush();
    }

    public static String topoSort(ArrayList<ArrayList<Integer>> list,int[] inDegree,int[] present){
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int totalChars=0;

        for(int i=0;i<26;i++){
            if(present[i]==1){
                totalChars++;
                if(inDegree[i]==0){
                    pq.add(i);
                }
            }
        }

        StringBuilder sb=new StringBuilder();

        while(!pq.isEmpty()){
            int curr=pq.poll();
            sb.append((char)(curr+'a'));

            for(int i=0;i<list.get(curr).size();i++){
                int next=list.get(curr).get(i);
                inDegree[next]--;
                if(inDegree[next]==0){
                    pq.add(next);
                }
            }
        }

        if(sb.length()!=totalChars){
            return "-1";
        }
        return sb.toString();
    }
}