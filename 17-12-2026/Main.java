//Q4. Application Configuration Management
class AppConfig {

    static String appName;
    static String version;
    static int maxUsers;

    static {
        appName = "MyApplication";
        version = "2.0";
        maxUsers = 100;
    }

    
    static void display() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    
    static void checkVersion(String v) {
        if (version.equals(v)) {
            System.out.println("Version Supported");
        } else {
            System.out.println("Version Not Supported");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        
        AppConfig.display();

        AppConfig.checkVersion("2.0");
        AppConfig.checkVersion("3.0");
    }
}
