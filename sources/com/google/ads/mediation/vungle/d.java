package com.google.ads.mediation.vungle;

import android.content.Context;
import com.vungle.ads.d0;
import com.vungle.ads.o;
import kotlin.jvm.internal.r;
/* compiled from: VungleSdkWrapper.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f16454a = new d();

    /* renamed from: b  reason: collision with root package name */
    public static com.google.ads.mediation.vungle.a f16455b = new a();

    /* compiled from: VungleSdkWrapper.kt */
    /* loaded from: classes2.dex */
    public static final class a implements com.google.ads.mediation.vungle.a {
        a() {
        }

        @Override // com.google.ads.mediation.vungle.a
        public void a(Context context, String appId, o initializationListener) {
            r.g(context, "context");
            r.g(appId, "appId");
            r.g(initializationListener, "initializationListener");
            d0.Companion.init(context, appId, initializationListener);
        }

        @Override // com.google.ads.mediation.vungle.a
        public String b() {
            return d0.Companion.getSdkVersion();
        }

        @Override // com.google.ads.mediation.vungle.a
        public String c(Context context) {
            r.g(context, "context");
            return d0.Companion.getBiddingToken(context);
        }

        @Override // com.google.ads.mediation.vungle.a
        public boolean isInitialized() {
            return d0.Companion.isInitialized();
        }
    }

    private d() {
    }
}
