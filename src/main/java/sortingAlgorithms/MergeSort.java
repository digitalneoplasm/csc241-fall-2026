package sortingAlgorithms;

import java.util.ArrayList;

public class MergeSort {

    public static void main(String[] args){

        // Step 1: Write a method to merge two ordered arraylists ...
        ArrayList<Integer> list1 = createAndFillALWithOrderedRandomNumbers(4);
        ArrayList<Integer> list2 = createAndFillALWithOrderedRandomNumbers(5);
        System.out.println("Ordered List 1: " + list1);
        System.out.println("Ordered List 2: " + list2);

        ArrayList<Integer> mergedList = merge(list1,list2);
        System.out.println("Merged List: " + mergedList);

        System.out.println("==============================");

//        // Step 2: Write a method to merge sort an unordered arraylist...
        ArrayList<Integer> listToSort = createAndFillALWithRandomNumbers(7);
        System.out.println("Unordered List: " + listToSort);

        ArrayList<Integer> copiedPartialList = copyFromTo(listToSort,2,4);
        System.out.println("Copied Partial List, from index 2 to 4: " + copiedPartialList);
        ArrayList<Integer> smergeSortedList = smergeSortWithTrace(listToSort);
        System.out.println("MergeSorted List: " + smergeSortedList);


    }

    // We have to write merge ...
    private static ArrayList<Integer> merge(ArrayList<Integer> list1, ArrayList<Integer> list2) {
        ArrayList<Integer> newMergedList = new ArrayList<>();
        int i1 = 0;
        int i2 = 0;
        // when do we do work??
        while(i1 < list1.size() || i2 < list2.size()){
            if (i1 < list1.size() && i2 < list2.size()) {
                // here's where we compare and put the winner in the new list
                if(list1.get(i1) < list2.get(i2)){
                    newMergedList.add(list1.get(i1));
                    i1 = i1 + 1;
                } else {
                    newMergedList.add(list2.get(i2));
                    i2 = i2 + 1;
                }
            } else if (i1 == list1.size()) {
                // here's where we have to tack list2 on the end of the new list
                newMergedList.add(list2.get(i2));
                i2++;
            } else if (i2 == list2.size()){
                // here's where we have to tack list1 on the end of the new list
                newMergedList.add(list1.get(i1));
                i1++;
            }

        }


        return newMergedList;
    }

    // We have to write smergeSort ...
    private static ArrayList<Integer> smergeSort(ArrayList<Integer> listToSort) {
        if(listToSort.size() == 1){
            return listToSort;
        }
        int middleIndex = listToSort.size()/2;
        ArrayList<Integer> lhl = copyFromTo(listToSort,0,middleIndex-1);
        ArrayList<Integer> rhl = copyFromTo(listToSort,middleIndex,listToSort.size()-1);

        ArrayList<Integer> sortedLHL = smergeSort(lhl);
        ArrayList<Integer> sortedRHL = smergeSort(rhl);

        return merge(sortedLHL, sortedRHL);
    }


    // a few helper methods
    // creates a new arraylist copying the values from the starting index to (and including)
    // the ending index in the given arraylist
    private static ArrayList<Integer> copyFromTo(ArrayList<Integer> listToCopyFrom, int startingIdx, int endingIdx) {
        ArrayList<Integer> copiedValues = new ArrayList<>();
        for(int i = startingIdx; i <= endingIdx; i = i + 1){
            copiedValues.add(listToCopyFrom.get(i));
        }
        return copiedValues;

    }

    // given a length, create and fill up an arraylist with that many numbers
    // number max is 500 ... cuz I'm a little lazy here. :)
    private static ArrayList<Integer> createAndFillALWithRandomNumbers(int listLength) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < listLength; i = i + 1){
            int value = (int)(Math.random()*501);
            list.add(value);
        }
        return list;
    }

    // given a length, create a fill up an arraylist with that many numbers ORDERED in the list
    // number max is 1000
    private static ArrayList<Integer> createAndFillALWithOrderedRandomNumbers(int listLength) {
        ArrayList<Integer> list = new ArrayList<>();
        int starter = (int)(Math.random()*1001);
        for(int i = 0; i < listLength; i = i + 1){
            int value = (int)(Math.random()*(1000 - starter) + starter);
            list.add(value);
            starter = value;
        }
        return list;
    }

    private static ArrayList<Integer> smergeSortWithTrace(ArrayList<Integer> listToSort) {
        if(listToSort.size() == 1){
            // list is sorted! woo hoo!
            return listToSort;
        }
        System.out.println("list to sort: " + listToSort);
        int halfwayIdx = listToSort.size()/2;
        ArrayList<Integer> rhl = copyFromTo(listToSort,halfwayIdx,listToSort.size()-1);
        System.out.println("    rhl: " + rhl);
        ArrayList<Integer> lhl = copyFromTo(listToSort,0,halfwayIdx-1);
        System.out.println("    lhl: " + lhl);

        ArrayList<Integer> sortedRHL = smergeSortWithTrace(rhl);
        System.out.println("    sorted rhl: " + sortedRHL);
        ArrayList<Integer> sortedLHL = smergeSortWithTrace(lhl);
        System.out.println("    sorted lhl: " + sortedLHL);

        return merge(sortedLHL, sortedRHL);
    }

}
