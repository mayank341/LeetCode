import java.lang.classfile.components.ClassPrinter.ListNode;
import java.util.regex.Pattern;

public class MiddleLinkedList {

    public static ListNode findMiddle(ListNode head){

        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

// ____________________________________________________________________________________________________
//     1️⃣ Best Approach: Slow & Fast Pointer (Tortoise–Hare)

// Idea is simple:

// slow moves 1 step
add
// fast moves 2 steps

// When fast reaches the end → slow will be at the middle.

// Time Complexity: O(n)
// Space Complexity: O(1)

// 2️⃣ Code Structure (Java)
// class Solution {
//     public ListNode middleNode(ListNode head) {
        
//         ListNode slow = head;
//         ListNode fast = head;

//         while(fast != null && fast.next != null){
//             slow = slow.next;
//             fast = fast.next.next;
//         }

//         return slow;
//     }
// }
// 3️⃣ Structure Breakdown (Important for writing in exam/interview)
// Step 1 — Initialize pointers
// ListNode slow = head;
// ListNode fast = head;

// Both start from head.

// Step 2 — Traverse loop
// while(fast != null && fast.next != null)

// Why?

// Because fast moves 2 steps, so we must ensure:

// fast exists

// fast.next exists

// Step 3 — Move pointers
// slow = slow.next;
// fast = fast.next.next;

// So fast finishes early.

// Step 4 — Return middle
// return slow;

// Because slow pointer stops exactly at middle.

// 4️⃣ Dry Run Example

// Linked List:

// 1 → 2 → 3 → 4 → 5
// slow	fast
// 1	1
// 2	3
// 3	5

// Fast reached end → slow = 3 → middle.

// 5️⃣ Even Nodes Case
// 1 → 2 → 3 → 4 → 5 → 6

// Result will be:

// 4

// Because slow stops at second middle.

// 6️⃣ Pattern Recognition (Important for DSA)

// This slow-fast pointer pattern is used in many problems:

// Find middle of linked list

// Detect cycle in linked list (Floyd Algorithm)

// Find start of cycle

// Check palindrome linked list

// So learning this pattern once helps solve many problems.

