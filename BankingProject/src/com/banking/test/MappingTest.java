package com.banking.test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.banking.database.DatabaseConnection;
import com.banking.model.Customer;

@ExtendWith(MockitoExtension.class)
class MappingTest {

    private DatabaseConnection dbc;

    @Mock
    private ResultSet result;

    @BeforeEach
    void setUp() {
        dbc = new DatabaseConnection();
    }

    @Test
    void mapsAllCustomerColumns() throws SQLException {
        org.mockito.Mockito.when(result.getInt("CustomerId")).thenReturn(101);
        org.mockito.Mockito.when(result.getString("Email"))
            .thenReturn("jane@example.com");
        org.mockito.Mockito.when(result.getString("FullName"))
            .thenReturn("Jane Doe");
        org.mockito.Mockito.when(result.getString("PhoneNumber"))
            .thenReturn("555-1234");

        Customer customer = dbc.mapCustomerRow(result);

        assertEquals(101, customer.getID());
        assertEquals("jane@example.com", customer.getEmail());
        assertEquals("Jane Doe", customer.getName());
        assertEquals("555-1234", customer.getPhoneNumber());
    }

    @Test
    void throwsSQLExceptionWhenColumnIsMissing() throws SQLException {
        org.mockito.Mockito.when(result.getInt("CustomerId")).thenReturn(101);
        org.mockito.Mockito.when(result.getString("Email"))
            .thenReturn("jane@example.com");
        org.mockito.Mockito.when(result.getString("FullName"))
            .thenThrow(new SQLException("Column not found: FullName"));

        assertThrows(SQLException.class,
            () -> dbc.mapCustomerRow(result));
    }
}
