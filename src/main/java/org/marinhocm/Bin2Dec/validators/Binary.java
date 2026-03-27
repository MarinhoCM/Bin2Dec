package org.marinhocm.Bin2Dec.validators;

import java.util.Arrays;
import java.util.List;

public class Binary {

    public static boolean isAcceptedLength(String binaty) {
        return binaty.length() <= 8;
    }

    public static boolean onlyBinaryNumbers(String binary) {
        List<Character> acceptedValues = Arrays.asList('1', '0');
        for (char binaryValue : binary.toCharArray()) if (!acceptedValues.contains(binaryValue)) return false;
        return true;
    }
}
