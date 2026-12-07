public class ConvertSecretCode {
    public static void main(String[] args) {
        String message="Hello";
        String encrypted="";
        // Encrypt the message
        for(int i=0;i<message.length();i++){
        char ch = message.charAt(i);

        ch = (char)(ch + 3);

        encrypted = encrypted + ch;
    }

    System.out.println("Original Message: " + message);

    System.out.println("Encrypted Message: " + encrypted);

    // Decryption
    String decrypted = "";

    for (int i = 0; i < encrypted.length(); i++) {

        char ch = encrypted.charAt(i);

        ch = (char)(ch - 3);

        decrypted = decrypted + ch;
    }

    System.out.println("Decrypted Message: " + decrypted);
}

}    