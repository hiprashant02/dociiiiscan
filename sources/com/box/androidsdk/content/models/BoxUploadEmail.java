package com.box.androidsdk.content.models;

import android.text.TextUtils;
import com.eclipsesource.json.d;
import com.eclipsesource.json.g;
import com.vungle.ads.internal.presenter.i;
import java.util.Locale;
/* loaded from: classes.dex */
public class BoxUploadEmail extends BoxJsonObject {
    public static final String FIELD_ACCESS = "access";
    public static final String FIELD_EMAIL = "email";
    private static final long serialVersionUID = -1707312180661448119L;

    /* loaded from: classes.dex */
    public enum Access {
        OPEN(i.OPEN),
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

    public BoxUploadEmail() {
    }

    public static BoxUploadEmail createFromAccess(Access access) {
        d dVar = new d();
        if (access == null) {
            dVar.x("access", g.f15901c);
        } else {
            dVar.y("access", access.toString());
        }
        return new BoxUploadEmail(dVar);
    }

    public Access getAccess() {
        return Access.fromString(getPropertyAsString("access"));
    }

    public BoxUploadEmail(d dVar) {
        super(dVar);
    }
}
