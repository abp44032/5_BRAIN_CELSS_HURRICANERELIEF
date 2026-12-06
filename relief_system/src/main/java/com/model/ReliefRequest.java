package com.model;

import java.util.ArrayList;
import java.util.UUID;

/**
 * Represents a relief request in the system.
 */
public class ReliefRequest {
    private UUID requestId;
    private RequestStatus status;
    private RequestType type;
    private SeverityLevel severity;
    private UrgencyLevel urgency;
    private String description;
    private Location location;
    private int totalPeople;
    private ArrayList<Pet> pets;
    private ArrayList<String> comments;
    private String contactInformation;
    private String acceptedBy;
    private UUID assignedShelterId;
    private String createdBy;
    private int volunteerRating;
    private String volunteerReview;
    private UUID acceptedVolunteerId;

    /**
     * Constructs a new ReliefRequest with the specified details.
     * @param requestId the unique ID of the request
     * @param status the status of the request
     * @param type the type of the request
     * @param severity the severity level of the request
     * @param urgency the urgency level of the request
     * @param description the description of the request
     * @param totalPeople the total number of people involved
     * @param pets the list of pets involved
     * @param location the location of the request
     * @param contactInformation the contact information for the request
     */
    public ReliefRequest(UUID requestId, RequestStatus status,
            RequestType type, SeverityLevel severity,
            UrgencyLevel urgency, String description,
            int totalPeople, ArrayList<Pet> pets,
            Location location, String contactInformation) {

        this.requestId = requestId;
        this.status = status;
        this.type = type;
        this.severity = severity;
        this.urgency = urgency;
        this.description = description;
        this.totalPeople = totalPeople;
        this.pets = pets == null ? new ArrayList<>() : pets;
        this.location = location;
        this.contactInformation = contactInformation;
        this.comments = new ArrayList<>();
    }

    /**
     * Returns the name of the volunteer who accepted the request.
     * @return the name of the assigned volunteer
     */
    public String getAcceptedBy() {
    return acceptedBy;
    }

    /**
     * Sets the name of the volunteer who accepted the request.
     * @param acceptedBy the name of the volunteer
     */
    public void setAcceptedBy(String acceptedBy) {
        this.acceptedBy = acceptedBy;
    }

    /**
     * Returns the unique ID of the relief request.
     * @return the request ID
     */
    public UUID getRequestId() {
        return requestId;
    }

    /**
     * Returns the unique ID of the relief request.
     * @return the unique ID of the relief request
     */
    public UUID getId() {
        return requestId;
    }

    /**
     * Returns the current status of the relief request.
     * @return the request status
     */
    public RequestStatus getStatus() {
        return status;
    }

    /**
     * Returns the type of relief request.
     * @return the request type
     */
    public RequestType getType() {
        return type;
    }

    /**
     * Returns the severity level of the relief request.
     * @return the severity level
     */
    public SeverityLevel getSeverity() {
        return severity;
    }

    /**
     * Returns the urgency level of the relief request.
     * @return the urgency level
     */
    public UrgencyLevel getUrgency() {
        return urgency;
    }

    /**
     * Returns the description of the relief request.
     * @return the request description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the location of the relief request.
     * @return the request location
     */
    public Location getLocation() {
        return location;
    }

    /**
     * Sets the location of the relief request.
     * @param location the location to set
     */
    public void setLocation(Location location) {
        this.location = location;
    }

    /**
     * Returns the total number of people involved in the request.
     * @return the total number of people
     */
    public int getTotalPeople() {
        return totalPeople;
    }

    /**
     * Returns the list of pets associated with the relief request.
     * @return the list of pets
     */
    public ArrayList<Pet> getPets() {
        return pets;
    }

    /**
     * Returns the contact information associated with the request.
     * @return the contact information
     */
    public String getContactInformation() {
        return contactInformation;
    }


    /**
     * Returns the detailed information of the relief request.
     * @return the detailed information of the relief request
     */
    public String getDetails() {
        return "ReliefRequest\n" +
                "requestId = " + requestId + "\n" +
                "Status = " + status + "\n" +
                "Type = " + type + "\n" +
                "Severity = " + severity + "\n" +
                "Urgency = " + urgency + "\n" +
                "Description = " + description + "\n" +
                "TotalPeople = " + totalPeople + "\n" +
                "Pets: " + getPetsDetails() + "\n";
                
    }

    /**
     * Returns the details of the pets associated with the relief request.
     * @return the details of the pets
     */
    private String getPetsDetails() {
        String petDetails = "";

        if (pets == null || pets.isEmpty()) {
            return "None\n";
        }

        for (Pet pet : pets) {
            petDetails += " " + pet.getName()
                + " (" + pet.getType() + ")\n";
        }

        return petDetails;

    }

    /**
     * Setters for getting shelter ID and contact info to fulfuill the scenario requests
     * @param contactInformation
     */
    public void setContactInformation(String contactInformation) {
        this.contactInformation = contactInformation;
    }

    /**
     * Returns the username of the user who created the current request
     * @return creator's username; null for older requests
     */
    public String getCreatedBy() {
        return createdBy;
    }

