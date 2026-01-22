// Класс узла списка
class ListNode {
    int value;       // Хранит значение
    ListNode next;   // Указатель на следующий узел

    // Конструктор узла
    ListNode(int v) {
        value = v;
        next = null;
    }
}

// Класс списка
class SinglyLinkedList {
    ListNode head;   // Начало списка

    // Добавляет элемент в начало списка
    void addFirst(int value) {
        ListNode newNode = new ListNode(value);
        newNode.next = head;
        head = newNode;
    }

    // Показывает содержимое списка
    void display() {
        ListNode temp = head;
        while(temp != null) {
            System.out.print(temp.value + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

// Главная точка входа
public class Main {
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);
        list.display(); // выводит: 1 2 3
    }
}