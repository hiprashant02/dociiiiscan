package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import com.box.androidsdk.content.models.BoxOrder;
import com.inmobi.media.X5;
import com.ironsource.b9;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import javax.mail.Part;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class X5 {

    /* renamed from: a  reason: collision with root package name */
    public final Ya f22069a;

    /* renamed from: b  reason: collision with root package name */
    public final int f22070b;

    /* renamed from: c  reason: collision with root package name */
    public K9 f22071c;

    /* renamed from: d  reason: collision with root package name */
    public InterfaceC0879f5 f22072d;

    public X5(int i10, Ya mRenderView) {
        kotlin.jvm.internal.r.g(mRenderView, "mRenderView");
        this.f22069a = mRenderView;
        this.f22070b = i10;
    }

    public static final void a(X5 this$0, String str, String str2) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        C1015o6.a(this$0.f22069a.getLandingPageHandler(), com.vungle.ads.internal.presenter.i.OPEN, str, str2, null, false, 24);
    }

    public static final void b(X5 this$0, String str, String str2) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            this$0.f22069a.getLandingPageHandler().d("openEmbedded", str, str2, null);
        } catch (Exception e10) {
            this$0.f22069a.a(str, "Unexpected error", "openEmbedded");
            I6.a((byte) 1, "InMobi", "Failed to open URL; SDK encountered unexpected error");
            InterfaceC0879f5 interfaceC0879f5 = this$0.f22072d;
            if (interfaceC0879f5 != null) {
                String str3 = Y5.f22106a;
                ((C0894g5) interfaceC0879f5).b(str3, Ed.a(e10, AbstractC0940j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling openEmbedded() request from creative; ")));
            }
        }
    }

    public static final void c(X5 this$0, String str, String str2) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        C1015o6.a(this$0.f22069a.getLandingPageHandler(), "openWithoutTracker", str, str2, null, true, 8);
    }

    public static final void d(X5 this$0, String str, String str2) {
        int i10;
        boolean z10;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            Ya ya2 = this$0.f22069a;
            int length = str2.length() - 1;
            int i11 = 0;
            boolean z11 = false;
            while (i11 <= length) {
                if (!z11) {
                    i10 = i11;
                } else {
                    i10 = length;
                }
                if (kotlin.jvm.internal.r.i(str2.charAt(i10), 32) <= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z11) {
                    if (!z10) {
                        z11 = true;
                    } else {
                        i11++;
                    }
                } else if (!z10) {
                    break;
                } else {
                    length--;
                }
            }
            ya2.b(str, str2.subSequence(i11, length + 1).toString());
        } catch (Exception e10) {
            this$0.f22069a.a(str, "Unexpected error", "playVideo");
            I6.a((byte) 1, "InMobi", "Error playing video; SDK encountered an unexpected error");
            InterfaceC0879f5 interfaceC0879f5 = this$0.f22072d;
            if (interfaceC0879f5 != null) {
                String str3 = Y5.f22106a;
                ((C0894g5) interfaceC0879f5).b(str3, Ed.a(e10, AbstractC0940j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling playVideo() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void asyncPing(String str, String url) {
        kotlin.jvm.internal.r.g(url, "url");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str2, AbstractC0955k6.a(str2, "access$getTAG$p(...)", "asyncPing called: ", url));
        }
        if (!URLUtil.isValidUrl(url)) {
            this.f22069a.a(str, "Invalid url", "asyncPing");
            return;
        }
        try {
            C0973l9 c0973l9 = new C0973l9(url, this.f22072d);
            c0973l9.f22684x = false;
            c0973l9.f22680t = false;
            c0973l9.f22681u = false;
            c0973l9.a(new C1081t1(new C1095u1(c0973l9, new W5(this))));
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "asyncPing");
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                ((C0894g5) interfaceC0879f52).b(str3, Ed.a(e10, AbstractC0940j6.a(str3, "access$getTAG$p(...)", "SDK encountered internal error in handling asyncPing() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void cancelSaveContent(String str, String mediaId) {
        kotlin.jvm.internal.r.g(mediaId, "mediaId");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str2, AbstractC0955k6.a(str2, "access$getTAG$p(...)", "cancelSaveContent called. mediaId:", mediaId));
        }
    }

    @JavascriptInterface
    public final void close(final String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "close called");
        }
        if (this.f22069a.f22172z0) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "close called on unloaded ad");
                return;
            }
            return;
        }
        new Handler(this.f22069a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: af.e4
            @Override // java.lang.Runnable
            public final void run() {
                X5.a(X5.this, str);
            }
        });
    }

    @JavascriptInterface
    public final void closeAll(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "closeAll is called");
        }
        Ya ya2 = this.f22069a;
        InterfaceC0879f5 interfaceC0879f52 = ya2.f22137i;
        if (interfaceC0879f52 != null) {
            String str3 = Ya.P0;
            ((C0894g5) interfaceC0879f52).a(str3, Wa.a(ya2, str3, "TAG", "closeAll "));
        }
        Z z10 = ya2.V;
        if (z10 != null) {
            z10.b();
        }
        Activity activity = (Activity) ya2.f22141k.get();
        if (activity != null) {
            activity.finish();
        }
    }

    @JavascriptInterface
    public final void closeCustomExpand(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "closeCustomExpand called.");
        }
        if (this.f22070b != 1) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                StringBuilder a10 = AbstractC0940j6.a(str3, "access$getTAG$p(...)", "closeCustomExpand called in incorrect Ad type: ");
                a10.append(this.f22070b);
                ((C0894g5) interfaceC0879f52).b(str3, a10.toString());
            }
        } else if (this.f22069a == null) {
            InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
            if (interfaceC0879f53 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f53).b(str4, "Found a null instance of render view!");
            }
        } else {
            new Handler(this.f22069a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: af.y3
                @Override // java.lang.Runnable
                public final void run() {
                    X5.a(X5.this);
                }
            });
        }
    }

    @JavascriptInterface
    public final void customExpand(String str, String str2, int i10, float f10, boolean z10, boolean z11) {
        C1086t6 c1086t6;
        int i11;
        boolean z12;
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "customExpand called");
        }
        if (this.f22069a.f22172z0) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str4, "customExpand called on unloaded ad");
            }
        } else if (this.f22070b != 1) {
            InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
            if (interfaceC0879f53 != null) {
                String str5 = Y5.f22106a;
                StringBuilder a10 = AbstractC0940j6.a(str5, "access$getTAG$p(...)", "customExpand called in incorrect Ad type: ");
                a10.append(this.f22070b);
                ((C0894g5) interfaceC0879f53).b(str5, a10.toString());
            }
        } else {
            if (str2 != null) {
                int length = str2.length() - 1;
                int i12 = 0;
                boolean z13 = false;
                while (i12 <= length) {
                    if (!z13) {
                        i11 = i12;
                    } else {
                        i11 = length;
                    }
                    if (kotlin.jvm.internal.r.i(str2.charAt(i11), 32) <= 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z13) {
                        if (!z12) {
                            z13 = true;
                        } else {
                            i12++;
                        }
                    } else if (!z12) {
                        break;
                    } else {
                        length--;
                    }
                }
                if (str2.subSequence(i12, length + 1).toString().length() != 0) {
                    if (i10 >= 0 && i10 < R3.values().length) {
                        if (f10 >= 0.0f && f10 <= 1.0f) {
                            C1100u6 c1100u6 = this.f22069a.getLandingPageHandler().f22797f;
                            if (c1100u6 != null) {
                                String a11 = C0970l6.a(str2);
                                C1015o6 landingPageHandler = this.f22069a.getLandingPageHandler();
                                int i13 = landingPageHandler.f22799h + 1;
                                landingPageHandler.f22799h = i13;
                                c1086t6 = new C1086t6(c1100u6, a11, i13, 8);
                            } else {
                                c1086t6 = null;
                            }
                            C1086t6 c1086t62 = c1086t6;
                            if (c1086t62 != null) {
                                c1086t62.f22940g = "IN_CUSTOM";
                            }
                            C1015o6 landingPageHandler2 = this.f22069a.getLandingPageHandler();
                            EnumC0910h6 funnelState = EnumC0910h6.f22522d;
                            landingPageHandler2.getClass();
                            kotlin.jvm.internal.r.g(funnelState, "funnelState");
                            C0970l6.a(funnelState, c1086t62, (Integer) 8008, (jk.p) new C1000n6(landingPageHandler2));
                            a(str, str2, i10, f10, z11, c1086t62);
                            return;
                        }
                        this.f22069a.a(str, "Invalid screenPercentage", "customExpand");
                        return;
                    }
                    this.f22069a.a(str, "Invalid inputType", "customExpand");
                    return;
                }
            }
            this.f22069a.a(str, "Invalid " + i10, "customExpand");
        }
    }

    @JavascriptInterface
    public final void customExpandInNative(String str, String url, float f10, boolean z10) {
        C1086t6 c1086t6;
        kotlin.jvm.internal.r.g(url, "url");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "customExpandInNative called");
        }
        Ya ya2 = this.f22069a;
        if (ya2.f22172z0) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "customExpandInNative called on unloaded ad");
            }
        } else if (this.f22070b != 1) {
            InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
            if (interfaceC0879f53 != null) {
                String str4 = Y5.f22106a;
                StringBuilder a10 = AbstractC0940j6.a(str4, "access$getTAG$p(...)", "customExpandInNative called in incorrect Ad type: ");
                a10.append(this.f22070b);
                ((C0894g5) interfaceC0879f53).b(str4, a10.toString());
            }
        } else if (f10 >= 0.0f && f10 <= 1.0f) {
            C1100u6 c1100u6 = ya2.getLandingPageHandler().f22797f;
            if (c1100u6 != null) {
                String a11 = C0970l6.a(url);
                C1015o6 landingPageHandler = this.f22069a.getLandingPageHandler();
                int i10 = landingPageHandler.f22799h + 1;
                landingPageHandler.f22799h = i10;
                c1086t6 = new C1086t6(c1100u6, a11, i10, 8);
            } else {
                c1086t6 = null;
            }
            C1086t6 c1086t62 = c1086t6;
            if (c1086t62 != null) {
                c1086t62.f22940g = "IN_NATIVE";
            }
            C1015o6 landingPageHandler2 = this.f22069a.getLandingPageHandler();
            EnumC0910h6 funnelState = EnumC0910h6.f22522d;
            landingPageHandler2.getClass();
            kotlin.jvm.internal.r.g(funnelState, "funnelState");
            C0970l6.a(funnelState, c1086t62, (Integer) 8010, (jk.p) new C1000n6(landingPageHandler2));
            int a12 = this.f22069a.getLandingPageHandler().a("customExpandInNative", str, url, c1086t62, new C0891g2(f10, z10));
            InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
            if (interfaceC0879f54 != null) {
                String str5 = Y5.f22106a;
                ((C0894g5) interfaceC0879f54).a(str5, AbstractC1144x8.a(str5, "access$getTAG$p(...)", "customExpandInNativeRequest: ", a12));
            }
            if (a12 == 3) {
                R3 r32 = R3.f21922a;
                a(str, url, 0, f10, !z10, c1086t62);
            }
        } else {
            ya2.a(str, "Invalid screenPercentage", "customExpandInNative");
        }
    }

    @JavascriptInterface
    public final void disableBackButton(String str, boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "disableBackButton called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        ya2.setDisableBackButton(z10);
    }

    @JavascriptInterface
    public final void disableCloseRegion(final String str, final boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "disableCloseRegion called");
        }
        if (this.f22069a == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        new Handler(this.f22069a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: af.b4
            @Override // java.lang.Runnable
            public final void run() {
                X5.a(X5.this, z10, str);
            }
        });
    }

    @JavascriptInterface
    public final void fireAdFailed(String str) {
        try {
            InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
            if (interfaceC0879f5 != null) {
                String str2 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f5).a(str2, "fireAdFailed called.");
            }
            this.f22069a.g();
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "fireAdFailed");
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                ((C0894g5) interfaceC0879f52).b(str3, Ed.a(e10, AbstractC0940j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling fireAdFailed() signal from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void fireAdReady(String str) {
        try {
            InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
            if (interfaceC0879f5 != null) {
                String str2 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f5).a(str2, "fireAdReady called.");
            }
            this.f22069a.h();
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "fireAdReady");
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                ((C0894g5) interfaceC0879f52).b(str3, Ed.a(e10, AbstractC0940j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling fireAdReady() signal from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void fireComplete(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "fireComplete is called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = ya2.f22137i;
        if (interfaceC0879f53 != null) {
            String str4 = Ya.P0;
            ((C0894g5) interfaceC0879f53).c(str4, Wa.a(ya2, str4, "TAG", "completeFromInterActive "));
        }
        Z2 z22 = ya2.I0;
        if (z22 != null && !z22.f22187g.get()) {
            z22.f22184d.f22371i = 1;
            kotlin.jvm.internal.r.d(z22.f22183c);
        }
        InterfaceC0879f5 interfaceC0879f54 = ya2.f22137i;
        if (interfaceC0879f54 != null) {
            String TAG = Ya.P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f54).a(TAG, "completeFromInterActive");
        }
    }

    @JavascriptInterface
    public final void fireSkip(String str) {
        InterfaceC0879f5 interfaceC0879f5;
        InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
        if (interfaceC0879f52 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f52).a(str2, "fireSkip is called");
        }
        if (this.f22069a == null && (interfaceC0879f5 = this.f22072d) != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).b(str3, "Found a null instance of render view!");
        }
        Ya ya2 = this.f22069a;
        InterfaceC0879f5 interfaceC0879f53 = ya2.f22137i;
        if (interfaceC0879f53 != null) {
            String str4 = Ya.P0;
            ((C0894g5) interfaceC0879f53).c(str4, Wa.a(ya2, str4, "TAG", "skipFromInterActive "));
        }
        Z2 z22 = ya2.I0;
        if (z22 != null && !z22.f22187g.get()) {
            z22.f22184d.f22370h = 1;
            kotlin.jvm.internal.r.d(z22.f22183c);
        }
        InterfaceC0879f5 interfaceC0879f54 = ya2.f22137i;
        if (interfaceC0879f54 != null) {
            String TAG = Ya.P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f54).a(TAG, "skipFromInterActive");
        }
    }

    @JavascriptInterface
    public final String getAdContext(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getAdContext is called");
        }
        Z adPodHandler = this.f22069a.getAdPodHandler();
        if (adPodHandler != null) {
            return ((Q0) adPodHandler).K();
        }
        return null;
    }

    @JavascriptInterface
    public final void getBlob(String str, String str2) {
        Z1 z12;
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "getBlob is called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = ya2.f22137i;
        if (interfaceC0879f53 != null) {
            String TAG = Ya.P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f53).a(TAG, "getBlob");
        }
        if (str != null && str2 != null && (z12 = ya2.R) != null) {
            ((Q0) z12).a(str, str2, ya2, ya2.getImpressionId());
        }
    }

    @JavascriptInterface
    public final String getCurrentPosition(String str) {
        Ya ya2;
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getCurrentPosition called");
        }
        Ya ya3 = this.f22069a;
        if (ya3 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return "";
            }
            return "";
        }
        synchronized (ya3.getCurrentPositionMonitor()) {
            this.f22069a.f22165w = true;
            new Handler(this.f22069a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: af.w3
                @Override // java.lang.Runnable
                public final void run() {
                    X5.b(X5.this);
                }
            });
            while (true) {
                ya2 = this.f22069a;
                if (ya2.f22165w) {
                    try {
                        ya2.getCurrentPositionMonitor().wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    xj.e0 e0Var = xj.e0.f54843a;
                }
            }
        }
        return ya2.getCurrentPosition();
    }

    @JavascriptInterface
    public final int getCurrentRenderingIndex(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getCurrentRenderingIndex is called");
        }
        return this.f22069a.getCurrentRenderingPodAdIndex();
    }

    @JavascriptInterface
    public final String getDefaultPosition(String str) {
        Ya ya2;
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getDefaultPosition called");
        }
        Ya ya3 = this.f22069a;
        if (ya3 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
            }
            String jSONObject = new JSONObject().toString();
            kotlin.jvm.internal.r.f(jSONObject, "toString(...)");
            return jSONObject;
        }
        synchronized (ya3.getDefaultPositionMonitor()) {
            this.f22069a.f22163v = true;
            new Handler(this.f22069a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: af.v3
                @Override // java.lang.Runnable
                public final void run() {
                    X5.c(X5.this);
                }
            });
            while (true) {
                ya2 = this.f22069a;
                if (ya2.f22163v) {
                    try {
                        ya2.getDefaultPositionMonitor().wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    xj.e0 e0Var = xj.e0.f54843a;
                }
            }
        }
        return ya2.getDefaultPosition();
    }

    @JavascriptInterface
    public final int getDeviceVolume(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getDeviceVolume called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
            }
            return -1;
        }
        try {
            C0881f7 mediaProcessor = ya2.getMediaProcessor();
            if (mediaProcessor != null) {
                return mediaProcessor.a();
            }
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "getDeviceVolume");
            InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
            if (interfaceC0879f53 != null) {
                String str4 = Y5.f22106a;
                ((C0894g5) interfaceC0879f53).b(str4, Ed.a(e10, AbstractC0940j6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling getDeviceVolume() request from creative; ")));
            }
        }
        return -1;
    }

    @JavascriptInterface
    public final int getMaxDeviceVolume(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getMaxDeviceVolume called");
        }
        try {
            return E3.f21428a.m();
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "getMaxDeviceVolume");
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                ((C0894g5) interfaceC0879f52).b(str3, Ed.a(e10, AbstractC0940j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling getMaxDeviceVolume() request from creative; ")));
                return 0;
            }
            return 0;
        }
    }

    @JavascriptInterface
    public final String getMaxSize(String str) {
        int i10;
        int i11;
        Activity activity;
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getMaxSize called");
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Activity fullScreenActivity = this.f22069a.getFullScreenActivity();
            if (fullScreenActivity == null) {
                Context containerContext = this.f22069a.getContainerContext();
                if (containerContext instanceof Activity) {
                    activity = (Activity) containerContext;
                } else {
                    activity = null;
                }
                if (activity == null) {
                    return getScreenSize(str);
                }
                Context containerContext2 = this.f22069a.getContainerContext();
                kotlin.jvm.internal.r.e(containerContext2, "null cannot be cast to non-null type android.app.Activity");
                fullScreenActivity = (Activity) containerContext2;
            }
            FrameLayout frameLayout = (FrameLayout) fullScreenActivity.findViewById(16908290);
            int b10 = AbstractC1152y2.b(frameLayout.getWidth() / N3.b());
            int b11 = AbstractC1152y2.b(frameLayout.getHeight() / N3.b());
            if (this.f22069a.getFullScreenActivity() != null && (b10 == 0 || b11 == 0)) {
                kotlin.jvm.internal.r.d(frameLayout);
                V5 v52 = new V5(frameLayout, this.f22072d);
                frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(v52);
                Boolean bool = Boolean.FALSE;
                synchronized (bool) {
                    try {
                        bool.wait();
                    } catch (InterruptedException unused) {
                    }
                    i10 = v52.f22009c;
                    i11 = v52.f22010d;
                    xj.e0 e0Var = xj.e0.f54843a;
                }
                b11 = i11;
                b10 = i10;
            }
            try {
                jSONObject.put("width", b10);
                jSONObject.put("height", b11);
            } catch (JSONException e10) {
                InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
                if (interfaceC0879f52 != null) {
                    String str3 = Y5.f22106a;
                    kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                    ((C0894g5) interfaceC0879f52).a(str3, "Error while creating max size Json.", e10);
                }
            }
            InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
            if (interfaceC0879f53 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f53).a(str4, "getMaxSize called:" + jSONObject);
            }
        } catch (Exception e11) {
            this.f22069a.a(str, "Unexpected error", "getMaxSize");
            InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
            if (interfaceC0879f54 != null) {
                String str5 = Y5.f22106a;
                ((C0894g5) interfaceC0879f54).b(str5, Ed.a(e11, AbstractC0940j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling getMaxSize() request from creative; ")));
            }
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
        return jSONObject2;
    }

    @JavascriptInterface
    public final String getOrientation(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getOrientation called");
        }
        byte g10 = N3.g();
        if (g10 == 1) {
            return "0";
        }
        if (g10 == 3) {
            return "90";
        }
        if (g10 == 2) {
            return "180";
        }
        if (g10 == 4) {
            return "270";
        }
        return "-1";
    }

    @JavascriptInterface
    public final String getOrientationProperties(String str) {
        String str2;
        K9 k92 = this.f22071c;
        if (k92 != null) {
            str2 = k92.f21623d;
        } else {
            str2 = null;
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str3, AbstractC0955k6.a(str3, "access$getTAG$p(...)", "getOrientationProperties called: ", str2));
        }
        kotlin.jvm.internal.r.d(str2);
        return str2;
    }

    @JavascriptInterface
    public final String getPlacementType(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getPlacementType called");
        }
        if (1 == this.f22070b) {
            return "interstitial";
        }
        return Part.INLINE;
    }

    @JavascriptInterface
    public final String getPlatform(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getPlatform. Platform:android");
            return "android";
        }
        return "android";
    }

    @JavascriptInterface
    public final String getPlatformVersion(String str) {
        String valueOf = String.valueOf(Build.VERSION.SDK_INT);
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str2, AbstractC0955k6.a(str2, "access$getTAG$p(...)", "getPlatformVersion. Version:", valueOf));
        }
        return valueOf;
    }

    @JavascriptInterface
    public final String getRenderableAdIndexes(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getRenderableAdIndexes is called");
        }
        JSONArray renderableAdIndexes = this.f22069a.getRenderableAdIndexes();
        InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
        if (interfaceC0879f52 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f52).a(str3, "renderableAdIndexes called:" + renderableAdIndexes);
        }
        String jSONArray = renderableAdIndexes.toString();
        kotlin.jvm.internal.r.f(jSONArray, "toString(...)");
        return jSONArray;
    }

    @JavascriptInterface
    public final String getSafeArea(String str) {
        JSONObject safeArea = this.f22069a.getSafeArea();
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getSafeArea called:" + safeArea);
        }
        if (safeArea != null) {
            return safeArea.toString();
        }
        return null;
    }

    @JavascriptInterface
    public final String getScreenSize(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", N3.h().f21781a);
            jSONObject.put("height", N3.h().f21782b);
            InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
            if (interfaceC0879f5 != null) {
                String str2 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f5).c(str2, "Message:Width x Height : " + N3.h().f21781a + 'x' + N3.h().f21782b);
            }
        } catch (JSONException unused) {
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "getScreenSize");
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                ((C0894g5) interfaceC0879f52).b(str3, Ed.a(e10, AbstractC0940j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error while getting screen dimensions; ")));
            }
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
        InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
        if (interfaceC0879f53 != null) {
            String str4 = Y5.f22106a;
            ((C0894g5) interfaceC0879f53).a(str4, AbstractC0955k6.a(str4, "access$getTAG$p(...)", "getScreenSize called:", jSONObject2));
        }
        return jSONObject2;
    }

    @JavascriptInterface
    public final String getSdkVersion(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getSdkVersion called. Version:10.8.3");
            return "10.8.3";
        }
        return "10.8.3";
    }

    @JavascriptInterface
    public final long getShowTimeStamp(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getShowTimeStamp is called");
        }
        long showTimeStamp = this.f22069a.getShowTimeStamp();
        InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
        if (interfaceC0879f52 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f52).a(str3, "getShowTimeStamp is " + showTimeStamp);
        }
        return showTimeStamp;
    }

    @JavascriptInterface
    public final String getState(String str) {
        String viewState = this.f22069a.getViewState();
        Locale ENGLISH = Locale.ENGLISH;
        kotlin.jvm.internal.r.f(ENGLISH, "ENGLISH");
        String lowerCase = viewState.toLowerCase(ENGLISH);
        kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).c(str2, AbstractC0955k6.a(str2, "access$getTAG$p(...)", "getState called:", lowerCase));
        }
        return lowerCase;
    }

    @JavascriptInterface
    public final String getVersion(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "getVersion called. Version:2.0");
            return "2.0";
        }
        return "2.0";
    }

    @JavascriptInterface
    public final void impressionFired(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "impressionFired is called");
        }
        Ya ya2 = this.f22069a;
        InterfaceC0879f5 interfaceC0879f52 = ya2.f22137i;
        if (interfaceC0879f52 != null) {
            String str3 = Ya.P0;
            ((C0894g5) interfaceC0879f52).a(str3, Wa.a(ya2, str3, "TAG", "onImpressionFired "));
        }
        InterfaceC0879f5 interfaceC0879f53 = ya2.f22137i;
        if (interfaceC0879f53 != null) {
            String str4 = Ya.P0;
            ((C0894g5) interfaceC0879f53).a(str4, Wa.a(ya2, str4, "TAG", "recordContextualData "));
        }
        Z2 z22 = ya2.I0;
        if (z22 != null) {
            z22.a();
        }
        ya2.getListener().a(ya2.getTelemetryOnAdImpression());
    }

    @JavascriptInterface
    public final void incentCompleted(String str, String str2) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str3, AbstractC0955k6.a(str3, "access$getTAG$p(...)", "incentCompleted called. IncentData:", str2));
        }
        if (str2 == null) {
            try {
                this.f22069a.getListener().b(new HashMap());
                return;
            } catch (Exception e10) {
                this.f22069a.a(str, "Unexpected error", "incentCompleted");
                InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
                if (interfaceC0879f52 != null) {
                    String str4 = Y5.f22106a;
                    ((C0894g5) interfaceC0879f52).b(str4, Ed.a(e10, AbstractC0940j6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling onUserInteraction() signal from creative; ")));
                    return;
                }
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            HashMap hashMap = new HashMap();
            Iterator<String> keys = jSONObject.keys();
            kotlin.jvm.internal.r.f(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                kotlin.jvm.internal.r.e(next, "null cannot be cast to non-null type kotlin.String");
                String str5 = next;
                Object obj = jSONObject.get(str5);
                kotlin.jvm.internal.r.d(obj);
                hashMap.put(str5, obj);
            }
            try {
                try {
                    this.f22069a.getListener().b(hashMap);
                } catch (Exception e11) {
                    this.f22069a.a(str, "Unexpected error", "incentCompleted");
                    InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
                    if (interfaceC0879f53 != null) {
                        String str6 = Y5.f22106a;
                        kotlin.jvm.internal.r.f(str6, "access$getTAG$p(...)");
                        ((C0894g5) interfaceC0879f53).b(str6, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e11.getMessage());
                    }
                }
            } catch (Exception e12) {
                this.f22069a.a(str, "Unexpected error", "incentCompleted");
                InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
                if (interfaceC0879f54 != null) {
                    String str7 = Y5.f22106a;
                    ((C0894g5) interfaceC0879f54).b(str7, Ed.a(e12, AbstractC0940j6.a(str7, "access$getTAG$p(...)", "SDK encountered unexpected error in handling onUserInteraction() signal from creative; ")));
                }
            }
        } catch (JSONException unused) {
            this.f22069a.getListener().b(new HashMap());
        }
    }

    @JavascriptInterface
    public final boolean isBackButtonDisabled(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "isBackButtonDisabled called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return false;
            }
            return false;
        }
        return ya2.B;
    }

    @JavascriptInterface
    public final String isDeviceMuted(String str) {
        AudioManager audioManager;
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "isDeviceMuted called");
        }
        if (this.f22069a == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return TelemetryEventStrings.Value.FALSE;
            }
            return TelemetryEventStrings.Value.FALSE;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
        if (interfaceC0879f53 != null) {
            String str4 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f53).a(str4, "JavaScript called: isDeviceMuted()");
        }
        boolean z10 = false;
        try {
            C0881f7 mediaProcessor = this.f22069a.getMediaProcessor();
            kotlin.jvm.internal.r.d(mediaProcessor);
            InterfaceC0879f5 interfaceC0879f54 = mediaProcessor.f22450b;
            if (interfaceC0879f54 != null) {
                ((C0894g5) interfaceC0879f54).c("MraidMediaProcessor", "isVolumeMuted");
            }
            Context d10 = Kb.d();
            if (d10 != null) {
                Object systemService = d10.getSystemService("audio");
                if (systemService instanceof AudioManager) {
                    audioManager = (AudioManager) systemService;
                } else {
                    audioManager = null;
                }
                if (audioManager != null) {
                    if (2 != audioManager.getRingerMode()) {
                        z10 = true;
                    }
                }
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f55 = this.f22072d;
            if (interfaceC0879f55 != null) {
                String str5 = Y5.f22106a;
                ((C0894g5) interfaceC0879f55).b(str5, Ed.a(e10, AbstractC0940j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in checking if device is muted; ")));
            }
        }
        return String.valueOf(z10);
    }

    @JavascriptInterface
    public final String isHeadphonePlugged(String str) {
        boolean z10;
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "isHeadphonePlugged called");
        }
        if (this.f22069a == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return TelemetryEventStrings.Value.FALSE;
            }
            return TelemetryEventStrings.Value.FALSE;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
        if (interfaceC0879f53 != null) {
            String str4 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f53).a(str4, "JavaScript called: isHeadphonePlugged()");
        }
        try {
            C0881f7 mediaProcessor = this.f22069a.getMediaProcessor();
            kotlin.jvm.internal.r.d(mediaProcessor);
            mediaProcessor.getClass();
            z10 = C0881f7.b();
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
            if (interfaceC0879f54 != null) {
                String str5 = Y5.f22106a;
                ((C0894g5) interfaceC0879f54).b(str5, Ed.a(e10, AbstractC0940j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in checking if headphones are plugged-in; ")));
            }
            z10 = false;
        }
        return String.valueOf(z10);
    }

    @JavascriptInterface
    public final boolean isViewable(String str) {
        String str2 = Y5.f22106a;
        kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f5).b(str2, "Found a null instance of render view!");
            }
            return false;
        } else if (ya2.f22171z != qd.f22859c) {
            return false;
        } else {
            return true;
        }
    }

    @JavascriptInterface
    public final void loadAd(String str, int i10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str2, AbstractC1144x8.a(str2, "access$getTAG$p(...)", "loadAd is called with index - ", i10));
        }
        Ya ya2 = this.f22069a;
        InterfaceC0879f5 interfaceC0879f52 = ya2.f22137i;
        if (interfaceC0879f52 != null) {
            String str3 = Ya.P0;
            ((C0894g5) interfaceC0879f52).a(str3, Wa.a(ya2, str3, "TAG", "loadPodAd "));
        }
        if (ya2.f22171z == qd.f22859c && ya2.V != null && !ya2.D.get()) {
            Z z10 = ya2.V;
            if (z10 != null) {
                z10.a(i10, ya2);
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = ya2.f22137i;
        if (interfaceC0879f53 != null) {
            String TAG = Ya.P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f53).b(TAG, "Cannot load index pod ad as the current ad is not viewable");
        }
        ya2.a(false);
    }

    @JavascriptInterface
    public final void log(String str, String message) {
        kotlin.jvm.internal.r.g(message, "message");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).c(str2, AbstractC0955k6.a(str2, "access$getTAG$p(...)", "Log called. Message:", message));
        }
        Ya ya2 = this.f22069a;
        ya2.getClass();
        Ia ia2 = Ya.N0;
        ia2.getClass();
        if (((Boolean) Ya.Q0.getValue(ia2, Ia.f21578a[0])).booleanValue() && message != null) {
            ya2.getListener().a(message);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
        if (new org.json.JSONObject(r9).length() == 0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dd  */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logTelemetryEvent(java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            r6 = this;
            java.lang.String r7 = "access$getTAG$p(...)"
            if (r8 != 0) goto L15
            com.inmobi.media.f5 r8 = r6.f22072d
            if (r8 == 0) goto L14
            java.lang.String r9 = com.inmobi.media.Y5.f22106a
            kotlin.jvm.internal.r.f(r9, r7)
            com.inmobi.media.g5 r8 = (com.inmobi.media.C0894g5) r8
            java.lang.String r7 = "eventType is null"
            r8.b(r9, r7)
        L14:
            return
        L15:
            com.inmobi.media.f5 r0 = r6.f22072d
            if (r0 == 0) goto L29
            java.lang.String r1 = com.inmobi.media.Y5.f22106a
            kotlin.jvm.internal.r.f(r1, r7)
            java.lang.String r7 = "logTelemetryEvent is called: "
            java.lang.String r7 = r7.concat(r8)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C0894g5) r0
            r0.a(r1, r7)
        L29:
            com.inmobi.media.Ya r7 = r6.f22069a
            r7.getClass()
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.r.g(r8, r0)
            com.inmobi.media.fb r7 = r7.O
            if (r7 == 0) goto Leb
            kotlin.jvm.internal.r.g(r8, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.f22468f
            boolean r0 = r0.get()
            if (r0 == 0) goto L44
            goto Leb
        L44:
            java.util.concurrent.atomic.AtomicInteger r0 = r7.f22467e
            int r0 = r0.decrementAndGet()
            r1 = 1
            if (r0 > 0) goto L73
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.f22468f
            r8.set(r1)
            java.util.Map r8 = r7.a()
            long r0 = r7.f22464b
            java.util.concurrent.ScheduledExecutorService r7 = com.inmobi.media.Xc.f22080a
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r2 = r2 - r0
            java.lang.Long r7 = java.lang.Long.valueOf(r2)
            java.lang.String r9 = "latency"
            r8.put(r9, r7)
            com.inmobi.media.ic r7 = com.inmobi.media.C0931ic.f22580a
            com.inmobi.media.mc r7 = com.inmobi.media.EnumC0991mc.f22736a
            java.lang.String r9 = "TemplateEventDropped"
            com.inmobi.media.C0931ic.b(r9, r8, r7)
            goto Leb
        L73:
            if (r9 == 0) goto L97
            r0 = 0
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L82
            r2.<init>(r9)     // Catch: org.json.JSONException -> L82
            int r2 = r2.length()     // Catch: org.json.JSONException -> L82
            if (r2 != 0) goto L97
            goto L96
        L82:
            r9 = move-exception
            java.lang.String r2 = com.inmobi.media.C0931ic.f22581b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Error parsing JSON: "
            r3.<init>(r4)
            r3.append(r9)
            java.lang.String r9 = r3.toString()
            android.util.Log.e(r2, r9)
        L96:
            r9 = r0
        L97:
            com.inmobi.media.bb r0 = r7.f22463a
            com.inmobi.media.Y r0 = r0.f22275a
            java.lang.String r0 = r0.m()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r2 = "plType"
            xj.o r0 = xj.u.a(r2, r0)
            com.inmobi.media.bb r2 = r7.f22463a
            java.lang.String r2 = r2.f22276b
            java.lang.String r3 = "markupType"
            xj.o r2 = xj.u.a(r3, r2)
            java.lang.String r3 = com.inmobi.media.E3.q()
            java.lang.String r4 = "networkType"
            xj.o r3 = xj.u.a(r4, r3)
            r4 = 3
            xj.o[] r4 = new xj.o[r4]
            r5 = 0
            r4[r5] = r0
            r4[r1] = r2
            r0 = 2
            r4[r0] = r3
            java.util.Map r0 = yj.j0.k(r4)
            if (r9 == 0) goto Ld3
            java.lang.String r1 = "payload"
            r0.put(r1, r9)
        Ld3:
            com.inmobi.media.bb r9 = r7.f22463a
            java.lang.String r9 = r9.f22277c
            int r9 = r9.length()
            if (r9 <= 0) goto Le6
            com.inmobi.media.bb r7 = r7.f22463a
            java.lang.String r7 = r7.f22277c
            java.lang.String r9 = "metadataBlob"
            r0.put(r9, r7)
        Le6:
            com.inmobi.media.mc r7 = com.inmobi.media.EnumC0991mc.f22737b
            com.inmobi.media.C0931ic.b(r8, r0, r7)
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.X5.logTelemetryEvent(java.lang.String, java.lang.String, java.lang.String):void");
    }

    @JavascriptInterface
    public final void onAudioStateChanged(String str, int i10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str2, AbstractC1144x8.a(str2, "access$getTAG$p(...)", "onAudioStateChanged is called: ", i10));
        }
        B1.f21315b.getClass();
        B1 b12 = (B1) B1.f21316c.get(i10);
        if (b12 == null) {
            b12 = B1.f21317d;
        }
        if (b12 != B1.f21317d) {
            this.f22069a.getListener().a(b12);
        }
    }

    @JavascriptInterface
    public final void onOrientationChange(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, ">>> onOrientationChange() >>> This API is deprecated!");
        }
    }

    @JavascriptInterface
    public final void onUserAudioMuteInteraction(String str, boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "onAudioMuteInteraction is called: " + z10);
        }
        this.f22069a.getListener().a(z10);
    }

    @JavascriptInterface
    public final void onUserInteraction(String str, String str2) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "onUserInteraction called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 != null && !ya2.k()) {
            this.f22069a.a("onUserInteraction");
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
        if (interfaceC0879f52 != null) {
            String str4 = Y5.f22106a;
            ((C0894g5) interfaceC0879f52).a(str4, AbstractC0955k6.a(str4, "access$getTAG$p(...)", "onUserInteraction called. Params:", str2));
        }
        if (str2 == null) {
            try {
                this.f22069a.getListener().a(new HashMap());
                return;
            } catch (Exception e10) {
                this.f22069a.a(str, "Unexpected error", "onUserInteraction");
                InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
                if (interfaceC0879f53 != null) {
                    String str5 = Y5.f22106a;
                    ((C0894g5) interfaceC0879f53).b(str5, Ed.a(e10, AbstractC0940j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling onUserInteraction() signal from creative; ")));
                    return;
                }
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            HashMap hashMap = new HashMap();
            Iterator<String> keys = jSONObject.keys();
            kotlin.jvm.internal.r.f(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                kotlin.jvm.internal.r.e(next, "null cannot be cast to non-null type kotlin.String");
                String str6 = next;
                Object obj = jSONObject.get(str6);
                kotlin.jvm.internal.r.d(obj);
                hashMap.put(str6, obj);
            }
            try {
                try {
                    this.f22069a.getListener().a(hashMap);
                } catch (Exception e11) {
                    this.f22069a.a(str, "Unexpected error", "onUserInteraction");
                    InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
                    if (interfaceC0879f54 != null) {
                        String str7 = Y5.f22106a;
                        kotlin.jvm.internal.r.f(str7, "access$getTAG$p(...)");
                        ((C0894g5) interfaceC0879f54).b(str7, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e11.getMessage());
                    }
                }
            } catch (Exception e12) {
                this.f22069a.a(str, "Unexpected error", "onUserInteraction");
                InterfaceC0879f5 interfaceC0879f55 = this.f22072d;
                if (interfaceC0879f55 != null) {
                    String str8 = Y5.f22106a;
                    ((C0894g5) interfaceC0879f55).b(str8, Ed.a(e12, AbstractC0940j6.a(str8, "access$getTAG$p(...)", "SDK encountered unexpected error in handling onUserInteraction() signal from creative; ")));
                }
            }
        } catch (JSONException unused) {
            this.f22069a.getListener().a(new HashMap());
        }
    }

    @JavascriptInterface
    public final void open(final String str, final String str2) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "open called");
        }
        if (!this.f22069a.k()) {
            this.f22069a.a(com.vungle.ads.internal.presenter.i.OPEN);
            return;
        }
        Ya ya2 = this.f22069a;
        if (ya2.f22172z0) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str4, "open called on unloaded ad");
                return;
            }
            return;
        }
        ya2.i();
        AbstractC0886fc.a(new Runnable() { // from class: af.h4
            @Override // java.lang.Runnable
            public final void run() {
                X5.a(X5.this, str, str2);
            }
        });
    }

    @JavascriptInterface
    public final void openEmbedded(final String str, final String str2) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "openEmbedded called");
        }
        if (!this.f22069a.k()) {
            this.f22069a.a("openEmbedded");
            return;
        }
        Ya ya2 = this.f22069a;
        if (ya2.f22172z0) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str4, "openEmbedded called on unloaded ad");
                return;
            }
            return;
        }
        ya2.i();
        AbstractC0886fc.a(new Runnable() { // from class: af.a4
            @Override // java.lang.Runnable
            public final void run() {
                X5.b(X5.this, str, str2);
            }
        });
    }

    @JavascriptInterface
    public final void openExternal(String str, String url, String str2) {
        C1086t6 c1086t6;
        kotlin.jvm.internal.r.g(url, "url");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "open External");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str4, "Found a null instance of render view!");
            }
        } else if (!ya2.k()) {
            this.f22069a.a("openExternal");
        } else {
            this.f22069a.i();
            InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
            if (interfaceC0879f53 != null) {
                String str5 = Y5.f22106a;
                ((C0894g5) interfaceC0879f53).a(str5, AbstractC0955k6.a(str5, "access$getTAG$p(...)", "openExternal called with url: ", url));
            }
            C1100u6 c1100u6 = this.f22069a.getLandingPageHandler().f22797f;
            if (c1100u6 != null) {
                String a10 = C0970l6.a(url);
                C1015o6 landingPageHandler = this.f22069a.getLandingPageHandler();
                int i10 = landingPageHandler.f22799h + 1;
                landingPageHandler.f22799h = i10;
                c1086t6 = new C1086t6(c1100u6, a10, i10, 8);
            } else {
                c1086t6 = null;
            }
            if (c1086t6 != null) {
                c1086t6.f22940g = "EX_NATIVE";
            }
            C1015o6 landingPageHandler2 = this.f22069a.getLandingPageHandler();
            EnumC0910h6 funnelState = EnumC0910h6.f22522d;
            landingPageHandler2.getClass();
            kotlin.jvm.internal.r.g(funnelState, "funnelState");
            C0970l6.a(funnelState, c1086t6, (Integer) null, new C1000n6(landingPageHandler2));
            C1015o6 landingPageHandler3 = this.f22069a.getLandingPageHandler();
            landingPageHandler3.getClass();
            kotlin.jvm.internal.r.g("openExternal", "api");
            if (url != null) {
                landingPageHandler3.e(str, url, str2, c1086t6);
            } else if (str2 != null) {
                landingPageHandler3.e(str, str2, null, c1086t6);
            } else {
                EnumC0910h6 funnelState2 = EnumC0910h6.f22523e;
                kotlin.jvm.internal.r.g(funnelState2, "funnelState");
                C0970l6.a(funnelState2, c1086t6, (Integer) 2, (jk.p) new C1000n6(landingPageHandler3));
                Ra ra2 = landingPageHandler3.f22795d;
                if (ra2 != null) {
                    kotlin.jvm.internal.r.g("Empty url and fallback url", "message");
                    ra2.f21940a.a(str, "Empty url and fallback url", "openExternal");
                }
                InterfaceC0879f5 interfaceC0879f54 = landingPageHandler3.f22798g;
                if (interfaceC0879f54 != null) {
                    kotlin.jvm.internal.r.f("o6", "TAG");
                    ((C0894g5) interfaceC0879f54).b("o6", "Empty deeplink and fallback urls");
                }
            }
        }
    }

    @JavascriptInterface
    public final void openWithoutTracker(final String str, final String str2) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "openWithoutTracker called");
        }
        if (!this.f22069a.k()) {
            this.f22069a.a("openWithoutTracker");
        } else if (this.f22069a.f22172z0) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str4, "openWithoutTracker called on unloaded ad");
            }
        } else {
            AbstractC0886fc.a(new Runnable() { // from class: af.z3
                @Override // java.lang.Runnable
                public final void run() {
                    X5.c(X5.this, str, str2);
                }
            });
        }
    }

    @JavascriptInterface
    public final void ping(String str, String str2, boolean z10) {
        int i10;
        boolean z11;
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "ping called");
        }
        if (this.f22069a == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i11 = 0;
            boolean z12 = false;
            while (i11 <= length) {
                if (!z12) {
                    i10 = i11;
                } else {
                    i10 = length;
                }
                if (kotlin.jvm.internal.r.i(str2.charAt(i10), 32) <= 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z12) {
                    if (!z11) {
                        z12 = true;
                    } else {
                        i11++;
                    }
                } else if (!z11) {
                    break;
                } else {
                    length--;
                }
            }
            if (str2.subSequence(i11, length + 1).toString().length() != 0 && URLUtil.isValidUrl(str2)) {
                InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
                if (interfaceC0879f53 != null) {
                    String str5 = Y5.f22106a;
                    kotlin.jvm.internal.r.f(str5, "access$getTAG$p(...)");
                    ((C0894g5) interfaceC0879f53).a(str5, "JavaScript called ping() URL: >>> " + str2 + " <<<");
                }
                try {
                    C1096u2.f22993a.a(str2, z10, this.f22072d);
                    return;
                } catch (Exception e10) {
                    this.f22069a.a(str, "Unexpected error", "ping");
                    I6.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
                    InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
                    if (interfaceC0879f54 != null) {
                        String str6 = Y5.f22106a;
                        ((C0894g5) interfaceC0879f54).b(str6, Ed.a(e10, AbstractC0940j6.a(str6, "access$getTAG$p(...)", "SDK encountered unexpected error in handling ping() request from creative; ")));
                        return;
                    }
                    return;
                }
            }
        }
        this.f22069a.a(str, "Invalid URL:" + str2, "ping");
    }

    @JavascriptInterface
    public final void pingInWebView(String str, String str2, boolean z10) {
        int i10;
        boolean z11;
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "openInWebView called");
        }
        if (this.f22069a == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i11 = 0;
            boolean z12 = false;
            while (i11 <= length) {
                if (!z12) {
                    i10 = i11;
                } else {
                    i10 = length;
                }
                if (kotlin.jvm.internal.r.i(str2.charAt(i10), 32) <= 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z12) {
                    if (!z11) {
                        z12 = true;
                    } else {
                        i11++;
                    }
                } else if (!z11) {
                    break;
                } else {
                    length--;
                }
            }
            if (str2.subSequence(i11, length + 1).toString().length() != 0 && URLUtil.isValidUrl(str2)) {
                InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
                if (interfaceC0879f53 != null) {
                    String str5 = Y5.f22106a;
                    kotlin.jvm.internal.r.f(str5, "access$getTAG$p(...)");
                    ((C0894g5) interfaceC0879f53).a(str5, "JavaScript called pingInWebView() URL: >>> " + str2 + " <<<");
                }
                try {
                    C1096u2.f22993a.b(str2, z10, this.f22072d);
                    return;
                } catch (Exception e10) {
                    this.f22069a.a(str, "Unexpected error", "pingInWebView");
                    I6.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
                    InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
                    if (interfaceC0879f54 != null) {
                        String str6 = Y5.f22106a;
                        ((C0894g5) interfaceC0879f54).b(str6, Ed.a(e10, AbstractC0940j6.a(str6, "access$getTAG$p(...)", "SDK encountered unexpected error in handling pingInWebView() request from creative; ")));
                        return;
                    }
                    return;
                }
            }
        }
        this.f22069a.a(str, "Invalid URL:" + str2, "pingInWebView");
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
        if (r0 == false) goto L50;
     */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void playVideo(final java.lang.String r9, final java.lang.String r10) {
        /*
            r8 = this;
            com.inmobi.media.Ya r0 = r8.f22069a
            java.lang.String r1 = "access$getTAG$p(...)"
            if (r0 != 0) goto L17
            com.inmobi.media.f5 r9 = r8.f22072d
            if (r9 == 0) goto L16
            java.lang.String r10 = com.inmobi.media.Y5.f22106a
            kotlin.jvm.internal.r.f(r10, r1)
            com.inmobi.media.g5 r9 = (com.inmobi.media.C0894g5) r9
            java.lang.String r0 = "Found a null instance of render view!"
            r9.b(r10, r0)
        L16:
            return
        L17:
            if (r10 == 0) goto Lb3
            int r0 = r10.length()
            r2 = 1
            int r0 = r0 - r2
            r3 = 0
            r4 = r3
            r5 = r4
        L22:
            if (r4 > r0) goto L47
            if (r5 != 0) goto L28
            r6 = r4
            goto L29
        L28:
            r6 = r0
        L29:
            char r6 = r10.charAt(r6)
            r7 = 32
            int r6 = kotlin.jvm.internal.r.i(r6, r7)
            if (r6 > 0) goto L37
            r6 = r2
            goto L38
        L37:
            r6 = r3
        L38:
            if (r5 != 0) goto L41
            if (r6 != 0) goto L3e
            r5 = r2
            goto L22
        L3e:
            int r4 = r4 + 1
            goto L22
        L41:
            if (r6 != 0) goto L44
            goto L47
        L44:
            int r0 = r0 + (-1)
            goto L22
        L47:
            int r0 = r0 + r2
            java.lang.CharSequence r0 = r10.subSequence(r4, r0)
            java.lang.String r0 = r0.toString()
            int r0 = r0.length()
            if (r0 != 0) goto L57
            goto Lb3
        L57:
            java.lang.String r0 = "http"
            r2 = 2
            r4 = 0
            boolean r0 = kotlin.text.j.K(r10, r0, r3, r2, r4)
            if (r0 == 0) goto Lb3
            java.lang.String r0 = "mp4"
            boolean r0 = kotlin.text.j.w(r10, r0, r3, r2, r4)
            if (r0 != 0) goto L7a
            java.lang.String r0 = "avi"
            boolean r0 = kotlin.text.j.w(r10, r0, r3, r2, r4)
            if (r0 != 0) goto L7a
            java.lang.String r0 = "m4v"
            boolean r0 = kotlin.text.j.w(r10, r0, r3, r2, r4)
            if (r0 != 0) goto L7a
            goto Lb3
        L7a:
            com.inmobi.media.f5 r0 = r8.f22072d
            if (r0 == 0) goto L9b
            java.lang.String r2 = com.inmobi.media.Y5.f22106a
            kotlin.jvm.internal.r.f(r2, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "JavaScript called: playVideo ("
            r1.<init>(r3)
            r1.append(r10)
            r3 = 41
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.inmobi.media.g5 r0 = (com.inmobi.media.C0894g5) r0
            r0.a(r2, r1)
        L9b:
            android.os.Handler r0 = new android.os.Handler
            com.inmobi.media.Ya r1 = r8.f22069a
            android.content.Context r1 = r1.getContainerContext()
            android.os.Looper r1 = r1.getMainLooper()
            r0.<init>(r1)
            af.x3 r1 = new af.x3
            r1.<init>()
            r0.post(r1)
            return
        Lb3:
            com.inmobi.media.Ya r10 = r8.f22069a
            java.lang.String r0 = "Null or empty or invalid media playback URL supplied"
            java.lang.String r1 = "playVideo"
            r10.a(r9, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.X5.playVideo(java.lang.String, java.lang.String):void");
    }

    @JavascriptInterface
    public final void registerBackButtonPressedEventListener(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "registerBackButtonPressedEventListener called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            InterfaceC0879f5 interfaceC0879f53 = ya2.f22137i;
            if (interfaceC0879f53 != null) {
                String TAG = Ya.P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f53).a(TAG, "registerBackButtonPressedEventListener " + ya2);
            }
            ya2.C = str;
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "registerBackButtonPressedEventListener");
            InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
            if (interfaceC0879f54 != null) {
                String str4 = Y5.f22106a;
                ((C0894g5) interfaceC0879f54).b(str4, Ed.a(e10, AbstractC0940j6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerBackButtonPressedEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void registerDeviceMuteEventListener(String jsCallbackNamespace) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str = Y5.f22106a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str, "registerDeviceMuteEventListener called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str2 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str2, "Found a null instance of render view!");
            }
        } else if (jsCallbackNamespace != null) {
            try {
                C0881f7 mediaProcessor = ya2.getMediaProcessor();
                if (mediaProcessor != null) {
                    kotlin.jvm.internal.r.g(jsCallbackNamespace, "jsCallbackNamespace");
                    if (mediaProcessor.f22452d == null) {
                        S6 s62 = new S6(new C0836c7(mediaProcessor, jsCallbackNamespace));
                        mediaProcessor.f22452d = s62;
                        s62.b();
                    }
                }
            } catch (Exception e10) {
                this.f22069a.a(jsCallbackNamespace, "Unexpected error", "registerDeviceMuteEventListener");
                InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
                if (interfaceC0879f53 != null) {
                    String str3 = Y5.f22106a;
                    ((C0894g5) interfaceC0879f53).b(str3, Ed.a(e10, AbstractC0940j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerDeviceMuteEventListener() request from creative; ")));
                }
            }
        }
    }

    @JavascriptInterface
    public final void registerDeviceVolumeChangeEventListener(String jsCallbackNamespace) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str = Y5.f22106a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str, "registerDeviceVolumeChangeEventListener called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str2 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str2, "Found a null instance of render view!");
            }
        } else if (jsCallbackNamespace != null) {
            try {
                C0881f7 mediaProcessor = ya2.getMediaProcessor();
                if (mediaProcessor != null) {
                    kotlin.jvm.internal.r.g(jsCallbackNamespace, "jsCallbackNamespace");
                    Context d10 = Kb.d();
                    if (d10 != null && mediaProcessor.f22453e == null) {
                        S6 s62 = new S6(new C0851d7(mediaProcessor, jsCallbackNamespace, d10, new Handler(Looper.getMainLooper())));
                        mediaProcessor.f22453e = s62;
                        s62.b();
                    }
                }
            } catch (Exception e10) {
                this.f22069a.a(jsCallbackNamespace, "Unexpected error", "registerDeviceVolumeChangeEventListener");
                InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
                if (interfaceC0879f53 != null) {
                    String str3 = Y5.f22106a;
                    ((C0894g5) interfaceC0879f53).b(str3, Ed.a(e10, AbstractC0940j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerDeviceVolumeChangeEventListener() request from creative; ")));
                }
            }
        }
    }

    @JavascriptInterface
    public final void registerHeadphonePluggedEventListener(String jsCallbackNamespace) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str = Y5.f22106a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str, "registerHeadphonePluggedEventListener called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str2 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str2, "Found a null instance of render view!");
            }
        } else if (jsCallbackNamespace != null) {
            try {
                C0881f7 mediaProcessor = ya2.getMediaProcessor();
                if (mediaProcessor != null) {
                    kotlin.jvm.internal.r.g(jsCallbackNamespace, "jsCallbackNamespace");
                    if (mediaProcessor.f22454f == null) {
                        S6 s62 = new S6(new C0821b7(mediaProcessor, jsCallbackNamespace));
                        mediaProcessor.f22454f = s62;
                        s62.b();
                    }
                }
            } catch (Exception e10) {
                this.f22069a.a(jsCallbackNamespace, "Unexpected error", "registerHeadphonePluggedEventListener");
                InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
                if (interfaceC0879f53 != null) {
                    String str3 = Y5.f22106a;
                    ((C0894g5) interfaceC0879f53).b(str3, Ed.a(e10, AbstractC0940j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerHeadphonePluggedEventListener() request from creative; ")));
                }
            }
        }
    }

    @JavascriptInterface
    public final void saveBlob(String str, String str2) {
        Z1 z12;
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "saveBlob is called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = ya2.f22137i;
        if (interfaceC0879f53 != null) {
            String TAG = Ya.P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f53).a(TAG, "saveBlob");
        }
        if (str2 != null && (z12 = ya2.R) != null) {
            ((Q0) z12).a(str2, ya2.getImpressionId());
        }
    }

    @JavascriptInterface
    public final void saveContent(String str, String str2, String str3) {
        String G;
        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
            try {
                this.f22069a.b(str, str2, str3);
                return;
            } catch (Exception e10) {
                this.f22069a.a(str, "Unexpected error", "saveContent");
                InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
                if (interfaceC0879f5 != null) {
                    String str4 = Y5.f22106a;
                    ((C0894g5) interfaceC0879f5).b(str4, Ed.a(e10, AbstractC0940j6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling saveContent() request from creative; ")));
                    return;
                }
                return;
            }
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
        if (interfaceC0879f52 != null) {
            String str5 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str5, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f52).a(str5, "saveContent called with invalid parameters");
        }
        JSONObject jSONObject = new JSONObject();
        if (str3 == null) {
            str3 = "";
        }
        try {
            jSONObject.put("url", str3);
            jSONObject.put("reason", 8);
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
        G = kotlin.text.u.G(jSONObject2, "\"", "\\\"", false, 4, null);
        StringBuilder sb2 = new StringBuilder("sendSaveContentResult(\"saveContent_");
        if (str2 == null) {
            str2 = "";
        }
        sb2.append(str2);
        sb2.append("\", 'failed', \"");
        sb2.append(G);
        sb2.append("\");");
        this.f22069a.a(str, sb2.toString());
    }

    @JavascriptInterface
    public final void setAdContext(String str, String podAdContext) {
        kotlin.jvm.internal.r.g(podAdContext, "podAdContext");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str2, AbstractC0955k6.a(str2, "access$getTAG$p(...)", "setAdContext is called ", podAdContext));
        }
        Z adPodHandler = this.f22069a.getAdPodHandler();
        if (adPodHandler != null) {
            ((Q0) adPodHandler).d(podAdContext);
        }
    }

    @JavascriptInterface
    public final void setCloseEndCardTracker(String str, String str2) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "setCloseEndCardTracker is called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str4 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            ya2.setCloseEndCardTracker(str2);
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "getDownloadStatus");
            InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
            if (interfaceC0879f53 != null) {
                String str5 = Y5.f22106a;
                ((C0894g5) interfaceC0879f53).b(str5, Ed.a(e10, AbstractC0940j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling getDownloadStatus() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void setOrientationProperties(String str, final String orientationPropertiesString) {
        kotlin.jvm.internal.r.g(orientationPropertiesString, "orientationPropertiesString");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str2, AbstractC0955k6.a(str2, "access$getTAG$p(...)", "setOrientationProperties called: ", orientationPropertiesString));
        }
        if (this.f22069a.f22172z0) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "setOrientationProperties called on unloaded ad");
                return;
            }
            return;
        }
        new Handler(this.f22069a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: af.d4
            @Override // java.lang.Runnable
            public final void run() {
                X5.b(X5.this, orientationPropertiesString);
            }
        });
    }

    @JavascriptInterface
    public final void showAd(String str, int i10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str2, AbstractC1144x8.a(str2, "access$getTAG$p(...)", "showAd is called with index ", i10));
        }
        Ya ya2 = this.f22069a;
        InterfaceC0879f5 interfaceC0879f52 = ya2.f22137i;
        if (interfaceC0879f52 != null) {
            String TAG = Ya.P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG, "showPodAdAtIndex " + ya2 + ' ' + i10);
        }
        if (ya2.f22171z == qd.f22859c && ya2.V != null && !ya2.D.get()) {
            Z z10 = ya2.V;
            if (z10 != null) {
                z10.a(i10, ya2, ya2.getFullScreenActivity());
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = ya2.f22137i;
        if (interfaceC0879f53 != null) {
            String TAG2 = Ya.P0;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f53).b(TAG2, "Cannot show index pod ad as the current ad is not viewable");
        }
        ya2.b(false);
    }

    @JavascriptInterface
    public final void showAlert(String str, String alert) {
        kotlin.jvm.internal.r.g(alert, "alert");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str2, AbstractC0955k6.a(str2, "access$getTAG$p(...)", "showAlert: ", alert));
        }
    }

    @JavascriptInterface
    public final void showEndCard(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "showEndCard is called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = ya2.f22137i;
        if (interfaceC0879f53 != null) {
            String TAG = Ya.P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f53).a(TAG, "showEndCardFromInterActive");
        }
        InterfaceC1135x referenceContainer = ya2.getReferenceContainer();
        if (referenceContainer instanceof C1087t7) {
            ((C1087t7) referenceContainer).o();
        }
    }

    @JavascriptInterface
    public final void storePicture(String str, String str2) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str3, "storePicture is deprecated and no-op. ");
        }
    }

    @JavascriptInterface
    public final void submitAdReport(String str, String adQualityUrl, String enableUserAdReportScreenshot, String templateInfo) {
        kotlin.jvm.internal.r.g(adQualityUrl, "adQualityUrl");
        kotlin.jvm.internal.r.g(enableUserAdReportScreenshot, "enableUserAdReportScreenshot");
        kotlin.jvm.internal.r.g(templateInfo, "templateInfo");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "submitAdReport called");
        }
        this.f22069a.a(adQualityUrl, templateInfo, kotlin.jvm.internal.r.b(enableUserAdReportScreenshot, "1"));
    }

    @JavascriptInterface
    public final String supports(String str, String feature) {
        kotlin.jvm.internal.r.g(feature, "feature");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            ((C0894g5) interfaceC0879f5).a(str2, AbstractC0955k6.a(str2, "access$getTAG$p(...)", "Checking support for: ", feature));
        }
        String valueOf = String.valueOf(this.f22069a.e(feature));
        InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
        if (interfaceC0879f52 != null) {
            String str3 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f52).c(str3, "Message:" + feature + " support: " + valueOf);
        }
        return valueOf;
    }

    @JavascriptInterface
    public final long timeSinceShow(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "timeSinceShow is called");
        }
        Ya ya2 = this.f22069a;
        InterfaceC0879f5 interfaceC0879f52 = ya2.f22137i;
        if (interfaceC0879f52 != null) {
            String str3 = Ya.P0;
            ((C0894g5) interfaceC0879f52).c(str3, Wa.a(ya2, str3, "TAG", "timeSincePodShow "));
        }
        Z z10 = ya2.V;
        if (z10 != null) {
            return ((Q0) z10).A0();
        }
        return 0L;
    }

    @JavascriptInterface
    public final void unload(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "unload called");
        }
        try {
            this.f22069a.n();
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "unload");
            I6.a((byte) 1, "InMobi", "Failed to unload ad; SDK encountered an unexpected error");
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                ((C0894g5) interfaceC0879f52).b(str3, Ed.a(e10, AbstractC0940j6.a(str3, "access$getTAG$p(...)", "SDK encountered an expected error in handling the unload() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterBackButtonPressedEventListener(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "unregisterBackButtonPressedEventListener called");
        }
        Ya ya2 = this.f22069a;
        if (ya2 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            InterfaceC0879f5 interfaceC0879f53 = ya2.f22137i;
            if (interfaceC0879f53 != null) {
                String TAG = Ya.P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f53).a(TAG, "unregisterBackButtonPressedEventListener " + ya2);
            }
            ya2.C = null;
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "unregisterBackButtonPressedEventListener");
            InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
            if (interfaceC0879f54 != null) {
                String str4 = Y5.f22106a;
                ((C0894g5) interfaceC0879f54).b(str4, Ed.a(e10, AbstractC0940j6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterBackButtonPressedEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterDeviceMuteEventListener(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "unregisterDeviceMuteEventListener called");
        }
        if (this.f22069a == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
        if (interfaceC0879f53 != null) {
            String str4 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f53).a(str4, "Unregister device mute event listener ...");
        }
        try {
            C0881f7 mediaProcessor = this.f22069a.getMediaProcessor();
            if (mediaProcessor != null) {
                S6 s62 = mediaProcessor.f22452d;
                if (s62 != null) {
                    s62.a();
                }
                mediaProcessor.f22452d = null;
            }
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "unRegisterDeviceMuteEventListener");
            InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
            if (interfaceC0879f54 != null) {
                String str5 = Y5.f22106a;
                ((C0894g5) interfaceC0879f54).b(str5, Ed.a(e10, AbstractC0940j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterDeviceMuteEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterDeviceVolumeChangeEventListener(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "unregisterDeviceVolumeChangeEventListener called");
        }
        if (this.f22069a == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
        if (interfaceC0879f53 != null) {
            String str4 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f53).a(str4, "Unregister device volume change listener ...");
        }
        try {
            C0881f7 mediaProcessor = this.f22069a.getMediaProcessor();
            if (mediaProcessor != null) {
                S6 s62 = mediaProcessor.f22453e;
                if (s62 != null) {
                    s62.a();
                }
                mediaProcessor.f22453e = null;
            }
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "unregisterDeviceVolumeChangeEventListener");
            InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
            if (interfaceC0879f54 != null) {
                String str5 = Y5.f22106a;
                ((C0894g5) interfaceC0879f54).b(str5, Ed.a(e10, AbstractC0940j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterDeviceVolumeChangeEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterHeadphonePluggedEventListener(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "unregisterHeadphonePluggedEventListener called");
        }
        if (this.f22069a == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f22072d;
        if (interfaceC0879f53 != null) {
            String str4 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f53).a(str4, "Unregister headphone plugged event listener ...");
        }
        try {
            C0881f7 mediaProcessor = this.f22069a.getMediaProcessor();
            if (mediaProcessor != null) {
                S6 s62 = mediaProcessor.f22454f;
                if (s62 != null) {
                    s62.a();
                }
                mediaProcessor.f22454f = null;
            }
        } catch (Exception e10) {
            this.f22069a.a(str, "Unexpected error", "unregisterHeadphonePluggedEventListener");
            InterfaceC0879f5 interfaceC0879f54 = this.f22072d;
            if (interfaceC0879f54 != null) {
                String str5 = Y5.f22106a;
                ((C0894g5) interfaceC0879f54).b(str5, Ed.a(e10, AbstractC0940j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterHeadphonePluggedEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void useCustomClose(final String str, final boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str2 = Y5.f22106a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "useCustomClose called:" + z10);
        }
        new Handler(this.f22069a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: af.c4
            @Override // java.lang.Runnable
            public final void run() {
                X5.b(X5.this, z10, str);
            }
        });
    }

    @JavascriptInterface
    public final void zoom(String jsCallbackNamespace, final int i10) {
        kotlin.jvm.internal.r.g(jsCallbackNamespace, "jsCallbackNamespace");
        InterfaceC0879f5 interfaceC0879f5 = this.f22072d;
        if (interfaceC0879f5 != null) {
            String str = Y5.f22106a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str, "zoom is called " + jsCallbackNamespace + ' ' + i10);
        }
        AbstractC0886fc.a(new Runnable() { // from class: af.g4
            @Override // java.lang.Runnable
            public final void run() {
                X5.a(X5.this, i10);
            }
        });
    }

    public static final void c(X5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            this$0.f22069a.p();
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f5 = this$0.f22072d;
            if (interfaceC0879f5 != null) {
                String str = Y5.f22106a;
                ((C0894g5) interfaceC0879f5).b(str, Ed.a(e10, AbstractC0940j6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in getting/setting default position; ")));
            }
        }
    }

    public final void a(final String str, final String str2, final int i10, final float f10, final boolean z10, final C1086t6 c1086t6) {
        if (c1086t6 != null) {
            c1086t6.f22940g = "IN_CUSTOM";
        }
        new Handler(this.f22069a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: af.f4
            @Override // java.lang.Runnable
            public final void run() {
                X5.a(X5.this, c1086t6, str2, i10, str, f10, z10);
            }
        });
    }

    public static final void a(X5 this$0, C1086t6 c1086t6, String expandInput, int i10, String str, float f10, boolean z10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(expandInput, "$expandInput");
        try {
            if (this$0.f22069a.getEmbeddedBrowserJSCallbacks() == null) {
                InterfaceC0879f5 interfaceC0879f5 = this$0.f22072d;
                if (interfaceC0879f5 != null) {
                    String str2 = Y5.f22106a;
                    kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                    ((C0894g5) interfaceC0879f5).b(str2, "Found a null instance of EmbeddedBrowserJSCallback instance to customExpand");
                }
                C1015o6 landingPageHandler = this$0.f22069a.getLandingPageHandler();
                EnumC0910h6 funnelState = EnumC0910h6.f22523e;
                landingPageHandler.getClass();
                kotlin.jvm.internal.r.g(funnelState, "funnelState");
                C0970l6.a(funnelState, c1086t6, (Integer) 8002, (jk.p) new C1000n6(landingPageHandler));
                return;
            }
            InterfaceC0879f5 interfaceC0879f52 = this$0.f22072d;
            if (interfaceC0879f52 != null) {
                String str3 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).a(str3, "Custom expand called. Url: " + expandInput);
            }
            R3 r32 = R3.values()[i10];
            if (r32 == R3.f21922a) {
                int a10 = this$0.f22069a.getLandingPageHandler().a("customExpand", str, expandInput, c1086t6, null);
                InterfaceC0879f5 interfaceC0879f53 = this$0.f22072d;
                if (interfaceC0879f53 != null) {
                    String str4 = Y5.f22106a;
                    kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                    ((C0894g5) interfaceC0879f53).a(str4, "processCustomExpandRequest: " + a10);
                }
                if (a10 == 3) {
                    S3 embeddedBrowserJSCallbacks = this$0.f22069a.getEmbeddedBrowserJSCallbacks();
                    if (embeddedBrowserJSCallbacks != null) {
                        ((N4) embeddedBrowserJSCallbacks).a(expandInput, r32, f10, z10, this$0.f22069a.getViewTouchTimestamp(), c1086t6);
                    }
                    C1015o6 landingPageHandler2 = this$0.f22069a.getLandingPageHandler();
                    EnumC0910h6 funnelState2 = EnumC0910h6.f22524f;
                    landingPageHandler2.getClass();
                    kotlin.jvm.internal.r.g(funnelState2, "funnelState");
                    C0970l6.a(funnelState2, c1086t6, (Integer) null, new C1000n6(landingPageHandler2));
                    Ra ra2 = this$0.f22069a.getLandingPageHandler().f22795d;
                    if (ra2 != null) {
                        Ya.a(ra2.f21940a, "customExpand", str, expandInput);
                        return;
                    }
                    return;
                }
                S3 embeddedBrowserJSCallbacks2 = this$0.f22069a.getEmbeddedBrowserJSCallbacks();
                if (embeddedBrowserJSCallbacks2 != null) {
                    P4.a(((N4) embeddedBrowserJSCallbacks2).f21753a);
                    return;
                }
                return;
            }
            S3 embeddedBrowserJSCallbacks3 = this$0.f22069a.getEmbeddedBrowserJSCallbacks();
            if (embeddedBrowserJSCallbacks3 != null) {
                ((N4) embeddedBrowserJSCallbacks3).a(expandInput, r32, f10, z10, this$0.f22069a.getViewTouchTimestamp(), c1086t6);
            }
            C1015o6 landingPageHandler3 = this$0.f22069a.getLandingPageHandler();
            EnumC0910h6 funnelState3 = EnumC0910h6.f22524f;
            landingPageHandler3.getClass();
            kotlin.jvm.internal.r.g(funnelState3, "funnelState");
            C0970l6.a(funnelState3, c1086t6, (Integer) null, new C1000n6(landingPageHandler3));
            Ra ra3 = this$0.f22069a.getLandingPageHandler().f22795d;
            if (ra3 != null) {
                Ya.a(ra3.f21940a, "customExpand", str, expandInput);
            }
        } catch (Exception e10) {
            this$0.f22069a.a(str, "Unexpected error", "customExpand");
            C1015o6 landingPageHandler4 = this$0.f22069a.getLandingPageHandler();
            EnumC0910h6 funnelState4 = EnumC0910h6.f22523e;
            landingPageHandler4.getClass();
            kotlin.jvm.internal.r.g(funnelState4, "funnelState");
            C0970l6.a(funnelState4, c1086t6, (Integer) 9, (jk.p) new C1000n6(landingPageHandler4));
            I6.a((byte) 1, "InMobi", "Failed to custom expand ad; SDK encountered an unexpected error");
            InterfaceC0879f5 interfaceC0879f54 = this$0.f22072d;
            if (interfaceC0879f54 != null) {
                String str5 = Y5.f22106a;
                ((C0894g5) interfaceC0879f54).b(str5, Ed.a(e10, AbstractC0940j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling customExpand() request; ")));
            }
        }
    }

    public static final void b(X5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            this$0.f22069a.o();
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f5 = this$0.f22072d;
            if (interfaceC0879f5 != null) {
                String str = Y5.f22106a;
                ((C0894g5) interfaceC0879f5).b(str, Ed.a(e10, AbstractC0940j6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in getting/setting current position; ")));
            }
        }
    }

    public static final void b(X5 this$0, String json) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(json, "$orientationPropertiesString");
        K9 op = this$0.f22069a.getOrientationProperties();
        if (op != null) {
            kotlin.jvm.internal.r.g(json, "json");
            kotlin.jvm.internal.r.g(op, "op");
            K9 k92 = new K9();
            k92.f21623d = json;
            try {
                JSONObject jSONObject = new JSONObject(json);
                String optString = jSONObject.optString("forceOrientation", op.f21621b);
                kotlin.jvm.internal.r.f(optString, "optString(...)");
                kotlin.jvm.internal.r.g(optString, "<set-?>");
                k92.f21621b = optString;
                k92.f21620a = jSONObject.optBoolean("allowOrientationChange", op.f21620a);
                String optString2 = jSONObject.optString(BoxOrder.FIELD_DIRECTION, op.f21622c);
                kotlin.jvm.internal.r.f(optString2, "optString(...)");
                kotlin.jvm.internal.r.g(optString2, "<set-?>");
                k92.f21622c = optString2;
                if (!kotlin.jvm.internal.r.b(k92.f21621b, b9.h.D) && !kotlin.jvm.internal.r.b(k92.f21621b, b9.h.C)) {
                    kotlin.jvm.internal.r.g("none", "<set-?>");
                    k92.f21621b = "none";
                }
                if (!kotlin.jvm.internal.r.b(k92.f21622c, "left") && !kotlin.jvm.internal.r.b(k92.f21622c, "right")) {
                    kotlin.jvm.internal.r.g("right", "<set-?>");
                    k92.f21622c = "right";
                }
            } catch (JSONException unused) {
                k92 = null;
            }
            this$0.f22071c = k92;
        }
        K9 k93 = this$0.f22071c;
        if (k93 != null) {
            Ya ya2 = this$0.f22069a;
            kotlin.jvm.internal.r.d(k93);
            ya2.setOrientationProperties(k93);
        }
    }

    public static final void b(X5 this$0, boolean z10, String str) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            this$0.f22069a.e(z10);
        } catch (Exception e10) {
            this$0.f22069a.a(str, "Unexpected error", "useCustomClose");
            InterfaceC0879f5 interfaceC0879f5 = this$0.f22072d;
            if (interfaceC0879f5 != null) {
                String str2 = Y5.f22106a;
                ((C0894g5) interfaceC0879f5).b(str2, Ed.a(e10, AbstractC0940j6.a(str2, "access$getTAG$p(...)", "SDK encountered internal error in handling useCustomClose() request from creative; ")));
            }
        }
    }

    public static final void a(X5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (this$0.f22069a.getEmbeddedBrowserJSCallbacks() == null) {
            InterfaceC0879f5 interfaceC0879f5 = this$0.f22072d;
            if (interfaceC0879f5 != null) {
                String str = Y5.f22106a;
                kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f5).b(str, "Found a null instance of EmbeddedBrowserJSCallback instance to closeCustomExpand");
                return;
            }
            return;
        }
        S3 embeddedBrowserJSCallbacks = this$0.f22069a.getEmbeddedBrowserJSCallbacks();
        if (embeddedBrowserJSCallbacks != null) {
            P4.a(((N4) embeddedBrowserJSCallbacks).f21753a);
        }
    }

    public static final void a(X5 this$0, String str) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            InterfaceC1135x referenceContainer = this$0.f22069a.getReferenceContainer();
            if (referenceContainer != null) {
                referenceContainer.a();
            }
        } catch (Exception e10) {
            this$0.f22069a.a(str, "Unexpected error", com.vungle.ads.internal.presenter.i.CLOSE);
            I6.a((byte) 1, "InMobi", "Failed to close ad; SDK encountered an unexpected error");
            InterfaceC0879f5 interfaceC0879f5 = this$0.f22072d;
            if (interfaceC0879f5 != null) {
                String str2 = Y5.f22106a;
                ((C0894g5) interfaceC0879f5).b(str2, Ed.a(e10, AbstractC0940j6.a(str2, "access$getTAG$p(...)", "SDK encountered an expected error in handling the close() request from creative; ")));
            }
        }
    }

    public static final void a(X5 this$0, boolean z10, String str) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            this$0.f22069a.d(z10);
        } catch (Exception e10) {
            this$0.f22069a.a(str, "Unexpected error", "disableCloseRegion");
            InterfaceC0879f5 interfaceC0879f5 = this$0.f22072d;
            if (interfaceC0879f5 != null) {
                String str2 = Y5.f22106a;
                ((C0894g5) interfaceC0879f5).b(str2, Ed.a(e10, AbstractC0940j6.a(str2, "access$getTAG$p(...)", "SDK encountered unexpected error in handling disableCloseRegion() request from creative; ")));
            }
        }
    }

    public static final void a(X5 this$0, int i10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f22069a.setInitialScale(i10);
    }
}
