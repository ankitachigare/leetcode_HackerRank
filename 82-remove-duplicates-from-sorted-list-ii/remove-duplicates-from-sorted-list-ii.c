/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
 struct ListNode* deleteDuplicates(struct ListNode* head) {
        if(head==NULL||head->next==NULL){
            return head;
        }else{
            struct ListNode *temp,*p;
            temp=head;
            p=NULL;
            while (temp != NULL && temp->next != NULL) {
                if (temp->val == temp->next->val) {
                    int val=temp->val;
                    while(temp!=NULL && val==temp->val){
                        temp=temp->next;
                    }
                    if (p == NULL) {
                        head=temp;
                    } else {
                    p->next = temp;
                    }
                } else {
                    p = temp;
                    temp = temp->next;
                }
            }
        }
    return head;
}