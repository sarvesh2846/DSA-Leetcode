import java.util.*;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> deque = new LinkedList<>(); // to track the max
        List<Integer> res = new ArrayList<>(); // to store the max

        //1st window
        for(int i = 0; i < k; i++){   
            while(deque.size() > 0 && nums[deque.getLast()] <= nums[i]){ // smaller track from back
                deque.removeLast();                                      // because we have to maintain decreasing order 
            }
            deque.addLast(i);
        }

        //SWM for other windows
        for(int i = k; i < nums.length; i++){
            res.add(nums[deque.getFirst()]); // previous window max added into ans arry

            //remove the element which are not part of curr window
            while(deque.size() > 0 && deque.getFirst() <= i-k){ // curr window track from first
                deque.removeFirst();
            }

            // remove the smaller values
            while(deque.size() > 0 && nums[deque.getLast()] <= nums[i]){ // smaller track from back
                deque.removeLast();                                      // because we have to maintain decreasing order 
            }
            deque.addLast(i);
        }

        //added last element which is remaining into the deque
        res.add(nums[deque.getFirst()]);

        // added all elements into array
        int[] ans = new int[res.size()];

        for (int i = 0; i < res.size(); i++) {
            ans[i] = res.get(i);
        }

        return ans;

    }


}