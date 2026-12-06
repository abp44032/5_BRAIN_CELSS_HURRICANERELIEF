package com.model;
import java.util.ArrayList;

public class EmergencyReliefApplication {

    private static EmergencyReliefApplication instance;

    private UserList userList;
    private User currentUser;
    private ReliefRequest selectedRequest;

    private EmergencyReliefApplication() {
        userList = UserList.getInstance();
    }

    public static EmergencyReliefApplication getInstance() {
        if (instance == null) {
           instance = new EmergencyReliefApplication();
        }

        return instance;
    }

    /**
     * Logs a user into the emergency releif system.
     * @param username the username of the user
     * @param password the password of the user
     * @return true if successful login, otherwise false
     */
    public boolean login(String username, String password) {
        User user = userList.getUser(username, password);

        if (user == null) {
            return false;
        }

        currentUser = user;
        return true;
    }

    /**
     * Returns currently logged in user.
     * @return the current user
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Logs out the current user.
     */
    public void logout(){
        currentUser = null;
    }

    /**
     * Creates a new user account for a resident.
     * @param firstName the first name of the user
     * @param lastName the last name of the user
     * @param username the username of the user
     * @param password the password of the user
     * @param email the email of the user
     * @return the created user, otherwise null if unsuccessful
     */
    public User createAccount(String firstName, String lastName,
            String username, String password, String email) {

        return createAccount(firstName, lastName, username, password,
                email, User.RESIDENT, null, null, false);
    }

    /**
     * Creates a new user account for a specified role.
     * @param firstName the first name of the user
     * @param lastName the last name of the user
     * @param username the username of the user
     * @param password the password of the user
     * @param email the email of the user
     * @param role the role of the user
     * @return the created user, otherwise null if unsiccessful
     */
    public User createAccount(String firstName, String lastName,
            String username, String password, String email, String role) {

        return createAccount(firstName, lastName, username, password,
                email, role, null, null, false);
    }

    /**
     * Creates a new user account with more information.
     * @param firstName the first name of the user
     * @param lastName the last name of the user
     * @param username the username of the user
     * @param password the password of the user
     * @param email the email of the user
     * @param role the role of the user
     * @param specialty the specialty of the user
     * @param location the location of the user
     * @param shareLocation whether the user shares their location
     * @return the created user, otherwise null if unsuccessful
     */
    public User createAccount(String firstName, String lastName,
            String username, String password, String email, String role,
            String specialty, Location location, boolean shareLocation) {

        boolean added = userList.addUser(
                firstName, lastName, username, password, email,
                location, shareLocation, role);

        if (!added) {
            return null;
        }

        User user = userList.getUser(username);

        if (user != null && specialty != null) {
            user.setSpecialty(specialty);
            DataWriter.saveUsers();
        }

        return user;
    }

    /**
     * Returns the available shelters in the system.
     * @return a list of shelters
     */
    public ArrayList<Shelter> getShelters() {
        return Shelter.getInstance().getShelters();
    }

    public void sendMessage(User recipient, String message) {
        // TODO
    }

    public void shareLocation(Location location) {
        // TODO
    }

    public void commentOnRequest(ReliefRequest request, String comment) {
        // TODO
    }

    /**
     * Allows the volunteer to accept a relief request,
     * Checks that the user is a volunteer and the request is available,
     * Assigns the volunteer, updates the status, and saves the request.
     * @param request the relief request being accepted
     * @param volunteer the volunteer accepting the request
     * @return true if the request is saved successfully, otherwise return false
     */
    public boolean acceptRequest(ReliefRequest request, User volunteer) {
        if (request == null || volunteer == null) {
            return false;
        }

        if (!User.VOLUNTEER.equals(volunteer.getRole())) {
            return false;
        }
        
        if (request.getStatus() != RequestStatus.RECEIVED) {
            return false;
        }

        if (getAcceptedRequest(volunteer) != null) {
            return false;
        }
        
        request.setAcceptedBy(
        volunteer.getFirstName() + " " + volunteer.getLastName()
        );

        request.setAcceptedVolunteerId(volunteer.getId());

        request.updateStatus(RequestStatus.ACCEPTED);

        return DataWriter.saveReliefRequests();
    }

    public boolean assignShelter(ReliefRequest request, Shelter shelter) {
        if (request == null || shelter == null) {
            return false;
        }

        if (request.getStatus() != RequestStatus.ACCEPTED) {
            return false;
        }

        request.setAssignedShelterId(shelter.getId());
        request.updateStatus(RequestStatus.ASSIGNED);

        return DataWriter.saveReliefRequests();
    }   

    public void updateVolunteerStatus(String status) {
        // TODO
    }

    public String getVolunteerStatus() {
        // TODO
        return null;
    }

    public ArrayList<ReliefRequest> viewRequestsNearby(double radius) {
        // TODO
        return null;
    }

    public ArrayList<String> getNeeds() {
        // TODO
        return null;
    }

    public String getLiveLocation() {
        // TODO
        return null;
    }

