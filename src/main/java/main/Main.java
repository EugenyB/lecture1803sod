package main;

import trees.Tree;

public class Main {
    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        Tree tree = new Tree();
        tree.add(10);
        tree.add(5);
        tree.add(15);
        tree.add(20);
        tree.add(7);
        tree.add(25);
        tree.add(30);
        tree.add(17);
        tree.add(4);
        tree.traverse();
        tree.remove(20);
        tree.traverse();
    }
}
