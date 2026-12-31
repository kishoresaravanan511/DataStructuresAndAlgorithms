package Iterators;

import Collections.foodordermanagementsystem.ManageOrders;

import java.util.*;
public class FailFastIterators {
    public static void main(String[] args)
    {
        List<String> l = new ArrayList<>(Arrays.asList("abi","arun","akash","bagath","charlie","david","simon","kishore"));

        Iterator<String> it = l.iterator();

        while(it.hasNext())
        {
            //Fail-Fast Iterators...
            String s = it.next();
            if(s.equals("akash"))
                it.remove();
//            System.out.println(it.next());

//            l.add("ashwin");   //ConcurrentModificationException , modifies the structure of Arraylist internally , varying  modCount and expModCount from list and iterators , so it leads to Exception.
        }
        for(String s : l)
        {
            System.out.println(s);
        }
    }
}
