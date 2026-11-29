package ai.webscraping.result;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The {@code /selected-multiple} endpoint returns
 * {@code Array<Array<String>>}. The spec documents one inner array per
 * requested selector, in request order; the API currently returns a single
 * inner array with every match in document order (a known server bug), so
 * the outer list is currently size 1. Handle both shapes.
 */
public final class SelectedMultipleResult {

    private final List<List<String>> results;

    public SelectedMultipleResult(List<List<String>> results) {
        if (results == null) {
            this.results = Collections.emptyList();
            return;
        }
        List<List<String>> copy = new ArrayList<>(results.size());
        for (List<String> inner : results) {
            copy.add(inner == null ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList<>(inner)));
        }
        this.results = Collections.unmodifiableList(copy);
    }

    public List<List<String>> getResults() {
        return results;
    }

    @Override
    public String toString() {
        return "SelectedMultipleResult{results=" + results + "}";
    }
}
