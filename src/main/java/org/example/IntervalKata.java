package org.example;

import java.util.ArrayList;
import java.util.List;

public class IntervalKata {
    public List<Interval> merge(List<Interval> intervals){
        if (intervals.isEmpty()) return intervals;
        mergeSort(intervals);
        findIntervals(0,intervals);


        return intervals;
    }
    public void findIntervals(int position,List<Interval> intervals){
        int intervalsSize=intervals.size();
        boolean isOverLap=false;
        if(position>intervalsSize-1){
            return;
        }
        for (int i = 0; i < intervals.size(); i++) {
            if(position==i){
                continue;
            }


           if(intervals.get(position).start()<=intervals.get(i).end() && intervals.get(position).start()>=intervals.get(i).start()){

               if(intervals.get(position).start()>intervals.get(i).start() ){
                   if(intervals.get(position).end()>intervals.get(i).end()){
                        intervals.set(i,new Interval(intervals.get(i).start(),intervals.get(position).end()));

                   }else {
                       intervals.set(i,new Interval(intervals.get(i).start(),intervals.get(i).end()));

                   }

               }
               isOverLap=true;

           }
        }
        if (isOverLap){
            intervals.remove(position);

        }else {
            position++;
        }



        findIntervals(position,intervals);
    }

    public void mergeSort(List<Interval> intervals){
        int inputLength=intervals.size();

        if (inputLength<2){
            return;
        }

        int mindIndex=inputLength/2;
        List<Interval>leftHalf=new ArrayList<>(mindIndex);
        List<Interval>rightHalf=new ArrayList<>(inputLength-mindIndex);
        for (int i = 0; i < mindIndex; i++) {
            leftHalf.add(intervals.get(i));
        }

        for (int i = mindIndex; i < inputLength; i++) {
            rightHalf.add(intervals.get(i));
        }



        mergeSort(leftHalf);
        mergeSort(rightHalf);
        merge_lists(intervals,leftHalf,rightHalf);

    }
    public void merge_lists(List<Interval> intervals, List<Interval>leftHalf,List<Interval>rightHalf) {
        try {
            int leftSize=leftHalf.size();
            int rightSize=rightHalf.size();
            int i=0,j=0,k=0;

            while (i<leftSize && j<rightSize){
                if (leftHalf.get(i).start()<=rightHalf.get(j).start()){
                    intervals.set(k,leftHalf.get(i));
                    i++;
                }else {

                    intervals.set(k,rightHalf.get(j));
                    j++;
                }
                k++;
            }
            while (i<leftSize){
                intervals.set(k,leftHalf.get(i));
                i++;
                k++;
            }
            while (j<rightSize){
                intervals.set(k,rightHalf.get(j));
                j++;
                k++;

            }


        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }



}
