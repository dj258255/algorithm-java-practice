class Solution {
    public long solution(int k, int d) {
        long answer = 0;
        long dd = (long) d * d;

        for (long x = 0; x <= d; x += k) {
            long yMax = (long) Math.sqrt(dd - x * x);
            answer += yMax / k + 1;
        }

        return answer;
    }
}