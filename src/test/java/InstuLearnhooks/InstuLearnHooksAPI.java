package InstuLearnhooks;

import config_Requirements.InstuLearnConfigLoader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import utilities.InstuLearnAPI_Utilities.InstuLearnAuthentication;

public class InstuLearnHooksAPI {
    public static RequestSpecification spec;
    static InstuLearnConfigLoader instuLearnConfigLoader = new InstuLearnConfigLoader();

    public static void setUpApi(String userType) {
        String token;
        if (userType.equals("admin")) {
            token = InstuLearnAuthentication.generateToken();
        } else {
            token = instuLearnConfigLoader.getApiConfig("invalidToken");
        }

        spec = new RequestSpecBuilder()
                .setBaseUri(instuLearnConfigLoader.getApiConfig("base_url"))
                .addHeader("Accept", "application/json")
                .addHeader("x-api-key", "1234")
                .addHeader("Authorization", "Bearer " + token)
                .build();
    }
}

