package org.schildawg.coding;

import lombok.val;

/**
 * Write a program that takes in a String and inserts K before any occurances of f case-insensitive.
 */
public class KBeforeF {
     /**
      * Inserts 'K' in front of 'f' or 'F'
      * @param text the text.
      * @return modified text.
      */
     public String insert(String text) {
         val sb = new StringBuffer();
         for (int i = 0; i < text.length(); i++) {
             char c = text.charAt(i);

             if (c != 'f' && c != 'F') {
                 sb.append(c);
             }
             else {
                 sb.append('K').append(c);
             }
         }
         return sb.toString();
     }
}
