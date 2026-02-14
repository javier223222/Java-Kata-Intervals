package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        IntervalKata intervalKata=new IntervalKata();
        List<Interval> intervals=new ArrayList<>();
//        (1, 3),(2, 6),(8, 10),(15, 18)
//        (8,10), (1,4), (2,3)
//        (1,2), (2,3), (3,4)
//        (1,10), (2,3), (4,8)
//        (1,2), (4,5), (7,9)
//        (1,3), (1,3), (2,2)
//        (-10,-5), (-6,-1), (0,2)
//        (5,5), (5,6), (7,7)
//        (1,4), (3,5), (6,8), (7,9)
        intervals.add(new Interval(1,2));
        intervals.add(new Interval(2,3));
        intervals.add(new Interval(3,4));


//        intervals.add(new Interval(15,18));

        List<Interval>intervalList=intervalKata.merge(intervals);
        System.out.println("resultado");
        intervalList.forEach(System.out::println);


    }
}