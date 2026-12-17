package Maxbr221.github.icompas.leet64;

import java.util.HashSet;

public class LinkedListCycle {

    public boolean hasCycle(ListNode head) {
        HashSet<ListNode> lista = new HashSet<>();

        ListNode atual = head;

        while(atual != null){
            if(lista.contains(atual)){
                return true;
            }
            lista.add(atual);
            atual = atual.next;
        }
        return false;

    }
}
