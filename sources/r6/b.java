package r6;

import android.app.Activity;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.AppNative;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.l;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import g5.c7;
import org.json.JSONObject;
/* compiled from: GlobalGBannerLoader.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: l  reason: collision with root package name */
    public static String f51793l = "IMAGE_VIEWPAGER_LIST";

    /* renamed from: m  reason: collision with root package name */
    public static String f51794m = "APP_MAIN_ACTIVITY";

    /* renamed from: n  reason: collision with root package name */
    public static String f51795n = "FOLDER_ACTIVITY";

    /* renamed from: o  reason: collision with root package name */
    public static String f51796o = "IMAGE_ACTIVITY";

    /* renamed from: p  reason: collision with root package name */
    public static String f51797p = "THEME_SETTING_OTHER";

    /* renamed from: q  reason: collision with root package name */
    public static String f51798q = "SUCCESS_SCREEN";

    /* renamed from: r  reason: collision with root package name */
    public static String f51799r = "HOME_SCREEN_BACK_PRESS";

    /* renamed from: s  reason: collision with root package name */
    public static String f51800s = "SUCCESS_SCREEN_VDO";

    /* renamed from: t  reason: collision with root package name */
    public static String f51801t = "FRC_TEST_ADMOB_ID";

    /* renamed from: u  reason: collision with root package name */
    public static boolean f51802u = false;

    /* renamed from: v  reason: collision with root package name */
    public static boolean f51803v = false;

    /* renamed from: a  reason: collision with root package name */
    public Activity f51804a;

    /* renamed from: c  reason: collision with root package name */
    private AdView f51806c;

    /* renamed from: e  reason: collision with root package name */
    private View f51808e;

    /* renamed from: g  reason: collision with root package name */
    public InterfaceC0690b f51810g;

    /* renamed from: i  reason: collision with root package name */
    public int f51812i;

    /* renamed from: d  reason: collision with root package name */
    private String f51807d = null;

    /* renamed from: f  reason: collision with root package name */
    public String f51809f = "";

    /* renamed from: h  reason: collision with root package name */
    public boolean f51811h = false;

    /* renamed from: j  reason: collision with root package name */
    AdSize f51813j = AdSize.BANNER;

    /* renamed from: k  reason: collision with root package name */
    private boolean f51814k = false;

    /* renamed from: b  reason: collision with root package name */
    private AdRequest f51805b = new AdRequest.Builder().build();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GlobalGBannerLoader.java */
    /* loaded from: classes2.dex */
    public class a extends AdListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f51815a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LinearLayout f51816b;

        a(String str, LinearLayout linearLayout) {
            this.f51815a = str;
            this.f51816b = linearLayout;
        }

        @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
        public void onAdClicked() {
            super.onAdClicked();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            boolean z10;
            if (!e0.N(b.this.f51804a)) {
                b.this.y(true);
                int code = loadAdError.getCode();
                if (code != 3 && code != 2 && code != 9) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                String h10 = b.this.h(this.f51815a, true);
                if (!TextUtils.isEmpty(h10) && !TextUtils.equals(b.this.f51807d, h10) && !b.f51803v && !b.f51802u && !b.this.f51814k && z10) {
                    b.this.f51814k = true;
                    b.this.z(this.f51816b, this.f51815a);
                    return;
                }
                InterfaceC0690b interfaceC0690b = b.this.f51810g;
                if (interfaceC0690b != null) {
                    interfaceC0690b.a(false);
                }
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            b bVar = b.this;
            bVar.f51811h = true;
            if (!e0.N(bVar.f51804a)) {
                b.this.y(false);
                InterfaceC0690b interfaceC0690b = b.this.f51810g;
                if (interfaceC0690b != null) {
                    interfaceC0690b.a(true);
                }
                if (b.this.f51806c != null) {
                    b.this.f51806c.setVisibility(0);
                }
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
            c7.a();
            super.onAdOpened();
        }
    }

    /* compiled from: GlobalGBannerLoader.java */
    /* renamed from: r6.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0690b {
        void a(boolean z10);
    }

    public b(Activity activity, View view) {
        this.f51804a = activity;
        this.f51808e = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String h(String str, boolean z10) {
        String str2;
        String str3;
        try {
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str4 = new String(str);
        if (z10) {
            str4 = str4 + "_FALLBACK_ID";
            str2 = "DEFAULT_FALLBACK_BANNER_ID";
        } else {
            str2 = null;
        }
        String l10 = com.google.firebase.remoteconfig.a.j().l("DSA_ID_ANDROID");
        if (TextUtils.isEmpty(l10)) {
            return "";
        }
        JSONObject jSONObject = new JSONObject(l10);
        if (TextUtils.isEmpty(str2) || !jSONObject.has(str2)) {
            str3 = "";
        } else {
            str3 = jSONObject.getString(str2);
        }
        if (jSONObject.has(str4)) {
            str3 = jSONObject.getString(str4);
        }
        if (TextUtils.isEmpty(str3)) {
            return "";
        }
        if (str3.length() < 5) {
            return "";
        }
        return str3;
    }

    private AdSize i(String str, boolean z10) {
        String str2;
        String str3;
        AdSize adSize;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String str4 = "";
            if (z10) {
                str3 = "_FALLBACK";
                str2 = "DEFAULT_FALLBACK_BANNER_AD_SIZE";
            } else {
                str2 = null;
                str3 = "";
            }
            String str5 = str + "_AD_SIZE" + str3;
            String str6 = str + "_AD_SIZE_PADDING" + str3;
            String l10 = com.google.firebase.remoteconfig.a.j().l("DSA_ID_ANDROID");
            if (TextUtils.isEmpty(l10)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(l10);
            if (!TextUtils.isEmpty(str2) && jSONObject.has(str2)) {
                str4 = jSONObject.getString(str2);
            }
            if (jSONObject.has(str5)) {
                str4 = jSONObject.getString(str5);
            }
            if (TextUtils.equals(str4, "INLINE_ADAPTIVE_BANNER")) {
                adSize = p(q(jSONObject, str6));
            } else if (TextUtils.equals(str4, "CO_ANCHOR_ADAPTIVE_BANNER")) {
                adSize = j();
            } else if (TextUtils.equals(str4, l.f25738a)) {
                adSize = AdSize.BANNER;
            } else if (TextUtils.equals(str4, "LARGE_BANNER")) {
                adSize = AdSize.LARGE_BANNER;
            } else if (TextUtils.equals(str4, l.f25744g)) {
                adSize = AdSize.MEDIUM_RECTANGLE;
            } else if (TextUtils.equals(str4, "FULL_BANNER")) {
                adSize = AdSize.FULL_BANNER;
            } else if (!TextUtils.equals(str4, l.f25741d)) {
                return null;
            } else {
                adSize = AdSize.FULL_BANNER;
            }
            return adSize;
        } catch (Throwable th2) {
            o6.a.h(th2);
            return null;
        }
    }

    private AdSize j() {
        Display defaultDisplay = this.f51804a.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(this.f51804a, (int) (displayMetrics.widthPixels / displayMetrics.density));
    }

    private String k() {
        try {
            if (q6.b.b() == null || AppNative.AppMainActivityBn(q6.b.b(), w4.I(w4.t0())) == null || w4.H(AppNative.AppMainActivityBn(q6.b.b(), w4.I(w4.t0()))) == null) {
                return null;
            }
            return w4.H(AppNative.AppMainActivityBn(q6.b.b(), w4.I(w4.t0())));
        } catch (Throwable th2) {
            o6.a.h(th2);
            return null;
        }
    }

    private String m() {
        try {
            if (q6.b.b() == null || AppNative.FolderActivityBn(q6.b.b(), w4.I(w4.t0())) == null || w4.H(AppNative.FolderActivityBn(q6.b.b(), w4.I(w4.t0()))) == null) {
                return null;
            }
            return w4.H(AppNative.FolderActivityBn(q6.b.b(), w4.I(w4.t0())));
        } catch (Throwable th2) {
            o6.a.h(th2);
            return null;
        }
    }

    private String n() {
        try {
            if (q6.b.b() == null || AppNative.GBID(q6.b.b(), w4.I(w4.t0())) == null || w4.H(AppNative.GBID(q6.b.b(), w4.I(w4.t0()))) == null) {
                return null;
            }
            return w4.H(AppNative.GBID(q6.b.b(), w4.I(w4.t0())));
        } catch (Throwable th2) {
            o6.a.h(th2);
            return null;
        }
    }

    private String o() {
        try {
            if (q6.b.b() == null || AppNative.ImageActivityBn(q6.b.b(), w4.I(w4.t0())) == null || w4.H(AppNative.ImageActivityBn(q6.b.b(), w4.I(w4.t0()))) == null) {
                return null;
            }
            return w4.H(AppNative.ImageActivityBn(q6.b.b(), w4.I(w4.t0())));
        } catch (Throwable th2) {
            o6.a.h(th2);
            return null;
        }
    }

    private AdSize p(int i10) {
        this.f51812i = this.f51804a.getResources().getConfiguration().orientation;
        Display defaultDisplay = this.f51804a.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return AdSize.getInlineAdaptiveBannerAdSize(((int) (displayMetrics.widthPixels / displayMetrics.density)) - i10, Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE);
    }

    private int q(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            try {
                return jSONObject.getInt(str);
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    private String r() {
        try {
            if (q6.b.b() == null || AppNative.SuccessScreenInlineBn(q6.b.b(), w4.I(w4.t0())) == null || w4.H(AppNative.SuccessScreenInlineBn(q6.b.b(), w4.I(w4.t0()))) == null) {
                return null;
            }
            return w4.H(AppNative.SuccessScreenInlineBn(q6.b.b(), w4.I(w4.t0())));
        } catch (Throwable th2) {
            o6.a.h(th2);
            return null;
        }
    }

    private String s() {
        try {
            if (q6.b.b() == null || AppNative.ThemeSettingOther(q6.b.b(), w4.I(w4.t0())) == null || w4.H(AppNative.ThemeSettingOther(q6.b.b(), w4.I(w4.t0()))) == null) {
                return null;
            }
            return w4.H(AppNative.ThemeSettingOther(q6.b.b(), w4.I(w4.t0())));
        } catch (Throwable th2) {
            o6.a.h(th2);
            return null;
        }
    }

    private void v(String str) {
        if (TextUtils.equals(str, f51793l)) {
            this.f51807d = n();
            this.f51813j = j();
        } else if (TextUtils.equals(str, f51794m)) {
            this.f51807d = k();
            this.f51813j = j();
        } else if (TextUtils.equals(str, f51795n)) {
            this.f51807d = m();
            this.f51813j = j();
        } else if (TextUtils.equals(str, f51796o)) {
            this.f51807d = o();
            this.f51813j = j();
        } else if (TextUtils.equals(str, f51797p)) {
            this.f51807d = s();
            this.f51813j = j();
        } else if (TextUtils.equals(str, f51798q)) {
            this.f51807d = r();
            this.f51813j = p(16);
        } else if (TextUtils.equals(str, f51799r)) {
            this.f51807d = "ca-app-pub-8369573511793962/2710736855";
            this.f51813j = p(24);
        } else if (TextUtils.equals(str, f51800s)) {
            this.f51807d = "ca-app-pub-3940256099942544/6300978111";
            this.f51813j = p(16);
        } else if (TextUtils.equals(str, f51801t)) {
            this.f51807d = n();
            this.f51813j = j();
        } else {
            throw new RuntimeException("Code not found for banner");
        }
    }

    private void x(AdSize adSize, String str) {
        int i10;
        TextView textView;
        try {
            if (TextUtils.equals(str, f51798q)) {
                i10 = 500;
            } else {
                i10 = 100;
            }
            View view = this.f51808e;
            if (view != null && adSize != null && (textView = (TextView) view.findViewById(R.id.ad_empty_textview)) != null && adSize.getHeight() > 50 && adSize.getHeight() < i10) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                layoutParams.height = q3.c(adSize.getHeight());
                textView.setLayoutParams(layoutParams);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(boolean z10) {
        TextView textView;
        try {
            View view = this.f51808e;
            if (view != null && (textView = (TextView) view.findViewById(R.id.ad_empty_textview)) != null) {
                if (z10) {
                    textView.setVisibility(0);
                } else {
                    textView.setVisibility(4);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void g() {
        try {
            AdView adView = this.f51806c;
            if (adView != null) {
                adView.destroy();
            }
            this.f51804a = null;
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public AdView l() {
        return this.f51806c;
    }

    public void t() {
        try {
            AdView adView = this.f51806c;
            if (adView != null) {
                adView.pause();
            }
            Activity activity = this.f51804a;
            if (activity != null) {
                IronSource.onPause(activity);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void u() {
        try {
            AdView adView = this.f51806c;
            if (adView != null) {
                adView.resume();
                Activity activity = this.f51804a;
                if (activity != null) {
                    IronSource.onResume(activity);
                }
                if (w4.V0()) {
                    try {
                        this.f51806c.destroy();
                    } catch (Exception e10) {
                        o6.a.h(e10);
                    }
                    try {
                        View view = this.f51808e;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                    } catch (Exception e11) {
                        o6.a.h(e11);
                    }
                }
            }
        } catch (Exception e12) {
            o6.a.h(e12);
        }
    }

    public void w(String str) {
        x(j(), str);
    }

    public void z(LinearLayout linearLayout, String str) {
        this.f51809f = str;
        if (!w4.V0() && !w4.f1(com.cv.lufick.common.helper.c.d())) {
            String h10 = h(str, this.f51814k);
            AdSize i10 = i(str, this.f51814k);
            if (TextUtils.equals(h10, "DISABLED")) {
                InterfaceC0690b interfaceC0690b = this.f51810g;
                if (interfaceC0690b != null) {
                    interfaceC0690b.a(false);
                }
                com.cv.lufick.common.activity.b.hideAdLayout(this.f51808e, this.f51804a);
                this.f51806c = null;
                return;
            }
            this.f51813j = AdSize.BANNER;
            if (TextUtils.isEmpty(this.f51807d)) {
                v(str);
            }
            if (!TextUtils.isEmpty(h10)) {
                this.f51807d = h10;
            }
            if (i10 != null) {
                this.f51813j = i10;
            }
            if (TextUtils.isEmpty(this.f51807d)) {
                return;
            }
            x(this.f51813j, str);
            AdView adView = new AdView(this.f51804a);
            this.f51806c = adView;
            adView.setAdSize(this.f51813j);
            if (!f51803v && !f51802u) {
                this.f51806c.setAdUnitId(this.f51807d);
            } else {
                this.f51806c.setAdUnitId("ca-app-pub-3940256099942544/6300978111");
            }
            this.f51806c.setAdListener(new a(str, linearLayout));
            if (linearLayout != null) {
                linearLayout.removeAllViews();
                linearLayout.addView(this.f51806c);
            }
            this.f51806c.loadAd(this.f51805b);
            return;
        }
        this.f51806c = null;
        InterfaceC0690b interfaceC0690b2 = this.f51810g;
        if (interfaceC0690b2 != null) {
            interfaceC0690b2.a(false);
        }
    }
}
