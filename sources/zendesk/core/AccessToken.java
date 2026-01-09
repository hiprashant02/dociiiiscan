package zendesk.core;

import md.c;
/* loaded from: classes5.dex */
class AccessToken {
    private String accessToken;
    @c("user_id")
    private String userId;

    AccessToken() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AccessToken accessToken = (AccessToken) obj;
        String str = this.accessToken;
        if (str == null ? accessToken.accessToken != null : !str.equals(accessToken.accessToken)) {
            return false;
        }
        String str2 = this.userId;
        String str3 = accessToken.userId;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getAccessToken() {
        return this.accessToken;
    }

    public String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int i10;
        String str = this.accessToken;
        int i11 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        String str2 = this.userId;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return i12 + i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AccessToken(String str, String str2) {
        this.accessToken = str;
        this.userId = str2;
    }
}
