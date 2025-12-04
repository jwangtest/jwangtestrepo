// This file contains PMD linting errors for testing purposes

package com.github.test;

import java.util.*;

public class UserRepository {
    
    // UnusedPrivateField - PMD error
    private String debugToken = "never used";

    
    // AvoidCatchingGenericException - PMD error
    public void loadUser() {
        try {
            fetchFromDatabase();
        } catch (Exception e) {
            // Too broad exception catching
            e.printStackTrace();
        }
    }
    
    // EmptyCatchBlock - PMD error
    public void cleanupResources() {
        try {
            closeConnections();
        } catch (RuntimeException e) {
            // Empty catch block
        }
    }
    
    // AvoidInstantiatingObjectsInLoops - PMD error
    public void processItems() {
        for (int i = 0; i < 10; i++) {
            String message = new String("Processing item"); // Object creation in loop
            System.out.println(message);
        }
    }
    
    // UnusedLocalVariable - PMD error
    public void calculateTotal() {
        int tempValue = 42;
        System.out.println("Calculation complete");
    }
    
    // MethodNamingConventions - PMD error (method name should be camelCase)
    public void ValidateInput() {
        System.out.println("Validating");
    }
    
    // ClassNamingConventions - PMD error (class names should be PascalCase)
    class helperClass {
        public void assist() {}
    }
    
    // SimplifyBooleanReturns - PMD error
    public boolean isActive(boolean status) {
        if (status) {
            return true;
        } else {
            return false;
        }
    }
    
    // AvoidDeeplyNestedIfStmts - PMD error
    public void checkPermissions(int userLevel, int roleLevel, int groupLevel, int systemLevel) {
        if (userLevel > 0) {
            if (roleLevel > 0) {
                if (groupLevel > 0) {
                    if (systemLevel > 0) {
                        System.out.println("Access granted");
                    }
                }
            }
        }
    }
    
    // UnusedPrivateMethod - PMD error
    private void internalHelper() {
        System.out.println("This method is never invoked");
    }
    
    // AvoidPrintStackTrace - PMD error
    public void logError() {
        new Exception().printStackTrace();
    }
    
    // SystemPrintln - PMD error
    public void displayMessage() {
        System.out.println("Should use logger instead");
    }
    
    private void fetchFromDatabase() throws Exception {
        throw new Exception("Database error");
    }
    
    private void closeConnections() {
        // Close database connections
    }
}
