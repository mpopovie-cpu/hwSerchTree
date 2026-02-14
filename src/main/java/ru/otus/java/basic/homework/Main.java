package ru.otus.java.basic.homework;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

        BinarySearchTree tree = new BinarySearchTree(list);

        System.out.println(tree.find(4));
        System.out.println(tree.find(10));
        System.out.println(tree.getSortedList());
    }
}
