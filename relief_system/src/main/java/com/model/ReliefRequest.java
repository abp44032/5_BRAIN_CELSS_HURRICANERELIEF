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

    public String getAcceptedBy() {
    return acceptedBy;
    }

    public void setAcceptedBy(String acceptedBy) {
        this.acceptedBy = acceptedBy;
    }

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

    public RequestStatus getStatus() {
        return status;
    }

    public RequestType getType() {
        return type;
    }

    public SeverityLevel getSeverity() {
        return severity;
    }

    public UrgencyLevel getUrgency() {
        return urgency;
    }

    public String getDescription() {
        return description;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public int getTotalPeople() {
        return totalPeople;
    }

    public ArrayList<Pet> getPets() {
        return pets;
    }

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

    public int getVolunteerRating() {
        return volunteerRating;
    }

    public String getVolunteerReview() {
        return volunteerReview;
    }

    public void setVolunteerReview(int rating, String review) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException(
                "Rating must be between 1 and 5."
            );
        }

        this.volunteerRating = rating;
        this.volunteerReview = review;
    }

    public boolean hasVolunteerReview() {
        return volunteerRating >= 1 && volunteerRating <= 5;
    }

    public void clearVolunteerReview() {
        volunteerRating = 0;
        volunteerReview = null;
    }

    public UUID getAcceptedVolunteerId() {
        return acceptedVolunteerId;
    }

    public void setAcceptedVolunteerId(UUID acceptedVolunteerId) {
        this.acceptedVolunteerId = acceptedVolunteerId;
    }

    public UUID getAssignedShelterId() {
        return assignedShelterId;
    }

    public void setAssignedShelterId(UUID assignedShelterId) {
        this.assignedShelterId = assignedShelterId;
    }
    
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
