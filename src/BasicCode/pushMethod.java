package BasicCode;

public class pushMethod {
    static class Stack {
        int top ;
        int[] arr;

        public Stack(int size){
            this.top=-1;
           arr = new int[size];
        }
        void push(int x){
            if(top==arr.length-1){
                System.out.println("Stack Full "+" ");
                return ;
            }
            top++;
            arr[top]=x;
        }
         void display(){
            if(top==-1){
                System.out.println("Stack empty ");
                return;
            }
            for(int i = top ;i>=0;i--){
                System.out.println(arr[i]+" ");
            }
        }

        void peek(){
            if(top==-1){
                System.out.println("Stack empty ");
                return;
            }
            System.out.println("peek element : "+arr[top]);
        }
        void pop(){
            if(top==-1){
                System.out.println("Stack empty ");
                return;
            }
            System.out.println("Pop element : "+arr[top]);
            top--;
        }
    }

    public static void main(String[] args) {
        Stack st = new Stack(5);
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.display();
        st.peek();
        st.pop();
    }
}
