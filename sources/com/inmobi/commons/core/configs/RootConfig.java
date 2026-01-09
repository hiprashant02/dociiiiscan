package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import com.inmobi.media.AbstractC1043q4;
import com.inmobi.media.AbstractC1091tb;
import com.inmobi.media.C1077sb;
import com.inmobi.media.C1105ub;
import com.inmobi.media.C1114v6;
import com.inmobi.media.H4;
import com.inmobi.media.InterfaceC1048q9;
import com.inmobi.media.U5;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.r;
import kotlin.text.u;
import kotlin.text.x;
import org.json.JSONObject;
import xj.e0;
@Keep
/* loaded from: classes2.dex */
public final class RootConfig extends Config {
    public static final long DEFAULT_EXPIRY = 86400;
    public static final String DEFAULT_FALLBACK_URL = "https://config.inmobi.com/config-server/v1/config/secure.cfg";
    public static final int DEFAULT_MAX_RETRIES = 3;
    public static final int DEFAULT_RETRY_INTERVAL = 60;
    public static final String DEFAULT_URL = "";
    public static final int DEFAULT_WAIT_TIME = 3;
    public static final String IP_ADDRESS_TP_SUPPORT_KEY = "ipAddrTPSupport";
    @H4
    private final String TAG;
    private List<ComponentConfig> components;
    @InterfaceC1048q9
    private GDPR gdpr;
    private final List<String> ipAddrTPSupport;
    private int maxRetries;
    private boolean monetizationDisabled;
    private int retryInterval;
    private int waitTime;
    public static final e Companion = new e();
    private static final Object sAcquisitionLock = new Object();

    @Keep
    /* loaded from: classes2.dex */
    public static final class ComponentConfig {
        private String type = "";
        private long expiry = Long.MAX_VALUE;
        private String url = "";
        private String fallbackUrl = RootConfig.DEFAULT_FALLBACK_URL;

        public final long getExpiry() {
            return this.expiry;
        }

        public final String getFallbackUrl() {
            return this.fallbackUrl;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public final boolean isValid() {
            CharSequence U0;
            U0 = x.U0(getType());
            if (U0.toString().length() == 0 || getExpiry() < 0 || getExpiry() > 864000 || AbstractC1043q4.a(this.url)) {
                return false;
            }
            if (r.b("root", getType()) && AbstractC1043q4.a(this.fallbackUrl)) {
                return false;
            }
            return true;
        }
    }

    @Keep
    /* loaded from: classes2.dex */
    public static final class GDPR {
        @InterfaceC1048q9
        private Boolean transmitRequest = Boolean.TRUE;

        public final Boolean getTransmitRequest() {
            return this.transmitRequest;
        }

        public final boolean isValid() {
            if (this.transmitRequest != null) {
                return true;
            }
            return false;
        }
    }

    public RootConfig(String str) {
        super(str);
        List<ComponentConfig> j10;
        List<String> j11;
        this.TAG = "RootConfig";
        this.maxRetries = 3;
        this.retryInterval = 60;
        this.waitTime = 3;
        this.gdpr = new GDPR();
        j10 = yj.r.j();
        this.components = j10;
        j11 = yj.r.j();
        this.ipAddrTPSupport = j11;
    }

    public final long getExpiryForType(String type) {
        r.g(type, "type");
        synchronized (sAcquisitionLock) {
            List<ComponentConfig> list = this.components;
            if (list != null) {
                for (ComponentConfig componentConfig : list) {
                    if (r.b(type, componentConfig.getType())) {
                        return componentConfig.getExpiry();
                    }
                }
            }
            return 86400L;
        }
    }

    public final String getFallbackUrlForRootType() {
        synchronized (sAcquisitionLock) {
            List<ComponentConfig> list = this.components;
            if (list != null) {
                for (ComponentConfig componentConfig : list) {
                    if (r.b("root", componentConfig.getType())) {
                        return componentConfig.getFallbackUrl();
                    }
                }
            }
            return DEFAULT_FALLBACK_URL;
        }
    }

    public final List<String> getIpAddrTPSupport() {
        return this.ipAddrTPSupport;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final int getRetryInterval() {
        return this.retryInterval;
    }

    @Override // com.inmobi.commons.core.configs.Config
    public String getType() {
        return "root";
    }

    public final String getUrlForType(String type) {
        r.g(type, "type");
        synchronized (sAcquisitionLock) {
            List<ComponentConfig> list = this.components;
            if (list != null) {
                for (ComponentConfig componentConfig : list) {
                    if (r.b(type, componentConfig.getType())) {
                        return componentConfig.getUrl();
                    }
                }
            }
            return "";
        }
    }

    public final int getWaitTime() {
        return this.waitTime;
    }

    public final boolean isMonetizationDisabled() {
        return this.monetizationDisabled;
    }

    public final boolean isSameAs(RootConfig config) {
        boolean y10;
        r.g(config, "config");
        if (getAccountId$media_release() != null || config.getAccountId$media_release() != null) {
            if (getAccountId$media_release() != null) {
                y10 = u.y(getAccountId$media_release(), config.getAccountId$media_release(), false, 2, null);
                if (!y10) {
                    return false;
                }
            } else {
                return false;
            }
        }
        if (config.maxRetries != this.maxRetries || config.retryInterval != this.retryInterval || config.waitTime != this.waitTime || config.monetizationDisabled != this.monetizationDisabled) {
            return false;
        }
        return true;
    }

    @Override // com.inmobi.commons.core.configs.Config
    public boolean isValid() {
        e0 e0Var;
        String TAG = this.TAG;
        r.f(TAG, "TAG");
        Objects.toString(this.gdpr);
        if (this.maxRetries < 0 || this.retryInterval < 0 || this.waitTime < 0) {
            return false;
        }
        synchronized (sAcquisitionLock) {
            List<ComponentConfig> list = this.components;
            if (list != null) {
                for (ComponentConfig componentConfig : list) {
                    if (!componentConfig.isValid()) {
                        return false;
                    }
                }
                e0Var = e0.f54843a;
            } else {
                e0Var = null;
            }
            if (e0Var == null) {
                return false;
            }
            e0 e0Var2 = e0.f54843a;
            GDPR gdpr = this.gdpr;
            if (gdpr == null || !gdpr.isValid()) {
                return false;
            }
            return true;
        }
    }

    public final boolean shouldTransmitRequest() {
        Boolean transmitRequest;
        GDPR gdpr = this.gdpr;
        if (gdpr != null && (transmitRequest = gdpr.getTransmitRequest()) != null) {
            return transmitRequest.booleanValue();
        }
        return true;
    }

    @Override // com.inmobi.commons.core.configs.Config
    public JSONObject toJson() {
        Companion.getClass();
        JSONObject a10 = new U5().a(new C1105ub("components", RootConfig.class), (AbstractC1091tb) new C1114v6(new d(), ComponentConfig.class)).a(new C1105ub(IP_ADDRESS_TP_SUPPORT_KEY, RootConfig.class), (AbstractC1091tb) new C1114v6(new C1077sb(), String.class)).a(this);
        if (a10 == null) {
            String TAG = this.TAG;
            r.f(TAG, "TAG");
            return new JSONObject();
        }
        return a10;
    }
}
