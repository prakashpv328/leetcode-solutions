class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        int l=deck.length;

        int[] res=new int[l];
        Queue<Integer> q=new ArrayDeque<>();

        for(int i=0;i<l;i++){
            q.offer(i);
        }

        for(int i=0;i<l;i++){
            int idx=q.poll();
            res[idx]=deck[i];

            if(!q.isEmpty()){
                q.offer(q.poll());
            }
        }
        return res;
    }
}