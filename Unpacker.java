//////////////////////////////////////////////////////////
//
//  File Name :        Unpacker.java
//  Description :      Unpacking utility to the extract encrypted
//                     files from pack file.
//  Author :           Devendra Randhir Pawar
//  Date :             12/01/2025
//
//////////////////////////////////////////////////////////

import java.io.*;
import java.util.*;

//////////////////////////////////////////////////////////
//
//  Description :      This class contains logic to unpack
//                     encrypted files from packed file.
//
//////////////////////////////////////////////////////////

class Unpacker
{
    public static void main(String A[]) throws Exception
    {
        //////////////////////////////////////////////////////////
        // Variable Declaration of the Section
        //////////////////////////////////////////////////////////

        int FileSize = 0;      // Stores size of extracted file
        int i = 0;             // Loop counter
        int iRet = 0;          // Stores return value of read()

        byte Key = 0x11;       // XOR encryption/decryption key

        Scanner sobj = null;   // Scanner object for user input
        String FileName = null; // Stores packed file name
        String Header = null;   // Stores header information
        String Tokens[] = null; // Stores separated header values

        File fpackobj = null;   // Packed file object
        File fobj = null;       // Extracted file object
    
        FileInputStream fiobj = null;   // Input stream for packed file
        FileOutputStream foobj = null;  // Output stream for extracted file
    
        byte bHeader[] = new byte[100]; // Buffer to store header (100 bytes)
        byte Buffer[] = null;           // Buffer to store file data

        //////////////////////////////////////////////////////////
        // Accept the packed file name from user
        //////////////////////////////////////////////////////////
        
        sobj = new Scanner(System.in);
        
        System.out.println("Enter the name of packed file : ");
        FileName = sobj.nextLine();

        //////////////////////////////////////////////////////////
        // Create File object of packed file
        //////////////////////////////////////////////////////////

        fpackobj = new File(FileName);

        // Check whether the packed file exists or not
        if(fpackobj.exists() == false)
        {
            System.out.println("Error : There is no such packed file");
            return;
        }
        
        //////////////////////////////////////////////////////////
        // Open the packed file using FileInputStream
        //////////////////////////////////////////////////////////

        fiobj = new FileInputStream(fpackobj);

        //////////////////////////////////////////////////////////
        // Read header and extract the file information
        //////////////////////////////////////////////////////////

        while((iRet = fiobj.read(bHeader,0,100)) != -1)
        {
            // Convert header bytes into String
            Header = new String(bHeader);

            // Remove extra spaces from trim fuction
            Header = Header.trim();

            // Split header into tokens (FileName and FileSize)
            Tokens = Header.split(" ");

            System.out.println("File name : "+Tokens[0]);
            System.out.println("File size : "+Tokens[1]);
            
            //////////////////////////////////////////////////////////
            // Create  the new file for extracted data
            //////////////////////////////////////////////////////////

            fobj = new File(Tokens[0]);
            fobj.createNewFile();

            // Open output stream for extracted file
            foobj = new FileOutputStream(fobj);

            // Convert file size from String to Integer
            FileSize = Integer.parseInt(Tokens[1]);

            //////////////////////////////////////////////////////////
            // Allocate buffer according to file size
            //////////////////////////////////////////////////////////

            Buffer = new byte[FileSize];

            //////////////////////////////////////////////////////////
            // Read encrypted data from packed file
            //////////////////////////////////////////////////////////

            fiobj.read(Buffer,0,FileSize);

            //////////////////////////////////////////////////////////
            // Decrypted the data using XOR operation
            //////////////////////////////////////////////////////////

            for(i = 0; i < FileSize ; i++)
            {
                Buffer[i] = (byte)(Buffer[i] ^ Key);
            }

            foobj.write(Buffer,0,FileSize);
        }
    }
}
