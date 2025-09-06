package murach.data;

import murach.business.User;

public class UserDB {
    // Demo: giả lập lưu DB
    public static void insert(User user) {
        System.out.println("[UserDB] saved: " + user.getEmail());
    }
}
