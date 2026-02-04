package sef.module09.activity;


import java.util.*;

public class Library {

    // Map of sections
    private final Map<String, Section> sections = new LinkedHashMap<>();

    // Set usage: global registry of ISBNs (fast duplicate check)
    private final Set<String> isbnRegistry = new HashSet<>();

    public Section getOrCreateSection(String sectionName) {
        return sections.computeIfAbsent(sectionName, Section::new);
    }

    public Section getSection(String sectionName) {
        return sections.get(sectionName);
    }

    public Collection<Section> getSections() {
        return sections.values();
    }

    public boolean isIsbnRegistered(String isbn) {
        return isbnRegistry.contains(isbn);
    }

    public void registerIsbn(String isbn) {
        isbnRegistry.add(isbn);
    }

    public void unregisterIsbn(String isbn) {
        isbnRegistry.remove(isbn);
    }
}
