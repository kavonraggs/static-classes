package com.pluralsight;

import static org.junit.jupiter.api.Assertions.*;

class NameFormatterTest {

    @org.junit.jupiter.api.Test
    void format() {
        String first = "Kavon";
        String last = "Raggs";

        String result = NameFormatter.format(first, last);

        assertEquals("Raggs, Kavon", result);
    }

    @org.junit.jupiter.api.Test
    void testFormat() {
        String prefix = "Dr.";
        String first = "Kavon";
        String middle = "Madison";
        String last = "Raggs";
        String suffix = "III";

        String result = NameFormatter.format(prefix, first, middle, last, suffix);

        assertEquals("Dr. Kavon Madison Raggs, III", result);

    }

    @org.junit.jupiter.api.Test
    void testFormat1() {
        String name = "Kavon Madison Raggs";

        String result = NameFormatter.format(name);

        assertEquals("Raggs, Kavon Madison", result);

    }
}