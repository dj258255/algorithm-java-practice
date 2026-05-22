class Solution {
    public long solution(int[] sequence) {
        int n = sequence.length;
        
        long oSum = 0;
        long eSum = 0;
        long answer = 0;
        for(int i = 0 ; i < n; i++){
            long oCur = sequence[i] * (i%2==0 ? 1 : -1);
            long eCur = sequence[i] * (i%2==0 ? -1 : 1);
            
            oSum = Math.max(oSum+oCur , oCur);
            eSum = Math.max(eSum+eCur , eCur);
            
            
            answer = Math.max(answer , Math.max(oSum,eSum));
            
        }

        return answer;
    }
}