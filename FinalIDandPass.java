import java.util.HashMap;

public class FinalIDandPass {
    private final HashMap<String, String> loginInfo = new HashMap<>();

    FinalIDandPass() {
        loginInfo.put("Nikola P", "admin1");
        loginInfo.put("Ben W", "admin2");
        loginInfo.put("Jasdish S", "admin3");
        loginInfo.put("Prof. Thai", "best comp professor!");//THANKS FOR LETTING US FIX THE BUGS IN OUR CODE!!!
        loginInfo.put("", "");//FOR DEMO PURPOSES/GUEST USER
        
    }

    public HashMap<String, String> getLoginInfo() {
        return new HashMap<>(loginInfo);
    }
}