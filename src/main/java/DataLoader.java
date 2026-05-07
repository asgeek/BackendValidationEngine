import models.User;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DataLoader {

    public static List<User> loadUsers(String filePath) {
        List<User> users = new ArrayList<User>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line = "";
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String username = parts[1];
                String status = parts[2];
                User u = new User(id, username, status);
                users.add(u);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }
}
