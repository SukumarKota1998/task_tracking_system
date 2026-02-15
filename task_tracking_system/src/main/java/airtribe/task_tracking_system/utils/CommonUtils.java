package airtribe.task_tracking_system.utils;

import airtribe.task_tracking_system.entity.Users;
import airtribe.task_tracking_system.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Base64;
import java.util.Optional;

public class CommonUtils {

    @Autowired
    private static UsersRepository usersRepository;

    public static Users getLoggedInUserDetails() {
        Optional<Users> usersOptional = usersRepository.findByEmailIdAndActiveTrue(TokenUtils.getEmailIdFromToken());

        if (usersOptional.isPresent()) {
            return usersOptional.get();
        } else {
            throw new RuntimeException("Logged in user details not found.");
        }
    }

    public static String saveFileInLocal(String fileName, String base64Data) throws Exception {
        if (base64Data.contains(",")) {
            base64Data = base64Data.split(",")[1];
        }

        byte[] decodedBytes = Base64.getDecoder().decode(base64Data);

        File file = new File("uploads/" + fileName);
        file.getParentFile().mkdirs();

        FileOutputStream fos = new FileOutputStream(file);
        fos.write(decodedBytes);
        fos.close();
        return "uploads/" + fileName;
    }
}
