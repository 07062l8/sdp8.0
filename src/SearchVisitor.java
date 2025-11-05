// Concrete visitors
public class SearchVisitor implements FileSystemVisitor {
    private final String keyword;
    private final java.util.List<String> results = new java.util.ArrayList<>();

    public SearchVisitor(String keyword) {
        this.keyword = keyword.toLowerCase();
    }

    @Override
    public void visit(FileElement file) {
        if (file.getName().toLowerCase().contains(keyword)) {
            results.add("File: " + file.getName());
        }
    }

    @Override
    public void visit(DirectoryElement directory) {
        if (directory.getName().toLowerCase().contains(keyword)) {
            results.add("Directory: " + directory.getName());
        }
        for (FileSystemElement child : directory.getChildren()) {
            child.accept(this);
        }
    }

    public java.util.List<String> getResults() {
        return results;
    }
}