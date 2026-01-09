package com.inmobi.media;

import android.content.ComponentName;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import android.webkit.WebView;
import androidx.window.embedding.ActivityRule;
import androidx.window.embedding.RuleController;
import com.box.androidsdk.content.models.BoxEvent;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.api.GoogleApiClient;
import com.iab.omid.library.inmobi.Omid;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.Tc;
import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import d2.ActivityRule;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Tc {

    /* renamed from: b */
    public static boolean f21982b;

    /* renamed from: a */
    public static final Tc f21981a = new Tc();

    /* renamed from: c */
    public static final Sc f21983c = new Sc();

    public static final /* synthetic */ void a(Tc tc2) {
        tc2.getClass();
        b();
    }

    public static final void b(Context context) {
        kotlin.jvm.internal.r.g(context, "$context");
        kotlin.jvm.internal.r.f("Tc", "TAG");
        try {
            kotlin.jvm.internal.r.g(context, "context");
            WebView webView = new WebView(context);
            webView.setWebViewClient(new Id());
            webView.clearCache(true);
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public static final void d(Context context) {
        boolean z10;
        Set c10;
        C0865e6 c0865e6;
        String str;
        Context d10;
        JSONObject jSONObject;
        kotlin.jvm.internal.r.g(context, "$context");
        Lb lb2 = Lb.f21688a;
        if (lb2.b(context) && AbstractC1070s4.a(context).isEmpty()) {
            lb2.a(context, false);
        }
        C0832c3 c0832c3 = C0832c3.f22299a;
        kotlin.jvm.internal.r.d("c3");
        LinkedList linkedList = new LinkedList(R1.a((Y2) Db.f21417d.getValue(), null, null, null, null, null, null, 63));
        C0832c3.f22300b = linkedList;
        Object clone = linkedList.clone();
        kotlin.jvm.internal.r.e(clone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        C0832c3.f22301c = (LinkedList) clone;
        ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
        kotlin.jvm.internal.r.g("AdQualityComponent", "tag");
        kotlin.jvm.internal.r.g("starting", "message");
        Log.i("AdQualityComponent", "starting");
        if (C0859e0.f22423d == null) {
            C0859e0.f22423d = new C0829c0(C0859e0.f22424e);
        }
        C0829c0 c0829c0 = C0859e0.f22423d;
        if (c0829c0 == null) {
            kotlin.jvm.internal.r.x("executor");
            c0829c0 = null;
        }
        if (!c0829c0.f22290b.get()) {
            C0829c0 c0829c02 = C0859e0.f22423d;
            if (c0829c02 == null) {
                kotlin.jvm.internal.r.x("executor");
                c0829c02 = null;
            }
            c0829c02.a();
        } else {
            kotlin.jvm.internal.r.g("AdQualityComponent", "tag");
            kotlin.jvm.internal.r.g("already started", "message");
            Log.i("AdQualityComponent", "already started");
        }
        AbstractC1099u5.b();
        AbstractC1099u5.a();
        O3 o32 = N3.f21744a;
        LinkedHashMap linkedHashMap = K2.f21604a;
        AdConfig adConfig = (AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null);
        C1024p0 adReqDeprecateChecker = adConfig.getAdReqDeprecateChecker();
        if (adReqDeprecateChecker != null) {
            z10 = adReqDeprecateChecker.a(true);
        } else {
            z10 = true;
        }
        N3.f21748e = z10;
        N3.e();
        if (adConfig.getRendering().getEnableImmersive()) {
            if (N3.f21752i && (d10 = Kb.d()) != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6 a10 = AbstractC0850d6.a(d10, "display_info_store");
                kotlin.jvm.internal.r.g("safe_area", b9.h.W);
                String string = a10.f22432a.getString("safe_area", null);
                if (string != null) {
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (JSONException unused) {
                        kotlin.jvm.internal.r.f("N3", "TAG");
                    }
                    N3.f21749f = jSONObject;
                    kotlin.jvm.internal.r.f("N3", "TAG");
                    Objects.toString(N3.f21749f);
                }
                jSONObject = null;
                N3.f21749f = jSONObject;
                kotlin.jvm.internal.r.f("N3", "TAG");
                Objects.toString(N3.f21749f);
            }
            if (N3.f21752i) {
                if (N3.f() != null) {
                    kotlin.jvm.internal.r.f("N3", "TAG");
                } else {
                    Context d11 = Kb.d();
                    if (d11 != null) {
                        ConcurrentHashMap concurrentHashMap2 = C0865e6.f22431b;
                        C0865e6 a11 = AbstractC0850d6.a(d11, "display_info_store");
                        kotlin.jvm.internal.r.g("nav_bar_type", b9.h.W);
                        int i10 = a11.f22432a.getInt("nav_bar_type", -1);
                        Integer valueOf = Integer.valueOf(i10);
                        N3.f21750g = valueOf;
                        if (i10 == -1) {
                            valueOf = null;
                        }
                        N3.f21750g = valueOf;
                        kotlin.jvm.internal.r.f("N3", "TAG");
                    }
                }
            }
        }
        String str2 = C0884fa.f22458a;
        try {
            Context d12 = Kb.d();
            if (d12 != null && C0884fa.f22460c.getPurchases().getInapp()) {
                Context d13 = Kb.d();
                if (d13 != null) {
                    ConcurrentHashMap concurrentHashMap3 = C0865e6.f22431b;
                    c0865e6 = AbstractC0850d6.a(d13, "purchase_store");
                } else {
                    c0865e6 = null;
                }
                if (c0865e6 != null) {
                    kotlin.jvm.internal.r.g("purchase_pref", b9.h.W);
                    str = c0865e6.f22432a.getString("purchase_pref", null);
                } else {
                    str = null;
                }
                if (str != null) {
                    C0884fa.f22458a = str;
                }
                if (C0884fa.a(d12)) {
                    C0884fa.f22461d = 1;
                    C1132wa c1132wa = new C1132wa();
                    C0884fa.f22459b = c1132wa;
                    c1132wa.a(d12, new C0854da());
                }
            }
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
        b();
        kotlin.jvm.internal.r.g(context, "context");
        try {
            kotlin.jvm.internal.g0.b(d2.a.class).e();
            kotlin.jvm.internal.g0.b(ActivityRule.class).e();
            kotlin.jvm.internal.g0.b(RuleController.class).e();
            c10 = yj.q0.c(new d2.a(new ComponentName(context, InMobiAdActivity.class), null));
            RuleController.Companion.getInstance(context).addRule(new ActivityRule.Builder(c10).setAlwaysExpand(true).build());
        } catch (NoClassDefFoundError unused2) {
        }
        try {
            C1053r1.f22864a.c();
            C1053r1.a();
        } catch (Exception unused3) {
            kotlin.jvm.internal.r.f("Tc", "TAG");
        }
        Lb.f21688a.a(context, "10.8.3");
        f21982b = true;
    }

    public final boolean c() {
        try {
            kotlin.jvm.internal.g0.b(androidx.browser.customtabs.c.class).e();
            kotlin.jvm.internal.g0.b(Omid.class).e();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    public final void e(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        C0920i1.f22552a.a(context, f21983c);
    }

    public final void a(final Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        try {
            Lb lb2 = Lb.f21688a;
            if (lb2.a(context) == null || !kotlin.jvm.internal.r.b(lb2.a(context), "10.8.3")) {
                P6 p62 = (P6) AbstractC0983m4.f22708d.getValue();
                Runnable runnable = new Runnable() { // from class: af.j3
                    @Override // java.lang.Runnable
                    public final void run() {
                        Tc.b(context);
                    }
                };
                p62.getClass();
                kotlin.jvm.internal.r.g(runnable, "runnable");
                p62.f21825a.post(runnable);
                lb2.a(context, AbstractC1070s4.b(context));
                Kb kb2 = Kb.f21625a;
                Context applicationContext = context.getApplicationContext();
                kotlin.jvm.internal.r.f(applicationContext, "getApplicationContext(...)");
                kb2.a(applicationContext);
            }
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public final void c(final Context context) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        int i10;
        kotlin.jvm.internal.r.g(context, "context");
        if (f21982b) {
            return;
        }
        LinkedHashMap linkedHashMap = K2.f21604a;
        I2.a();
        C0931ic.c();
        Jc.f21599a.a();
        AppSetIdInfo appSetIdInfo = AbstractC0860e1.f22425a;
        xj.j jVar = AbstractC0999n5.f22765a;
        E3.f21428a.v();
        int i11 = AbstractC0839ca.f22337a;
        Context d10 = Kb.d();
        int i12 = Integer.MIN_VALUE;
        if (i11 != Integer.MIN_VALUE) {
            AbstractC0839ca.f22337a = i11;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_age", i11, false, 4, (Object) null);
            }
        }
        String str = AbstractC0839ca.f22339c;
        Context d11 = Kb.d();
        if (str != null) {
            AbstractC0839ca.f22339c = str;
            if (d11 != null) {
                ConcurrentHashMap concurrentHashMap2 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d11, "user_info_store"), "user_age_group", str, false, 4, (Object) null);
            }
        }
        String str2 = AbstractC0839ca.f22340d;
        Context d12 = Kb.d();
        AbstractC0839ca.f22340d = str2;
        if (d12 != null && str2 != null) {
            ConcurrentHashMap concurrentHashMap3 = C0865e6.f22431b;
            C0865e6.a(AbstractC0850d6.a(d12, "user_info_store"), "user_area_code", str2, false, 4, (Object) null);
        }
        String str3 = AbstractC0839ca.f22341e;
        Context d13 = Kb.d();
        if (str3 != null) {
            AbstractC0839ca.f22341e = str3;
            if (d13 != null) {
                ConcurrentHashMap concurrentHashMap4 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d13, "user_info_store"), "user_post_code", str3, false, 4, (Object) null);
            }
        }
        String str4 = AbstractC0839ca.f22342f;
        Context d14 = Kb.d();
        if (str4 != null) {
            AbstractC0839ca.f22342f = str4;
            if (d14 != null) {
                ConcurrentHashMap concurrentHashMap5 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d14, "user_info_store"), "user_city_code", str4, false, 4, (Object) null);
            }
        }
        String str5 = AbstractC0839ca.f22343g;
        Context d15 = Kb.d();
        if (str5 != null) {
            AbstractC0839ca.f22343g = str5;
            if (d15 != null) {
                ConcurrentHashMap concurrentHashMap6 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d15, "user_info_store"), "user_state_code", str5, false, 4, (Object) null);
            }
        }
        String str6 = AbstractC0839ca.f22344h;
        Context d16 = Kb.d();
        if (str6 != null) {
            AbstractC0839ca.f22344h = str6;
            if (d16 != null) {
                ConcurrentHashMap concurrentHashMap7 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d16, "user_info_store"), "user_country_code", str6, false, 4, (Object) null);
            }
        }
        int i13 = AbstractC0839ca.f22345i;
        Context d17 = Kb.d();
        if (i13 != Integer.MIN_VALUE) {
            AbstractC0839ca.f22345i = i13;
            if (d17 != null) {
                ConcurrentHashMap concurrentHashMap8 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d17, "user_info_store"), "user_yob", i13, false, 4, (Object) null);
            }
        }
        String str7 = AbstractC0839ca.f22346j;
        Context d18 = Kb.d();
        if (str7 != null) {
            AbstractC0839ca.f22346j = str7;
            if (d18 != null) {
                ConcurrentHashMap concurrentHashMap9 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d18, "user_info_store"), "user_gender", str7, false, 4, (Object) null);
            }
        }
        String str8 = AbstractC0839ca.f22347k;
        Context d19 = Kb.d();
        if (str8 != null) {
            AbstractC0839ca.f22347k = str8;
            if (d19 != null) {
                ConcurrentHashMap concurrentHashMap10 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d19, "user_info_store"), "user_education", str8, false, 4, (Object) null);
            }
        }
        String str9 = AbstractC0839ca.f22348l;
        Context d20 = Kb.d();
        if (str9 != null) {
            AbstractC0839ca.f22348l = str9;
            if (d20 != null) {
                ConcurrentHashMap concurrentHashMap11 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d20, "user_info_store"), "user_language", str9, false, 4, (Object) null);
            }
        }
        String str10 = AbstractC0839ca.f22349m;
        Context d21 = Kb.d();
        if (str10 != null) {
            AbstractC0839ca.f22349m = str10;
            if (d21 != null) {
                ConcurrentHashMap concurrentHashMap12 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d21, "user_info_store"), "user_interest", str10, false, 4, (Object) null);
            }
        }
        Location location = AbstractC0839ca.f22350n;
        Context d22 = Kb.d();
        if (location != null) {
            AbstractC0839ca.f22350n = location;
            if (d22 != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(location.getLatitude());
                sb2.append(',');
                sb2.append(location.getLongitude());
                sb2.append(',');
                sb2.append((int) location.getAccuracy());
                sb2.append(',');
                sb2.append(location.getTime());
                String sb3 = sb2.toString();
                ConcurrentHashMap concurrentHashMap13 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d22, "user_info_store"), "user_location", sb3, false, 4, (Object) null);
            }
        }
        if (AbstractC0839ca.f22337a == Integer.MIN_VALUE) {
            Context d23 = Kb.d();
            if (d23 == null) {
                i10 = Integer.MIN_VALUE;
            } else {
                ConcurrentHashMap concurrentHashMap14 = C0865e6.f22431b;
                C0865e6 a10 = AbstractC0850d6.a(d23, "user_info_store");
                kotlin.jvm.internal.r.g("user_age", b9.h.W);
                i10 = a10.f22432a.getInt("user_age", Integer.MIN_VALUE);
            }
            AbstractC0839ca.f22337a = i10;
        }
        String str11 = null;
        if (AbstractC0839ca.f22339c == null) {
            Context d24 = Kb.d();
            if (d24 == null) {
                string9 = null;
            } else {
                ConcurrentHashMap concurrentHashMap15 = C0865e6.f22431b;
                C0865e6 a11 = AbstractC0850d6.a(d24, "user_info_store");
                kotlin.jvm.internal.r.g("user_age_group", b9.h.W);
                string9 = a11.f22432a.getString("user_age_group", null);
            }
            AbstractC0839ca.f22339c = string9;
        }
        if (AbstractC0839ca.f22340d == null) {
            Context d25 = Kb.d();
            if (d25 == null) {
                string8 = null;
            } else {
                ConcurrentHashMap concurrentHashMap16 = C0865e6.f22431b;
                C0865e6 a12 = AbstractC0850d6.a(d25, "user_info_store");
                kotlin.jvm.internal.r.g("user_area_code", b9.h.W);
                string8 = a12.f22432a.getString("user_area_code", null);
            }
            AbstractC0839ca.f22340d = string8;
        }
        if (AbstractC0839ca.f22341e == null) {
            Context d26 = Kb.d();
            if (d26 == null) {
                string7 = null;
            } else {
                ConcurrentHashMap concurrentHashMap17 = C0865e6.f22431b;
                C0865e6 a13 = AbstractC0850d6.a(d26, "user_info_store");
                kotlin.jvm.internal.r.g("user_post_code", b9.h.W);
                string7 = a13.f22432a.getString("user_post_code", null);
            }
            AbstractC0839ca.f22341e = string7;
        }
        if (AbstractC0839ca.f22342f == null) {
            Context d27 = Kb.d();
            if (d27 == null) {
                string6 = null;
            } else {
                ConcurrentHashMap concurrentHashMap18 = C0865e6.f22431b;
                C0865e6 a14 = AbstractC0850d6.a(d27, "user_info_store");
                kotlin.jvm.internal.r.g("user_city_code", b9.h.W);
                string6 = a14.f22432a.getString("user_city_code", null);
            }
            AbstractC0839ca.f22342f = string6;
        }
        if (AbstractC0839ca.f22343g == null) {
            Context d28 = Kb.d();
            if (d28 == null) {
                string5 = null;
            } else {
                ConcurrentHashMap concurrentHashMap19 = C0865e6.f22431b;
                C0865e6 a15 = AbstractC0850d6.a(d28, "user_info_store");
                kotlin.jvm.internal.r.g("user_state_code", b9.h.W);
                string5 = a15.f22432a.getString("user_state_code", null);
            }
            AbstractC0839ca.f22343g = string5;
        }
        if (AbstractC0839ca.f22344h == null) {
            Context d29 = Kb.d();
            if (d29 == null) {
                string4 = null;
            } else {
                ConcurrentHashMap concurrentHashMap20 = C0865e6.f22431b;
                C0865e6 a16 = AbstractC0850d6.a(d29, "user_info_store");
                kotlin.jvm.internal.r.g("user_country_code", b9.h.W);
                string4 = a16.f22432a.getString("user_country_code", null);
            }
            AbstractC0839ca.f22344h = string4;
        }
        if (AbstractC0839ca.f22345i == Integer.MIN_VALUE) {
            Context d30 = Kb.d();
            if (d30 != null) {
                ConcurrentHashMap concurrentHashMap21 = C0865e6.f22431b;
                C0865e6 a17 = AbstractC0850d6.a(d30, "user_info_store");
                kotlin.jvm.internal.r.g("user_yob", b9.h.W);
                i12 = a17.f22432a.getInt("user_yob", Integer.MIN_VALUE);
            }
            AbstractC0839ca.f22345i = i12;
        }
        if (AbstractC0839ca.f22346j == null) {
            Context d31 = Kb.d();
            if (d31 == null) {
                string3 = null;
            } else {
                ConcurrentHashMap concurrentHashMap22 = C0865e6.f22431b;
                C0865e6 a18 = AbstractC0850d6.a(d31, "user_info_store");
                kotlin.jvm.internal.r.g("user_gender", b9.h.W);
                string3 = a18.f22432a.getString("user_gender", null);
            }
            AbstractC0839ca.f22346j = string3;
        }
        if (AbstractC0839ca.f22347k == null) {
            Context d32 = Kb.d();
            if (d32 == null) {
                string2 = null;
            } else {
                ConcurrentHashMap concurrentHashMap23 = C0865e6.f22431b;
                C0865e6 a19 = AbstractC0850d6.a(d32, "user_info_store");
                kotlin.jvm.internal.r.g("user_education", b9.h.W);
                string2 = a19.f22432a.getString("user_education", null);
            }
            AbstractC0839ca.f22347k = string2;
        }
        if (AbstractC0839ca.f22348l == null) {
            Context d33 = Kb.d();
            if (d33 == null) {
                string = null;
            } else {
                ConcurrentHashMap concurrentHashMap24 = C0865e6.f22431b;
                C0865e6 a20 = AbstractC0850d6.a(d33, "user_info_store");
                kotlin.jvm.internal.r.g("user_language", b9.h.W);
                string = a20.f22432a.getString("user_language", null);
            }
            AbstractC0839ca.f22348l = string;
        }
        if (AbstractC0839ca.f22349m == null) {
            Context d34 = Kb.d();
            if (d34 != null) {
                ConcurrentHashMap concurrentHashMap25 = C0865e6.f22431b;
                C0865e6 a21 = AbstractC0850d6.a(d34, "user_info_store");
                kotlin.jvm.internal.r.g("user_interest", b9.h.W);
                str11 = a21.f22432a.getString("user_interest", null);
            }
            AbstractC0839ca.f22349m = str11;
        }
        AbstractC0839ca.b();
        AbstractC0839ca.c();
        Kb.a(new Runnable() { // from class: af.i3
            @Override // java.lang.Runnable
            public final void run() {
                Tc.d(context);
            }
        });
    }

    public static void b() {
        try {
            Jc.f21599a.a();
            AppSetIdInfo appSetIdInfo = AbstractC0860e1.f22425a;
            LinkedHashMap linkedHashMap = K2.f21604a;
            I2.a();
            C1096u2.f22993a.h();
            C0931ic.c();
            Qb.f21917a.a();
            Fd fd2 = Fd.f21505a;
            C1053r1.f22864a.c();
            Ea.f21469c.set(true);
            Ea.b();
            Kb.f().a(new int[]{2, 1, 100, 151, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 152}, Ea.f21473g);
            C1127w5.f23075a.a();
            C0931ic.b("SessionStarted", new HashMap(), EnumC0991mc.f22736a);
            C0841cc.b();
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("Tc", "TAG");
            kotlin.jvm.internal.r.f("Tc", "TAG");
            I6.a((byte) 2, "Tc", "SDK encountered unexpected error while starting internal components");
        }
    }

    public static final void a() {
        try {
            if (K2.f21606c.getAndSet(false)) {
                kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
                ((E2) K2.f21605b.getValue()).sendEmptyMessage(5);
            }
            C0931ic.f22583d.set(false);
            C0893g4 c0893g4 = C0931ic.f22585f;
            if (c0893g4 != null) {
                ScheduledExecutorService scheduledExecutorService = c0893g4.f22482h;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
                c0893g4.f22482h = null;
                c0893g4.f22479e.set(false);
                c0893g4.f22480f.set(true);
                c0893g4.f22481g.clear();
                c0893g4.f22483i = null;
            }
            C0931ic.f22585f = null;
            C0931ic.f22588i = null;
            Kb.f().a(C0931ic.f22587h);
            synchronized (Qb.f21917a) {
                kotlin.jvm.internal.r.f("Qb", "TAG");
                C1156y6 c1156y6 = C1156y6.f23125a;
                if (C1156y6.c()) {
                    LocationManager locationManager = C1156y6.f23126b;
                    if (locationManager != null) {
                        locationManager.removeUpdates(c1156y6);
                    }
                    GoogleApiClient googleApiClient = C1156y6.f23128d;
                    if (googleApiClient != null) {
                        googleApiClient.disconnect();
                    }
                }
                C1156y6.f23128d = null;
            }
            C1053r1.f22873j.set(true);
            C1053r1.d();
            Ea.f21469c.set(false);
            Kb.f().a(Ea.f21473g);
            Ea.f21468b = null;
            A3 a32 = C1127w5.f23077c;
            if (a32 != null) {
                for (AbstractC1167z3 abstractC1167z3 : a32.f21302c) {
                    abstractC1167z3.b();
                }
            }
            C0895g6 c0895g6 = C1127w5.f23078d;
            C0893g4 c0893g42 = c0895g6.f22487b;
            if (c0893g42 != null) {
                ScheduledExecutorService scheduledExecutorService2 = c0893g42.f22482h;
                if (scheduledExecutorService2 != null) {
                    scheduledExecutorService2.shutdownNow();
                }
                c0893g42.f22482h = null;
                c0893g42.f22479e.set(false);
                c0893g42.f22480f.set(true);
                c0893g42.f22481g.clear();
                c0893g42.f22483i = null;
            }
            c0895g6.f22487b = null;
            Kb.f().a(c0895g6.f22489d);
            C0841cc.a();
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("Tc", "TAG");
            kotlin.jvm.internal.r.f("Tc", "TAG");
            I6.a((byte) 1, "Tc", "SDK encountered unexpected error while stopping internal components");
        }
    }
}
