package client.Config;

import java.util.Map;

public final class ApiConfig {
    public static final String BASEURL = "http://api.mathjs.org";
    public static final String ENDPOINT = "/v4";
    public static final Map<String, String> HEADERS = Map.of(
        "Content-Type", "application/json",
        "User-Agent", "Learning Automation"
                );
}
