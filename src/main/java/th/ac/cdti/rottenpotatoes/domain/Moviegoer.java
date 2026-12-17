package th.ac.cdti.rottenpotatoes.domain;

/**
   * A person who uses Rotten Potatoes.
   *
   * @param name the display name, never blank
   * @param email the email address, always containing an at sign
   */
public record Moviegoer(String name, String email) {

  /**
   * Creates a moviegoer after checking both components.
   *
   * @throws IllegalArgumentException if {@code name} is null or blank, or if {@code email} is null
   *     or does not contain an at sign
   */
  public Moviegoer {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Name must not be blank");
    }

    if (email == null || !email.contains("@")) {
      throw new IllegalArgumentException("Email must contain @");
    }
  }
}
