package org.marinhocm.Bin2Dec.helpers;

public class Conversor {
    public static int binaryToDecimal(String binary){
        return binary.chars().reduce(
            0,
            (baseTwo, str)-> baseTwo * 2 + (str - '0')
        ); 
    }
}
