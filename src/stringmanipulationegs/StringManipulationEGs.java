/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package stringmanipulationegs;

/**
 *
 * @author Contributor
 */
public class StringManipulationEGs {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        	String name = "Billy Bob Joe";
               
		System.out.println("Normal: " + name);
		System.out.println("To uppercase: " + name.toUpperCase());
		System.out.println("To lowercase: " + name.toLowerCase());
		System.out.println("First character: " + name.charAt(0));
		System.out.println("Length: " + name.length());
		System.out.println("Last character: " + name.charAt(12));
		System.out.println("Last name: " + name.substring(10, 13));
                
               

    }
    
}




































































