import com.example.profiles.*;

public class TryIt {
    public static void main(String[] args) {
        ProfileService svc = new ProfileService();
        UserProfile p = svc.createMinimal("u1", "a@b.com");
        System.out.println("Before: " + p.getEmail());

        UserProfile p3 = svc.createFullProfile("u3", "test@test.com", "555-1234", "Test User", "123 Main St", false, "@testuser", "testuser");
        System.out.println("Profile " + p3.getAddress() + " - " + p3.getTwitter());
    }
}
