package service;

import model.User;
import repository.UserRepository;

public class UserService {

    private final UserRepository userRepository = new UserRepository();

    public void createUser(User user) throws Exception {
        System.out.println(">>> CREATE USER SERVICE");
        userRepository.save(user);
    }

    public boolean login(String body) throws Exception {
        User user = parseUserFromJson(body);
        if (user == null) return false;

        User found = userRepository.findByEmail(user.getEmail());
        return found != null &&
               found.getPassword().equals(user.getPassword());
    }

    public User parseUserFromJson(String json) {
        User user = new User();
        user.setNama(getValue(json, "nama"));
        user.setEmail(getValue(json, "email"));
        user.setPassword(getValue(json, "password"));
        return user;
    }

    private String getValue(String json, String key) {
        String pattern = "\"" + key + "\":\"";
        int start = json.indexOf(pattern);
        if (start == -1) return null;
        start += pattern.length();
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }
}
