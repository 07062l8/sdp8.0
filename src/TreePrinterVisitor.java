// Concrete Visitors
public class TreePrinterVisitor implements FileSystemVisitor {
    private int depth = 0;

    private void printIndent() {
        for (int i = 0; i < depth; i++) {
            System.out.print("  "); // два пробела на уровень
        }
    }

    @Override
    public void visit(FileElement file) {
        printIndent();
        System.out.println("- " + file.getName() + " (" + file.getSizeInKb() + " KB)");
    }

    @Override
    public void visit(DirectoryElement directory) {
        printIndent();
        System.out.println("+ " + directory.getName());
        depth++;
        for (FileSystemElement child : directory.getChildren()) {
            child.accept(this);
        }
        depth--;
    }
}