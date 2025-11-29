package com.lbms.model;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

// Interface with default, static, and private methods
public interface Searchable<T> {
    
    // Abstract method
    List<T> search(String query);
    
    // Default method (Java 8+)
    default List<T> searchByPredicate(Predicate<T> predicate, List<T> items) {
        return filterItems(items, predicate);
    }
    
    // Private method (Java 9+)
    private List<T> filterItems(List<T> items, Predicate<T> predicate) {
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }
    
    // Static method (Java 8+)
    static <E> boolean isEmpty(List<E> list) {
        return list == null || list.isEmpty();
    }
    
    // Default method with private helper
    default int getSearchResultCount(String query) {
        var results = search(query);
        return countResults(results);
    }
    
    // Private helper method
    private int countResults(List<T> results) {
        return results != null ? results.size() : 0;
    }
}