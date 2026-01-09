package com.bytedance.sdk.openadsdk.api.init;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.WebView;
import androidx.core.content.pm.w;
import com.bytedance.sdk.component.QM.LbE;
import com.bytedance.sdk.component.QM.zJ;
import com.bytedance.sdk.component.adexpress.Ry.tU.KN;
import com.bytedance.sdk.component.jC.BOt;
import com.bytedance.sdk.component.jC.QM;
import com.bytedance.sdk.component.jC.QlQ;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.tU;
import com.bytedance.sdk.component.utils.tU;
import com.bytedance.sdk.component.utils.vv;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.VgX;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.jC.AC;
import com.bytedance.sdk.openadsdk.core.kj;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.core.yN;
import com.bytedance.sdk.openadsdk.kp.Ry;
import com.bytedance.sdk.openadsdk.pIU.tU.ISU;
import com.bytedance.sdk.openadsdk.ri.Ry;
import com.bytedance.sdk.openadsdk.utils.ACI;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import d4.a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import v3.c;
/* loaded from: classes.dex */
public class PAGSdk {
    public static final int INIT_LOCAL_FAIL_CODE = 4000;
    private static long Ry;

    /* loaded from: classes.dex */
    public interface PAGInitCallback {
        void fail(int i10, String str);

        void success();
    }

