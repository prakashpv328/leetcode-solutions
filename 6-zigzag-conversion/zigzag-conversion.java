class Solution {
    public String convert(String s, int n) {
        int l=s.length();
        if(n==1 || n>=l) return s;

        int idx=0,step=1;

        List<Character>[] rows=new ArrayList[n];
        for(int i=0;i<n;i++){
            rows[i]=new ArrayList<>();
        }

        for(char c:s.toCharArray()){
            rows[idx].add(c);
            if(idx==0){
                step=1;
            }
            else if(idx==n-1){
                step=-1;
            }
            idx+=step;
        }

        StringBuilder sb=new StringBuilder();
        for(List<Character> list:rows){
            for(char c:list){
                sb.append(c);
            }
        }

        return sb.toString();
    }
}