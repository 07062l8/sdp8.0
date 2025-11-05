// Client
public class VisitorPatternDemo {
    public static void main(String[] args) {
        DirectoryElement root = new DirectoryElement("root");
        root.add(new FileElement("notes.txt", 10));
        root.add(new FileElement("photo.jpg", 200));

        DirectoryElement docs = new DirectoryElement("docs");
        docs.add(new FileElement("resume.docx", 50));
        docs.add(new FileElement("project.pdf", 120));
        root.add(docs);

        // 1. Calculating the size
        SizeCalculatorVisitor sizeVisitor = new SizeCalculatorVisitor();
        root.accept(sizeVisitor);
        System.out.println("Total size: " + sizeVisitor.getTotalSize() + " KB");

        // 2. Search
        SearchVisitor searchVisitor = new SearchVisitor("doc");
        root.accept(searchVisitor);
        System.out.println("Search results: " + searchVisitor.getResults());

        // 3. Tree Printing
        System.out.println("\nFile System Tree:");
        TreePrinterVisitor treeVisitor = new TreePrinterVisitor();
        root.accept(treeVisitor);
    }
}
