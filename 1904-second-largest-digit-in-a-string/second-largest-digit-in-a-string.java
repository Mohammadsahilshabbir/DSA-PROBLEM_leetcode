class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        char[] s1=s.toCharArray();
       
        int max1=-1;
        int max2=-1; 
         for (int i = 0; i < n; i++) {
            if (Character.isDigit(s1[i])) {
                int num = s1[i] - '0';
                if (num > max1) {
                    max2=max1;
                    max1 = num;
                }else if(num>max2 && num!=max1){
                    max2=num;
                }
            
            }
        }

        return max2;
    }
}