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
 import java.util.HashSet;
 import java.util.Set;

public class Solution141 {
    public boolean hasCycle(ListNode head) {

     Set<ListNode> visitados = new HashSet<>();
     ListNode actual = head;

     while (actual !=null){
        if (visitados.contains(actual)){
            return true;
        }
        visitados.add(actual);
        actual = actual.next;
     }   
     return false;
    }
}