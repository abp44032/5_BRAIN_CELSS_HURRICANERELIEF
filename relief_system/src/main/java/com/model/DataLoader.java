package com.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.UUID;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;  


public class DataLoader extends DataConstants {

    /**
     * Loads users from the JSON file and returns them as an ArrayList of User objects
     * @return ArrayList of User objects loaded from the JSON file
     */
    public static ArrayList<User> getUsers() {
        ArrayList<User> users = new ArrayList<>();

        try {
            BufferedReader reader = getReaderFromFile(USER_FILE_NAME, JUNIT_USER_FILE_NAME);
            JSONArray usersJSON = (JSONArray) new JSONParser().parse(reader);
            for(int i = 0; i < usersJSON.size(); i++) {
                JSONObject userJSON = (JSONObject) usersJSON.get(i);
                UUID id = UUID.fromString((String) userJSON.get(USER_ID_KEY));
                String userName = (String)userJSON.get(USER_USERNAME);
                String firstName = (String)userJSON.get(USER_FIRSTNAME);
                String lastName = (String)userJSON.get(USER_LASTNAME);
                String email = (String)userJSON.get(USER_EMAIL);
                String password = (String)userJSON.get(USER_PASSWORD_KEY);
                
                Location location = toLocation((JSONObject) userJSON.get("location"));
                boolean shareLocation = Boolean.TRUE.equals(userJSON.get(USER_SHARE_LOCATION));

                String role = (String) userJSON.get("role");

                String specialty = (String) userJSON.get("specialty");
                String vehicle = (String) userJSON.get("vehicle");

                 User user = new User(id, firstName, lastName, userName, password,
                                email, location, shareLocation, role);

                user.setSpecialty(specialty);
                user.setVehicle(vehicle);

                user.setEmergencyContactName(
                        (String) userJSON.get("emergencyContactName")
                );

                user.setEmergencyContactPhone(
                        (String) userJSON.get("emergencyContactPhone")
                );

                users.add(user);
                            }
                

                            reader.close();
                
                        } catch (Exception e) {
                            e.printStackTrace();
                        } 
                
                        return users;
                    }


