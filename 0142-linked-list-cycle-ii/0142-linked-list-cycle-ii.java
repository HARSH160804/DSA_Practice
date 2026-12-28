/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {

        ListNode slow= head;
        ListNode fast=head;

        while(fast != null && fast.next != null)
        {
            fast=fast.next.next;
            slow=slow.next;

            if(slow==fast)
            {
                slow=head;
                while(slow!=fast)
                {
                    slow=slow.next;
                    fast=fast.next;
                }

                return slow;
                
                
            }

        }

        return null;
        
    }
}

/*
IMPORTANT NOTES:

1. Floyd's Cycle Detection Algorithm (Tortoise and Hare).

2. Phase 1:
   - Slow moves 1 step.
   - Fast moves 2 steps.
   - If slow == fast, cycle exists.

3. Phase 2:
   - Reset slow to head.
   - Keep fast at the meeting point.
   - Move both one step at a time.
   - They meet at the cycle entry point.

4. Why does Phase 2 work?
   Let:
   a = Distance from head to cycle entry.
   C = Length of cycle.
   x = Distance from cycle entry to meeting point.

   Since fast travels twice as far as slow:
   2(a + x) - (a + x) = nC

   Therefore:
   a + x = nC
   a = nC - x

   Hence, moving both pointers a steps makes them
   meet at the cycle entry.

5. Always check:
   fast != null && fast.next != null
   before moving fast by two steps.

Time Complexity: O(n)
Space Complexity: O(1)
*/