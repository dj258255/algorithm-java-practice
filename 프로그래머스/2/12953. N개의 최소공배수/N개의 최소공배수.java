class Solution {
    public int solution(int[] arr) {
        int answer = arr[0];
        int n = arr.length;
        
        for(int i = 0 ; i < n; i++){
            answer = lcm(answer,arr[i]);
        }
        
        return answer;
    }
    
    
    //최소 공배수
    public int lcm(int a, int b){
        return (a*b)/gcd(a,b);
    }
    
    //최대 공약수
    public int gcd(int a, int b){
        while(b !=0){
            int temp = a%b;
            a = b;
            b = temp;
        }
        return a;
    }
}