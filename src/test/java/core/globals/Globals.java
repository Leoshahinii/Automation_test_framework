package core.globals;

import java.time.Instant;

/**
 * Globals - Konfigurime dhe të dhëna globale për testet
 * 
 * RËNDËSI: TestDataStore përdoret për të ruajtur kredencialet e krijuara në Test 1
 * dhe për t'i përdorur në testet 2-8.
 */
public class Globals {
    public static String browserType = "Chrome";

    // ★★★ TARGET WEBSITE: TEALIUM E-COMMERCE DEMO ★★★
    public static String baseUrl = "https://ecommerce.tealiumdemo.com/";
    public static String password = "test123";  // Minimum 7 chars
    public static String confirmPassword = password;

    /**
     * TestDataStore - Ruan kredencialet e përdoruesit të krijuar dinamikisht
     * 
     * WORKFLOW:
     * Test 1: Krijon përdorues të ri dhe ruan në TestDataStore
     * Test 2-8: Përdor kredencialet nga TestDataStore për login
     * 
     * Email është unik për çdo run (përdor timestamp)
     */
    public static class TestDataStore {
        private static String email;
        private static String userPassword;
        private static String firstName;
        private static String lastName;
        private static long timestamp = Instant.now().toEpochMilli();

        /**
         * Gjeneron email unik me timestamp për çdo test run
         * Format: nia+<timestamp>@mailinator.com
         */
        public static String generateUniqueEmail(String baseEmail) {
            timestamp = Instant.now().toEpochMilli();
            // Nëse baseEmail përmban @, ndaj dhe shto timestamp
            if (baseEmail.contains("@")) {
                String[] parts = baseEmail.split("@");
                return parts[0] + "+" + timestamp + "@" + parts[1];
            }
            // Nëse nuk ka @, shto mailinator.com
            return baseEmail + "+" + timestamp + "@mailinator.com";
        }

        /**
         * Gjeneron email default unik
         */
        public static String generateUniqueEmail() {
            return generateUniqueEmail("test");
        }

        /**
         * Ruan kredencialet e përdoruesit të krijuar në Test 1
         */
        public static void saveUserCredentials(String userEmail, String userPass, String fName, String lName) {
            email = userEmail;
            userPassword = userPass;
            firstName = fName;
            lastName = lName;
            System.out.println("[TestDataStore] Credentials saved:");
            System.out.println("  Email: " + email);
            System.out.println("  Name: " + firstName + " " + lastName);
        }

        /**
         * Ruan kredencialet me password default nga Globals
         */
        public static void saveUserCredentials(String userEmail, String fName, String lName) {
            saveUserCredentials(userEmail, Globals.password, fName, lName);
        }

        // Getters
        public static String getEmail() {
            if (email == null) {
                throw new IllegalStateException("Email not set! Make sure Test 1 (registration) runs first.");
            }
            return email;
        }

        public static String getPassword() {
            if (userPassword == null) {
                // Fallback në Globals.password nëse nuk është vendosur specifike
                return Globals.password;
            }
            return userPassword;
        }

        public static String getFirstName() {
            if (firstName == null) {
                throw new IllegalStateException("First name not set! Make sure Test 1 (registration) runs first.");
            }
            return firstName;
        }

        public static String getLastName() {
            if (lastName == null) {
                throw new IllegalStateException("Last name not set! Make sure Test 1 (registration) runs first.");
            }
            return lastName;
        }

        public static long getTimestamp() {
            return timestamp;
        }

        /**
         * Kontrollon nëse kredencialet janë ruajtur
         */
        public static boolean hasCredentials() {
            return email != null && userPassword != null;
        }

        /**
         * Pastron të dhënat (nëse duhet reset për test të ri)
         */
        public static void clear() {
            email = null;
            userPassword = null;
            firstName = null;
            lastName = null;
            System.out.println("[TestDataStore] Credentials cleared");
        }

        /**
         * Shfaq të dhënat e ruajtura (për debugging)
         */
        public static void printStoredData() {
            System.out.println("[TestDataStore] Current stored data:");
            System.out.println("  Email: " + (email != null ? email : "NOT SET"));
            System.out.println("  Password: " + (userPassword != null ? "***" : "NOT SET"));
            System.out.println("  First Name: " + (firstName != null ? firstName : "NOT SET"));
            System.out.println("  Last Name: " + (lastName != null ? lastName : "NOT SET"));
            System.out.println("  Timestamp: " + timestamp);
        }
    }
}