    public boolean contactEMS() {
        // TODO
        return false;
    }

    public void requestAid(ReliefRequest request) {
        // TODO
    }

    public void markSafe() {
        // TODO
    }

    public int viewETA() {
        // TODO
        return 0;
    }

    public ArrayList<ReliefRequest> getMyRequests() {
        ArrayList<ReliefRequest> myRequests = new ArrayList<>();

        if (currentUser == null) {
            return myRequests;
        }

        for (ReliefRequest request : ReliefRequestList.getInstance().getRequests()) {
            if (request != null
                    && currentUser.getUsername().equalsIgnoreCase(request.getCreatedBy())) {
                myRequests.add(request);
            }
        }

        return myRequests;
    }
    /**
     * Returns the user's most recent request that is not completed or cancelled
     * @return the active request or null if there is none
     */
    public ReliefRequest getActiveRequest() {
        if (currentUser == null) {
            return null;
        }

        ArrayList<ReliefRequest> requests = ReliefRequestList.getInstance().getRequests();
        for (int i = requests.size() - 1; i >= 0; i--) {
            ReliefRequest request = requests.get(i);
            if (request != null && !request.isResolved() && currentUser.getUsername().equalsIgnoreCase(request.getCreatedBy())) {
                return request;
            }
        }
        return null;
    }

    /**
     * Returns every request that no volunteer has accepted yet
     * sorted by highest priority
     * @return list of open requests
     */
    public ArrayList<ReliefRequest> getOpenRequests() {
        ArrayList<ReliefRequest> open = new ArrayList<>();
        for (ReliefRequest request : ReliefRequestList.getInstance().getRequestsSortedByPriority()) {
            boolean notAccepted = request.getAcceptedBy() == null || request.getAcceptedBy().isBlank();
            System.out.println("Total requests in system: "
        + ReliefRequestList.getInstance().getRequests().size());

        System.out.println("Total requests in system: "
                + ReliefRequestList.getInstance().getRequests().size());

            for (ReliefRequest request1 : ReliefRequestList.getInstance().getRequests()) {
                System.out.println("Request: " + request1.getTitleText()
                        + " | Status: " + request1.getStatus()
                        + " | Accepted by: " + request1.getAcceptedBy());
            }
            if (request.getStatus() == RequestStatus.RECEIVED && notAccepted) {
                open.add(request);
            }
        }
        return open;
    }

    /**
     * Returns the full name of the user who created a request
     * @param request the request
     * @return creator's name; unknown resident for older requests
     */
    public String getRequesterName(ReliefRequest request) {
        if (request == null || request.getCreatedBy() == null) {
            return "Unknown resident";
        }

        User user = userList.getUser(request.getCreatedBy());
        if (user == null) {
            return request.getCreatedBy();
        }
        return user.getFirstName() + " " + user.getLastName();
    }

    /**
     * Returns the request the volunteer has accepted and is still working on
     * @return the volunteer's accepted request, or null
     */
    public ReliefRequest getAcceptedRequest() {
        return getAcceptedRequest(currentUser);
    }

    /**
     * Returns the request a volunteer has accepted and is still wroking on
     * Requests store the volunteer's full name
     * @param volunteer volunteer
     * @return the volunteer's accepted request, or null
     */
    public ReliefRequest getAcceptedRequest(User volunteer) {
        if (volunteer == null) {
            return null;
        }
        String volunteerName = volunteer.getFirstName() + " " + volunteer.getLastName();
        for (ReliefRequest request : ReliefRequestList.getInstance().getRequests()) {
            boolean inProgress = request.getStatus() != RequestStatus.RECEIVED && !request.isResolved();
            if (inProgress && volunteerName.equalsIgnoreCase(request.getAcceptedBy())) {
                return request;
            }
        }
        return null;
    }

    /**
     * Marks a volunteer's accepted request as completed and saves it
     * Only the volunteer who accepted the request can complete it
     * @param request the request to complete
     * @param volunteer the volunteer completing it
     * @return true if the request was completed and saved, false otherwise
     */
    public boolean completeRequest(ReliefRequest request, User volunteer) {
        if (request == null || volunteer == null) {
            return false;
        } 
        if (getAcceptedRequest(volunteer) != request) {
            return false;
        }
        request.updateStatus(RequestStatus.COMPLETED);
        return DataWriter.saveReliefRequests();
    }

    /**
     * Remembers which request a volunteer clicked on
     * @param request selected request
     */
    public void setSelectedRequest(ReliefRequest request) {
        selectedRequest = request;
    }

    /**
     * returns the request a volunteer clicked on
     * @return selected request
     */
    public ReliefRequest getSelectedRequest() {
        return selectedRequest;
    }

    /**
     * Submits a new relief request to the system,
     * Adds the request to the request list and saves it.
     * @param request the relief request being submitted
     */
    public boolean submitRequest(ReliefRequest request) {
        if (request == null || currentUser == null) {
            System.out.println("Cannot submit request: no logged-in user.");
            return false;
        }

        request.setCreatedBy(currentUser.getUsername());
        ReliefRequestList.getInstance().addRequest(request);

        boolean saved = DataWriter.saveReliefRequests();

        System.out.println("Submitting request for: " + currentUser.getUsername());
        System.out.println("Total requests: "
                + ReliefRequestList.getInstance().getRequests().size());
        System.out.println("Request saved: " + saved);

        return saved;
    }

