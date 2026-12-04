/*
 * @lc app=leetcode id=630 lang=java
 *
 * [630] Course Schedule III
 */

// @lc code=start
class Solution {
    public int scheduleCourse(int[][] courses) {

        Arrays.sort(courses, (a,b)->Integer.compare(a[1],b[1]));

        PriorityQueue<Integer> maxHeap=new PriorityQueue<>(Collections.reverseOrder());

        int time=0;

        for(int[] course:courses){

            time+=course[0];
            maxHeap.offer(course[0]);
            if(time>course[1]){
                time-=maxHeap.poll();
            }

        }
        return maxHeap.size();
        
    }
}
// @lc code=end

