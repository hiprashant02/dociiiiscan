package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import com.inmobi.media.A5;
import com.inmobi.media.C2;
import com.inmobi.media.H4;
import kotlin.jvm.internal.r;
import kotlin.text.u;
import org.json.JSONObject;
@Keep
/* loaded from: classes2.dex */
public abstract class Config {
    public static final C2 Companion = new C2();
    @H4
    private String accountId;
    private A5 includeIds = new A5(false, 1, null);
    @H4
    private long lastUpdateTimeStamp;

    public Config(String str) {
        this.accountId = str;
    }

    public static final Config fromJSON(String str, JSONObject jSONObject, String str2, long j10) {
        Companion.getClass();
        return C2.a(str, jSONObject, str2, j10);
    }

    public static final Config newInstance(String str, String str2) {
        Companion.getClass();
        return C2.a(str, str2);
    }

    public boolean equals(Object obj) {
        boolean y10;
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        if (!r.b(config.getType(), getType())) {
            return false;
        }
        String str = this.accountId;
        if (str != null || config.accountId != null) {
            if (str != null) {
                y10 = u.y(str, config.accountId, false, 2, null);
                if (!y10) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final String getAccountId() {
        return this.accountId;
    }

    public final String getAccountId$media_release() {
        return this.accountId;
    }

    public final A5 getIncludeIdParams() {
        return this.includeIds;
    }

    public final long getLastUpdateTimeStamp() {
        return this.lastUpdateTimeStamp;
    }

    public abstract String getType();

    public int hashCode() {
        int hashCode;
        int hashCode2 = getType().hashCode();
        String str = this.accountId;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public abstract boolean isValid();

    public final void setAccountId$media_release(String str) {
        this.accountId = str;
    }

    public final void setLastUpdateTimeStamp(long j10) {
        this.lastUpdateTimeStamp = j10;
    }

    public abstract JSONObject toJson();
}
