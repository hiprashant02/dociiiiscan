package com.google.ads.mediation.pangle;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PangleInitializer.java */
/* loaded from: classes2.dex */
public class b implements PAGSdk.PAGInitCallback {

    /* renamed from: f  reason: collision with root package name */
    private static b f16438f;

    /* renamed from: a  reason: collision with root package name */
    private boolean f16439a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f16440b = false;

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<a> f16441c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private final d f16442d = new d();

    /* renamed from: e  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.a f16443e = new com.google.ads.mediation.pangle.a();

    /* compiled from: PangleInitializer.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(AdError adError);

        void b();
    }

    private b() {
    }

    public static b a() {
        if (f16438f == null) {
            f16438f = new b();
        }
        return f16438f;
    }

    public void b(Context context, String str, a aVar) {
        if (TextUtils.isEmpty(str)) {
            AdError a10 = ba.a.a(101, "Failed to initialize Pangle SDK. Missing or invalid App ID.");
            Log.w(PangleMediationAdapter.TAG, a10.toString());
            aVar.a(a10);
        } else if (this.f16439a) {
            this.f16441c.add(aVar);
        } else if (this.f16440b) {
            aVar.b();
        } else {
            this.f16439a = true;
            this.f16441c.add(aVar);
            this.f16442d.c(context, this.f16443e.a().appId(str).setChildDirected(c.a()).setGDPRConsent(PangleMediationAdapter.getGDPRConsent()).setDoNotSell(PangleMediationAdapter.getDoNotSell()).setUserData(String.format("[{\"name\":\"mediation\",\"value\":\"google\"},{\"name\":\"adapter_version\",\"value\":\"%s\"}]", "6.5.0.9.0")).build(), this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public void fail(int i10, String str) {
        this.f16439a = false;
        this.f16440b = false;
        AdError b10 = ba.a.b(i10, str);
        Iterator<a> it2 = this.f16441c.iterator();
        while (it2.hasNext()) {
            it2.next().a(b10);
        }
        this.f16441c.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public void success() {
        this.f16439a = false;
        this.f16440b = true;
        Iterator<a> it2 = this.f16441c.iterator();
        while (it2.hasNext()) {
            it2.next().b();
        }
        this.f16441c.clear();
    }
}
