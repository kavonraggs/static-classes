package com.pluralsight;

public class NameFormatter {
    private String firstName;
    private String middleName;
    private String lastName;
    private String prefix;
    private String suffix;


    private NameFormatter(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public static String format(String firstName, String lastName){
        return lastName + ", " + firstName;

    }

    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix){
        StringBuilder fullName = new StringBuilder();
        if (prefix != null && !prefix.isBlank()){
            fullName.append(prefix).append(" ");
        }
        if (firstName != null && !firstName.isBlank()){
            fullName.append(firstName).append(" ");
        }
        if (middleName != null && !middleName.isBlank()) {
            fullName.append(middleName).append(" ");
        }
        if (lastName != null && !lastName.isBlank()) {
            fullName.append(lastName);
        }
        if (suffix != null && !suffix.isBlank()){
            fullName.append(", ").append(suffix);
        }
        return fullName.toString().trim();
    }


    public static String format(String fullName){
        String[] parts = fullName.split(" ");
        String lastName = parts[parts.length - 1];
        int i;
        StringBuilder fullNameOutput = new StringBuilder();
        for (i = 0; i < parts.length - 1; i++){
            fullNameOutput.append(parts[i]).append(" ");
        }
        String firstNames = fullNameOutput.toString().trim();
        return lastName + ", " + firstNames;
    }
}
