package Hometask9.Composite;

// Компонент
abstract class FileSystemComponent {
    public void add(FileSystemComponent c) {}
    public void remove(FileSystemComponent c) {}
    public abstract int getSize();
    public abstract void display();
}

