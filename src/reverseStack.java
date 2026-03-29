import java.util.Stack;

public class reverseStack {
    public static void reverseStack(Stack<Integer> st) {
        // write your logic here
        if(st.isEmpty()){
            return;
        }
        int a= st.pop();
        reverseStack(st);
       insterAtBottom(st,a);
    }

    private static void insterAtBottom(Stack<Integer> st,int a) {
        if(st.isEmpty()) {
            st.push(a);
            return;
        }
        int top=st.pop();
        insterAtBottom(st,a);
        st.push(top);

    }

    // helper to print stack
    public static void printStack(Stack<Integer> st) {
        for (int i = st.size() - 1; i >= 0; i--) {
            System.out.print(st.get(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

        // sample input
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

        System.out.print("Original Stack: ");
        printStack(st);
        System.out.println("oooooo");


        reverseStack(st);

        System.out.print("Reversed Stack: ");
        printStack(st);
    }
}
