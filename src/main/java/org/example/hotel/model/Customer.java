package org.example.hotel.model;

import java.util.Objects;
import java.util.regex.Pattern;

public class Customer {
    private final String firstName;
    private final String lastName;
    private final String email;

    private static final Pattern EMAIL_RX = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public Customer(String firstName, String lastName, String email) {
        if (firstName == null || firstName.isBlank()) throw new IllegalArgumentException("First name required");
        if (lastName == null || lastName.isBlank()) throw new IllegalArgumentException("Last name required");
        if (email == null || !EMAIL_RX.matcher(email).matches()) throw new IllegalArgumentException("Invalid email format (e.g., user@example.com)");
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getEmail() { return email; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    @Override
    public String toString() { return String.format("%s %s <%s>", firstName, lastName, email); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer c = (Customer) o;
        return email.equalsIgnoreCase(c.email);
    }
    @Override
    public int hashCode() { return Objects.hash(email.toLowerCase()); }
}