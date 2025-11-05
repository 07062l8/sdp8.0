// Concrete elements
public class DirectoryElement implements FileSystemElement {
    private final String name;
    private final java.util.List<FileSystemElement> children = new java.util.ArrayList<>();

    public DirectoryElement(String name) {
        this.name = name;
    }

    public void add(FileSystemElement element) {
        children.add(element);
    }

    public java.util.List<FileSystemElement> getChildren() {
        return children;
    }

    @Override
    public void accept(FileSystemVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String getName() {
        return name;
    }
}