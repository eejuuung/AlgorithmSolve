class Solution {
    public int solution(int n, int w, int num) {
        int answer = (n/w);
        boolean lastD = false;
        int count = 0;
        int m = 0;
        
        for(int i=1; i<=n; i+=w){
            lastD = !lastD;
            
            if(i <= num && num < i+w){
                count = num - i + 1;
                
                if(!lastD)
                    count = (w-count)+1;
            }
            else if(i<num)
                m++;
        }
        
        // 맨끝
        boolean[] visit = new boolean[w];
        int total = n%w;
        if(lastD){ // 정방향일때
            for(int i=0, j=0; i<total && j<count; i++, j++){
                visit[i] = true;
            }
        } else{ // 역방향일때
            for(int i=w-1, j=0; i>=w-total && j<count; i--, j++){
                visit[i] = true;
            }
        }
        if(visit[count-1])
            answer++;
        
        return answer - m;
    }
}