package com.model;

import java.util.UUID;

/**
 * represents a user in the relief system.
 */
public class User {
    protected UUID id;
    protected String firstName;
    protected String lastName;
    protected String username;
    protected String password;
    protected String email;
    protected Location location;
    protected boolean shareLocation;
    protected String role;
    protected String specialty;
    protected String vehicle;
    private String emergencyContactName;
    private String emergencyContactPhone;

    public static final String VOLUNTEER = "VOLUNTEER";
    public static final String RESIDENT = "RESIDENT";
    
    /**
     * Constructs a new User with the specified details.
     * @param firstName the first name of the user
     * @param lastName the last name of the user
     * @param username the username of the user
     * @param password the password of the user
     * @param email the email of the user
     * @param location the location of the user
     * @param shareLocation whether the user wants to share their location
     */
    public User(String firstName, String lastName, String username, String password,
                String email, Location location, boolean shareLocation) {
        this(UUID.randomUUID(), firstName, lastName, username, password,
                email, location, shareLocation);
 
    }

    /**
     * Constructs a new User with the specified ID and details.
     * @param id the unique identifier of the user
     * @param firstName the first name of the user
     * @param lastName the last name of the user
     * @param username the username of the user
     * @param password the password of the user
     * @param email the email of the user
     * @param location the location of the user
     * @param shareLocation whether the user wants to share their location
     */
    public User(UUID id, String firstName, String lastName, String username, String password, 
        String email, Location location, boolean shareLocation) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.email = email;
        this.location = location;
        this.shareLocation = shareLocation;
    }

    /**
     * Constructs a new User with the specified details and role.
     * @param firstName the first name of the user
     * @param lastName the last name of the user
     * @param username the username of the user
     * @param password the password of the user
     * @param email the email of the user
     * @param location the location of the user
     * @param shareLocation whether the user wants to share their location
     * @param role the role of the user
     */
    public User(String firstName, String lastName, String username,
        String password, String email, Location location,
        boolean shareLocation, String role) {
    this(UUID.randomUUID(), firstName, lastName, username,
            password, email, location, shareLocation, role);
    }

    /**
     * Constructs a new User with the specified ID, details, and role.
     * @param id the unique identifier of the user
     * @param firstName the first name of the user
     * @param lastName the last name of the user
     * @param username the username of the user
     * @param password the password of the user
     * @param email the email of the user
     * @param location the location of the user
     * @param shareLocation whether the user wants to share their location
     * @param role the role of the user
     */
    public User(UUID id, String firstName, String lastName, String username,
            String password, String email, Location location,
            boolean shareLocation, String role) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.email = email;
        this.location = location;
        this.shareLocation = shareLocation;
        this.role = role;
    }
    
    /**
     * returns the unique identifier of the user
     * @return the UUID of the user
     */
    public UUID getId() {
    return this.id;
    }

    /**
     * returns the first name of the user
     * @return the first name of the user
     */
    public String getFirstName() {
        return this.firstName;
    }

    /**
     * returns the last name of the user
     * @return the last name of the user
     */
    public String getLastName() {
        return this.lastName;
    }

    /**
     * returns the role of the user
     * @return the role of the user
     */
    public String getRole() {
    return role;
    }

    /**
     * sets the role of the user
     * @param role the role to set for the user
     */
    public void setRole(String role) {
        this.role = role;
    }

    /**
     * returns the username of the user
     * @return the username of the user
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * returns the password of the user
     * @return the password of the user
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * returns the email of the user
     * @return the email of the user
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * returns the location of the user
     * @return the location of the user
     */
    public Location getLocation() {
        return this.location;
    }

    /**
     * sets the location of the user
     * @param location the location to set for the user
     */
    public void setLocation(Location location) {
        this.location = location;
    }

    /**
     * returns whether the user wants to share their location
     * @return true if the user wants to share their location, false otherwise
     */
    public boolean isShareLocation() {
        return this.shareLocation;
    }

    /**
     *Checks whether the provided password matches the user's password.
     * @param password the password to check
     * @return true if the passwords match, false otherwise
     */
    public boolean checkPassword(String password) {
        return this.password != null && this.password.equals(password);
    }

    /**
     * Adds a comment to a relief request with the user's username.
     * @param request the relief request to comment on
     * @param comment the comment to add
     */
    public void commentOnRequest(ReliefRequest request, String comment) {
        request.addComment(username + ": " + comment);
    }

    /**
     *Returns the user's specialty.
     * @return the user's specialty
     */
    public String getSpecialty() {
    return specialty;
    }

    /**
     * Sets the user's specialty.
     * @param specialty the specialty to set
     */
    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

 /**
     * Returns the user's vehicle information.
     * @return the user's vehicle information
     */
    public String getVehicle() {
        return vehicle;
    }

    /**
     * Sets the user's vehicle information.
     * @param vehicle the vehicle information to set
     */
    public void setVehicle(String vehicle) {
        this.vehicle = vehicle;
    }

    /**
     *Returns the name of the user's emergency contact.
     * @return the emergency contact name
     */
    public String getEmergencyContactName() {
        return emergencyContactName;
    }

    /**
     * Sets the name of the user's emergency contact.
     * @param emergencyContactName the emergency contact name to set
     */
    public void setEmergencyContactName(String emergencyContactName) {
        this.emergencyContactName = emergencyContactName;
    }

    /**
     * Returns the phone number of the user's emergency contact.
     * @return the emergency contact phone number
     */
    public String getEmergencyContactPhone() {
        return emergencyContactPhone;
    }

    /**
     * Sets the phone number of the user's emergency contact.
     * @param emergencyContactPhone the emergency contact phone number to set
     */
    public void setEmergencyContactPhone(String emergencyContactPhone) {
        this.emergencyContactPhone = emergencyContactPhone;
    }

    /**
     * Sets the user's first name.
     * @param firstName the first name to set
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     *Sets the user's last name.
     * @param lastName the last name to set
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Sets the user's email address.
     * @param email the email address to set
     */
    public void setEmail(String email) {
        this.email = email;
    }  

    /**
     * Returns a string representation of the user.
     * @return a string containing the user's full name and username
     */
    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + username + ")";
    }

    /**
     * sets whether the user wants to share their location
     * @param shareLocation true if the user wants to share their location, false otherwise
     */
    public void setShareLocation(boolean shareLocation) {
        this.shareLocation = shareLocation;
    }

    /**
     * runs the main method for testing the User class
     * @param args the command line arguments
     */
    // -------- MAIN METHOD --------- 
    public static void main(String[] args) {
        UUID testId = UUID.randomUUID();
        Location testLocation = new Location();

        User testUser = new User(
        testId,
        "John",
        "Doe",
        "johndoe",
        "password",
        "johndoe@example.com",
        testLocation,
        false
        );

        UserList.getInstance().getUsers().add(testUser);

        System.out.println("User ID: " + testUser.getId());
        System.out.println("First Name: " + testUser.getFirstName());
        System.out.println("Last Name: " + testUser.getLastName());
        System.out.println("Username: " + testUser.getUsername());
        System.out.println("Password: " + testUser.getPassword());
        System.out.println("Email: " + testUser.getEmail());
        System.out.println("Location: " + testUser.getLocation());
        System.out.println("Share Location: " + testUser.isShareLocation());

        System.out.println("Total users: " + UserList.getInstance().getUsers().size());
    }

    /**
     * creates a new User object with the specified parameters
     * @param id2 the unique identifier for the user
     * @param firstName2 the first name of the user
     * @param lastName2 the last name of the user
     * @param username2 the username of the user
     * @param password2 the password of the user
     * @param email2 the email of the user
     * @param location2 the location of the user
     * @param shareLocation2 whether the user wants to share their location
     * @return a new User object with the specified parameters
     */
    public static User create(UUID id2, String firstName2, String lastName2, String username2, String password2,
            String email2, Location location2, boolean shareLocation2) {
                System.out.println("Creating user with ID: " + id2);
        return new User(id2, firstName2, lastName2, username2, password2, email2, location2, shareLocation2);
    }

}
