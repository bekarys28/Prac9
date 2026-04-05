package Hometask9.Composite;

// File
class File extends FileSystemComponent {
    private String name;
    private int size;

    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void display() {
        System.out.println("File: " + name + " Size: " + size);
    }
}
