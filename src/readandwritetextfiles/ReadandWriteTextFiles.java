/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package readandwritetextfiles;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.JOptionPane;
/**
 *
 * @author Contributor
 */
public class ReadandWriteTextFiles {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException, IOException {
        
        File file = new File("PlayerInfo.txt");//importing the textfile
        String line= "";// declaring string for nested scanner
        String fileContent = JOptionPane.showInputDialog("Enter name");//Asking name for textfile (read)
        
       Scanner scan = new Scanner(file); // first scanner reading the text file
       
       while(scan.hasNext())
       { //lopping until the first scanner is complete
       line = scan.nextLine(); // using declared variable
       Scanner scanln = new Scanner(line).useDelimiter("#"); // second scanner that scans the line of the first scanner and seperates ecah word with the delimiter #
       String name = scanln.next(); //first string so the name
       String sname = scanln.next(); // second string so the surname
       int score= scanln.nextInt(); // 3rd int so the score
       System.out.println(name + "\n" + sname +"\n" + score + "\n"); // prinrs out the name score and surnmae 
       scanln.close();//closing the scanner
       }                
                 
             
     FileWriter writer = new FileWriter("PlayerInfo.txt" , true);//the writer writes the name you put in and stores it true is not to override information
     writer.write("\n"+ fileContent + "\n");//this is what adds the information to the textfile
     writer.close();//closes the writer
     
     scan.close();//closes the main scanner
     
        String ss = "Jow mama";
        int white = ss.indexOf(" ");
        String out = ss.substring(white);
        System.out.println(out);
     
    }
    
}
