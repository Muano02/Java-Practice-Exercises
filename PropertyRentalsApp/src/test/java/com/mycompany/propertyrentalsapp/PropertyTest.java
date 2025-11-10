package com.mycompany.propertyrentalsapp;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PropertyTest {

    private Property propertyManager;
    
    // Initialize Property manager and add sample properties for testing
    @BeforeEach
    public void setup() {
        propertyManager = new Property();
        propertyManager.getProperties().add(new PropertyModel("101", "10 Main Road, 6001", 3500.0, "Joe Bloggs"));
        propertyManager.getProperties().add(new PropertyModel("102", "15 Sea Street, 6070", 3100.0, "Joe Bloggs"));
    }
    
    // Test that searching a non-existent property ID returns null
    @Test
    public void SearchProperty_ReturnsProperty() {
        PropertyModel found = propertyManager.SearchProperty("101");
        assertNotNull(found);
        assertEquals("101", found.PropertyId);
        assertEquals("10 Main Road, 6001", found.PropertyAddress);
        assertEquals(3500.0, found.PropertyRentalAmount, 0.001);
        assertEquals("Joe Bloggs", found.AgentName);
    }

    @Test
    public void SearchProperty_NotFound() {
        PropertyModel found = propertyManager.SearchProperty("999");
        assertNull(found);
    }
    
    // Test updating an existing property successfully updates its details
    @Test
    public void UpdateProperty_ReturnsSuccess() {
        boolean updated = propertyManager.UpdateProperty("101", "10 Main Road, 6001", 3800.0, "Jane Doe");
        assertTrue(updated);
        PropertyModel updatedModel = propertyManager.SearchProperty("101");
        assertNotNull(updatedModel);
        assertEquals(3800.0, updatedModel.PropertyRentalAmount, 0.001);
        assertEquals("Jane Doe", updatedModel.AgentName);
    }

    // Test deleting an existing property removes it from the list
    @Test
    public void DeleteProperty_ReturnsSuccess() {
        boolean deleted = propertyManager.DeleteProperty("102");
        assertTrue(deleted);
        assertNull(propertyManager.SearchProperty("102"));
    }

    // Test that valid rental amounts (>= 1500) pass validation
    @Test
    public void PropertyAmountValidation_AmountValid() {
        assertTrue(propertyManager.PropertyAmountValidation("1500"));
        assertTrue(propertyManager.PropertyAmountValidation("3500.50"));
    }

    // Test that invalid rental amounts (less than 1500 or non-numeric) fail validation
    @Test
    public void PropertyAmountValidation_AmountInValid() {
        assertFalse(propertyManager.PropertyAmountValidation("1499.99"));
        assertFalse(propertyManager.PropertyAmountValidation("Three thousands"));
        assertFalse(propertyManager.PropertyAmountValidation(""));
    }
}


