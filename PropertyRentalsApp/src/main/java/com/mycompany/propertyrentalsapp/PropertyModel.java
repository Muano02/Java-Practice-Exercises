package com.mycompany.propertyrentalsapp;

/**
 * Simple data holder for a rental property.
 */
public class PropertyModel {

    // Unique identifier for the property
    public String PropertyId;

    // Physical address of the property
    public String PropertyAddress;

    // Monthly rental amount for the property
    public double PropertyRentalAmount;
    // Name of the agent responsible for the property

    public String AgentName;

    /**
     * Parameterized constructor. Initializes a PropertyModel with given values.
     *
     * @param propertyId Unique property ID
     * @param propertyAddress Address of the property
     * @param propertyRentalAmount Rental amount of the property
     * @param agentName Name of the agent
     */
    public PropertyModel() {
    }

    public PropertyModel(String propertyId, String propertyAddress, double propertyRentalAmount, String agentName) {
        this.PropertyId = propertyId;
        this.PropertyAddress = propertyAddress;
        this.PropertyRentalAmount = propertyRentalAmount;
        this.AgentName = agentName;
    }

    /**
     * Gets the unique property ID.
     *
     * @return property ID
     */
    public String getPropertyId() {
        return PropertyId;
    }

    /**
     * Gets the property address.
     *
     * @return property address
     */
    public String getPropertyAddress() {
        return PropertyAddress;
    }

    /**
     * Gets the rental amount for the property.
     *
     * @return rental amount
     */
    public double getPropertyRentalAmount() {
        return PropertyRentalAmount;
    }

    /**
     * Gets the name of the agent responsible for the property.
     *
     * @return agent name
     */
    public String getAgentName() {
        return AgentName;
    }
}
