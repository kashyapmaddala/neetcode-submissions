/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */

class Solution {
public:
    ListNode* removeNthFromEnd(ListNode* head, int n) {
        int size = 0;
        ListNode *temp = head;
        while (temp) {
            temp = temp->next;
            size++;
        }
        if (n == size) {
            head = head->next;
            return head;
        }
        int visited = 0;
        temp = head;
        while (temp) {
            if (n + visited == size - 1) {
                temp->next = temp->next->next;
                break;
            }
            visited++;
            temp = temp->next;
        }
        return head;
    }
};
