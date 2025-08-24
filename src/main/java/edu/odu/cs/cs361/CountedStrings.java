package edu.odu.cs.cs361;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * A class for counting the number of distinct items added.
 */
public class CountedStrings implements Iterable<String> {

    /**
     * We'll use a list of these to track the items seen and how many times
     * we have seen each one.
     */
    private class Item {
        public String data;
        public int count;

        public Item (String d) {
            data = d;
            count = 1;
        }

    }

    private List<Item> items;
    
    /**
     * Create an empty collection.
     */
    public CountedStrings() {
        items = new ArrayList<Item>();
    }

    /**
     * The number of distinct items.
     * 
     * @return how many distinct items have been added?
     */
    public int size() {
        return items.size();
    }

    /**
     * Add a string to the collection.
     * 
     * @param str new string
     */
    public void add(String str) {
        boolean found = false;
        for (int i = 0; (!found) && i < items.size(); ++i)
            if (str.equals(items.get(i).data)) {
                ++ items.get(i).count;
                found = true;
            }
        if (!found) {
            items.add(new Item(str));
        }
    }

    /**
     * How many times has this item been added to the collection?
     * @param str an item to search for
     * @return the number of times that item has been added.
     */
    public int countOf(String str) {
        for (int i = 0; i < items.size(); ++i)
            if (str.equals(items.get(i).data))
                return items.get(i).count;
        return 0;
    }

    private class CountedIterator implements Iterator<String> {

        private int position;

        /**
         * Create an iterator at the beginning of the collection.
         */
        public CountedIterator() {
            position = 0;
        }

        @Override
        /**
         * Are there more items that we have not visited?
         * 
         * @return true iff more items remain
         */
        public boolean hasNext() {
            return position < items.size();
        }

        @Override
        /**
         * Advance to the next position.
         * 
         * @return the current item
         */
        public String next() {
            String value = items.get(position).data;
            ++position;
            return value;
        }

    }

    /**
     * Provide an iterator over all the distinct items added.
     */
    public Iterator<String> iterator() {
        return new CountedIterator();
    }


}
