package Hometask9.Composite;

import java.util.ArrayList;
import java.util.List;

// Directory
class Directory extends FileSystemComponent {
    private String name;
    private List<FileSystemComponent> list = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    public void add(FileSystemComponent c) {
        if (!list.contains(c)) list.add(c);
    }

    public void remove(FileSystemComponent c) {
        list.remove(c);
    }

    public int getSize() {
        return list.stream().mapToInt(FileSystemComponent::getSize).sum();
    }

    public void display() {
        System.out.println("Directory: " + name);
        for (FileSystemComponent c : list) {
            c.display();
        }
    }
}
