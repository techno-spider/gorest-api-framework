import com.automation.config.ConfigManager;
import com.automation.enums.ConfigKey;

public class ConfigurationTest {
    public static void main(String[] args) {

        System.out.println(ConfigManager.getString(ConfigKey.BASE_URL));
        System.out.println(ConfigManager.getInt(ConfigKey.CONNECTION_TIMEOUT));
    }
}