    /**
     * Deletes a relief request from the system if it is still pending and was created by the current user.
     * @param request the relief request to be deleted
     * @return true if the request was successfully deleted, false otherwise
     */
    public boolean deleteRequest(ReliefRequest request) {
        if (request == null || currentUser == null) {
            return false;
        }

        // Only the user who created the request can delete it
        if (request.getCreatedBy() == null ||
            !currentUser.getUsername().equalsIgnoreCase(request.getCreatedBy())) {
            return false;
        }

        // Only allow deletion before a volunteer accepts it
        if (request.getStatus() != RequestStatus.RECEIVED) {
            return false;
        }

        request.delete();
        return DataWriter.saveReliefRequests();
    }

    public void reviewRequest(ReliefRequest request) {
        // TODO
    }

    /**
     * Submits a review for a completed relief request that the current user created.
     * The review includes a rating and an optional text review.
     * @param request the relief request being reviewed
     * @param rating the rating given to the volunteer (1-5)
     * @param review an optional text review of the volunteer
     * @return true if the review was submitted successfully, false otherwise
     */
    public boolean submitVolunteerReview(ReliefRequest request, int rating, String review) {

        if (request == null || currentUser == null) {
            return false;
        }

        if (!User.RESIDENT.equals(currentUser.getRole())) {
            return false;
        }

        if (!currentUser.getUsername().equalsIgnoreCase(request.getCreatedBy())) {
            return false;
        }

        if (request.getStatus() != RequestStatus.COMPLETED) {
            return false;
        }

        if (request.getAcceptedBy() == null || request.getAcceptedBy().isBlank()) {
            return false;
        }

        if (request.hasVolunteerReview()) {
            return false;
        }

        if (rating < 1 || rating > 5) {
            return false;
        }

        request.setVolunteerReview(rating,
            review == null ? "" : review.trim());

        if (!DataWriter.saveReliefRequests()) {
            request.clearVolunteerReview();
            return false;
        }

        return true;
    }

    /**
     * Checks if a volunteer is the assigned volunteer for a given request.
     * @param request the relief request
     * @param volunteer the volunteer to check
     * @return true if the volunteer is assigned to the request, false otherwise
     */
    private boolean isAssignedVolunteer(ReliefRequest request, User volunteer) {

        if (request == null || volunteer == null) {
            return false;
        }

        if (request.getAcceptedVolunteerId() != null) {
            return request.getAcceptedVolunteerId().equals(volunteer.getId());
        }

        String volunteerName = volunteer.getFirstName() + " " + volunteer.getLastName();

        return volunteerName.equalsIgnoreCase(request.getAcceptedBy());
    }

    /**
     * Returns a list of completed requests for the current volunteer that have reviews.
     * @return a list of completed requests with reviews
     */
    public ArrayList<ReliefRequest> getVolunteerReviews() {
        ArrayList<ReliefRequest> reviews = new ArrayList<>();

        if (currentUser == null || !User.VOLUNTEER.equals(currentUser.getRole())) {
            return reviews;
        }

        for (ReliefRequest request:ReliefRequestList.getInstance().getRequests()) {

            if (isAssignedVolunteer(request, currentUser)
                && request.getStatus() == RequestStatus.COMPLETED
                && request.hasVolunteerReview()) {

                reviews.add(request);
                }
        }

        return reviews;
    }

    /**
     * Returns the average rating of the current volunteer based on completed requests.
     * @return the average rating, or 0.0 if there are no reviews
     */
    public double getVolunteerAverageRating() {
        ArrayList<ReliefRequest> reviews = getVolunteerReviews();

        if (reviews.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for (ReliefRequest request : reviews) {
            total += request.getVolunteerRating();
        }

        return total / reviews.size();
    }

    /**
     * Returns the number of completed requests for the current volunteer.
     * @return the count of completed requests
     */
    public int getVolunteerCompletedRequestCount() {
        int count = 0;

        if (currentUser == null || !User.VOLUNTEER.equals(currentUser.getRole())) {
            return count;
        }

        for (ReliefRequest request:ReliefRequestList.getInstance().getRequests()) {

            if (isAssignedVolunteer(request, currentUser) && request.getStatus() == RequestStatus.COMPLETED) {
                count++;
            }
        }

        return count;
    }

    public boolean approveRequest(ReliefRequest request) {
        // TODO
        return false;
    }

    public void flagRequest(ReliefRequest request) {
        // TODO
    }

    public void updateOutdated() {
        // TODO
    }

    public void reportDamage() {
        // TODO
    }

    public void attachDamagePhoto(String photo) {
        // TODO
    }

    public ArrayList<Resource> viewEmergencySupplies() {
        // TODO
        return null;
    }
}
