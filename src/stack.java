public class stack {
    private int[] stackx;
    private int top;
    private int maxSize;


    public stack (int size) {
        maxSize = size;
        stackx = new int[maxSize];
        top = -1;


    }

    public void push(int item){
        if (isFull()) {
            System.out.println(" stack is full");
            return;
        }
            stackx[++top] = item;

    }



    public int pop(){
        if(isEmpty()){
            System.out.println("stack is empty");
            return;
        }
        return stackx[top--];

    }





    public int peek(){
        if (isEmpty()){
            System.out.println("stack is empty");
            return -1;
        }
        return stackx [top];
    }




    public boolean isFull(){
        return top == maxSize -1;
    }




    public boolean isEmpty(){
        return top == -1;


    }





    public void display(){
        if (isEmpty()){
            System.out.println("stack is empty");
        return;
        }
        System.out.print("Stack elements: ");
        for (int i = 0; i <= top; i++) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();

    }
    public static void main(String[]args){
        stack stackx = new stack(3);
        stackx.push(10);
        stackx.push(20);
        stackx.push(30);


    }


}
