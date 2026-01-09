package com.ironsource.mediationsdk.adquality;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityDeviceIdType;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.ISAdQualitySegment;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.br;
import com.ironsource.de;
import com.ironsource.ee;
import com.ironsource.i1;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.o9;
import com.ironsource.zb;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.text.h;
import kotlin.text.u;
import kotlin.text.x;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class AdQualityBridge {
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getAdQualitySdkVersion() {
            if (isGetVersionMethodExist()) {
                String sDKVersion = IronSourceAdQuality.getSDKVersion();
                r.f(sDKVersion, "getSDKVersion()");
                return sDKVersion;
            }
            return new String();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isGetVersionMethodExist() {
            try {
                if (Class.forName("com.ironsource.adqualitysdk.sdk.IronSourceAdQuality").getDeclaredMethods().length < 10) {
                    return false;
                }
                return true;
            } catch (Throwable th2) {
                o9.d().a(th2);
                logEvent$default(this, 84, null, null, 6, null);
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logEvent(int i10, Integer num, String str) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
            if (num != null) {
                mediationAdditionalData.put("errorCode", num.intValue());
            }
            if (str != null) {
                mediationAdditionalData.put("reason", str);
            }
            br.i().a(new zb(i10, mediationAdditionalData));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void logEvent$default(Companion companion, int i10, Integer num, String str, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                num = null;
            }
            if ((i11 & 4) != 0) {
                str = null;
            }
            companion.logEvent(i10, num, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int versionCompare(String str, String str2) {
            List C0;
            List C02;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                C0 = x.C0(new h("[^0-9.]").c(str, ""), new String[]{"."}, false, 0, 6, null);
                int i10 = 0;
                String[] strArr = (String[]) C0.toArray(new String[0]);
                C02 = x.C0(new h("[^0-9.]").c(str2, ""), new String[]{"."}, false, 0, 6, null);
                String[] strArr2 = (String[]) C02.toArray(new String[0]);
                while (i10 < strArr.length && i10 < strArr2.length && r.b(strArr[i10], strArr2[i10])) {
                    i10++;
                }
                if (i10 < strArr.length && i10 < strArr2.length) {
                    int intValue = Integer.valueOf(strArr[i10]).intValue();
                    Integer valueOf = Integer.valueOf(strArr2[i10]);
                    r.f(valueOf, "valueOf(vals2[i])");
                    return Integer.signum(r.i(intValue, valueOf.intValue()));
                }
                return Integer.signum(strArr.length - strArr2.length);
            }
            return -1;
        }

        public final boolean adQualityAvailable() {
            if (versionCompare(getAdQualitySdkVersion(), "7.9.0") >= 0) {
                return true;
            }
            return false;
        }
    }

    public AdQualityBridge(Context context, String appKey, String str, i1 adQualityDataProvider, int i10) {
        r.g(context, "context");
        r.g(appKey, "appKey");
        r.g(adQualityDataProvider, "adQualityDataProvider");
        ISAdQualityConfig.Builder deviceIdType = new ISAdQualityConfig.Builder().setInitializationSource("LevelPlay").setLogLevel(convertToAdQualityLogLevel(i10)).setAdQualityInitListener(new AdQualityBridge$configBuilder$1()).setCoppa(getCoppaValue()).setDeviceIdType(getDeviceIdType());
        if (!TextUtils.isEmpty(str)) {
            deviceIdType.setUserId(str);
        }
        Companion companion = Companion;
        if (companion.versionCompare(companion.getAdQualitySdkVersion(), "7.14.1") >= 0) {
            JSONObject a10 = adQualityDataProvider.a();
            if (a10.length() > 0) {
                deviceIdType.setMetaData(a10);
            }
        }
        Companion.logEvent$default(companion, 80, null, null, 6, null);
        IronSourceAdQuality.getInstance().initialize(context, appKey, deviceIdType.build());
    }

    public static final boolean adQualityAvailable() {
        return Companion.adQualityAvailable();
    }

    private final ISAdQualityLogLevel convertToAdQualityLogLevel(int i10) {
        if (i10 != 0) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return ISAdQualityLogLevel.INFO;
                }
                return ISAdQualityLogLevel.ERROR;
            }
            return ISAdQualityLogLevel.WARNING;
        }
        return ISAdQualityLogLevel.VERBOSE;
    }

    private static final String getAdQualitySdkVersion() {
        return Companion.getAdQualitySdkVersion();
    }

    private final boolean getCoppaValue() {
        String a10 = de.a().a("is_coppa");
        if (a10 != null && Boolean.parseBoolean(a10)) {
            return true;
        }
        return false;
    }

    private final ISAdQualityDeviceIdType getDeviceIdType() {
        ISAdQualityDeviceIdType iSAdQualityDeviceIdType = ISAdQualityDeviceIdType.GAID;
        if (!TextUtils.isEmpty(de.a().a(ee.N))) {
            return ISAdQualityDeviceIdType.NONE;
        }
        return iSAdQualityDeviceIdType;
    }

    private static final boolean isGetVersionMethodExist() {
        return Companion.isGetVersionMethodExist();
    }

    private static final void logEvent(int i10, Integer num, String str) {
        Companion.logEvent(i10, num, str);
    }

    private static final int versionCompare(String str, String str2) {
        return Companion.versionCompare(str, str2);
    }

    public final void changeUserId(String userId) {
        r.g(userId, "userId");
        IronSourceAdQuality.getInstance().changeUserId(userId);
    }

    public final void setSegment(IronSourceSegment segment) {
        boolean K;
        String t02;
        r.g(segment, "segment");
        ISAdQualitySegment.Builder builder = new ISAdQualitySegment.Builder();
        if (segment.getSegmentName() != null) {
            builder.setSegmentName(segment.getSegmentName());
        }
        if (segment.getAge() > -1) {
            builder.setAge(segment.getAge());
        }
        if (segment.getGender() != null) {
            builder.setGender(segment.getGender());
        }
        if (segment.getLevel() > -1) {
            builder.setLevel(segment.getLevel());
        }
        if (segment.getIsPaying() != null) {
            builder.setIsPaying(segment.getIsPaying().get());
        }
        if (segment.getIapt() > -1.0d) {
            builder.setInAppPurchasesTotal(segment.getIapt());
        }
        if (segment.getUcd() > 0) {
            builder.setUserCreationDate(segment.getUcd());
        }
        Iterator<Pair<String, String>> it2 = segment.getSegmentData().iterator();
        while (it2.hasNext()) {
            Pair<String, String> next = it2.next();
            String key = (String) next.first;
            String str = (String) next.second;
            r.f(key, "key");
            K = u.K(key, "custom_", false, 2, null);
            if (K) {
                t02 = x.t0(key, "custom_");
                builder.setCustomData(t02, str);
            }
        }
        IronSourceAdQuality.getInstance().setSegment(builder.build());
    }
}
