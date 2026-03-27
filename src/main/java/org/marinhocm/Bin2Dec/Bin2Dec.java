package org.marinhocm.Bin2Dec;

import java.util.Scanner;

import org.marinhocm.Bin2Dec.helpers.Conversor;
import org.marinhocm.Bin2Dec.validators.Binary;

/**
 *
 * @author caua.sousa
 */
public class Bin2Dec {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number for conversion: ");
        String binaryInput = sc.nextLine();

        if (!Binary.isAcceptedLength(binaryInput)) {
            System.out.println("Conversion is only possible with up to 8 binary digits.");
            main(args);
        } else if (!Binary.onlyBinaryNumbers(binaryInput)) {
            System.out.println("Only binary numbers are allowed.");
            main(args);
        }

        int decimalValue = Conversor.binaryToDecimal(binaryInput);
        System.out.println("The number '%s' converted to (base 10) is %d.".formatted(binaryInput, decimalValue));
        sc.close();
    }
}
