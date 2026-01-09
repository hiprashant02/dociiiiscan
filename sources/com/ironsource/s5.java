package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.og;
/* loaded from: classes4.dex */
public class s5 extends og.a<ISDemandOnlyBannerListener> {

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26995a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f26996b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyBannerListener f26997c;

        a(String str, IronSourceError ironSourceError, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f26995a = str;
            this.f26996b = ironSourceError;
            this.f26997c = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            s5 s5Var = s5.this;
            String str = this.f26995a;
            s5Var.a(str, "onBannerAdLoadFailed() error = " + this.f26996b.getErrorMessage());
            this.f26997c.onBannerAdLoadFailed(this.f26995a, this.f26996b);
        }
    }

    /* loaded from: classes4.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26999a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyBannerListener f27000b;

        b(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f26999a = str;
            this.f27000b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            s5.this.a(this.f26999a, "onBannerAdLoaded()");
            this.f27000b.onBannerAdLoaded(this.f26999a);
        }
    }

    /* loaded from: classes4.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f27002a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyBannerListener f27003b;

        c(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f27002a = str;
            this.f27003b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            s5.this.a(this.f27002a, "onBannerAdShown()");
            this.f27003b.onBannerAdShown(this.f27002a);
        }
    }

    /* loaded from: classes4.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f27005a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyBannerListener f27006b;

        d(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f27005a = str;
            this.f27006b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            s5.this.a(this.f27005a, "onBannerAdClicked()");
            this.f27006b.onBannerAdClicked(this.f27005a);
        }
    }

    /* loaded from: classes4.dex */
    class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f27008a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyBannerListener f27009b;

        e(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f27008a = str;
            this.f27009b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            s5.this.a(this.f27008a, "onBannerAdLeftApplication()");
            this.f27009b.onBannerAdLeftApplication(this.f27008a);
        }
    }

    public void a(String str) {
        ISDemandOnlyBannerListener a10 = a();
        a(new d(str, a10), a10 != null);
    }

    public void b(String str) {
        boolean z10;
        ISDemandOnlyBannerListener a10 = a();
        e eVar = new e(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(eVar, z10);
    }

    public void c(String str) {
        boolean z10;
        ISDemandOnlyBannerListener a10 = a();
        b bVar = new b(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(bVar, z10);
    }

    public void d(String str) {
        boolean z10;
        ISDemandOnlyBannerListener a10 = a();
        c cVar = new c(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(cVar, z10);
    }

    public void a(String str, IronSourceError ironSourceError) {
        ISDemandOnlyBannerListener a10 = a();
        a(new a(str, ironSourceError, a10), a10 != null);
    }
}
