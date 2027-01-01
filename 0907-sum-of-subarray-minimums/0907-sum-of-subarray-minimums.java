class Solution {
    public int sumSubarrayMins(int[] arr) {
        
        int n=arr.length;
        int mod=1000000007;

        int[] nse=new int[n];
        int[] pse=new int[n]; 

        Stack<Integer>st=new Stack<>();

        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }

            pse[i]=st.isEmpty() ? -1:st.peek();

            st.push(i);
        }
        st.clear();

        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
             nse[i]=st.isEmpty() ? n:st.peek();
        st.push(i);
        }
        long total=0;

        for(int i=0;i<n;i++){
            int left=i-pse[i];
            int right=nse[i]-i;

            total=(total +(long) left * right * arr[i]) % mod;
        }
        return (int) total;
    }
}