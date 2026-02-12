//////////////////////////////////////////////////////////
//
//  File Name :        Packer.java
//  Description :      Packing utility to  the combine multiple
//                     text files from a folder into a single
//                     encrypted file packed file.
//  Author :           Devendra Randhir Pawar
//  Date :             11/01/2025
//
//////////////////////////////////////////////////////////

import java.io.*;
import java.util.*;

class Packer
{
    //////////////////////////////////////////////////////////
    //
    //  Function Name :     main
    //  Description :       Entry point of application.
    //                      Accepts folder name and packed file
    //                      name from user, encrypts files and
    //                      creates packed file.
    //
    //////////////////////////////////////////////////////////

    public static void main(String A[]) throws Exception
    {
        //////////////////////////////////////////////////////////
        // Variables
        //////////////////////////////////////////////////////////

        String Header = null;      // Stores header information

        byte Key = 0x11;           // XOR encryption key

        int iRet = 0;              // Stores read() return value
        int i = 0, j = 0;          // Loop counters

        byte Buffer[] = new byte[1024];  // Buffer to read file data
        byte bHeader[] = new byte[100];  // Buffer to store 100-byte header

        //////////////////////////////////////////////////////////
        // Accept the input from user
        //////////////////////////////////////////////////////////

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the name of folder : ");
        String FolderName = sobj.nextLine();

        System.out.println("Enter the name of packed file : ");
        String PackName = sobj.nextLine();
        
        //////////////////////////////////////////////////////////
        // Create the File object of folder
        //////////////////////////////////////////////////////////

        File fobj = new File(FolderName);

        // Check whether folder exists and is current directory
        if((fobj.exists()) && (fobj.isDirectory()))
        {
            //////////////////////////////////////////////////////////
            // Create packed file
            //////////////////////////////////////////////////////////

            File PackObj = new File(PackName);
            PackObj.createNewFile();

            FileOutputStream foobj = new FileOutputStream(PackObj);
            FileInputStream fiobj = null;

            System.out.println("Folder is present");

            File fArr[] = fobj.listFiles();

            System.out.println("Number of files in the folder are : "+fArr.length);


            for(i = 0; i < fArr.length; i++)
            {
                fiobj = new FileInputStream(fArr[i]);

                // Process only .txt files
                if(fArr[i].getName().endsWith(".txt"))
                {
                    //////////////////////////////////////////////////////////
                    // Header Formation
                    // Format : FileName FileSize
                    //////////////////////////////////////////////////////////

                    Header = fArr[i].getName() + " " + fArr[i].length();

                    // Make header exactly 100 bytes by adding spaces
                    for(j = Header.length(); j < 100; j++)
                    {
                        Header = Header + " ";
                    }
                    
                    bHeader = Header.getBytes();

                    //////////////////////////////////////////////////////////
                    // Write header into packed file
                    //////////////////////////////////////////////////////////

                    foobj.write(bHeader,0,100);
                    
                    //////////////////////////////////////////////////////////
                    // Read data from input file
                    //////////////////////////////////////////////////////////

                    while((iRet = fiobj.read(Buffer)) != -1)
                    {
                        //////////////////////////////////////////////////////////
                        // Encryption Logic
                        //////////////////////////////////////////////////////////

                        for(j = 0; j < iRet ; j++)
                        {
                            Buffer[j] = (byte)(Buffer[j] ^ Key);
                        }

                        //////////////////////////////////////////////////////////
                        // Write encrypted file data into packed file
                        //////////////////////////////////////////////////////////

                        foobj.write(Buffer,0,iRet);
                    }
                }

                // Close input file
                fiobj.close();
            }

            // Close packed file
            foobj.close();
        }
        else
        {
            System.out.println("There is no such folder");
        }
    }
}
