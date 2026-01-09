package zendesk.core;

import java.util.Map;
import md.c;
/* loaded from: classes5.dex */
class BlipsRequest {
    @c("appId")
    private String appId;
    private String channel;
    @c("pageView")
    private ApiPageView pageView;
    @c("schemaVersion")
    private String schemaVersion = "1";
    private String timestamp;
    private String url;
    @c("userAction")
    private ApiUserAction userAction;
    @c("userId")
    private Long userId;
    private String uuid;
    private String version;

    /* loaded from: classes5.dex */
    static class ApiPageView {
        @c("navigatorLanguage")
        private String navigatorLanguage;
        @c("pageId")
        private Long pageId;
        @c("pageLocale")
        private String pageLocale;
        @c("pageTitle")
        private String pageTitle;
        private Map<String, Object> value;

        ApiPageView(String str, String str2, Long l10, String str3, Map<String, Object> map) {
            this.navigatorLanguage = str;
            this.pageTitle = str2;
            this.value = map;
            this.pageId = l10;
            this.pageLocale = str3;
        }

        String getNavigatorLanguage() {
            return this.navigatorLanguage;
        }

        Long getPageId() {
            return this.pageId;
        }

        String getPageLocale() {
            return this.pageLocale;
        }

        String getPageTitle() {
            return this.pageTitle;
        }

        Map<String, Object> getValue() {
            return this.value;
        }
    }

    /* loaded from: classes5.dex */
    static class ApiUserAction {
        private String action;
        private String category;
        private String label;
        private Map<String, Object> value;

        ApiUserAction(String str, String str2, String str3, Map<String, Object> map) {
            this.category = str;
            this.action = str2;
            this.label = str3;
            this.value = map;
        }

        String getAction() {
            return this.action;
        }

        String getCategory() {
            return this.category;
        }

        String getLabel() {
            return this.label;
        }

        Map<String, Object> getValue() {
            return this.value;
        }
    }

    private BlipsRequest() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static BlipsRequest buildPageView(String str, String str2, Long l10, String str3, String str4, String str5, String str6, String str7, String str8, Long l11, String str9, Map<String, Object> map) {
        BlipsRequest blipsRequest = new BlipsRequest();
        blipsRequest.uuid = str;
        blipsRequest.timestamp = str2;
        blipsRequest.userId = l10;
        blipsRequest.appId = str3;
        blipsRequest.version = str4;
        blipsRequest.channel = str5;
        blipsRequest.url = str6;
        blipsRequest.pageView = new ApiPageView(str7, str8, l11, str9, map);
        return blipsRequest;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static BlipsRequest buildUserAction(String str, String str2, Long l10, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, Object> map) {
        BlipsRequest blipsRequest = new BlipsRequest();
        blipsRequest.uuid = str;
        blipsRequest.timestamp = str2;
        blipsRequest.userId = l10;
        blipsRequest.appId = str3;
        blipsRequest.version = str4;
        blipsRequest.channel = str5;
        blipsRequest.userAction = new ApiUserAction(str6, str7, str8, map);
        return blipsRequest;
    }

    String getAppId() {
        return this.appId;
    }

    String getChannel() {
        return this.channel;
    }

    ApiPageView getPageView() {
        return this.pageView;
    }

    String getSchemaVersion() {
        return this.schemaVersion;
    }

    String getTimestamp() {
        return this.timestamp;
    }

    String getUrl() {
        return this.url;
    }

    ApiUserAction getUserAction() {
        return this.userAction;
    }

    Long getUserId() {
        return this.userId;
    }

    String getUuid() {
        return this.uuid;
    }

    String getVersion() {
        return this.version;
    }
}
