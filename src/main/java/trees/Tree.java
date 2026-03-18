package trees;

public class Tree {
    private Node root;

    public boolean isEmpty() {
        return root == null;
    }

    public void add(int data) {
        root = addNode(root, data);
    }

    private Node addNode(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.getData()) {
            root.setLeft(addNode(root.getLeft(), data));
        } else if (data > root.getData()) {
            root.setRight(addNode(root.getRight(), data));
        } else {
            // ignore
        }
        return root;
    }

    public boolean contains(int data) {
        return find(data) != null;
    }

    private Node find(int data) {
        if (isEmpty()) {
            return null;
        }
        return findInSubTree(data, root);
    }

    private Node findInSubTree(int data, Node root) {
        if (root == null || root.getData() == data) {
            return root;
        }
        if (data < root.getData()) {
            return findInSubTree(data, root.getLeft());
        } else {
            return findInSubTree(data, root.getRight());
        }
    }

    private void visit(Node root) {
        if (root != null) {
            System.out.print(root.getData() + " ");
        }
    }

    public void traverse() {
        traverse(root);
        System.out.println();
    }

    private void traverse(Node root) {
        if (root != null) {
            traverse(root.getLeft());
            visit(root);
            traverse(root.getRight());
        }
    }

    public void remove(int data) {
        remove(data, root);
    }

    private Node remove(int data, Node root) {
        if (root == null) {
            return null;
        }
        if (data == root.getData()) {
            if (root.isLeaf()) {
                root = null;
            } else if (root.getRight() != null) {
                root.setData(successor(root));
                root.setRight(remove(root.getData(), root.getRight()));
            } else {
                root.setData(predecessor(root));
                root.setLeft(remove(root.getData(), root.getLeft()));
            }
        } else if (data < root.getData()) {
            root.setLeft(remove(data, root.getLeft()));
        } else {
            root.setRight(remove(data, root.getRight()));
        }
        return root;
    }

    private int successor(Node root) {
        root = root.getRight();
        while (root.getLeft() != null) {
            root = root.getLeft();
        }
        return root.getData();
    }

    private int predecessor(Node root) {
        root = root.getLeft();
        while (root.getRight() != null) {
            root = root.getRight();
        }
        return root.getData();
    }


}
