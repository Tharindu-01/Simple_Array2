public class Main{
    public static void main(String[] args) {
        int max = 20;
        MyArray arr = new MyArray (max);

        arr.insert(77); 
        arr.insert(99);
        arr.insert(44);
        arr.insert(55);
        arr.insert(15);
        arr.insert(79);
        arr.insert(45);
        arr.insert(89);
        arr.insert(23);
        arr.insert(10);

        

        arr.find(100);
        arr.delete(10);
       System.out.println(" ");
        arr.display();


    }

    

}