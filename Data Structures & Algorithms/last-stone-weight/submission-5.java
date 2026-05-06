class Solution {
    public int lastStoneWeight(int[] stones) {

        int difference = stones[0];

        PriorityQueue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());

        for(int i = 0; i< stones.length ; i++){
            queue.offer(stones[i]);
        }

        while(queue.size() > 1) {

        int heavy1 = queue.poll();
        int heavy2 = queue.poll();

        if(heavy1!= heavy2) {

            difference = heavy1 - heavy2;
        }

        if(heavy1 == heavy2){
            difference = heavy1 - heavy2;
        }

        queue.offer(difference);
        }

        return difference;
            
        
    }
}
