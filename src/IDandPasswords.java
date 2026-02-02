import java.util.HashMap;

public class IDandPasswords {

    HashMap<String, String> logininfo = new HashMap<String, String>();

    IDandPasswords(){
        logininfo.put("Hey", "Pizza");
        logininfo.put("Hi", "Ginger");
        logininfo.put("Hello", "password");
    }

    protected HashMap getLoginInfo(){
        return logininfo;
    }
}