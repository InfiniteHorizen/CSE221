import java.io.*;
import java.util.*;

public class task7 {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st=new StringTokenizer(br.readLine());
        int n=Integer.parseInt(st.nextToken());
        String startWord=st.nextToken();
        String endWord=st.nextToken();

        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        for(int i=0;i<26;i++){
            list.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            String w=br.readLine().trim();
            int first=w.charAt(0)-'A';
            int last=w.charAt(w.length()-1)-'A';
            list.get(first).add(last);
        }

        if(startWord.equals(endWord)){
            bw.write("YES\n");
            bw.flush();
            return;
        }

        int start=startWord.charAt(startWord.length()-1)-'A';
        int target=endWord.charAt(0)-'A';
        int[] colours=new int[26];

        bfs(start,list,colours);

        if(colours[target]==1){
            bw.write("YES\n");
        }
        else{
            bw.write("NO\n");
        }
        bw.flush();
    }

    public static void bfs(int start,ArrayList<ArrayList<Integer>> list,int[] colours){
        Queue<Integer> q=new LinkedList<>();
        colours[start]=1;
        q.add(start);

        while(!q.isEmpty()){
            int curr=q.poll();

            for(int i=0;i<list.get(curr).size();i++){
                int next=list.get(curr).get(i);

                if(colours[next]==0){
                    colours[next]=1;
                    q.add(next);
                }
            }
        }
    }
}