# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def mergeTwoLists(self, list1: Optional[ListNode], list2: Optional[ListNode]) -> Optional[ListNode]:
        if list1 == None and list2 == None:
            return None
        elif list1 == None:
            return list2
        elif list2 == None:
            return list1


        merged = curr = None
        while list1 != None and list2 != None:
            if list1.val < list2.val:
                if curr == None:
                    curr = ListNode(list1.val, None)
                    merged = curr
                else:
                    curr.next = ListNode(list1.val, None)
                    curr = curr.next
                list1 = list1.next
            else:
                if curr == None:
                    curr = ListNode(list2.val, None)
                    merged = curr
                else:
                    curr.next = ListNode(list2.val, None)
                    curr = curr.next
                list2 = list2.next

        if list1 == None:
            curr.next = list2
        elif list2 == None:
            curr.next = list1

        return merged
        