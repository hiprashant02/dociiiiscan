package com.inmobi.media;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.C1087t7;
import com.ironsource.b9;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* renamed from: com.inmobi.media.t7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1087t7 implements InterfaceC1135x, Application.ActivityLifecycleCallbacks {
    public boolean A;
    public int B;
    public C1087t7 C;
    public boolean D;
    public D7 E;
    public String F;
    public Intent G;
    public Ya H;
    public Ya I;
    public C1087t7 J;
    public byte K;
    public C1073s7 L;
    public final A M;
    public final C1031p7 N;
    public final C0971l7 O;
    public final C1046q7 P;
    public final C0956k7 Q;
    public LinkedHashMap R;
    public final String S;
    public final C1016o7 T;

    /* renamed from: a  reason: collision with root package name */
    public final byte f22941a;

    /* renamed from: b  reason: collision with root package name */
    public final P7 f22942b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22943c;

    /* renamed from: d  reason: collision with root package name */
    public final Set f22944d;

    /* renamed from: e  reason: collision with root package name */
    public final long f22945e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f22946f;

    /* renamed from: g  reason: collision with root package name */
    public final String f22947g;

    /* renamed from: h  reason: collision with root package name */
    public final Z2 f22948h;

    /* renamed from: i  reason: collision with root package name */
    public final C1100u6 f22949i;

    /* renamed from: j  reason: collision with root package name */
    public final InterfaceC0879f5 f22950j;

    /* renamed from: k  reason: collision with root package name */
    public final xj.j f22951k;

    /* renamed from: l  reason: collision with root package name */
    public final C1059r7 f22952l;

    /* renamed from: m  reason: collision with root package name */
    public final String f22953m;

    /* renamed from: n  reason: collision with root package name */
    public final HashSet f22954n;

    /* renamed from: o  reason: collision with root package name */
    public final ArrayList f22955o;

    /* renamed from: p  reason: collision with root package name */
    public AbstractC0977ld f22956p;

    /* renamed from: q  reason: collision with root package name */
    public C0852d8 f22957q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f22958r;

    /* renamed from: s  reason: collision with root package name */
    public final AdConfig f22959s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f22960t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f22961u;

    /* renamed from: v  reason: collision with root package name */
    public C1087t7 f22962v;

    /* renamed from: w  reason: collision with root package name */
    public O0 f22963w;

    /* renamed from: x  reason: collision with root package name */
    public WeakReference f22964x;

    /* renamed from: y  reason: collision with root package name */
    public int f22965y;

    /* renamed from: z  reason: collision with root package name */
    public WeakReference f22966z;

    public C1087t7(Context context, byte b10, P7 mNativeDataModel, String impressionId, Set set, AdConfig adConfig, long j10, boolean z10, String creativeId, Z2 z22, C1100u6 c1100u6, InterfaceC0879f5 interfaceC0879f5) {
        xj.j a10;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(mNativeDataModel, "mNativeDataModel");
        kotlin.jvm.internal.r.g(impressionId, "impressionId");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        kotlin.jvm.internal.r.g(creativeId, "creativeId");
        this.f22941a = b10;
        this.f22942b = mNativeDataModel;
        this.f22943c = impressionId;
        this.f22944d = set;
        this.f22945e = j10;
        this.f22946f = z10;
        this.f22947g = creativeId;
        this.f22948h = z22;
        this.f22949i = c1100u6;
        this.f22950j = interfaceC0879f5;
        a10 = xj.l.a(C1001n7.f22769a);
        this.f22951k = a10;
        this.f22952l = new C1059r7(this);
        this.f22953m = C1087t7.class.getSimpleName();
        this.f22954n = new HashSet();
        this.f22955o = new ArrayList();
        this.f22959s = adConfig;
        this.f22962v = this;
        this.f22964x = new WeakReference(null);
        this.f22965y = -1;
        this.N = new C1031p7(this);
        this.O = new C0971l7(this);
        this.P = new C1046q7(this);
        this.Q = new C0956k7(this);
        this.f22964x = new WeakReference(context);
        Kb.a(context, this);
        H7 h72 = mNativeDataModel.f21831e;
        if (h72 != null) {
            h72.f21538y = System.currentTimeMillis();
        }
        this.K = (byte) -1;
        this.M = A.f21288a;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: af.x6
            @Override // java.lang.Runnable
            public final void run() {
                C1087t7.a(C1087t7.this);
            }
        });
        this.S = "native";
        this.T = new C1016o7(this);
    }

    public final D7 a(P7 p72, D7 asset) {
        kotlin.jvm.internal.r.g(asset, "asset");
        if (p72 == null) {
            return null;
        }
        String str = asset.f21392h;
        if (str.length() == 0) {
            asset.f21395k = (byte) 0;
            return asset;
        }
        String[] strArr = (String[]) new kotlin.text.h("\\|").d(str, 0).toArray(new String[0]);
        if (strArr.length == 1) {
            asset.f21395k = a(strArr[0]);
            return asset;
        }
        D7 m10 = p72.m(strArr[0]);
        if (m10 == null) {
            return a(p72.f21833g, asset);
        }
        if (kotlin.jvm.internal.r.b(m10, asset)) {
            return null;
        }
        m10.f21395k = a(strArr[1]);
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String str2 = this.f22953m;
            StringBuilder a10 = AbstractC0940j6.a(str2, "TAG", "Referenced asset (");
            a10.append(m10.f21386b);
            a10.append(')');
            ((C0894g5) interfaceC0879f5).a(str2, a10.toString());
        }
        return m10;
    }

    public final D7 b(P7 p72, D7 d72) {
        InterfaceC0879f5 interfaceC0879f5;
        if (p72 == null) {
            return null;
        }
        String str = d72.f21400p;
        String str2 = d72.f21401q;
        D7 a10 = a(d72, p72, str);
        if (a10 == null) {
            a10 = a(d72, p72, str2);
        }
        if (a10 != null && (interfaceC0879f5 = this.f22950j) != null) {
            String str3 = this.f22953m;
            StringBuilder a11 = AbstractC0940j6.a(str3, "TAG", "Referenced asset (");
            a11.append(a10.f21386b);
            a11.append(')');
            ((C0894g5) interfaceC0879f5).a(str3, a11.toString());
        }
        return a10;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final boolean c() {
        return this.f22960t;
    }

    public final Context d() {
        Activity f10 = f();
        return f10 != null ? f10 : (Context) this.f22964x.get();
    }

    public final Activity f() {
        WeakReference weakReference = this.f22966z;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public final View g() {
        AbstractC0977ld abstractC0977ld = this.f22956p;
        if (abstractC0977ld != null) {
            return abstractC0977ld.b();
        }
        return null;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final AdConfig getAdConfig() {
        return this.f22959s;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final String getAdType() {
        return this.S;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public String getCreativeId() {
        return this.f22947g;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final Object getDataModel() {
        return this.f22942b;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public InterfaceC1121w getFullScreenEventsListener() {
        return this.N;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public String getImpressionId() {
        return this.f22943c;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final String getMarkupType() {
        return "inmobiJson";
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final byte getPlacementType() {
        return this.f22941a;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public View getVideoContainerView() {
        return null;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public AbstractC0992md getViewableAd() {
        C1173z9 c1173z9;
        AbstractC0977ld e92;
        Context j10 = j();
        if (this.f22956p == null && j10 != null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
            if (interfaceC0879f5 != null) {
                String TAG = this.f22953m;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).c(TAG, "fireLoadedAndServedBeacons");
            }
            H7 h72 = this.f22942b.f21831e;
            if (h72 != null) {
                HashMap a10 = a(h72);
                a((byte) 1, a10);
                a((byte) 2, a10);
            }
            this.f22956p = new C1057r5(j10, this, new C1022od(this, this.H, this.f22950j), this.f22950j);
            Set<Hc> set = this.f22944d;
            if (set != null) {
                for (Hc hc2 : set) {
                    try {
                        if (hc2.f21543a == 3) {
                            InterfaceC0879f5 interfaceC0879f52 = this.f22950j;
                            if (interfaceC0879f52 != null) {
                                String TAG2 = this.f22953m;
                                kotlin.jvm.internal.r.f(TAG2, "TAG");
                                ((C0894g5) interfaceC0879f52).a(TAG2, "OMID tracker");
                            }
                            Object obj = hc2.f21544b.get("omidAdSession");
                            if (obj instanceof C1173z9) {
                                c1173z9 = (C1173z9) obj;
                            } else {
                                c1173z9 = null;
                            }
                            AbstractC0977ld abstractC0977ld = this.f22956p;
                            if (c1173z9 != null && abstractC0977ld != null) {
                                if (this.K == 0) {
                                    e92 = new D9(this, abstractC0977ld, c1173z9, this.f22950j);
                                } else {
                                    e92 = new E9(this, abstractC0977ld, c1173z9, this.f22950j);
                                }
                                this.f22956p = e92;
                            } else {
                                InterfaceC0879f5 interfaceC0879f53 = this.f22950j;
                                if (interfaceC0879f53 != null) {
                                    String TAG3 = this.f22953m;
                                    kotlin.jvm.internal.r.f(TAG3, "TAG");
                                    ((C0894g5) interfaceC0879f53).b(TAG3, "Did not find a OMID ad session; the OMID decorator will not be applied.");
                                }
                            }
                        }
                    } catch (Exception e10) {
                        InterfaceC0879f5 interfaceC0879f54 = this.f22950j;
                        if (interfaceC0879f54 != null) {
                            String str = this.f22953m;
                            ((C0894g5) interfaceC0879f54).b(str, Ed.a(e10, AbstractC0940j6.a(str, "TAG", "Exception occurred while creating the Display viewable ad : ")));
                        }
                        C1127w5 c1127w5 = C1127w5.f23075a;
                        C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                    }
                }
            }
        }
        return this.f22956p;
    }

    public final C0852d8 h() {
        X7 x72;
        AbstractC0977ld abstractC0977ld = this.f22956p;
        X7 x73 = null;
        if (abstractC0977ld != null) {
            x72 = abstractC0977ld.c();
        } else {
            x72 = null;
        }
        if (x72 instanceof X7) {
            x73 = x72;
        }
        if (x73 != null) {
            this.f22957q = x73.f22077e;
        }
        return this.f22957q;
    }

    public rd i() {
        return this.T;
    }

    public final Context j() {
        if (1 != this.f22941a && !k()) {
            return (Context) this.f22964x.get();
        }
        return f();
    }

    public boolean k() {
        if (this.f22941a == 0 && f() != null) {
            return true;
        }
        return false;
    }

    public void l() {
        AbstractC0977ld abstractC0977ld;
        Z0 z02;
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, b9.h.f23647t0);
        }
        this.f22961u = true;
        C1088t8 a10 = a(g());
        if (a10 != null) {
            a10.b();
        }
        C0852d8 h10 = h();
        if (h10 != null && (z02 = h10.f22398l) != null) {
            z02.a();
        }
        Context d10 = d();
        if (d10 != null && (abstractC0977ld = this.f22956p) != null) {
            abstractC0977ld.a(d10, (byte) 1);
        }
    }

    public final void m() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "reportFirstPageRendered");
        }
        H7 b10 = this.f22942b.b(0);
        if (!this.f22954n.contains(0) && b10 != null && !this.f22960t) {
            this.f22954n.add(0);
            b10.f21538y = System.currentTimeMillis();
            if (this.f22958r) {
                HashMap a10 = a(b10);
                InterfaceC0879f5 interfaceC0879f52 = this.f22950j;
                if (interfaceC0879f52 != null) {
                    String TAG2 = this.f22953m;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f52).a(TAG2, "Page-view impression record request");
                }
                b10.a("page_view", a10, (C0971l7) null, this.f22950j);
                return;
            }
            this.f22955o.add(b10);
        }
    }

    public boolean n() {
        return false;
    }

    public final void o() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: af.y6
            @Override // java.lang.Runnable
            public final void run() {
                C1087t7.d(C1087t7.this);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onActivityDestroyed");
        }
        AbstractC0977ld abstractC0977ld = this.f22956p;
        if (abstractC0977ld != null) {
            abstractC0977ld.a(activity, (byte) 2);
        }
        Z2 z22 = this.f22948h;
        if (z22 != null) {
            z22.b();
        }
        Context context = (Context) this.f22964x.get();
        if (context instanceof Activity) {
            ((Activity) context).getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        AbstractC0977ld abstractC0977ld;
        kotlin.jvm.internal.r.g(activity, "activity");
        if (kotlin.jvm.internal.r.b(d(), activity)) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
            if (interfaceC0879f5 != null) {
                String TAG = this.f22953m;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).c(TAG, b9.h.f23649u0);
            }
            this.f22961u = false;
            C1088t8 a10 = a(g());
            if (a10 != null) {
                a10.c();
            }
            p();
            Context d10 = d();
            if (d10 != null && (abstractC0977ld = this.f22956p) != null) {
                abstractC0977ld.a(d10, (byte) 0);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        if (kotlin.jvm.internal.r.b(d(), activity)) {
            l();
        }
    }

    public final void p() {
        Z0 z02;
        C0852d8 h10 = h();
        if (h10 != null && (z02 = h10.f22398l) != null && !z02.f22180c) {
            z02.f22180c = true;
            z02.a(z02.f22179b);
        }
    }

    public final void q() {
        O0 o02;
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "unlockRewards");
        }
        if (n()) {
            this.A = true;
            HashMap rewards = this.f22942b.f21834h;
            if (rewards != null && (o02 = this.f22963w) != null) {
                kotlin.jvm.internal.r.g(rewards, "rewards");
                InterfaceC0879f5 interfaceC0879f52 = o02.f21777a.f21876j;
                if (interfaceC0879f52 != null) {
                    String e10 = Q0.e();
                    kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f52).a(e10, "onAdRewardsUnlocked");
                }
                if (!o02.f21777a.Z()) {
                    E0 e02 = (E0) o02.f21778b.get();
                    if (e02 != null) {
                        e02.b(new HashMap(rewards));
                        return;
                    }
                    InterfaceC0879f5 interfaceC0879f53 = o02.f21777a.f21876j;
                    if (interfaceC0879f53 != null) {
                        ((C0894g5) interfaceC0879f53).b("InMobi", "Listener was garbage collected.Unable to give callback");
                    }
                }
            }
        }
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final void setFullScreenActivityContext(Activity activity) {
        this.f22966z = new WeakReference(activity);
    }

    public static final void d(C1087t7 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.A = true;
        this$0.b((D7) null);
    }

    public void c(D7 asset) {
        C1088t8 a10;
        ValueAnimator valueAnimator;
        kotlin.jvm.internal.r.g(asset, "asset");
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "triggerAssetAction");
        }
        byte b10 = asset.f21395k;
        if (b10 == 0 || b10 == 5) {
            return;
        }
        if (b10 == 2) {
            this.A = true;
            Ya ya2 = this.H;
            if (ya2 != null) {
                InterfaceC0879f5 interfaceC0879f52 = ya2.f22137i;
                if (interfaceC0879f52 != null) {
                    String TAG2 = Ya.P0;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f52).a(TAG2, "skipToInterActive");
                }
                ya2.b("window.imraid.broadcastEvent('skip');");
            }
            C1088t8 a11 = a(g());
            if (a11 != null) {
                a11.b();
            }
            b(asset);
            Z2 z22 = this.f22948h;
            if (z22 == null || z22.f22187g.get()) {
                return;
            }
            z22.f22184d.f22370h = 1;
            kotlin.jvm.internal.r.d(z22.f22183c);
        } else if (b10 == 3) {
            try {
                Ya ya3 = this.H;
                if (ya3 != null) {
                    InterfaceC0879f5 interfaceC0879f53 = ya3.f22137i;
                    if (interfaceC0879f53 != null) {
                        String TAG3 = Ya.P0;
                        kotlin.jvm.internal.r.f(TAG3, "TAG");
                        ((C0894g5) interfaceC0879f53).a(TAG3, "replayToInterActive");
                    }
                    ya3.b("window.imraid.broadcastEvent('replay');");
                }
                View g10 = g();
                if (g10 != null) {
                    ViewParent parent = g10.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(g10);
                    }
                }
                C1087t7 c1087t7 = this.f22962v;
                C1087t7 c1087t72 = c1087t7 instanceof C1087t7 ? c1087t7 : null;
                if (c1087t72 != null && (a10 = a(c1087t72.g())) != null && (valueAnimator = a10.f22980n) != null && valueAnimator.isRunning()) {
                    valueAnimator.setCurrentPlayTime(a10.f22972f * 1000);
                    a10.f22978l = 360 * 1.0f;
                    a10.invalidate();
                }
                if (!kotlin.jvm.internal.r.b("VIDEO", asset.f21387c)) {
                    InterfaceC0879f5 interfaceC0879f54 = this.f22950j;
                    if (interfaceC0879f54 != null) {
                        String TAG4 = this.f22953m;
                        kotlin.jvm.internal.r.f(TAG4, "TAG");
                        ((C0894g5) interfaceC0879f54).b(TAG4, "Action 3 not valid for asset of type: " + asset.f21387c);
                    }
                } else if (c1087t7 instanceof A8) {
                    View videoContainerView = ((A8) c1087t7).getVideoContainerView();
                    M8 m82 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                    if (m82 != null) {
                        L8 videoView = m82.getVideoView();
                        Object tag = videoView.getTag();
                        C8 c82 = tag instanceof C8 ? (C8) tag : null;
                        if (c82 != null) {
                            if (c82.c()) {
                                videoView.k();
                            } else {
                                videoView.c();
                            }
                        } else if (1 == this.f22941a) {
                            videoView.k();
                        } else {
                            videoView.c();
                        }
                        if (c82 != null) {
                            a(c82);
                        }
                        videoView.start();
                    }
                }
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f55 = this.f22950j;
                if (interfaceC0879f55 != null) {
                    String str = this.f22953m;
                    ((C0894g5) interfaceC0879f55).b(str, Ed.a(e10, AbstractC0940j6.a(str, "TAG", "Encountered unexpected error in handling replay action on video: ")));
                }
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in replaying video");
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            }
        } else if (b10 == 1) {
            try {
                Ya ya4 = this.H;
                if (ya4 != null) {
                    InterfaceC0879f5 interfaceC0879f56 = ya4.f22137i;
                    if (interfaceC0879f56 != null) {
                        String TAG5 = Ya.P0;
                        kotlin.jvm.internal.r.f(TAG5, "TAG");
                        ((C0894g5) interfaceC0879f56).a(TAG5, "closeToInterActive");
                    }
                    ya4.b("window.imraid.broadcastEvent('close');");
                }
                a();
            } catch (Exception e11) {
                InterfaceC0879f5 interfaceC0879f57 = this.f22950j;
                if (interfaceC0879f57 != null) {
                    String str2 = this.f22953m;
                    ((C0894g5) interfaceC0879f57).b(str2, Ed.a(e11, AbstractC0940j6.a(str2, "TAG", "Encountered unexpected error in handling exit action on video: ")));
                }
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in exiting video");
                C1127w5 c1127w52 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e11, BoxEvent.TYPE));
            }
        } else if (b10 == 4) {
            try {
                if (this.f22941a == 0) {
                    InterfaceC0879f5 interfaceC0879f58 = this.f22950j;
                    if (interfaceC0879f58 != null) {
                        String TAG6 = this.f22953m;
                        kotlin.jvm.internal.r.f(TAG6, "TAG");
                        ((C0894g5) interfaceC0879f58).c(TAG6, "launchFullscreen");
                    }
                    C1087t7 c10 = c(this);
                    if (c10 == null) {
                        return;
                    }
                    O0 o02 = c10.f22963w;
                    if (o02 != null) {
                        o02.e();
                    }
                    A a12 = this.M;
                    int hashCode = hashCode();
                    C0986m7 c0986m7 = new C0986m7(this, c10);
                    a12.getClass();
                    A.a(hashCode, c0986m7);
                }
            } catch (Exception e12) {
                InterfaceC0879f5 interfaceC0879f59 = this.f22950j;
                if (interfaceC0879f59 != null) {
                    String str3 = this.f22953m;
                    ((C0894g5) interfaceC0879f59).b(str3, Ed.a(e12, AbstractC0940j6.a(str3, "TAG", "Encountered unexpected error in handling fullscreen action ")));
                }
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in launching fullscreen ad");
                C1127w5 c1127w53 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e12, BoxEvent.TYPE));
            }
        } else {
            this.A = true;
            Ya ya5 = this.H;
            if (ya5 != null) {
                InterfaceC0879f5 interfaceC0879f510 = ya5.f22137i;
                if (interfaceC0879f510 != null) {
                    String TAG7 = Ya.P0;
                    kotlin.jvm.internal.r.f(TAG7, "TAG");
                    ((C0894g5) interfaceC0879f510).a(TAG7, "skipToInterActive");
                }
                ya5.b("window.imraid.broadcastEvent('skip');");
            }
            C1088t8 a13 = a(g());
            if (a13 != null) {
                a13.b();
            }
            b(asset);
        }
    }

    public void b(View view) {
        O0 o02;
        if (this.f22958r || this.f22960t) {
            return;
        }
        this.f22958r = true;
        Z2 z22 = this.f22948h;
        if (z22 != null) {
            z22.a();
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "A viewable impression is reported on ad view.");
        }
        H7 h72 = this.f22942b.f21831e;
        if (h72 != null) {
            h72.a("Impression", a(h72), this.O, this.f22950j);
        }
        m();
        Iterator it2 = this.f22955o.iterator();
        while (it2.hasNext()) {
            D7 d72 = (D7) it2.next();
            HashMap a10 = a(d72);
            InterfaceC0879f5 interfaceC0879f52 = this.f22950j;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.f22953m;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).a(TAG2, "Page-view impression record request");
            }
            d72.a("page_view", a10, (C0971l7) null, this.f22950j);
        }
        this.f22955o.clear();
        AbstractC0977ld abstractC0977ld = this.f22956p;
        if (abstractC0977ld != null) {
            abstractC0977ld.a((byte) 0);
        }
        C1087t7 c10 = c(this);
        if (c10 == null || (o02 = c10.f22963w) == null) {
            return;
        }
        o02.f();
    }

    public final void a(Context context) {
        this.f22964x = new WeakReference(context);
        Kb.a(context, this);
    }

    public static final void a(C1087t7 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        A a10 = this$0.M;
        int hashCode = this$0.hashCode();
        C1046q7 c1046q7 = this$0.P;
        a10.getClass();
        A.a(hashCode, c1046q7);
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final void e() {
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final void a(byte b10, Map map) {
        H7 h72;
        if (this.f22960t || b10 == 0 || b10 == 3) {
            return;
        }
        if (b10 == 1) {
            H7 h73 = this.f22942b.f21831e;
            if (h73 != null) {
                InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
                if (interfaceC0879f5 != null) {
                    String TAG = this.f22953m;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).a(TAG, "reportAdLoad");
                }
                h73.a("load", (HashMap) map, (C0971l7) null, this.f22950j);
            }
        } else if (b10 != 2 || (h72 = this.f22942b.f21831e) == null) {
        } else {
            InterfaceC0879f5 interfaceC0879f52 = this.f22950j;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.f22953m;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).a(TAG2, "reportAdServed");
            }
            h72.a("client_fill", (HashMap) map, (C0971l7) null, this.f22950j);
        }
    }

    public static final void b(C1087t7 it2) {
        kotlin.jvm.internal.r.g(it2, "$it");
        A a10 = it2.M;
        int hashCode = it2.hashCode();
        C1046q7 c1046q7 = it2.P;
        a10.getClass();
        A.a(hashCode, c1046q7);
    }

    public final void a(View view, D7 asset) {
        String str;
        O0 o02;
        kotlin.jvm.internal.r.g(asset, "asset");
        if (this.f22960t) {
            return;
        }
        m();
        D7 b10 = b(this.f22942b, asset);
        if (b10 != null) {
            HashMap a10 = a(b10);
            a(b10, a10);
            if (!kotlin.jvm.internal.r.b(b10, asset)) {
                a(asset, a10);
            }
        } else {
            InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
            if (interfaceC0879f5 != null) {
                String TAG = this.f22953m;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).b(TAG, "Couldn't find an asset reference for this asset click URL");
            }
            a(asset, a(asset));
        }
        C1087t7 c10 = c(this);
        if (c10 == null) {
            return;
        }
        String str2 = asset.f21400p;
        if (str2 != null) {
            int length = str2.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = kotlin.jvm.internal.r.i(str2.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            str = AbstractC0926i7.a(length, 1, str2, i10);
        } else {
            str = null;
        }
        if (AbstractC1152y2.a(str) && (o02 = c10.f22963w) != null) {
            o02.a();
        }
        D7 a11 = a(this.f22942b, asset);
        if (a11 != null) {
            if (view != null && kotlin.jvm.internal.r.b("VIDEO", a11.f21387c) && 5 == a11.f21395k) {
                view.setVisibility(4);
                asset.f21406v = 4;
            }
            c(a11);
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22950j;
        if (interfaceC0879f52 != null) {
            String TAG2 = this.f22953m;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f52).b(TAG2, "Couldn't find an asset reference for this asset action! Ignoring the asset action ...");
        }
    }

    public final void b(D7 d72) {
        AbstractC0992md viewableAd;
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "showEndCard");
        }
        C1087t7 c1087t7 = this.J;
        if (c1087t7 != null && g() != null) {
            try {
                View g10 = g();
                ViewGroup viewGroup = g10 instanceof ViewGroup ? (ViewGroup) g10 : null;
                View a10 = (viewGroup == null || (viewableAd = c1087t7.getViewableAd()) == null) ? null : viewableAd.a(null, viewGroup, false);
                if (a10 != null) {
                    if (viewGroup != null) {
                        viewGroup.addView(a10);
                    }
                    a10.setClickable(true);
                    c1087t7.p();
                    if (d72 instanceof C8) {
                        InterfaceC0962kd d10 = ((C8) d72).d();
                        C0812ad c0812ad = d10 != null ? ((C0947jd) d10).f22627j : null;
                        if (c0812ad == null) {
                            return;
                        }
                        c0812ad.f22249g = true;
                        return;
                    }
                    return;
                }
                InterfaceC0879f5 interfaceC0879f52 = this.f22950j;
                if (interfaceC0879f52 != null) {
                    String TAG2 = this.f22953m;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f52).b(TAG2, "Could not inflate the end card. Closing the ad");
                }
                a();
                return;
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f53 = this.f22950j;
                if (interfaceC0879f53 != null) {
                    String TAG3 = this.f22953m;
                    kotlin.jvm.internal.r.f(TAG3, "TAG");
                    ((C0894g5) interfaceC0879f53).a(TAG3, "Failed to show end card Exception", e10);
                }
                a();
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                return;
            }
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f22950j;
        if (interfaceC0879f54 != null) {
            String TAG4 = this.f22953m;
            kotlin.jvm.internal.r.f(TAG4, "TAG");
            ((C0894g5) interfaceC0879f54).b(TAG4, "End card container is null; end card will not be shown");
        }
        I6.a((byte) 2, "InMobi", "Failed to show end card");
        a();
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public void b() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "destroyContainer");
        }
        if (this.f22960t) {
            return;
        }
        this.f22960t = true;
        Z2 z22 = this.f22948h;
        if (z22 != null) {
            z22.b();
        }
        this.f22965y = -1;
        C1087t7 c1087t7 = this.C;
        if (c1087t7 != null) {
            c1087t7.a();
        }
        this.f22963w = null;
        C0852d8 h10 = h();
        if (h10 != null) {
            Z0 z02 = h10.f22398l;
            Iterator it2 = z02.f22179b.iterator();
            while (it2.hasNext()) {
                ((Y0) it2.next()).f22092a.cancel();
            }
            z02.f22179b.clear();
            h10.f22400n = true;
            h10.f22395i.clear();
            h10.f22402p = null;
            InterfaceC0972l8 interfaceC0972l8 = h10.f22396j;
            if (interfaceC0972l8 != null) {
                interfaceC0972l8.destroy();
            }
            h10.f22396j = null;
        }
        this.f22957q = null;
        this.f22955o.clear();
        AbstractC0977ld abstractC0977ld = this.f22956p;
        if (abstractC0977ld != null) {
            abstractC0977ld.e();
        }
        AbstractC0977ld abstractC0977ld2 = this.f22956p;
        if (abstractC0977ld2 != null) {
            abstractC0977ld2.a();
        }
        Context context = (Context) this.f22964x.get();
        if (context instanceof Activity) {
            ((Activity) context).getApplication().unregisterActivityLifecycleCallbacks(this);
        }
        this.f22964x.clear();
        WeakReference weakReference = this.f22966z;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.H = null;
        C1087t7 c1087t72 = this.J;
        if (c1087t72 != null) {
            c1087t72.b();
        }
        this.J = null;
        A a10 = this.M;
        int hashCode = hashCode();
        a10.getClass();
        SparseArray sparseArray = A.f21289b;
        sparseArray.remove(hashCode);
        kotlin.jvm.internal.r.f("A", "TAG");
        sparseArray.size();
    }

    public final D7 a(D7 d72, P7 p72, String str) {
        if (AbstractC1124w2.a((Context) this.f22964x.get(), str) || str == null || str.length() == 0) {
            return d72;
        }
        String[] strArr = (String[]) new kotlin.text.h("\\|").d(str, 0).toArray(new String[0]);
        D7 m10 = p72.m(strArr[0]);
        if (m10 == null) {
            return b(p72.f21833g, d72);
        }
        if (kotlin.jvm.internal.r.b(m10, d72)) {
            return null;
        }
        if (strArr.length <= 2) {
            m10.f21396l = (byte) 1;
        } else {
            m10.f21396l = M7.a(strArr[2]);
        }
        return m10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0082, code lost:
        if (r7.equals("replay") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
        if (r7.equals("reload") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008e, code lost:
        return 3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte a(java.lang.String r7) {
        /*
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = "US"
            kotlin.jvm.internal.r.f(r0, r1)
            java.lang.String r7 = r7.toLowerCase(r0)
            java.lang.String r0 = "this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.r.f(r7, r0)
            int r0 = r7.length()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
            r4 = r3
        L1a:
            if (r3 > r0) goto L3f
            if (r4 != 0) goto L20
            r5 = r3
            goto L21
        L20:
            r5 = r0
        L21:
            char r5 = r7.charAt(r5)
            r6 = 32
            int r5 = kotlin.jvm.internal.r.i(r5, r6)
            if (r5 > 0) goto L2f
            r5 = r1
            goto L30
        L2f:
            r5 = r2
        L30:
            if (r4 != 0) goto L39
            if (r5 != 0) goto L36
            r4 = r1
            goto L1a
        L36:
            int r3 = r3 + 1
            goto L1a
        L39:
            if (r5 != 0) goto L3c
            goto L3f
        L3c:
            int r0 = r0 + (-1)
            goto L1a
        L3f:
            java.lang.String r7 = com.inmobi.media.AbstractC0926i7.a(r0, r1, r7, r3)
            int r0 = r7.hashCode()
            switch(r0) {
                case -934641255: goto L85;
                case -934524953: goto L7c;
                case 0: goto L76;
                case 3127582: goto L6d;
                case 3443508: goto L62;
                case 3532159: goto L56;
                case 110066619: goto L4b;
                default: goto L4a;
            }
        L4a:
            goto L90
        L4b:
            java.lang.String r0 = "fullscreen"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L54
            goto L90
        L54:
            r1 = 4
            goto L91
        L56:
            java.lang.String r0 = "skip"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L60
            goto L90
        L60:
            r1 = 2
            goto L91
        L62:
            java.lang.String r0 = "play"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L6b
            goto L90
        L6b:
            r1 = 5
            goto L91
        L6d:
            java.lang.String r0 = "exit"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L91
            goto L90
        L76:
            java.lang.String r0 = ""
            r7.equals(r0)
            goto L90
        L7c:
            java.lang.String r0 = "replay"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L8e
            goto L90
        L85:
            java.lang.String r0 = "reload"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L8e
            goto L90
        L8e:
            r1 = 3
            goto L91
        L90:
            r1 = r2
        L91:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C1087t7.a(java.lang.String):byte");
    }

    public final void a(D7 asset, boolean z10) {
        kotlin.jvm.internal.r.g(asset, "asset");
        P7 p72 = this.f22942b;
        if (!p72.f21843q || this.f22960t) {
            return;
        }
        D7 b10 = b(p72, asset);
        if (b10 != null) {
            HashMap a10 = a(b10);
            String str = asset.f21391g;
            kotlin.jvm.internal.r.g(str, "<set-?>");
            b10.f21391g = str;
            String str2 = null;
            C1086t6 c1086t6 = ((TelemetryConfig.LandingPageConfig) this.f22951k.getValue()).getNativeEnabled() ? new C1086t6(this.f22949i, C0970l6.a(b10.f21400p), 0, 12) : null;
            C0970l6.a(EnumC0910h6.f22522d, c1086t6, (Integer) null, 12);
            if (kotlin.jvm.internal.r.b("VIDEO", b10.f21387c) || b10.f21390f) {
                InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
                if (interfaceC0879f5 != null) {
                    String TAG = this.f22953m;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).a(TAG, "Asset interaction requested");
                }
                String str3 = b10.f21391g;
                AbstractC0977ld abstractC0977ld = this.f22956p;
                if (abstractC0977ld != null) {
                    abstractC0977ld.a((byte) 4);
                }
                if (kotlin.jvm.internal.r.b("NO_ACTION", str3)) {
                    C0970l6.a(EnumC0910h6.f22523e, c1086t6, (Integer) 10, 8);
                    return;
                }
                String str4 = b10.f21400p;
                if (2 == b10.f21396l) {
                    kotlin.jvm.internal.r.e(b10, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                    InterfaceC0962kd d10 = ((C8) b10).d();
                    C0812ad c0812ad = d10 != null ? ((C0947jd) d10).f22627j : null;
                    String str5 = c0812ad != null ? c0812ad.f22245c : null;
                    if (str5 != null) {
                        int length = str5.length() - 1;
                        int i10 = 0;
                        boolean z11 = false;
                        while (i10 <= length) {
                            boolean z12 = kotlin.jvm.internal.r.i(str5.charAt(!z11 ? i10 : length), 32) <= 0;
                            if (z11) {
                                if (!z12) {
                                    break;
                                }
                                length--;
                            } else if (z12) {
                                i10++;
                            } else {
                                z11 = true;
                            }
                        }
                        str2 = AbstractC0926i7.a(length, 1, str5, i10);
                    }
                    if (AbstractC1152y2.a(str2)) {
                        str4 = str5;
                    }
                }
                if (!AbstractC1124w2.a(d(), str4)) {
                    InterfaceC0879f5 interfaceC0879f52 = this.f22950j;
                    if (interfaceC0879f52 != null) {
                        String TAG2 = this.f22953m;
                        kotlin.jvm.internal.r.f(TAG2, "TAG");
                        ((C0894g5) interfaceC0879f52).b(TAG2, "Invalid url:" + str4 + " will use fallback");
                    }
                    str4 = b10.f21401q;
                    if (!AbstractC1124w2.a(d(), str4)) {
                        InterfaceC0879f5 interfaceC0879f53 = this.f22950j;
                        if (interfaceC0879f53 != null) {
                            String str6 = this.f22953m;
                            ((C0894g5) interfaceC0879f53).b(str6, AbstractC0955k6.a(str6, "TAG", "Invalid fallback url:", str4));
                        }
                        C0970l6.a(EnumC0910h6.f22523e, c1086t6, (Integer) 3, 8);
                        return;
                    }
                }
                boolean z13 = C1033p9.f22826a;
                kotlin.jvm.internal.r.d(str4);
                String a11 = C1033p9.a(str4, a10);
                Z2 z22 = this.f22948h;
                if (z22 != null && !z22.f22187g.get()) {
                    z22.f22184d.f22369g = 1;
                    kotlin.jvm.internal.r.d(z22.f22183c);
                }
                if (this.D && !z10) {
                    C1087t7 c10 = c(this);
                    if (c10 == null) {
                        return;
                    }
                    O0 o02 = c10.f22963w;
                    if (o02 != null) {
                        if (kotlin.jvm.internal.r.b("INAPP", str3) && AbstractC1124w2.a(a11)) {
                            o02.e();
                        } else {
                            o02.g();
                        }
                    }
                    this.E = b10;
                    this.F = a11;
                    return;
                }
                a(b10, str3, a11, c1086t6);
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f22950j;
        if (interfaceC0879f54 != null) {
            String TAG3 = this.f22953m;
            kotlin.jvm.internal.r.f(TAG3, "TAG");
            ((C0894g5) interfaceC0879f54).b(TAG3, "Couldn't find an asset reference for this asset click URL");
        }
    }

    public static C1087t7 c(C1087t7 c1087t7) {
        if (c1087t7 == null) {
            return null;
        }
        if (c1087t7.f() != null || kotlin.jvm.internal.r.b(c1087t7, c1087t7.f22962v)) {
            return c1087t7;
        }
        C1087t7 c1087t72 = c1087t7.f22962v;
        return c(c1087t72 instanceof C1087t7 ? c1087t72 : null);
    }

    public final void a(D7 d72, HashMap hashMap) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "Click impression record requested");
        }
        if (2 == d72.f21396l) {
            C8 c82 = d72 instanceof C8 ? (C8) d72 : null;
            InterfaceC0962kd d10 = c82 != null ? c82.d() : null;
            C0812ad c0812ad = d10 != null ? ((C0947jd) d10).f22627j : null;
            if ((c0812ad != null ? c0812ad.f22245c : null) != null && d72.f21400p != null) {
                if (c0812ad.f22248f.isEmpty()) {
                    return;
                }
                Iterator it2 = c0812ad.a("click").iterator();
                while (it2.hasNext()) {
                    D7.a((C1102u8) it2.next(), hashMap, (C0971l7) null, this.f22950j);
                }
                return;
            }
            InterfaceC0879f5 interfaceC0879f52 = this.f22950j;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.f22953m;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).a(TAG2, "reportAdClick");
            }
            d72.a("click", hashMap, (C0971l7) null, this.f22950j);
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f22950j;
        if (interfaceC0879f53 != null) {
            String TAG3 = this.f22953m;
            kotlin.jvm.internal.r.f(TAG3, "TAG");
            ((C0894g5) interfaceC0879f53).a(TAG3, "reportAdClick");
        }
        d72.a("click", hashMap, (C0971l7) null, this.f22950j);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
        */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0047 A[EDGE_INSN: B:37:0x0047->B:22:0x0047 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0034 -> B:15:0x0035). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap a(com.inmobi.media.D7 r9) {
        /*
            r8 = this;
            java.lang.String r0 = "asset"
            kotlin.jvm.internal.r.g(r9, r0)
            java.util.HashMap r0 = new java.util.HashMap
            r1 = 4
            r0.<init>(r1)
            boolean r1 = r8.f22960t
            if (r1 == 0) goto L10
            return r0
        L10:
            java.lang.String r1 = "child"
            kotlin.jvm.internal.r.g(r9, r1)
            boolean r1 = r9 instanceof com.inmobi.media.H7
            r2 = 1
            java.lang.String r3 = "card_scrollable"
            if (r1 == 0) goto L29
            r1 = r9
            com.inmobi.media.H7 r1 = (com.inmobi.media.H7) r1
            java.lang.String r4 = r1.f21386b
            boolean r4 = kotlin.text.j.x(r3, r4, r2)
            if (r4 == 0) goto L29
            r9 = r8
            goto L48
        L29:
            com.inmobi.media.H7 r9 = r9.f21402r
            boolean r1 = r9 instanceof com.inmobi.media.H7
            r4 = 0
            if (r1 == 0) goto L33
            r1 = r9
            r9 = r8
            goto L35
        L33:
            r9 = r8
        L34:
            r1 = r4
        L35:
            if (r1 == 0) goto L47
            java.lang.String r5 = r1.f21386b
            boolean r5 = kotlin.text.j.x(r3, r5, r2)
            if (r5 == 0) goto L40
            goto L48
        L40:
            com.inmobi.media.H7 r1 = r1.f21402r
            boolean r5 = r1 instanceof com.inmobi.media.H7
            if (r5 == 0) goto L34
            goto L35
        L47:
            r1 = r4
        L48:
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 0
            if (r1 == 0) goto L57
            long r6 = r1.f21538y
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 == 0) goto L57
            r2 = r6
        L57:
            com.inmobi.media.P7 r1 = r9.f22942b
            com.inmobi.media.H7 r1 = r1.f21831e
            if (r1 == 0) goto L5f
            long r4 = r1.f21538y
        L5f:
            java.lang.String r1 = java.lang.String.valueOf(r4)
            java.lang.String r4 = "$LTS"
            r0.put(r4, r1)
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r2 = "$STS"
            r0.put(r2, r1)
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "$TS"
            r0.put(r2, r1)
            com.inmobi.media.P7 r9 = r9.f22942b
            java.util.Map r9 = r9.f21846t
            if (r9 != 0) goto L89
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
        L89:
            r0.putAll(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C1087t7.a(com.inmobi.media.D7):java.util.HashMap");
    }

    public static C1088t8 a(View view) {
        View findViewWithTag = view != null ? view.findViewWithTag("timerView") : null;
        if (findViewWithTag instanceof C1088t8) {
            return (C1088t8) findViewWithTag;
        }
        return null;
    }

    public final void a(C8 c82) {
        InterfaceC0962kd d10 = c82.d();
        C0812ad c0812ad = d10 != null ? ((C0947jd) d10).f22627j : null;
        if (c0812ad == null || !c0812ad.f22249g) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "Invoking close end card trackers.");
        }
        Iterator it2 = c0812ad.a("closeEndCard").iterator();
        while (it2.hasNext()) {
            D7.a((C1102u8) it2.next(), a((D7) c82), (C0971l7) null, this.f22950j);
        }
        c0812ad.f22249g = false;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "dismissCurrentViewContainer");
        }
        if (this.f22960t) {
            return;
        }
        try {
            C1087t7 container = c(this);
            if (container == null) {
                return;
            }
            container.q();
            SparseArray sparseArray = InMobiAdActivity.f21270k;
            kotlin.jvm.internal.r.g(container, "container");
            InMobiAdActivity.f21270k.remove(container.hashCode());
            if (container instanceof A8) {
                View videoContainerView = container.getVideoContainerView();
                M8 m82 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                if (m82 != null) {
                    L8 videoView = m82.getVideoView();
                    Object tag = videoView.getTag();
                    if (tag instanceof C8) {
                        HashMap hashMap = ((C8) tag).f21404t;
                        hashMap.put("seekPosition", Integer.valueOf(videoView.getCurrentPosition()));
                        hashMap.put("lastMediaVolume", Integer.valueOf(videoView.getVolume()));
                        D7 d72 = ((C8) tag).f21407w;
                        if (d72 instanceof C8) {
                            ((C8) d72).a((C8) tag);
                        }
                        a((C8) tag);
                    }
                }
            }
            WeakReference weakReference = container.f22966z;
            Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
            if (activity instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity).f21277e = true;
                ((InMobiAdActivity) activity).finish();
                int i10 = this.f22965y;
                if (i10 != -1) {
                    ((InMobiAdActivity) activity).overridePendingTransition(0, i10);
                }
            }
            final C1087t7 c1087t7 = this.f22962v;
            if (!(c1087t7 instanceof C1087t7)) {
                c1087t7 = null;
            }
            if (c1087t7 != null) {
                c1087t7.C = null;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: af.w6
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1087t7.b(C1087t7.this);
                    }
                });
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22950j;
            if (interfaceC0879f52 != null) {
                String str = this.f22953m;
                ((C0894g5) interfaceC0879f52).b(str, Ed.a(e10, AbstractC0940j6.a(str, "TAG", "Encountered unexpected error in handling exit action on video: ")));
            }
            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in exiting video");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public final void a(D7 asset, String interactionMode, String url, C1086t6 c1086t6) {
        boolean isCCTEnabled;
        xj.e0 e0Var;
        O0 o02;
        xj.e0 e0Var2;
        kotlin.jvm.internal.r.g(asset, "asset");
        kotlin.jvm.internal.r.g(interactionMode, "interactionMode");
        kotlin.jvm.internal.r.g(url, "url");
        InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22953m;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "openUrl");
        }
        if (kotlin.jvm.internal.r.b("EMBEDDED", interactionMode)) {
            if (c1086t6 != null) {
                c1086t6.f22940g = "IN_CUSTOM";
            }
            Integer a10 = a(url, asset, c1086t6);
            if (a10 != null) {
                C0970l6.a(EnumC0910h6.f22525g, c1086t6, Integer.valueOf(a10.intValue()), 8);
                e0Var2 = xj.e0.f54843a;
            } else {
                e0Var2 = null;
            }
            if (e0Var2 == null) {
                C0970l6.a(EnumC0910h6.f22524f, c1086t6, (Integer) null, 12);
            }
        } else if (kotlin.jvm.internal.r.b("INAPP", interactionMode)) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22950j;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.f22953m;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).c(TAG2, "openUrlInCCT");
            }
            Context context = (Context) this.f22964x.get();
            if (context == null) {
                return;
            }
            if (f() == null && (o02 = this.f22963w) != null) {
                o02.e();
            }
            String a11 = AbstractC1069s3.a(context);
            try {
                isCCTEnabled = this.f22959s.isCCTEnabled();
            } catch (Exception e10) {
                e = e10;
            }
            try {
                if (a11 != null && isCCTEnabled) {
                    new C0906h2(url, null, context, this.Q, this.f22952l, c1086t6, "NATIVE").a();
                    return;
                }
                InterfaceC0879f5 interfaceC0879f53 = this.f22950j;
                if (interfaceC0879f53 != null) {
                    String TAG3 = this.f22953m;
                    kotlin.jvm.internal.r.f(TAG3, "TAG");
                    ((C0894g5) interfaceC0879f53).a(TAG3, "ChromeCustomTab fallback to Embedded");
                }
                if (c1086t6 != null) {
                    c1086t6.f22940g = "IN_CUSTOM";
                }
                Integer a12 = a(url, asset, c1086t6);
                if (a12 != null) {
                    C0970l6.a(EnumC0910h6.f22525g, c1086t6, Integer.valueOf(a12.intValue()), 8);
                    e0Var = xj.e0.f54843a;
                } else {
                    e0Var = null;
                }
                if (e0Var == null) {
                    C0970l6.a(EnumC0910h6.f22524f, c1086t6, (Integer) null, 12);
                }
            } catch (Exception e11) {
                e = e11;
                Exception exc = e;
                try {
                    AbstractC1124w2.a(context, url, this.f22952l, "NATIVE");
                    if (c1086t6 != null) {
                        c1086t6.f22940g = "EX_NATIVE";
                    }
                    C0970l6.a(EnumC0910h6.f22524f, c1086t6, (Integer) null, 12);
                } catch (Exception e12) {
                    InterfaceC0879f5 interfaceC0879f54 = this.f22950j;
                    if (interfaceC0879f54 != null) {
                        String TAG4 = this.f22953m;
                        kotlin.jvm.internal.r.f(TAG4, "TAG");
                        ((C0894g5) interfaceC0879f54).a(TAG4, "Exception occurred while opening External ", e12);
                    }
                    C0970l6.a(EnumC0910h6.f22525g, c1086t6, (Integer) 9, 8);
                }
                InterfaceC0879f5 interfaceC0879f55 = this.f22950j;
                if (interfaceC0879f55 != null) {
                    String TAG5 = this.f22953m;
                    kotlin.jvm.internal.r.f(TAG5, "TAG");
                    ((C0894g5) interfaceC0879f55).a(TAG5, "Fallback to External while opening cct", exc);
                }
            }
        } else {
            String str = asset.f21401q;
            kotlin.jvm.internal.r.g(url, "url");
            kotlin.jvm.internal.r.g(asset, "asset");
            InterfaceC0879f5 interfaceC0879f56 = this.f22950j;
            if (interfaceC0879f56 != null) {
                String TAG6 = this.f22953m;
                kotlin.jvm.internal.r.f(TAG6, "TAG");
                ((C0894g5) interfaceC0879f56).c(TAG6, "openUrlUsingExternalBrowser");
            }
            if (this.f22964x.get() == null) {
                return;
            }
            if (c1086t6 != null) {
                c1086t6.f22940g = "EX_NATIVE";
            }
            String a13 = AbstractC1124w2.a((Context) this.f22964x.get(), this.f22952l, url, str);
            if (a13 != null) {
                C1087t7 c10 = c(this);
                if (c10 == null) {
                    return;
                }
                O0 o03 = c10.f22963w;
                if (!this.D && o03 != null) {
                    o03.g();
                }
                if (kotlin.jvm.internal.r.b(a13, str)) {
                    asset.a("TRACKER_EVENT_TYPE_FALLBACK_URL", a(asset), (C0971l7) null, this.f22950j);
                }
                C0970l6.a(EnumC0910h6.f22524f, c1086t6, (Integer) null, 12);
                return;
            }
            C0970l6.a(EnumC0910h6.f22525g, c1086t6, (Integer) 6, 8);
        }
    }

    public final Integer a(String url, D7 asset, C1086t6 c1086t6) {
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(asset, "asset");
        try {
            Context context = (Context) this.f22964x.get();
            if (context == null) {
                return 7;
            }
            if (AbstractC1124w2.a(url)) {
                InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
                if (interfaceC0879f5 != null) {
                    String TAG = this.f22953m;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).c(TAG, "openUrlUsingEmbeddedBrowser");
                }
                InMobiAdActivity.f21271l = null;
                C1073s7 c1073s7 = this.L;
                if (c1073s7 == null) {
                    c1073s7 = new C1073s7(this);
                    this.L = c1073s7;
                }
                InMobiAdActivity.f21272m = c1073s7;
                Intent intent = new Intent(context, InMobiAdActivity.class);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", url);
                intent.putExtra(com.ironsource.b9.f23485j, this.f22945e);
                intent.putExtra(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, getCreativeId());
                intent.putExtra("impressionId", getImpressionId());
                intent.putExtra("allowAutoRedirection", this.f22946f);
                if (c1086t6 != null) {
                    intent.putExtra("lpTelemetryControlInfo", c1086t6);
                }
                if (asset.f21393i) {
                    intent.putExtra("supportLockScreen", true);
                }
                Kb.f21625a.a(context, intent);
                return null;
            }
            return 10;
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22950j;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.f22953m;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).a(TAG2, "Error while opening Embedded Browser", e10);
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return 9;
        }
    }
}
