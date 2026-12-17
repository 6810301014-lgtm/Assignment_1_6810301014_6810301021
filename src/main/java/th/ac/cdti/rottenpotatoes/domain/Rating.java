package th.ac.cdti.rottenpotatoes.domain;

/** The movie rating categories used by Rotten Potatoes. */
public enum Rating {
  G("G"),
  PG("PG"),
  PG13("PG-13"),
  R("R"),
  NC17("NC-17");

  private final String label;

  Rating(String label) {
    this.label = label;
  }

  /**
     * Returns the label shown to users, for example "PG-13".
     *
     * @return the display label of this rating
     */
  public String label() {
    return label;
  }

  /**
     * Finds the rating that has the given display label.
     *
     * @param label the display label, for example "PG-13"
     * @return the rating whose label equals {@code label}
     * @throws IllegalArgumentException if no rating has this label
     */
  public static Rating fromLabel(String label) {
    for (Rating r : values()) {
      if (r.label.equals(label)) {
        return r;
      }
    }
    throw new IllegalArgumentException("unknown rating: " + label);
  }
}