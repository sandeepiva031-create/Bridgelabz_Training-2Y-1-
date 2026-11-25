package BasicCode;

public class StackImplementation_LinkList {

    class Node{
        int data;
        Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
       }
    }
    Node top = null;
    void push (int x) {
        Node newNode = new Node(x);
        newNode.next = top;
        top = newNode;
    }
    void display(){
        Node temp = top;
        while(temp != null){
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
    }
        void peek(){
            if(top==null){
                System.out.println("Stack empty");
                return;
            }
            System.out.println("top element " + top.data);
        }
        void pop(){
            if(top==null){
                System.out.println("stack empty");
                return;
        }
            top = top.next;
    }
    public static void main(String[] args){
        StackImplementation_LinkList st = new StackImplementation_LinkList();
        st.push(10);
        st.push(20);
        st.display();
        st.peek();
        st.pop();
    }
}
