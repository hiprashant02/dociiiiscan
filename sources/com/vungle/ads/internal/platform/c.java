package com.vungle.ads.internal.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.box.androidsdk.content.models.BoxUser;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.tasks.Task;
import com.vungle.ads.internal.executor.i;
import com.vungle.ads.internal.util.o;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.text.u;
import xj.p;
import xj.q;
/* compiled from: AndroidPlatform.kt */
/* loaded from: classes5.dex */
public final class c implements d {
    public static final a Companion = new a(null);
    private static final String TAG = "AndroidPlatform";
    private com.vungle.ads.internal.model.b advertisingInfo;
    private String appSetId;
    private Integer appSetIdScope;
    private final AudioManager audioManager;
    private final Context context;
    private final boolean isSideLoaded;
    private final PowerManager powerManager;
    private final i uaExecutor;
    private String userAgent;

    /* compiled from: AndroidPlatform.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final String getCarrierName$vungle_ads_release(Context context) {
            r.g(context, "context");
            Object systemService = context.getSystemService(BoxUser.FIELD_PHONE);
            r.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            return ((TelephonyManager) systemService).getNetworkOperatorName();
        }
    }

    public c(Context context, i uaExecutor) {
        r.g(context, "context");
        r.g(uaExecutor, "uaExecutor");
        this.context = context;
        this.uaExecutor = uaExecutor;
        updateAppSetID();
        Object systemService = context.getSystemService("power");
        r.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.powerManager = (PowerManager) systemService;
        Object systemService2 = context.getSystemService("audio");
        r.e(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService2;
    }

    private final com.vungle.ads.internal.model.b getAmazonAdvertisingInfo() {
        com.vungle.ads.internal.model.b bVar = new com.vungle.ads.internal.model.b();
        try {
            ContentResolver contentResolver = this.context.getContentResolver();
            boolean z10 = true;
            if (Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 1) {
                z10 = false;
            }
            bVar.setLimitAdTracking(z10);
            bVar.setAdvertisingId(Settings.Secure.getString(contentResolver, "advertising_id"));
        } catch (Settings.SettingNotFoundException e10) {
            o.Companion.w(TAG, "Error getting Amazon advertising info: Setting not found.", e10);
        } catch (Exception e11) {
            o.Companion.w(TAG, "Error getting Amazon advertising info", e11);
        }
        return bVar;
    }

    private final com.vungle.ads.internal.model.b getGoogleAdvertisingInfo() {
        com.vungle.ads.internal.model.b bVar = new com.vungle.ads.internal.model.b();
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.context);
            r.f(advertisingIdInfo, "getAdvertisingIdInfo(context)");
            bVar.setAdvertisingId(advertisingIdInfo.getId());
            bVar.setLimitAdTracking(advertisingIdInfo.isLimitAdTrackingEnabled());
        } catch (GooglePlayServicesNotAvailableException e10) {
            o.a aVar = o.Companion;
            aVar.e(TAG, "Play services Not available: " + e10.getLocalizedMessage());
        } catch (Exception e11) {
            o.a aVar2 = o.Companion;
            aVar2.e(TAG, "Error getting Google advertising info: " + e11.getLocalizedMessage());
        } catch (NoClassDefFoundError e12) {
            o.a aVar3 = o.Companion;
            aVar3.e(TAG, "Play services Not available: " + e12.getLocalizedMessage());
            bVar.setAdvertisingId(Settings.Secure.getString(this.context.getContentResolver(), "advertising_id"));
        }
        return bVar;
    }

    /* renamed from: getUserAgentLazy$lambda-0 */
    public static final void m64getUserAgentLazy$lambda0(c this$0, androidx.core.util.a consumer) {
        r.g(this$0, "this$0");
        r.g(consumer, "$consumer");
        e.INSTANCE.getUserAgent(this$0.context, consumer);
    }

