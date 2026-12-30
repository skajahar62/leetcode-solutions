class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer>st=new Stack<>();
        for(int num:asteroids){
            while(!st.isEmpty() && num<0 && st.peek()>0){
                int sum=num+st.peek();
                if(sum<0){
                    st.pop();
                }
                else if(sum>0){
                    num=0;
                }
                else{
                    st.pop();
                    num=0;
                }
            }
            if(num!=0){
                st.push(num);
            }
        }
        int result[]=new int[st.size()];
        for(int i=0;i<st.size();i++){
            result[i]=st.get(i);
        }
        return result;
    }
}