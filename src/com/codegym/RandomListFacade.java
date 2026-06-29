package com.codegym;

import java.util.List;

public class RandomListFacade {
    RandomList randomList;
    ListFilter listFilter;
    ListPrinter listPrinter;

    public RandomListFacade() {
        randomList = new RandomList();
        listFilter = new ListFilter();
        listPrinter = new ListPrinter();
    }

    public void printRandomEvenList(int size, int min, int max) {
        List<Integer> numbers = randomList.generateList(size, min, max);
        List<Integer> evenNumbers = listFilter.filterOdd(numbers);
        listPrinter.printList(evenNumbers);
    }
}
