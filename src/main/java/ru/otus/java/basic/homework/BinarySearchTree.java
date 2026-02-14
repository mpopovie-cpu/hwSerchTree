package ru.otus.java.basic.homework;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree implements SearchTree {

    private class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    private Node root;
    private List<Integer> sortedList;

    public BinarySearchTree(List<Integer> sortedList) {
        this.sortedList = new ArrayList<>(sortedList);
        this.root = buildTree(sortedList, 0, sortedList.size() - 1);
    }

    private Node buildTree(List<Integer> list, int left, int right) {
        if (left > right) return null;

        int mid = (left + right) / 2;

        Node node = new Node(list.get(mid));
        node.left = buildTree(list, left, mid - 1);
        node.right = buildTree(list, mid + 1, right);

        return node;
    }

    @Override
    public Integer find(Integer element) {
        return findRecursive(root, element);
    }

    private Integer findRecursive(Node node, Integer element) {
        if (node == null) return null;

        if (element == node.value) return node.value;

        if (element < node.value) {
            return findRecursive(node.left, element);
        } else {
            return findRecursive(node.right, element);
        }
    }

    @Override
    public List<Integer> getSortedList() {
        return new ArrayList<>(sortedList);
    }
}
