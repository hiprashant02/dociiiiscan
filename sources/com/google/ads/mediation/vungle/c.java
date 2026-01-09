package com.google.ads.mediation.vungle;

import android.content.Context;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.VungleWrapperFramework;
import com.vungle.ads.d0;
import com.vungle.ads.f0;
import com.vungle.ads.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: VungleInitializer.java */
/* loaded from: classes2.dex */
public class c implements o {

    /* renamed from: c  reason: collision with root package name */
    private static final c f16451c = new c();

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f16452a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<a> f16453b = new ArrayList<>();

    /* compiled from: VungleInitializer.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(AdError adError);

        void b();
    }

    private c() {
        d0.setIntegrationName(VungleWrapperFramework.admob, "7.5.0.0".replace('.', '_'));
    }

    public static c a() {
        return f16451c;
    }

    public void b(String str, Context context, a aVar) {
        if (d.f16455b.isInitialized()) {
            aVar.b();
        } else if (this.f16452a.getAndSet(true)) {
            this.f16453b.add(aVar);
        } else {
            c(MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment());
            d.f16455b.a(context, str, this);
            this.f16453b.add(aVar);
        }
    }

    public void c(int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                f0.setCOPPAStatus(true);
                return;
            }
            return;
        }
        f0.setCOPPAStatus(false);
    }

    @Override // com.vungle.ads.o
    public void onError(VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Iterator<a> it2 = this.f16453b.iterator();
        while (it2.hasNext()) {
            it2.next().a(adError);
        }
        this.f16453b.clear();
        this.f16452a.set(false);
    }

    @Override // com.vungle.ads.o
    public void onSuccess() {
        Iterator<a> it2 = this.f16453b.iterator();
        while (it2.hasNext()) {
            it2.next().b();
        }
        this.f16453b.clear();
        this.f16452a.set(false);
    }
}
