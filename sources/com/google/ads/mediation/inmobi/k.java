package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.AdError;
import com.inmobi.sdk.SdkInitializationListener;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: InMobiInitializer.java */
/* loaded from: classes2.dex */
public class k implements SdkInitializationListener {

    /* renamed from: d  reason: collision with root package name */
    private static k f16363d;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<a> f16365b = new ArrayList<>();

    /* renamed from: a  reason: collision with root package name */
    int f16364a = 0;

    /* renamed from: c  reason: collision with root package name */
    private final p f16366c = new p();

    /* compiled from: InMobiInitializer.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(AdError adError);

        void b();
    }

    private k() {
    }

    public static k a() {
        if (f16363d == null) {
            f16363d = new k();
        }
        return f16363d;
    }

    public void b(Context context, String str, a aVar) {
        if (this.f16364a == 2) {
            aVar.b();
            return;
        }
        this.f16365b.add(aVar);
        if (this.f16364a == 1) {
            return;
        }
        this.f16364a = 1;
        this.f16366c.c(context, str, g.a(), this);
    }

    @Override // com.inmobi.sdk.SdkInitializationListener
    public void onInitializationComplete(Error error) {
        if (error == null) {
            Log.d(InMobiMediationAdapter.TAG, "InMobi SDK initialized.");
            this.f16364a = 2;
            Iterator<a> it2 = this.f16365b.iterator();
            while (it2.hasNext()) {
                it2.next().b();
            }
        } else {
            this.f16364a = 0;
            AdError a10 = h.a(101, error.getLocalizedMessage());
            Iterator<a> it3 = this.f16365b.iterator();
            while (it3.hasNext()) {
                it3.next().a(a10);
            }
        }
        this.f16365b.clear();
    }
}
