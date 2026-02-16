package api.payloads;

/* This class follows the encapsulation principle.
   Private variables with Public getters/setters.
*/
public class LoginPayload {
    private String username;
    private String password;

    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}