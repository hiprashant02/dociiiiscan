package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;
import jk.p;
import kotlin.jvm.internal.r;
import org.json.JSONObject;
@Keep
/* loaded from: classes4.dex */
public final class TimeoutConfigurations$AdABConfig {
    private JSONObject loadRetryInterval;
    private JSONObject loadTimeout;
    private JSONObject maxLoadRetries;

    public TimeoutConfigurations$AdABConfig() {
        this.loadTimeout = new JSONObject();
        this.loadRetryInterval = new JSONObject();
        this.maxLoadRetries = new JSONObject();
    }

    public final JSONObject getLoadTimeout() {
        return this.loadTimeout;
    }

    public final JSONObject getMaxRetries() {
        return this.maxLoadRetries;
    }

    public final JSONObject getRetryInterval() {
        return this.loadRetryInterval;
    }

    public final boolean isValid() {
        p pVar;
        p pVar2;
        p pVar3;
        Ec.Companion.getClass();
        pVar = Ec.validator;
        if (((Boolean) pVar.invoke(this.loadTimeout, 0)).booleanValue()) {
            pVar2 = Ec.validator;
            if (((Boolean) pVar2.invoke(this.loadRetryInterval, 1)).booleanValue()) {
                pVar3 = Ec.validator;
                if (!((Boolean) pVar3.invoke(this.maxLoadRetries, 1)).booleanValue()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimeoutConfigurations$AdABConfig(JSONObject loadTimeout, JSONObject retryInterval, JSONObject maxRetries) {
        this();
        r.g(loadTimeout, "loadTimeout");
        r.g(retryInterval, "retryInterval");
        r.g(maxRetries, "maxRetries");
        this.loadTimeout = loadTimeout;
        this.loadRetryInterval = retryInterval;
        this.maxLoadRetries = maxRetries;
    }
}
