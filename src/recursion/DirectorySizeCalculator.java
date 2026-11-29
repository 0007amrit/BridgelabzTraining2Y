package recursion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DirectorySizeCalculator {
    public static class FileItem {
        String name;
        long size;
        boolean isDirectory;
        List<FileItem> children;

        public FileItem(String name, long size) {
            this.name = name;
            this.size = size;
            this.isDirectory = false;
            this.children = new ArrayList<>();
        }

        public FileItem(String name) {
            this.name = name;
            this.size = 0;
            this.isDirectory = true;
            this.children = new ArrayList<>();
        }

        public void addChild(FileItem item) {
            this.children.add(item);
        }
    }

    public static long calculateDirectorySize(FileItem item, Set<FileItem> visited) {
        if (item == null) {
            return 0;
        }

        if (visited.contains(item)) {
            System.out.println("Cycle detected at: " + item.name + ", skipping.");
            return 0;
        }
        visited.add(item);

        if (!item.isDirectory) {
            return item.size;
        }

        long totalSize = 0;
        for (FileItem child : item.children) {
            totalSize += calculateDirectorySize(child, visited);
        }

        return totalSize;
    }

    public static void main(String[] args) {
        FileItem project = new FileItem("project");

        FileItem src = new FileItem("src");
        src.addChild(new FileItem("main.java", 100));
        src.addChild(new FileItem("utils.java", 50));

        FileItem docs = new FileItem("docs");
        docs.addChild(new FileItem("readme.txt", 10));

        FileItem guides = new FileItem("guides");
        guides.addChild(new FileItem("setup.pdf", 200));
        docs.addChild(guides);

        project.addChild(src);
        project.addChild(docs);
        project.addChild(new FileItem("config.xml", 20));

        Set<FileItem> visited = new HashSet<>();
        long totalSize = calculateDirectorySize(project, visited);

        System.out.println("Directory: " + project.name);
        System.out.println("Total calculated size: " + totalSize + " KB");
    }
}
