class Solution {
    String[] sArr = {"A","E","I","O","U"};
    String word;
    int answer;
    boolean isOut;
    
    public void dfs(int d, String str){
        if(d==5 || isOut){
            return;
        }
        
        for(int i=0; i<5; i++){
            if(isOut)
                return;
            
            answer++;
            if(word.equals(str + sArr[i])){
                isOut = true;
                return;
            }
            dfs(d+1,str + sArr[i]);
        }
    }
    
    public int solution(String word) {
        answer = 0;
        this.word = word;
        isOut = false;
        
        dfs(0,"");
        
        return answer;
    }
}