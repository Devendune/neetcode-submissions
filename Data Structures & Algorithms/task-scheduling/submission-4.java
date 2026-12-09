class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char t : tasks) freq[t - 'A']++;

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int f : freq) {
            if (f > 0) pq.add(f);
        }

        int time=0;
        while (!pq.isEmpty()) 
        {
            int run=0;
             List<Integer> waitingList=new ArrayList<>();
            for(int counter=1;counter<=n+1;counter++)
            {
                if(pq.size()!=0)
                {
                    int currentFreq=pq.poll();
                    run++;
                    currentFreq--;
                    if(currentFreq>0)
                    waitingList.add(currentFreq);
                }
            }

            pq.addAll(waitingList);
            time+=pq.isEmpty()?run : n+1;
        }
        return time;
    }
}