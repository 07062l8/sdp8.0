// Concrete Visitors
public class SizeCalculatorVisitor implements FileSystemVisitor {
    private int totalSize = 0;

    @Override
    public void visit(FileElement file) {
        totalSize += file.getSizeInKb();
    }

    @Override
    public void visit(DirectoryElement directory) {
        for (FileSystemElement child : directory.getChildren()) {
            child.accept(this);
        }
    }

    public int getTotalSize() {
        return totalSize;
    }
}