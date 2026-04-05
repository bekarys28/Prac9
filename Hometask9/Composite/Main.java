package Hometask9.Composite;


// Client
public class Main {
    public static void main(String[] args) {
        Directory root = new Directory("Root");

        root.add(new File("file1.txt", 100));

        Directory sub = new Directory("SubFolder");
        sub.add(new File("file2.txt", 200));

        root.add(sub);

        root.display();
        System.out.println("Total size: " + root.getSize());
    }
}