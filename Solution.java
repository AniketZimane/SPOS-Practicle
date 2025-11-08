public class Solution{

    public int totalMoney(int n)
    {
        int a=1;
        int d=1;
        int sum=0;
        while (n>0) {
            int days=Math.min(n,7);
            sum+=((days*(2*a+(days-1)*d))/2);
            a+=1;
            n=n-7;
        }
        return sum;
    }
    public static void main(String[] args) {
        Solution s1=new Solution();
        int n=10;
        System.out.println(s1.totalMoney(4));
    }
}