    static {
        try {
            tU.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.1
                @Override // com.bytedance.sdk.component.tU.Ry
                public ExecutorService getExecutorService() {
                    return qi.LbE();
                }
            });
            qi.Ry(new jC("tt_init_memory_data") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGInitHelper.initAPM();
                    PAGInitHelper.initMemoryData();
                }
            });
            fzd.Ry(System.currentTimeMillis());
            fzd.tU();
            LbE.setWebViewProvider(new LbE.zJ() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.3
                @Override // com.bytedance.sdk.component.QM.LbE.zJ
                public WebView createWebView(Context context, AttributeSet attributeSet, int i10) {
                    if (!(context instanceof MutableContextWrapper)) {
                        context = context.getApplicationContext();
                    }
                    try {
                        if (i10 == 0) {
                            return new zJ(context, attributeSet);
                        }
                        return new zJ(context, attributeSet, i10);
                    } catch (Exception unused) {
                        if (i10 == 0) {
                            return new zJ(context, attributeSet);
                        }
                        return new zJ(context, attributeSet, i10);
                    }
                }
            });
        } catch (Throwable th2) {
            Log.i("TTAD.PAGSdk", th2.getMessage());
        }
        Ry = 0L;
    }

    private static void KN(final Context context, final InitConfig initConfig) {
        SystemClock.elapsedRealtime();
        qi.Ry(new jC("init_sync") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9
            @Override // java.lang.Runnable
            public void run() {
                fzd.Ry(initConfig.getData());
                Ry.Ry(context, initConfig.getAppId());
                Ry.Ry();
                com.bytedance.sdk.openadsdk.pjf.zJ.Ry();
                com.bytedance.sdk.openadsdk.pjf.zJ.tU();
                new com.bytedance.sdk.openadsdk.utils.fzd();
                KN.Ry(ACI.Ry() * 10);
                com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry(context, initConfig.isSupportMultiProcess());
                kj.Ry().tU();
                com.bytedance.sdk.openadsdk.core.QM.zJ.Ry();
                com.bytedance.sdk.openadsdk.kp.Ry.Ry(new Ry.InterfaceC0256Ry() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9.1
                    public void onGdprChanged(int i10) {
                        PAGConfig.setGDPRConsent(i10);
                    }
                });
                pjf.LbE = pjf.zJ(context);
                ISU.tU();
                a.e(FtF.LbE().WI());
                a.d(CacheDirFactory.getICacheDir(0));
                com.bytedance.sdk.openadsdk.core.settings.KN LbE = FtF.LbE();
                if (!LbE.FQj()) {
                    synchronized (LbE) {
                        if (!LbE.FQj()) {
                            LbE.tU();
                            LbE.iy();
                        }
                    }
                }
                DeviceUtils.BOt();
                PAGInitHelper.maybeAsyncInitTask(context);
                PAGSdk.getBiddingToken();
                com.bytedance.sdk.component.jC.KN.Ry(true);
                com.bytedance.sdk.component.jC.KN.Ry(new com.bytedance.sdk.openadsdk.fzd.tU.Ry());
                DeviceUtils.Ry(context);
                DeviceUtils.BOt(context);
                DeviceUtils.jOT(context);
                com.bytedance.sdk.openadsdk.fzd.Ry.Ry();
                com.bytedance.sdk.openadsdk.core.settings.LbE.Ry();
                com.bytedance.sdk.openadsdk.fzd.zJ.LbE();
                xD.yN(context);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry();
                PAGSdk.zJ();
                com.bytedance.sdk.openadsdk.core.QM.zJ.tU();
                com.bytedance.sdk.openadsdk.core.LbE.Ry.Ry().tU();
                com.bytedance.sdk.component.jC.zJ.zJ.Ry(fzd.tU());
                com.bytedance.sdk.component.utils.tU.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9.2
                    @Override // com.bytedance.sdk.component.utils.tU.Ry
                    public ExecutorService getAsyncStartActivityThreadPool() {
                        return qi.jC();
                    }

                    @Override // com.bytedance.sdk.component.utils.tU.Ry
                    public boolean isEnableAsyncStartActivity() {
                        if (com.bytedance.sdk.openadsdk.ri.Ry.Ry("start_activity_async", 0) != 1) {
                            return false;
                        }
                        return true;
                    }
                });
            }
        });
    }

    private static void LbE(Context context, InitConfig initConfig) {
        if (!TextUtils.isEmpty(initConfig.getPackageName())) {
            vv.Ry(initConfig.getPackageName());
            com.bytedance.adsdk.ugeno.ISU.LbE.Ry(initConfig.getPackageName());
        } else {
            vv.Ry((String) null);
            com.bytedance.adsdk.ugeno.ISU.LbE.Ry((String) null);
        }
        FtF.tU(context);
        if (initConfig.isSupportMultiProcess()) {
            com.bytedance.sdk.openadsdk.multipro.tU.Ry();
        } else {
            com.bytedance.sdk.openadsdk.multipro.tU.tU();
        }
        AC.Ry();
        com.bytedance.sdk.openadsdk.core.jOT.tU.Ry(context);
    }

    private static void QlQ(Context context, InitConfig initConfig) {
        if (!com.bytedance.sdk.openadsdk.core.settings.AC.Ry()) {
            return;
        }
        com.bytedance.sdk.component.jC.KN.zJ(-1);
        QlQ.Ry(new BOt() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7
            @Override // com.bytedance.sdk.component.jC.BOt
            public QM createThreadFactory(int i10, String str) {
                return new QM(i10, str) { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7.1
                    @Override // com.bytedance.sdk.component.jC.QM, java.util.concurrent.ThreadFactory
                    public Thread newThread(Runnable runnable) {
                        int sI = pjf.vIB().sI();
                        if (sI >= -524288 && sI < 0) {
                            Thread thread = new Thread(this.Ry, runnable, this.tU, sI);
                            if (thread.isDaemon()) {
                                thread.setDaemon(false);
                            }
                            int i11 = this.zJ;
                            if (i11 > 10 || i11 <= 0) {
                                this.zJ = 5;
                            }
                            thread.setPriority(this.zJ);
                            return thread;
                        }
                        return super.newThread(runnable);
                    }
                };
            }
        });
        com.bytedance.sdk.openadsdk.multipro.zJ.Ry(context);
        com.bytedance.sdk.component.ISU.zJ.Ry.Ry(new com.bytedance.sdk.component.ISU.zJ.zJ() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8
            @Override // com.bytedance.sdk.component.ISU.zJ.zJ
            public ExecutorService getThreadPool() {
                return qi.LbE();
            }
        });
        com.bytedance.sdk.openadsdk.ISU.tU.zJ();
        fzd.tU.set(true);
        try {
            com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().Ry(new com.bytedance.sdk.openadsdk.QM.Ry());
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.PAGSdk", e10.getMessage());
        }
        zJ(initConfig);
        zJ(context, initConfig);
        c.f(context, null);
        c.e(2);
        c.h(initConfig.isSupportMultiProcess());
        c.g(com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().QlQ());
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback == null || fzd.LbE() != 0) {
            return;
        }
        PAGInitHelper.CALLBACK_LIST.add(pAGInitCallback);
    }

    public static void closeMultiWebViewFileLock() {
        com.bytedance.sdk.openadsdk.multipro.zJ.Ry();
    }

    public static String getApplicationName(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static String getBiddingToken(Context context, String str) {
        if (com.bytedance.sdk.openadsdk.common.QlQ.Ry()) {
            return null;
        }
        FtF.tU(context);
        return getBiddingToken(str);
    }

    public static String getSDKVersion() {
        if (VgX.Ry() != null) {
            return VgX.Ry().LbE();
        }
        return "";
    }

    public static void init(final Context context, final PAGConfig pAGConfig, final PAGInitCallback pAGInitCallback) {
        fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.13
            @Override // java.lang.Runnable
            public void run() {
                PAGSdk.tU(context, pAGConfig, pAGInitCallback);
            }
        });
        fzd.jC();
    }

    public static boolean isInitSuccess() {
        if (fzd.LbE() == 1) {
            return true;
        }
        return false;
    }

    public static boolean onlyVerityPlayable(String str, int i10, String str2, String str3, String str4) {
        if (VgX.Ry() != null) {
            return VgX.Ry().Ry(str, i10, str2, str3, str4);
        }
        return false;
    }

    public static void setAabPackageName(String str) {
        if (!TextUtils.isEmpty(str)) {
            vv.Ry(str);
            com.bytedance.adsdk.ugeno.ISU.LbE.Ry(str);
        }
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && FtF.LbE().ACI() && isInitSuccess()) {
            com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry(jSONObject);
        }
    }

    private static void setSdkDisable(boolean z10) {
        com.bytedance.sdk.openadsdk.common.QlQ.Ry(z10);
    }

    private static void zJ(Context context, InitConfig initConfig) {
        fzd.Ry = true;
        VgX.Ry().Ry(initConfig.getAppId()).tU(initConfig.getCoppa()).zJ(initConfig.getGdpr()).LbE(initConfig.getCcpa()).KN(initConfig.getAppIconId()).Ry(initConfig.getTitleBarTheme());
        com.bytedance.sdk.openadsdk.core.QM.pIU();
        if (initConfig instanceof PAGConfig) {
            VgX.Ry().QlQ(((PAGConfig) initConfig).getDebugLog() ? 1 : 0);
        }
        try {
            if (tU(initConfig)) {
                VgX.Ry().Ry();
                com.bytedance.sdk.openadsdk.utils.pjf.Ry();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.utils.ISU.Ry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(final Context context, final InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        Context applicationContext;
        Ry = SystemClock.elapsedRealtime();
        FtF.tU(context);
        if (pAGInitCallback != null) {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                if (!list.contains(pAGInitCallback)) {
                    list.add(pAGInitCallback);
                    if (fzd.LbE() == 3) {
                        return;
                    }
                }
            }
        }
        if (com.bytedance.sdk.openadsdk.common.QlQ.Ry()) {
            tU(-1, "DisableSDK is called, interrupt initialization");
        } else if (isInitSuccess()) {
            LbE();
        } else {
            fzd.Ry(3);
            if (context == null) {
                tU(4000, "Context is null, please check. ");
                return;
            }
            if (!(context instanceof Application) && (applicationContext = context.getApplicationContext()) != null) {
                context = applicationContext;
            }
            if (initConfig == null) {
                tU(4000, "PAGConfig is null, please check.");
                return;
            }
            LbE(context, initConfig);
            ApmHelper.initApm(context, initConfig);
            try {
                com.bytedance.sdk.openadsdk.core.QM.Ry(new yN() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.4
                    @Override // com.bytedance.sdk.openadsdk.core.yN
                    public void fail(int i10, String str) {
                        PAGSdk.tU(i10, str);
                    }

                    public void success() {
                        PAGSdk.LbE();
                    }
                });
                try {
                    vv.Ry(FtF.Ry(), "tt_ad_logo_txt");
                    if (vv.LbE(context, "tt_ad_logo") == 0) {
                        Ry(initConfig, pAGInitCallback);
                    } else if (isInitSuccess()) {
                        if (pAGInitCallback != null) {
                            LbE();
                        }
                    } else {
                        final com.bytedance.sdk.openadsdk.QlQ.Ry ry = new com.bytedance.sdk.openadsdk.QlQ.Ry();
                        SDKTypeConfig.setSdkTypeFactory(new ISDKTypeFactory() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.5
                            @Override // com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory
                            public IADTypeLoaderFactory createADTypeLoaderFactory(String str) {
                                return com.bytedance.sdk.openadsdk.QlQ.Ry.this;
                            }
                        });
                        if (!initConfig.isSupportMultiProcess()) {
                            tU(context, initConfig);
                            return;
                        }
                        com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry().Ry(new com.bytedance.sdk.openadsdk.multipro.aidl.tU() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6
                            @Override // com.bytedance.sdk.openadsdk.multipro.aidl.tU
                            public void onServiceConnected() {
                                fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                        PAGSdk.tU(context, initConfig);
                                    }
                                });
                            }
                        });
                        com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry().zJ();
                    }
                } catch (Throwable unused) {
                    Ry(initConfig, pAGInitCallback);
                }
            } catch (Throwable unused2) {
                tU(4000, "Internal Error, setting exception. ");
            }
        }
    }

    public static void getBiddingToken(final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.common.QlQ.Ry()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            qi.QlQ(new jC("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.14
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
                }
            });
        }
    }

    private static void Ry(InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        fzd.Ry(2);
        if (pAGInitCallback != null) {
            if (initConfig instanceof PAGConfig) {
                tU(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
            } else {
                tU(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
            }
        }
    }

    public static void getBiddingToken(final String str, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.common.QlQ.Ry()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            qi.QlQ(new jC("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.15
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(str));
                }
            });
        }
    }

    private static void Ry(final Context context, final boolean z10, final InitConfig initConfig, final long j10, final long j11) {
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry();
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("pangle_sdk_init", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.10
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean zJ = com.bytedance.sdk.openadsdk.core.QM.tU().zJ();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j10);
                    jSONObject.put("sdk_init_time", j11);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", initConfig.isSupportMultiProcess());
                    jSONObject.put("is_debug", PAGSdk.tU(initConfig));
                    jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                    jSONObject.put("is_activate_init", zJ);
                    jSONObject.put("minSdkVersion", xD.jOT(context));
                    jSONObject.put("targetSdkVersion", xD.BOt(context));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", z10);
                    com.bytedance.sdk.openadsdk.core.QM.tU().tU(false);
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.Ry("TTAD.PAGSdk", "run: ", e10);
                }
                return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("pangle_sdk_init").tU(jSONObject.toString());
            }
        });
    }

    public static String getBiddingToken(String str) {
        if (com.bytedance.sdk.openadsdk.common.QlQ.Ry()) {
            return null;
        }
        return (FtF.Ry() == null || VgX.Ry() == null) ? "" : VgX.Ry().zJ(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void LbE() {
        fzd.Ry(1);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                Iterator<PAGInitCallback> it2 = list.iterator();
                while (it2.hasNext()) {
                    PAGInitCallback next = it2.next();
                    if (next != null) {
                        it2.remove();
                        next.success();
                    }
                }
            }
            com.bytedance.sdk.openadsdk.pjf.zJ.tU(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.11
                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                    ry.tU(b9.a.f23505f);
                    return ry;
                }
            });
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.tU(th2.getMessage());
        }
    }

    public static String getBiddingToken(Context context) {
        if (com.bytedance.sdk.openadsdk.common.QlQ.Ry()) {
            return null;
        }
        FtF.tU(context);
        return getBiddingToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zJ() {
        ShortcutManager a10;
        boolean isRequestPinShortcutSupported;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Context Ry2 = FtF.Ry();
                if (Ry2 == null || (a10 = w.a(Ry2.getSystemService(ShortcutManager.class))) == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.QM tU = com.bytedance.sdk.openadsdk.core.QM.tU();
                isRequestPinShortcutSupported = a10.isRequestPinShortcutSupported();
                tU.Ry(isRequestPinShortcutSupported);
            } catch (Throwable unused) {
            }
        }
    }

    public static String getBiddingToken() {
        if (com.bytedance.sdk.openadsdk.common.QlQ.Ry()) {
            return null;
        }
        return (FtF.Ry() == null || VgX.Ry() == null) ? "" : VgX.Ry().QlQ();
    }

    private static void zJ(InitConfig initConfig) {
        if (!TextUtils.isEmpty(initConfig.getData())) {
            com.bytedance.sdk.openadsdk.core.QM.tU().zJ(initConfig.getData());
        }
        com.bytedance.sdk.openadsdk.core.QM.tU().zJ(tU(initConfig));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(Context context, InitConfig initConfig) {
        long elapsedRealtime;
        try {
        } catch (Throwable th2) {
            th2.getMessage();
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.PAGSdk", th2.getMessage());
            tU(4000, th2.getMessage());
            elapsedRealtime = SystemClock.elapsedRealtime() - Ry;
        }
        if (isInitSuccess()) {
            LbE();
            return;
        }
        QlQ(context, initConfig);
        pjf.vIB().eJ();
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - Ry;
        LbE();
        KN(context, initConfig);
        elapsedRealtime = elapsedRealtime2;
        Ry(context, isInitSuccess(), initConfig, SystemClock.elapsedRealtime() - Ry, elapsedRealtime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean tU(InitConfig initConfig) {
        return ((PAGConfig) initConfig).getDebugLog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(int i10, String str) {
        fzd.Ry(2);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                Iterator<PAGInitCallback> it2 = list.iterator();
                while (it2.hasNext()) {
                    PAGInitCallback next = it2.next();
                    if (next != null) {
                        it2.remove();
                        next.fail(i10, str);
                    }
                }
                com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.12
                    @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                    public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                        com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                        ry.tU(b9.a.f23505f);
                        return ry;
                    }
                });
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.tU(th2.getMessage());
        }
    }
}
