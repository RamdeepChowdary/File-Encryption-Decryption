    package fileencryptiondecryption;
    
    import java.io.File;
	import java.io.FileNotFoundException;
	import java.io.FileWriter;
	import java.io.IOException;
	import java.util.Scanner;
	

    public class fileencryptiondecryption {
	    private static final int SHIFT = 3; 

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.println("Choose an option:");
	        System.out.println("1. Encrypt a file");
	        System.out.println("2. Decrypt a file");
	        int option = scanner.nextInt();
	        scanner.nextLine(); // Consume newline left-over

	        System.out.print("Enter the file name or path: ");
	        String fileName = scanner.nextLine();

	        if (option == 1) {
	            encryptFile(fileName);
	        } else if (option == 2) {
	            decryptFile(fileName);
	        } else {
	            System.out.println("Invalid option.");
	        }

	        scanner.close();
	    }

	    private static void encryptFile(String fileName) {
	        try (Scanner scanner = new Scanner(new File(fileName))) {
	            StringBuilder encryptedContent = new StringBuilder();
	            while (scanner.hasNextLine()) {
	                String line = scanner.nextLine();
	                encryptedContent.append(encrypt(line)).append("\n");
	            }

	            String encryptedFileName = "encrypted_" + fileName;
	            try (FileWriter writer = new FileWriter(encryptedFileName)) {
	                writer.write(encryptedContent.toString());
	                System.out.println("File encrypted successfully. Encrypted file saved as " + encryptedFileName);
	            }
	        } catch (FileNotFoundException e) {
	            System.out.println("File not found.");
	        } catch (IOException e) {
	            System.out.println("Error writing to file.");
	        }
	    }

	    private static void decryptFile(String fileName) {
	        try (Scanner scanner = new Scanner(new File(fileName))) {
	            StringBuilder decryptedContent = new StringBuilder();
	            while (scanner.hasNextLine()) {
	                String line = scanner.nextLine();
	                decryptedContent.append(decrypt(line)).append("\n");
	            }

	            String decryptedFileName = "decrypted_" + fileName;
	            try (FileWriter writer = new FileWriter(decryptedFileName)) {
	                writer.write(decryptedContent.toString());
	                System.out.println("File decrypted successfully. Decrypted file saved as " + decryptedFileName);
	            }
	        } catch (FileNotFoundException e) {
	            System.out.println("File not found.");
	        } catch (IOException e) {
	            System.out.println("Error writing to file.");
	        }
	    }

	   
	   private static String encrypt(String content) {
	        StringBuilder encryptedContent = new StringBuilder();
	        for (char c : content.toCharArray()) {
	            if (Character.isLetter(c)) {
	                char base = Character.isUpperCase(c) ? 'A' : 'a';
	                encryptedContent.append((char) ((c - base + SHIFT) % 26 + base));
	            } else {
	                encryptedContent.append(c);
	            }
	        }
	        return encryptedContent.toString();
	    }

	    private static String decrypt(String content) {
	        StringBuilder decryptedContent = new StringBuilder();
	        for (char c : content.toCharArray()) {
	            if (Character.isLetter(c)) {
	                char base = Character.isUpperCase(c) ? 'A' : 'a';
	                decryptedContent.append((char) ((c - base - SHIFT + 26) % 26 + base));
	            } else {
	                decryptedContent.append(c);
	            }
	        }
	        return decryptedContent.toString();
	    }
	}
