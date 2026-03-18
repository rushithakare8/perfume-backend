package com.datatable.practice.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Practical {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8);

//        List<Integer> evenList = list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());

//        System.out.println(evenList);

//        List<Integer> oddList = list.stream().filter

        Map<Boolean , List<Integer>> map = list.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));

        List<Integer> evenNumber = map.get(true);
        List<Integer> oddNUmber = map.get(false);
        
    }

}
