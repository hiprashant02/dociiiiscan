package com.ironsource.mediationsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.b8;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.h7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.o9;
import com.ironsource.pj;
import com.ironsource.zb;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public static final String f25738a = "BANNER";

    /* renamed from: b  reason: collision with root package name */
    public static final String f25739b = "LARGE";

    /* renamed from: c  reason: collision with root package name */
    public static final String f25740c = "RECTANGLE";

    /* renamed from: d  reason: collision with root package name */
    public static final String f25741d = "LEADERBOARD";

    /* renamed from: e  reason: collision with root package name */
    public static final String f25742e = "SMART";

    /* renamed from: f  reason: collision with root package name */
    public static final String f25743f = "CUSTOM";

    /* renamed from: g  reason: collision with root package name */
    public static final String f25744g = "MEDIUM_RECTANGLE";

    /* renamed from: h  reason: collision with root package name */
    public static final String f25745h = "bannerAdSize";

    /* renamed from: i  reason: collision with root package name */
    public static final int f25746i = 0;

    /* renamed from: j  reason: collision with root package name */
    public static final int f25747j = 1;

    /* renamed from: k  reason: collision with root package name */
    public static final int f25748k = 2;

    /* renamed from: l  reason: collision with root package name */
    public static final int f25749l = 3;

    /* renamed from: m  reason: collision with root package name */
    public static final int f25750m = 4;

    /* renamed from: n  reason: collision with root package name */
    public static final int f25751n = 5;

    /* renamed from: o  reason: collision with root package name */
    public static final int f25752o = 6;

    /* renamed from: p  reason: collision with root package name */
    public static final int f25753p = -1;

    /* renamed from: q  reason: collision with root package name */
    public static final String f25754q = "Adaptive=true";

    /* loaded from: classes4.dex */
    interface a {
        void a(Map<String, Object> map, List<String> list, StringBuilder sb2);
    }

    /* loaded from: classes4.dex */
    interface b {
        void a();

        void a(String str);
    }

    public static int a(int i10) {
        int i11 = -1;
        for (AbstractAdapter abstractAdapter : c.b().a().values()) {
            try {
                int adaptiveHeight = abstractAdapter.getAdaptiveHeight(i10);
                if (adaptiveHeight > i11) {
                    i11 = adaptiveHeight;
                }
            } catch (Throwable th2) {
                o9.d().a(th2);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("exception while calling getAdaptiveHeight for adapter - " + abstractAdapter.getProviderName());
            }
        }
        a(i10, i11);
        IronLog ironLog2 = IronLog.API;
        ironLog2.verbose("maximal height - " + i11 + " for width - " + i10);
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(IronSourceBannerLayout ironSourceBannerLayout) {
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long a(long j10, long j11) {
        return j11 - (new Date().getTime() - j10);
    }

    public static int b(int i10) {
        if (p.m().O()) {
            return a(i10);
        }
        IronLog.API.error("The mediation must be successfully initiated before calling this API");
        return -1;
    }

    public static ISBannerSize a() {
        return new ISBannerSize(f25741d, 728, 90);
    }

    public static ISBannerSize b() {
        if (AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext())) {
            a(f25742e, 728, 90);
        }
        return a(f25742e, (int) Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
    }

    public static ISBannerSize a(String str, int i10, int i11) {
        return new ISBannerSize(str, i10, i11);
    }

    public static void b(IronSourceBannerLayout ironSourceBannerLayout) {
        ISBannerSize size;
        if (ironSourceBannerLayout == null || (size = ironSourceBannerLayout.getSize()) == null || !size.isSmart()) {
            return;
        }
        ISBannerSize b10 = b();
        b10.setContainerParams(size.containerParams);
        b10.setAdaptive(size.isAdaptive());
        ironSourceBannerLayout.setBannerSize(b10);
    }

    public static String a(ISBannerSize iSBannerSize) {
        return "Adaptive=true, size: " + iSBannerSize.containerParams.getWidth() + "x" + iSBannerSize.containerParams.getHeight() + "; fallback: " + iSBannerSize.getDescription() + ", size: " + iSBannerSize.getWidth() + "x" + iSBannerSize.getHeight() + AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER;
    }

    private static void a(int i10, int i11) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
            if (i11 == -1) {
                jSONObject.put("errorCode", 2);
                jSONObject.put("reason", "No networks found supporting adaptive banners");
            } else {
                jSONObject.put(IronSourceConstants.EVENTS_EXT1, "w:" + i10 + ",h:" + i11);
            }
            pj.i().a(new zb(IronSourceConstants.BN_GET_MAXIMAL_ADAPTIVE_HEIGHT, jSONObject));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public static void a(IronSourceBannerLayout ironSourceBannerLayout) {
        if (ironSourceBannerLayout != null) {
            ironSourceBannerLayout.a();
        }
    }

    private static void a(IronSourceBannerLayout ironSourceBannerLayout, View view, Context context, ISBannerSize iSBannerSize) {
        int dpToPixels = AdapterUtils.dpToPixels(context, iSBannerSize.containerParams.getWidth());
        int dpToPixels2 = AdapterUtils.dpToPixels(context, iSBannerSize.containerParams.getHeight());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dpToPixels, dpToPixels2);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setGravity(17);
        relativeLayout.addView(view, 0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ironSourceBannerLayout.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(dpToPixels, dpToPixels2);
        }
        layoutParams2.height = dpToPixels2;
        layoutParams2.width = dpToPixels;
        layoutParams2.gravity = 17;
        ironSourceBannerLayout.setLayoutParams(layoutParams2);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("containerParams height - " + iSBannerSize.containerParams.getHeight() + " width - " + iSBannerSize.containerParams.getWidth());
        ironSourceBannerLayout.addView(relativeLayout, 0, layoutParams2);
    }

    public static void a(IronSourceBannerLayout ironSourceBannerLayout, View view, FrameLayout.LayoutParams layoutParams) {
        a(ironSourceBannerLayout, view, layoutParams, (b8) null);
    }

    public static void a(IronSourceBannerLayout ironSourceBannerLayout, View view, FrameLayout.LayoutParams layoutParams, b8 b8Var) {
        if (ironSourceBannerLayout == null || view == null || layoutParams == null) {
            return;
        }
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a0(ironSourceBannerLayout, view, ironSourceBannerLayout.getSize(), applicationContext, layoutParams, b8Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(IronSourceBannerLayout ironSourceBannerLayout, View view, ISBannerSize iSBannerSize, Context context, FrameLayout.LayoutParams layoutParams, b8 b8Var) {
        try {
            ironSourceBannerLayout.removeAllViews();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            if (iSBannerSize != null) {
                if (iSBannerSize.isAdaptive()) {
                    a(ironSourceBannerLayout, view, context, iSBannerSize);
                } else {
                    ironSourceBannerLayout.addView(view, 0, layoutParams);
                }
            }
            if (b8Var != null) {
                b8Var.a();
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Error while binding a banner - " + Log.getStackTraceString(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(IronSourceBannerLayout ironSourceBannerLayout, h7 h7Var, b bVar) {
        String str;
        if (c(ironSourceBannerLayout)) {
            str = null;
        } else {
            Object[] objArr = new Object[1];
            objArr[0] = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
            str = String.format("can't load banner - %s", objArr);
        }
        if (h7Var == null || TextUtils.isEmpty(h7Var.getPlacementName())) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = h7Var == null ? "placement is null" : "placement name is empty";
            str = String.format("can't load banner - %s", objArr2);
        }
        if (TextUtils.isEmpty(str)) {
            bVar.a();
            return;
        }
        IronLog.INTERNAL.error(str);
        bVar.a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(IronSourceBannerLayout ironSourceBannerLayout, b bVar) {
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            bVar.a();
            return;
        }
        Object[] objArr = new Object[1];
        objArr[0] = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
        bVar.a(String.format("can't destroy banner - %s", objArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad A[Catch: Exception -> 0x00d7, TryCatch #0 {Exception -> 0x00d7, blocks: (B:4:0x0004, B:5:0x0011, B:35:0x0062, B:42:0x00a7, B:44:0x00ad, B:46:0x00b7, B:47:0x00d3, B:36:0x008c, B:41:0x00a4, B:37:0x0091, B:38:0x0096, B:39:0x009b, B:40:0x00a0, B:7:0x0015, B:10:0x001f, B:13:0x0029, B:16:0x0033, B:19:0x003d, B:22:0x0047), top: B:52:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(java.util.Map<java.lang.String, java.lang.Object> r8, com.ironsource.mediationsdk.ISBannerSize r9) {
        /*
            java.lang.String r0 = "ext1"
            if (r9 == 0) goto Le8
            java.lang.String r1 = r9.getDescription()     // Catch: java.lang.Exception -> Ld7
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Ld7
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            switch(r2) {
                case -387072689: goto L47;
                case 72205083: goto L3d;
                case 79011241: goto L33;
                case 446888797: goto L29;
                case 1951953708: goto L1f;
                case 1999208305: goto L15;
                default: goto L14;
            }     // Catch: java.lang.Exception -> Ld7
        L14:
            goto L51
        L15:
            java.lang.String r2 = "CUSTOM"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> Ld7
            if (r1 == 0) goto L51
            r1 = r3
            goto L52
        L1f:
            java.lang.String r2 = "BANNER"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> Ld7
            if (r1 == 0) goto L51
            r1 = 0
            goto L52
        L29:
            java.lang.String r2 = "LEADERBOARD"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> Ld7
            if (r1 == 0) goto L51
            r1 = r5
            goto L52
        L33:
            java.lang.String r2 = "SMART"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> Ld7
            if (r1 == 0) goto L51
            r1 = r4
            goto L52
        L3d:
            java.lang.String r2 = "LARGE"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> Ld7
            if (r1 == 0) goto L51
            r1 = r7
            goto L52
        L47:
            java.lang.String r2 = "RECTANGLE"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> Ld7
            if (r1 == 0) goto L51
            r1 = r6
            goto L52
        L51:
            r1 = -1
        L52:
            java.lang.String r2 = "bannerAdSize"
            if (r1 == 0) goto La0
            if (r1 == r7) goto L9b
            if (r1 == r6) goto L96
            if (r1 == r5) goto L91
            if (r1 == r4) goto L8c
            if (r1 == r3) goto L61
            goto La7
        L61:
            r1 = 6
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> Ld7
            r8.put(r2, r1)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r1 = "custom_banner_size"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld7
            r2.<init>()     // Catch: java.lang.Exception -> Ld7
            int r3 = r9.getWidth()     // Catch: java.lang.Exception -> Ld7
            r2.append(r3)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r3 = "x"
            r2.append(r3)     // Catch: java.lang.Exception -> Ld7
            int r3 = r9.getHeight()     // Catch: java.lang.Exception -> Ld7
            r2.append(r3)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Ld7
            r8.put(r1, r2)     // Catch: java.lang.Exception -> Ld7
            goto La7
        L8c:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> Ld7
            goto La4
        L91:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> Ld7
            goto La4
        L96:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Exception -> Ld7
            goto La4
        L9b:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> Ld7
            goto La4
        La0:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> Ld7
        La4:
            r8.put(r2, r1)     // Catch: java.lang.Exception -> Ld7
        La7:
            boolean r1 = r9.isAdaptive()     // Catch: java.lang.Exception -> Ld7
            if (r1 == 0) goto Le8
            java.lang.String r1 = a(r9)     // Catch: java.lang.Exception -> Ld7
            boolean r2 = r8.containsKey(r0)     // Catch: java.lang.Exception -> Ld7
            if (r2 == 0) goto Ld3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld7
            r1.<init>()     // Catch: java.lang.Exception -> Ld7
            java.lang.Object r2 = r8.get(r0)     // Catch: java.lang.Exception -> Ld7
            r1.append(r2)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r2 = " , "
            r1.append(r2)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r9 = a(r9)     // Catch: java.lang.Exception -> Ld7
            r1.append(r9)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Ld7
        Ld3:
            r8.put(r0, r1)     // Catch: java.lang.Exception -> Ld7
            goto Le8
        Ld7:
            r8 = move-exception
            com.ironsource.o9 r9 = com.ironsource.o9.d()
            r9.a(r8)
            com.ironsource.mediationsdk.logger.IronLog r9 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            r9.error(r8)
        Le8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.l.a(java.util.Map, com.ironsource.mediationsdk.ISBannerSize):void");
    }

    public static boolean a(ISContainerParams iSContainerParams, int i10, int i11) {
        if (iSContainerParams == null || iSContainerParams.getWidth() <= 0 || iSContainerParams.getHeight() <= 0) {
            IronLog.API.warning("Container size is invalid: Default banner size will be used.");
            return false;
        } else if (iSContainerParams.getWidth() < i10 || iSContainerParams.getHeight() < i11) {
            IronLog.API.warning("Container size too small: Banner may not display correctly.");
            return true;
        } else {
            return true;
        }
    }
}
