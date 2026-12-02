# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def reverseList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        
        if head == None:
            return head


        temp = head
        new_node = None

        while temp != None:
            if new_node == None:
                new_node = ListNode(val=temp.val, next=None)
            else:
                new_node = ListNode(val=temp.val, next=new_node)

            temp = temp.next
        
        return new_node