    /**
     * Sets the username of the user who created the current request
     * @param createdBy the creator's username
     */
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    /**
     * Returns the rating given to the volunteer.
     * @return the volunteer rating, or 0 if no rating exists
     */
    public int getVolunteerRating() {
        return volunteerRating;
    }

    /**
     * Returns the written review given to the volunteer.
     * @return the volunteer review
     */
    public String getVolunteerReview() {
        return volunteerReview;
    }

    /**
     * Sets the volunteer's rating and written review.
     * @param rating the rating between 1 and 5
     * @param review the written review of the volunteer
     * @throws IllegalArgumentException if the rating is outside the valid range
     */
    public void setVolunteerReview(int rating, String review) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException(
                "Rating must be between 1 and 5."
            );
        }

        this.volunteerRating = rating;
        this.volunteerReview = review;
    }

    /**
     * Checks whether the request has a valid volunteer rating.
     * @return true if a valid rating exists, false otherwise
     */
    public boolean hasVolunteerReview() {
        return volunteerRating >= 1 && volunteerRating <= 5;
    }

    /**
     * Clears the volunteer's rating and written review.
     */
    public void clearVolunteerReview() {
        volunteerRating = 0;
        volunteerReview = null;
    }

    /**
     * Returns the unique ID of the volunteer who accepted the request.
     * @return the volunteer ID
     */
    public UUID getAcceptedVolunteerId() {
        return acceptedVolunteerId;
    }

    /**
     * Sets the unique ID of the volunteer who accepted the request.
     * @param acceptedVolunteerId the volunteer ID to set
     */
    public void setAcceptedVolunteerId(UUID acceptedVolunteerId) {
        this.acceptedVolunteerId = acceptedVolunteerId;
    }

    /**
     * Returns the unique ID of the shelter assigned to the request.
     * @return the assigned shelter ID
     */
    public UUID getAssignedShelterId() {
        return assignedShelterId;
    }

    /**
     * Sets the unique ID of the shelter assigned to the request.
     * @param assignedShelterId the shelter ID to set
     */
    public void setAssignedShelterId(UUID assignedShelterId) {
        this.assignedShelterId = assignedShelterId;
    }
    
    /**
     * Returns the list of comments associated with the relief request.
     * @return the list of comments
     */
    public ArrayList<String> getComments() {
        return comments;
    }

    /**
     * Adds a comment to the relief request.
     * @param comment the comment to add
     */
    public void addComment(String comment) {
        if (comment != null && !comment.isBlank()) {
            comments.add(comment);
        }
    }

    /**
     * Updates the status of the relief request.
     * @param newStatus the new status to set
     */
    public void updateStatus(RequestStatus newStatus) {
        if (newStatus != null) {
            status = newStatus;
        }
    }

    /**
     * Deletes the relief request by setting its status to CANCELLED.
     * @return true if the request was successfully deleted
     */
    public boolean delete() {
        status = RequestStatus.CANCELLED;
        return true;
    }

    /**
     * Checks if the relief request is resolved.
     * A request is considered resolved if its status is COMPLETED or CANCELLED.
     * @return true if the request is resolved, false otherwise
     */
    public boolean isResolved() {
        return status == RequestStatus.COMPLETED
                || status == RequestStatus.CANCELLED;
    }

    /**
     * Returns a short title for display
     * @return the type and severity of the request as text
     */
    public String getTitleText() {
        return formatEnum(type.toString()) + " · " + formatEnum(severity.toString()); 
    }

    /**
     * Returns the people and pets for display (ex; 2 people · no pets)
     * pets typed in the "add pet details" section are saved in the description
     * @return people and pets as text
     */
    public String getPeopleText() {
        return getPeopleCountText() + " · " + getPetsText();
    }

    /**
     * Returns the number of people for display (ex; 1 person, 2 people)
     * @return people count as text
     */
    public String getPeopleCountText() {
        return totalPeople == 1 ? "1 person" : totalPeople + " people";
    }

    /**
     * Returns the pets for display (ex; no pets, 1 pet)
     * @return pets as text
     */
    public String getPetsText() {
        if (pets != null && !pets.isEmpty()) {
            return pets.size() == 1 ? "1 pet" : pets.size() + " pets";
        }
        if (description != null && description.contains("Pets: ")) {
            return "pets noted";
        }
        return "no pets";
    }

    /**
     * returns the location for display
     * @return joined non-empty parts of location
     */
    public String getLocationText() {
        if (location == null) {
            return "No location given";
        }
        String[] parts = {
            location.getAddress(), location.getCity(), location.getState(), location.getZip()
        };
        String text = "";
        for(String part : parts) {
            if (part != null && !part.isBlank()) {
                text += text.isEmpty() ? part : ", " + part;
            }
        }
        return text.isEmpty() ? "No location given" : text;
    }

    /**
     * Formats an enum value into readable text for display.
     * @param value the enum value as a string
     * @return the formatted text
     */
    public static String formatEnum(String value) {
        String text = value.replace("_", " ").toLowerCase();
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    /**
     * Calculates the priority of the relief request based on its severity and urgency.
     * @return the priority value
     */
    public int priority() {
        return severity.ordinal() + urgency.ordinal();
    }
}
