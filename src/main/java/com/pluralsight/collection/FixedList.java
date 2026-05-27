package com.pluralsight.collection;

import java.util.List;

public class FixedList <T>{
    private List<T> items;
    private int maxSize;

    public FixedList(int maxSize) {
        this.maxSize = maxSize;
    }

    public void add(T item){
        int count = 0;
        if(count < maxSize){
            items.add(item);
            count++;
        }

    }

    public List<T> getItems(){
        return null;
    }
}