    /**
     * Loads shelters from the JSON file and returns them as an ArrayList of Shelter objects
     * @return ArrayList of Shelter objects loaded from the JSON file
     */
    public static ArrayList<Shelter> getShelters() {
        ArrayList<Shelter> shelters = new ArrayList<>();

        try {
            BufferedReader reader = getReaderFromFile(SHELTER_FILE_NAME, JUNIT_SHELTER_FILE_NAME);
            JSONArray sheltersJSON = (JSONArray) new JSONParser().parse(reader);
            reader.close();

            for (int i = 0; i < sheltersJSON.size(); i++) {
                JSONObject shelter = (JSONObject) sheltersJSON.get(i);
                UUID id = UUID.fromString((String) shelter.get(SHELTER_ID_KEY));
                String shelterName = (String)shelter.get(SHELTER_NAME);
                int capacity = (int)(long)shelter.get(SHELTER_CAPACITY);

                ArrayList<Resource> resources = new ArrayList<>();
                JSONArray resourcesJSON =
                    (JSONArray) shelter.get(SHELTER_RESOURCES);
                for (int j = 0; j < resourcesJSON.size(); j++) {
                    JSONObject resource =
                        (JSONObject) resourcesJSON.get(j);
                    int resourceID =
                        (int) (long) resource.get(RESOURCE_ID);
                    String resourceName =
                        (String) resource.get(RESOURCE_NAME);
                    int resourceQuantity =
                        (int) (long) resource.get(RESOURCE_QUANTITY);

                    resources.add(new Resource(
                        resourceID, resourceName, resourceQuantity
                    ));
                }

                ArrayList<AccommodationType> accommodations =
                    new ArrayList<>();
                JSONArray accommodationJSON =
                    (JSONArray) shelter.get(SHELTER_ACCOMMODATIONS);
                for (int j = 0; j < accommodationJSON.size(); j++) {
                    String accommodationName =
                        (String) accommodationJSON.get(j);

                    accommodations.add(
                        AccommodationType.valueOf(accommodationName)
                    );
                }

                Location location = toLocation((JSONObject) shelter.get("location"));
 
                Object hoursValue = shelter.get(SHELTER_HOURS_OF_OPERATION);
                String hoursOfOperation = null;
                if (hoursValue instanceof JSONObject) {
                    JSONObject hoursJSON = (JSONObject) hoursValue;
                    hoursOfOperation = hoursJSON.get("open") + " - " + hoursJSON.get("close");
                } else if (hoursValue != null) {
                    hoursOfOperation = hoursValue.toString();
                }

                Shelter loadedShelter = new Shelter(
                    id, shelterName, capacity,
                    resources, accommodations, location, hoursOfOperation
                );

                // Restore saved occupancy.
                Object occupancyValue = shelter.get("currentOccupancy");
                if (occupancyValue instanceof Number) {
                    loadedShelter.setCurrentOccupancy(
                        ((Number) occupancyValue).intValue()
                    );
                }

                // Restore family members.
                JSONArray occupantsJSON = (JSONArray) shelter.get("occupants");
                if (occupantsJSON != null) {
                    ArrayList<String> occupants = new ArrayList<>();
                    for (Object occupant : occupantsJSON) {
                        occupants.add((String) occupant);
                    }
                    loadedShelter.setOccupants(occupants);
                }

                // Restore accompanying pets.
                JSONArray accompanyingPetsJSON =
                    (JSONArray) shelter.get("accompanyingPets");

                if (accompanyingPetsJSON != null) {
                    ArrayList<String> pets = new ArrayList<>();
                    for (Object pet : accompanyingPetsJSON) {
                        pets.add((String) pet);
                    }
                    loadedShelter.setAccompanyingPets(pets);
                }

                shelters.add(loadedShelter);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return shelters;
    }
    
    /**
     * Loads relief requests from the JSON file and returns them as an ArrayList of ReliefRequest objects
     * @return ArrayList of ReliefRequest objects loaded from the JSON file
     */
    public static ArrayList<ReliefRequest> getReliefRequests() {
        ArrayList<ReliefRequest> requests = new ArrayList<>();

        try {
            BufferedReader reader = getReaderFromFile(REQUEST_FILE_NAME, JUNIT_REQUEST_FILE_NAME);
            JSONArray requestsJSON = (JSONArray) new JSONParser().parse(reader);
            reader.close();

            for (int i = 0; i < requestsJSON.size(); i++) {
                JSONObject requestJSON = (JSONObject) requestsJSON.get(i);

                UUID id = UUID.fromString((String) requestJSON.get(REQUEST_ID_KEY));
                RequestStatus status =
                    RequestStatus.valueOf((String) requestJSON.get(REQUEST_STATUS));
                RequestType type =
                    RequestType.valueOf((String) requestJSON.get(REQUEST_TYPE));
                SeverityLevel severity =
                    SeverityLevel.valueOf((String) requestJSON.get(REQUEST_SEVERITY));
                UrgencyLevel urgency =
                    UrgencyLevel.valueOf((String) requestJSON.get(REQUEST_URGENCY));
                String description = (String) requestJSON.get(REQUEST_DESCRIPTION);
                int totalPeople = (int) (long) requestJSON.get(REQUEST_TOTAL_PEOPLE);

                JSONObject locationJSON = (JSONObject) requestJSON.get(REQUEST_LOCATION);
                Location location = null;
                if (locationJSON != null) {
                    location = new Location(
                        (String) locationJSON.get("address"),
                        (String) locationJSON.get("city"),
                        (String) locationJSON.get("state"),
                        (String) locationJSON.get("zip")
                    );
                }

                String contactInformation =
                    (String) requestJSON.get(REQUEST_CONTACT_INFORMATION);
                if (contactInformation == null) {
                    contactInformation = "";
                }

                String acceptedBy = (String) requestJSON.get("acceptedBy");

                ArrayList<Pet> pets = new ArrayList<>();
                JSONArray petsJSON = (JSONArray) requestJSON.get("pets");
                if (petsJSON != null) {
                    for (int j = 0; j < petsJSON.size(); j++) {
                        JSONObject petJSON = (JSONObject) petsJSON.get(j);
                        pets.add(new Pet((String) petJSON.get("name"), (String) petJSON.get("type")));
                    }
                }
                ReliefRequest request = new ReliefRequest(
                    id, status, type, severity, urgency, description,
                    totalPeople, pets, location, contactInformation
                );

                request.setAcceptedBy(acceptedBy);
                request.setCreatedBy((String) requestJSON.get("createdBy"));
                String acceptedVolunteerId =
                        (String) requestJSON.get("acceptedVolunteerId");

                if (acceptedVolunteerId != null) {
                    request.setAcceptedVolunteerId(UUID.fromString(acceptedVolunteerId));
                }

                Object ratingValue = requestJSON.get("volunteerRating");

                if (ratingValue instanceof Number) {
                    int rating = ((Number) ratingValue).intValue();

                    if (rating >= 1 && rating <= 5) {
                        request.setVolunteerReview(rating,
                        (String) requestJSON.get("volunteerReview"));
                    }
                }

                String assignedShelterId = (String) requestJSON.get("assignedShelterId");

                if (assignedShelterId != null) {
                    request.setAssignedShelterId(UUID.fromString(assignedShelterId));
                }
                
                requests.add(request);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return requests;
    }

    /**
     * Creates a Location object from a JSON object containing
     * address, city, state, and zip code.
     * @param locationJSON the JSON object containing location details
     * @return the Location object, or null if no location is provided
     */
     private static Location toLocation(JSONObject locationJSON) {
        if (locationJSON == null) {
            return null;
        }
        return new Location(
            (String) locationJSON.get("address"),
            (String) locationJSON.get("city"),
            (String) locationJSON.get("state"),
            (String) locationJSON.get("zip")
        );
    }


    /**
     * Main method for testing getHurricanes() by loading and printing hurricanes.
     * @param args command line arguments.
     */
    public static void main(String[] args) {
        ArrayList<Hurricane> hurricanes = DataLoader.getHurricanes();
        for (Hurricane hurricane : hurricanes) {
            System.out.println(hurricane);
        }
    }

    /**
     * Loads hurricanes from the JSON file and returns them as an ArrayList of Hurricane objects
     * @return ArrayList of Hurricane objects loaded from the JSON file
     */
    public static ArrayList<Hurricane> getHurricanes() {
        ArrayList<Hurricane> hurricanes = new ArrayList<>();

        try {
            BufferedReader reader = getReaderFromFile(HURRICANE_FILE_NAME, JUNIT_HURRICANE_FILE_NAME);
            JSONArray hurricanesJSON = (JSONArray) new JSONParser().parse(reader);
            reader.close();

            for (int i = 0; i < hurricanesJSON.size(); i++) {
                JSONObject hurricaneJSON = (JSONObject) hurricanesJSON.get(i);

                System.out.println("ID key expected: " + HURRICANE_ID_KEY);
                System.out.println("Hurricane JSON: " + hurricaneJSON);

                UUID id = UUID.fromString((String) hurricaneJSON.get(HURRICANE_ID_KEY));
                String name = (String) hurricaneJSON.get(HURRICANE_NAME);
                ArrayList<String> zipCodes = new ArrayList<>();
                JSONArray zipCodesJSON = (JSONArray) hurricaneJSON.get(HURRICANE_ZIP_CODES);
                if (zipCodesJSON != null) {
                    for (int j = 0; j < zipCodesJSON.size(); j++) {
                        zipCodes.add((String) zipCodesJSON.get(j));
                    }
                }
                HurricaneStatus hurricaneStatus =
                    HurricaneStatus.valueOf((String) hurricaneJSON.get(HURRICANE_STATUS));
                ArrayList<String> evacuationSteps = new ArrayList<>();
                JSONArray stepsJSON = (JSONArray) hurricaneJSON.get(HURRICANE_EVACUATION_STEPS);
                if (stepsJSON != null) {
                    for (int j = 0; j < stepsJSON.size(); j++) {
                        evacuationSteps.add((String) stepsJSON.get(j));
                    }
                }
                ArrayList<Resource> emergencySupplies = new ArrayList<>();
                JSONArray suppliesJSON = (JSONArray) hurricaneJSON.get(HURRICANE_EMERGENCY_SUPPLIES);
                if (suppliesJSON != null) {
                    for (int j = 0; j < suppliesJSON.size(); j++) {
                        JSONObject supplyJSON = (JSONObject) suppliesJSON.get(j);
                        int resourceID = (int) (long) supplyJSON.get(RESOURCE_ID);
                        String resourceName = (String) supplyJSON.get(RESOURCE_NAME);
                        int resourceQuantity = (int) (long) supplyJSON.get(RESOURCE_QUANTITY);
                        emergencySupplies.add(new Resource(resourceID, resourceName, resourceQuantity));
                    }
                }
                hurricanes.add(new Hurricane(
                    id, name, zipCodes, hurricaneStatus, evacuationSteps, emergencySupplies
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return hurricanes;
    }

    /**
     * Helper method to distinguish between reading from normal JSON files and reading from the test JSON files 
     * @param fileName path of the normal JSON file
     * @param jsonFileName path of the test JSON file
     * @return BufferedReader for the file or null if the file can't load
     */
    static BufferedReader getReaderFromFile(String fileName, String jsonFileName){
		try {
			if(isJUnitTest()) {
				InputStream inputStream = DataLoader.class.getResourceAsStream(jsonFileName);
				InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
				return new BufferedReader(inputStreamReader);
			} else {
				FileReader reader = new FileReader(fileName);
				return new BufferedReader(reader);
			}
		} catch(Exception e){
			System.out.println("Can't load");
			return null;
		}		
	}
}