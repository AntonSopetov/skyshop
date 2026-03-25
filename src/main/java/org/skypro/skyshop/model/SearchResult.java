package org.skypro.skyshop.model;

import org.skypro.skyshop.model.search.Searchable;
import java.util.UUID;

public class SearchResult {
    private final UUID id;
    private final String name;
    private final String contentType;

    public SearchResult(UUID id, String name, String contentType) {
        this.id = id;
        this.name = name;
        this.contentType = contentType;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getContentType() { return contentType; }

    public static SearchResult fromSearchable(Searchable s) {
        return new SearchResult(s.getId(), s.getName(), s.getType());
    }
}
