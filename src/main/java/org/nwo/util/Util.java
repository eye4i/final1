package org.nwo.util;

// Ahmed El Mekkaoui - 2660405

import java.util.Locale;

/**
 * A util class with the string helpers shared by other classes
 * @author Ahmed El Mekkaoui
 */
public class Util {

    /**
     * Converts every word of a string to title case and joins the words with one space
     * @param str the input string
     * @return the title cased string, null when str is null
     */
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }

        String[] words = str.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            if (!word.isEmpty()) {
                if (!result.isEmpty()) {
                    result += " ";
                }

                result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            }
        }

        return result;
    }
}
