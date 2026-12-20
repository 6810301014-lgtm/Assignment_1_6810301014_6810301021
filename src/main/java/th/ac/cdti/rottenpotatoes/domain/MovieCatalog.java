package th.ac.cdti.rottenpotatoes.domain;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

/**
 * Read-only view over a list of movies, with the queries the web pages will need.
 *
 * <p>Abstraction function: AF(movies) = the set of movies in the catalog,
 * in the order given.
 *
 * <p>Rep invariant: movies is non-null, contains no null, and no two movies
 * share a title ignoring case.
 */
public final class MovieCatalog {

  private final List<Movie> movies;

  /**
     * Keeps an immutable copy.
     *
     * @param movies the movies to show
   */
  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
    checkRep();
  }

  /**
     * Checks that no two movies have the same title ignoring case.
   */
  private void checkRep() {
    Set<String> seen = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

    for (Movie movie : movies) {
      if (!seen.add(movie.title())) {
        throw new IllegalArgumentException(
              "duplicate title: " + movie.title());
      }
    }
  }

  /**
     * Returns the movies that have the given rating.
     *
     * @param rating the rating to look for
     * @return the matching movies in natural order, empty if none match
   */
  public List<Movie> byRating(Rating rating) {
    return movies.stream()
      .filter(movie -> movie.rating() == rating)
      .sorted()
      .toList();
  }

  /**
     * Returns the titles of all movies, in the natural order of the movies.
     *
     * @return the sorted titles, empty if the catalog is empty
   */
  public List<String> titlesSorted() {
    return movies.stream()
       .sorted()
       .map(Movie::title)
       .toList();
  }

  /**
   * Finds all movies that have the given rating.
   *
   * @param rating the rating to search for, or {@code null} to get every movie
   * @return a list of the matching movies, sorted by title for a consistent display
   */
  public List<Movie> findByRating(Rating rating) {
    List<Movie> result = new ArrayList<>();
    if (rating == null) {
      // No filter requested: return everything so the caller never gets a surprise.
      result.addAll(movies);
      return result;
    }
    for (Movie movie : movies) {
      if (movie.rating().label().equals(rating.label())) {
        result.add(movie);
      }
    }
    // Keep the same order as byRating so both methods look the same on the page.
    result.sort(Comparator.comparing(Movie::title, String.CASE_INSENSITIVE_ORDER));
    return result;
  }

  /**
     * Returns the most recently released movies.
     *
     * @param limit the maximum number of movies to return
     * @return at most {@code limit} movies, latest release date first
     * @throws IllegalArgumentException if {@code limit} is negative
   */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
            .sorted(Comparator.comparing(
                    Movie::releaseDate).reversed())
            .limit(limit)
            .toList();
  }

  /**
     * Finds a movie by title, ignoring case.
     *
     * @param title the title to look for
     * @return the movie with this title, or empty if there is none
   */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
            .filter(movie ->
                       movie.title().equalsIgnoreCase(title))
            .findFirst();
  }
}
