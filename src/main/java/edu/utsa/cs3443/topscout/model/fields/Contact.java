package edu.utsa.cs3443.topscout.model.fields;

import java.util.HashMap;

/**
 * Represents a contact information field in a form.
 * Extends Field to store and manage personal contact information,
 * including name, email, phone number, and mailing address.
 */
public class Contact extends Field {

    /** The contact's details, keyed by name, email, phone, street, city, state, and zip. */
    private HashMap<String, String> contactInfo;

    /**
     * Constructs a new Contact field with the specified properties.
     * Initializes the contact information map with empty values
     * for any missing contact fields.
     *
     * @param id the unique identifier of the contact field
     * @param label the display label of the contact field
     * @param hint the hint or instructional text for the contact field
     * @param required whether the contact field is required
     * @param contactInfo the map containing the contact information
     */
    public Contact(String id, String label, String hint, boolean required, HashMap<String, String> contactInfo) {
        super(id, label, hint, required);
        this.contactInfo = (contactInfo == null) ? new HashMap<>() : contactInfo;
        implementEmptyContactInfo();
    }

    /**
     * Returns a string representation of the Contact field,
     * including its contact information and inherited Field properties.
     *
     * @return a formatted string containing the contact information
     */
    @Override
    public String toString() {
        return "Contact{" +
                "contactInfo=" + contactInfo +
                "} " + super.toString();
    }

    /**
     * Clears all contact information by resetting each contact property
     * to an empty string and clearing the inherited Field properties.
     */
    @Override
    public void clear() {
        super.clear();
        setName("");
        setEmail("");
        setPhone("");
        setStreet("");
        setCity("");
        setState("");
        setZip("");
    }

    /**
     * Checks whether the contact has been completely filled in.
     * Verifies that the inherited Field properties and all 7 contact
     * values (name, email, phone, street, city, state, zip) are non-empty.
     *
     * @return true if all contact information is filled; false otherwise
     */
    @Override
    public boolean isFilled() {
        // Every part of the contact must be filled in for it to count as filled
        return super.isFilled() && !getName().isEmpty() && !getEmail().isEmpty() && !getPhone().isEmpty() &&
                !getStreet().isEmpty() && !getCity().isEmpty() && !getState().isEmpty() && !getZip().isEmpty();
    }

    /**
     * Initializes the contact information map with empty strings
     * for any missing contact properties.
     * Existing values in the map are preserved.
     */
    private void implementEmptyContactInfo() {
        contactInfo.putIfAbsent("name", "");
        contactInfo.putIfAbsent("email", "");
        contactInfo.putIfAbsent("phone", "");
        contactInfo.putIfAbsent("street", "");
        contactInfo.putIfAbsent("city", "");
        contactInfo.putIfAbsent("state", "");
        contactInfo.putIfAbsent("zip", "");
    }

    /**
     * Retrieves the contact's name.
     *
     * @return the contact's name, or an empty string if the value is null
     */
    public String getName() {
        String name;
        if((name = contactInfo.get("name")) == null) {
            return "";
        }
        return name;
    }

    /**
     * Updates the contact's name.
     *
     * @param name the new contact name
     */
    public void setName(String name) {
        contactInfo.put("name", name);
    }

    /**
     * Retrieves the contact's email address.
     *
     * @return the contact's email address, or an empty string if the value is null
     */
    public String getEmail() {
        String email;
        if((email = contactInfo.get("email")) == null) {
            return "";
        }
        return email;
    }

    /**
     * Updates the contact's email address.
     *
     * @param email the new contact email address
     */
    public void setEmail(String email) {
        contactInfo.put("email", email);
    }

    /**
     * Retrieves the contact's phone number.
     *
     * @return the contact's phone number, or an empty string if the value is null
     */
    public String getPhone() {
        String phone;
        if((phone = contactInfo.get("phone")) == null) {
            return "";
        }
        return phone;
    }

    /**
     * Updates the contact's phone number.
     *
     * @param phone the new contact phone number
     */
    public void setPhone(String phone) {
        contactInfo.put("phone", phone);
    }

    /**
     * Retrieves the contact's street address.
     *
     * @return the street address, or an empty string if the value is null
     */
    public String getStreet() {
        String street;
        if((street = contactInfo.get("street")) == null) {
            return "";
        }
        return street;
    }

    /**
     * Updates the contact's street address.
     *
     * @param street the new street address
     */
    public void setStreet(String street) {
        contactInfo.put("street", street);
    }

    /**
     * Retrieves the contact's city.
     *
     * @return the contact's city, or an empty string if the value is null
     */
    public String getCity() {
        String city;
        if((city = contactInfo.get("city")) == null) {
            return "";
        }
        return city;
    }

    /**
     * Updates the contact's city.
     *
     * @param city the new city
     */
    public void setCity(String city) {
        contactInfo.put("city", city);
    }

    /**
     * Retrieves the contact's state.
     *
     * @return the contact's state, or an empty string if the value is null
     */
    public String getState() {
        String state;
        if((state = contactInfo.get("state")) == null) {
            return "";
        }
        return state;
    }

    /**
     * Updates the contact's state.
     *
     * @param state the new state
     */
    public void setState(String state) {
        contactInfo.put("state", state);
    }

    /**
     * Retrieves the contact's ZIP code.
     *
     * @return the contact's ZIP code, or an empty string if the value is null
     */
    public String getZip() {
        String zip;
        if((zip = contactInfo.get("zip")) == null) {
            return "";
        }
        return zip;
    }

    /**
     * Updates the contact's ZIP code.
     *
     * @param zip the new ZIP code
     */
    public void setZip(String zip) {
        contactInfo.put("zip", zip);
    }
}
