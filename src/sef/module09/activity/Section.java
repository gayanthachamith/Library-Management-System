package sef.module09.activity;


import java.util.*;

public class Section {
    private final String name;

    // Map of shelves
    private final Map<String, Shelf> shelves = new LinkedHashMap<>();

    public Section(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public Shelf getOrCreateShelf(String shelfCode) {
        return shelves.computeIfAbsent(shelfCode, Shelf::new);
    }

    public Shelf getShelf(String shelfCode) {
        return shelves.get(shelfCode);
    }

    public Collection<Shelf> getShelves() {
        return shelves.values();
    }

    public boolean hasShelf(String shelfCode) {
        return shelves.containsKey(shelfCode);
    }
}
