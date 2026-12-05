
import com.khasim.smartsecurecloudvault.service.DuplicateService;
import com.khasim.smartsecurecloudvault.service.EncryptionService;
import com.khasim.smartsecurecloudvault.service.HashService;

public class Main {

    /**
     * @param args
     */
    public static void main(String[] args) {

        try {

            System.out.println("Uploading file...");

            EncryptionService encryptionService = new EncryptionService();
			encryptionService.encryptFile("sample.txt", "encrypted_file.txt");

            System.out.println("File encrypted successfully 🔒");

            System.out.println("Downloading file...");

            EncryptionService encryptionService2 = new EncryptionService();
			encryptionService2.decryptFile("encrypted_file.txt", "restored_file.txt");

            System.out.println("File restored successfully 🔓");

            // Generate SHA-256 hash
            String hash = null;
			try {
				hash = HashService.generateHash("sample.txt");
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

            System.out.println("\nSHA-256 Hash:");
            System.out.println(hash);

            // Check for duplicate
            try {
				try {
					try {
						if (DuplicateService.isDuplicate(hash)) {
						    
						    System.out.println("\n❌ Duplicate file detected!");
						    System.out.println("File already exists in the vault.");
						    
						} else {
						    
						    System.out.println("\n✅ New file detected.");
						    System.out.println("Encrypting and storing securely...");
						    
						}
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

        } catch (Exception e) {

            System.out.println("Something went wrong");
            e.printStackTrace();

        }
    }
}