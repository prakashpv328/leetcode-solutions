class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        int l=s.length();
        for(int i=0;i<l;i++){
            if(i%2==1){
                sb.append((char)(s.charAt(i-1)+s.charAt(i)-'0'));
            }
            else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}