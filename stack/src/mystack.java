import java.util.Stack;

public class mystack {
 int Stack[];
 int top;
 int size;

    public mystack(int n) {
        Stack = new int[n];
        size=n;
        top=-1;
    }
    public void push(int elements){
        if(top>=size-1){
            System.out.println("overflow");
            return;
        }
        top++;
        Stack[top]=elements;
    }
/*    public boolean isEmpty(){
        return top<=-1;
    }*/
    //this is wrong because of the return type of the function
    /*public  boolean isEmpty() {
        if (top<=-1) {return;
        }
    }*/
    //else

    public boolean isEmpty() {
        if (top <= -1) {
            return true;
        } else {
            return false;
        }
    }
    public int size(){
        return top+1;
    }
    public int peek(){
        if(isEmpty()){
            System.out.println("empty");
            return  Integer.MIN_VALUE;
        }
        return Stack[top];
    }
    public  int pop(){
        if(top<=-1) {
            return -1;
        }
        return Stack[top--];
    }
    public void printstack(){
        System.out.println("print");
        for (int i = 0; i <=top ; i++) {
            System.out.print(Stack[i]);
            if(i!=top){
                System.out.print(",");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
    mystack Stack = new mystack(5);
    Stack.push(50);
    Stack.push(30);
    Stack.push(40);
    Stack.push(10);
    Stack.printstack();
    }
}
