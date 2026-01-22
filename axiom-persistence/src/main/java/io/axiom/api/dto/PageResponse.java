package io.axiom.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * Paginated response wrapper.
 *
 * @param <T> type of items in the page
 */
@Schema(description = "Paginated response")
public final class PageResponse<T> {

    @Schema(description = "List of items in the current page")
    private List<T> content;

    @Schema(description = "Total number of items", example = "100")
    private long totalElements;

    @Schema(description = "Total number of pages", example = "10")
    private int totalPages;

    @Schema(description = "Current page number (0-indexed)", example = "0")
    private int page;

    @Schema(description = "Page size", example = "10")
    private int size;

    /**
     * Default constructor for JSON deserialization.
     */
    public PageResponse() {
        // Default constructor
    }

    /**
     * Creates a new PageResponse.
     *
     * @param content list of items
     * @param totalElements total number of elements
     * @param totalPages total number of pages
     * @param page current page number
     * @param size page size
     */
    public PageResponse(
            final List<T> content,
            final long totalElements,
            final int totalPages,
            final int page,
            final int size) {
        this.content = content;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.page = page;
        this.size = size;
    }

    public List<T> getContent() {
        return content;
    }

    public void setContent(final List<T> content) {
        this.content = content;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(final long totalElements) {
        this.totalElements = totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(final int totalPages) {
        this.totalPages = totalPages;
    }

    public int getPage() {
        return page;
    }

    public void setPage(final int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(final int size) {
        this.size = size;
    }
}
