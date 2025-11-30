class User {
    String username, email;
    int followers;

    void postPhoto(String desc) {
        System.out.println(username + " posted: " + desc);
    }
}