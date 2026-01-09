package com.box.androidsdk.content.models;

import android.text.TextUtils;
import com.eclipsesource.json.d;
import com.vungle.ads.internal.presenter.i;
import java.util.Date;
import java.util.Locale;
/* loaded from: classes.dex */
public class BoxSharedLink extends BoxJsonObject {
    public static final String FIELD_ACCESS = "access";
    public static final String FIELD_DOWNLOAD_COUNT = "download_count";
    public static final String FIELD_DOWNLOAD_URL = "download_url";
    public static final String FIELD_EFFECTIVE_ACCESS = "effective_access";
    public static final String FIELD_IS_PASSWORD_ENABLED = "is_password_enabled";
    public static final String FIELD_PASSWORD = "password";
    public static final String FIELD_PERMISSIONS = "permissions";
    public static final String FIELD_PREVIEW_COUNT = "preview_count";
    public static final String FIELD_UNSHARED_AT = "unshared_at";
    public static final String FIELD_URL = "url";
    public static final String FIELD_VANITY_URL = "vanity_url";
    private static final long serialVersionUID = -4595593930118314932L;

    /* loaded from: classes.dex */
    public enum Access {
        DEFAULT(null),
        OPEN(i.OPEN),
        COMPANY("company"),
        COLLABORATORS("collaborators");
        
        private final String mValue;

        Access(String str) {
            this.mValue = str;
        }

        public static Access fromString(String str) {
            Access[] values;
            if (!TextUtils.isEmpty(str)) {
                for (Access access : values()) {
                    if (str.equalsIgnoreCase(access.toString())) {
                        return access;
                    }
                }
            }
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "No enum with text %s found", str));
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.mValue;
        }
    }

    /* loaded from: classes.dex */
    public static class Permissions extends BoxJsonObject {
        public static final String FIELD_CAN_DOWNLOAD = "can_download";
        private static final String FIELD_CAN_PREVIEW = "can_preview";

        public Permissions() {
        }

        public Boolean getCanDownload() {
            return getPropertyAsBoolean(FIELD_CAN_DOWNLOAD);
        }

        public Permissions(d dVar) {
            super(dVar);
        }
    }

    public BoxSharedLink() {
    }

    public Access getAccess() {
        return Access.fromString(getPropertyAsString("access"));
    }

    public Long getDownloadCount() {
        return getPropertyAsLong(FIELD_DOWNLOAD_COUNT);
    }

    public String getDownloadURL() {
        return getPropertyAsString(FIELD_DOWNLOAD_URL);
    }

    public Access getEffectiveAccess() {
        return Access.fromString(getPropertyAsString(FIELD_EFFECTIVE_ACCESS));
    }

    public Boolean getIsPasswordEnabled() {
        return getPropertyAsBoolean(FIELD_IS_PASSWORD_ENABLED);
    }

    public String getPassword() {
        return getPropertyAsString("password");
    }

    public Permissions getPermissions() {
        return (Permissions) getPropertyAsJsonObject(BoxJsonObject.getBoxJsonObjectCreator(Permissions.class), "permissions");
    }

    public Long getPreviewCount() {
        return getPropertyAsLong(FIELD_PREVIEW_COUNT);
    }

    public String getURL() {
        return getPropertyAsString("url");
    }

    public Date getUnsharedDate() {
        return getPropertyAsDate(FIELD_UNSHARED_AT);
    }

    public String getVanityURL() {
        return getPropertyAsString(FIELD_VANITY_URL);
    }

    public BoxSharedLink(d dVar) {
        super(dVar);
    }
}