    private final void updateAppSetID() {
        boolean z10;
        String str = this.appSetId;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return;
        }
        try {
            AppSetIdClient client = AppSet.getClient(this.context);
            r.f(client, "getClient(context)");
            Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
            r.f(appSetIdInfo, "client.appSetIdInfo");
            appSetIdInfo.addOnSuccessListener(new com.vungle.ads.internal.platform.a(this));
        } catch (Exception e10) {
            o.a aVar = o.Companion;
            aVar.e(TAG, "Error getting AppSetID: " + e10.getLocalizedMessage());
        } catch (NoClassDefFoundError e11) {
            o.a aVar2 = o.Companion;
            aVar2.e(TAG, "Required libs to get AppSetID Not available: " + e11.getLocalizedMessage());
        }
    }

    /* renamed from: updateAppSetID$lambda-4 */
    public static final void m65updateAppSetID$lambda4(c this$0, AppSetIdInfo appSetIdInfo) {
        r.g(this$0, "this$0");
        if (appSetIdInfo != null) {
            this$0.appSetId = appSetIdInfo.getId();
            this$0.appSetIdScope = Integer.valueOf(appSetIdInfo.getScope());
        }
    }

    @Override // com.vungle.ads.internal.platform.d
    public com.vungle.ads.internal.model.b getAdvertisingInfo() {
        boolean x10;
        com.vungle.ads.internal.model.b googleAdvertisingInfo;
        boolean z10;
        com.vungle.ads.internal.model.b bVar = this.advertisingInfo;
        if (bVar != null) {
            String advertisingId = bVar.getAdvertisingId();
            if (advertisingId != null && advertisingId.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                return bVar;
            }
        }
        x10 = u.x(Build.MANUFACTURER, "Amazon", true);
        if (x10) {
            googleAdvertisingInfo = getAmazonAdvertisingInfo();
        } else {
            googleAdvertisingInfo = getGoogleAdvertisingInfo();
        }
        this.advertisingInfo = googleAdvertisingInfo;
        return googleAdvertisingInfo;
    }

    @Override // com.vungle.ads.internal.platform.d
    public String getAppSetId() {
        return this.appSetId;
    }

    @Override // com.vungle.ads.internal.platform.d
    public Integer getAppSetIdScope() {
        return this.appSetIdScope;
    }

    @Override // com.vungle.ads.internal.platform.d
    public long getBuildTime() {
        return Build.TIME;
    }

    @Override // com.vungle.ads.internal.platform.d
    public String getCarrierName() {
        String carrierName$vungle_ads_release = Companion.getCarrierName$vungle_ads_release(this.context);
        r.f(carrierName$vungle_ads_release, "getCarrierName(context)");
        return carrierName$vungle_ads_release;
    }

    @Override // com.vungle.ads.internal.platform.d
    public long getLastBootTime() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    @Override // com.vungle.ads.internal.platform.d
    public long getOSInstallationTime() {
        long b10;
        PackageInfo packageInfo;
        PackageManager.PackageInfoFlags of2;
        try {
            p.a aVar = p.f54856b;
            if (Build.VERSION.SDK_INT >= 33) {
                PackageManager packageManager = this.context.getPackageManager();
                of2 = PackageManager.PackageInfoFlags.of(0L);
                packageInfo = packageManager.getPackageInfo("android", of2);
            } else {
                packageInfo = this.context.getPackageManager().getPackageInfo("android", 0);
            }
            b10 = p.b(Long.valueOf(packageInfo.firstInstallTime));
        } catch (Throwable th2) {
            p.a aVar2 = p.f54856b;
            b10 = p.b(q.a(th2));
        }
        Throwable e10 = p.e(b10);
        if (e10 != null) {
            if (e10 instanceof PackageManager.NameNotFoundException) {
                o.a aVar3 = o.Companion;
                aVar3.e(TAG, "Error getting OS installation time: " + ((PackageManager.NameNotFoundException) e10).getLocalizedMessage());
            }
            b10 = -1L;
        }
        return ((Number) b10).longValue();
    }

    @Override // com.vungle.ads.internal.platform.d
    public String getUserAgent() {
        String str = this.userAgent;
        if (str == null) {
            return System.getProperty("http.agent");
        }
        return str;
    }

    @Override // com.vungle.ads.internal.platform.d
    public void getUserAgentLazy(androidx.core.util.a<String> consumer) {
        r.g(consumer, "consumer");
        this.uaExecutor.execute(new b(this, consumer));
    }

    @Override // com.vungle.ads.internal.platform.d
    public float getVolumeLevel() {
        try {
            return this.audioManager.getStreamVolume(3) / this.audioManager.getStreamMaxVolume(3);
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    @Override // com.vungle.ads.internal.platform.d
    public boolean isBatterySaverEnabled() {
        return this.powerManager.isPowerSaveMode();
    }

    @Override // com.vungle.ads.internal.platform.d
    public boolean isSdCardPresent() {
        try {
            return r.b(Environment.getExternalStorageState(), "mounted");
        } catch (Exception e10) {
            o.Companion.e(TAG, "Acquiring external storage state failed", e10);
            return false;
        }
    }

    @Override // com.vungle.ads.internal.platform.d
    public boolean isSideLoaded() {
        return this.isSideLoaded;
    }

    @Override // com.vungle.ads.internal.platform.d
    public boolean isSilentModeEnabled() {
        try {
            if (this.audioManager.getRingerMode() != 0) {
                if (this.audioManager.getRingerMode() != 1) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.vungle.ads.internal.platform.d
    public boolean isSoundEnabled() {
        try {
            if (this.audioManager.getStreamVolume(3) > 0) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public void setUserAgent(String str) {
        this.userAgent = str;
    }
}
