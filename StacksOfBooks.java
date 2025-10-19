import java.util.Arrays;
import java.util.EmptyStackException;

public class StacksOfBooks<T> {
    private static final int DEFAULT_CAPACITY = 5;  // Changed default length from 2 → 5
    private int Top;                           // Was 'top'
    private T[] Elements;                           // Was 'stack'

    // No-arg constructor
    public StacksOfBooks() {
        this(DEFAULT_CAPACITY);
    }

    // Constructor with initial capacity
    public StacksOfBooks(int initialCapacity) {
        Top = 0;
        Elements = (T[]) new Object[initialCapacity];
    }

    // Returns current size of the stack
    public int size() {
        return Top;
    }

    // Pushes an element onto the stack
    public void push(T item) {
        if (size() == Elements.length)
            expandCapacity();
        Elements[Top] = item;
        Top++;
    }

    // Pops (removes) the top element
    public T pop() {
        if (isEmpty())
            throw new EmptyStackException();

        T removedItem = Elements[--Top];
        Elements[Top] = null;
        return removedItem;
    }

    // Returns the top element without removing it
    public T peek() {
        if (isEmpty())
            throw new EmptyStackException();
        return Elements[Top - 1];
    }

    // Checks if the stack is empty
    public boolean isEmpty() {
        return Top == 0;
    }

    // Expands the stack capacity when full
    private void expandCapacity() {
        int newCapacity = Elements.length * 2;
        System.out.println("Expanding stack from " + Elements.length + " to " + newCapacity);
        Elements = Arrays.copyOf(Elements, newCapacity);
    }

    // Displays all stack elements
    public void display() {
        if (isEmpty())
            throw new EmptyStackException();

        System.out.print("Stack elements: ");
        for (int i = 0; i < Top; i++)
            System.out.print(Elements[i] + " ");
        System.out.println();
    }
}

class test {
    public static void main(String[] args) {
        System.out.println("📚 Welcome to BookTok Stack — Your TBR (To Be Read) List!");
        //Creating an Object
        StacksOfBooks<String> MyBooks = new StacksOfBooks<>();


        // Push some trending BookTok books
        MyBooks.push("Nocticadia");
        MyBooks.push("Dear reader");
        MyBooks.push("Reverse");
        MyBooks.push("The Seven Husbands of Evelyn Hugo");
        MyBooks.push("Onyx Storm");

        // Display all books
        MyBooks.display();

        // Peek at the  top book
        System.out.println("\n👀 Currently read " + MyBooks.peek());

        // Popfinish reading books
        System.out.println("\n Finished :✅ " + MyBooks.pop());
        System.out.println(" Finished :✅ " + MyBooks.pop());

        // Display updated stack
        System.out.println("\n📚Your Updated TBR :");
        MyBooks.display();

        // Show size and empty check
        System.out.println("\n📏 Books remaining in Your shelf: " + MyBooks.size());
        System.out.println(" Still have books On your tbr? " + MyBooks.isEmpty());

    }}