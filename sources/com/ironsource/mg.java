package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.og;
/* loaded from: classes4.dex */
public class mg extends og.a<ISDemandOnlyInterstitialListener> implements ISDemandOnlyInterstitialListener {

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26097a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyInterstitialListener f26098b;

        a(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f26097a = str;
            this.f26098b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            mg.this.a(this.f26097a, "onInterstitialAdReady()");
            this.f26098b.onInterstitialAdReady(this.f26097a);
        }
    }

    /* loaded from: classes4.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26100a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f26101b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyInterstitialListener f26102c;

        b(String str, IronSourceError ironSourceError, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f26100a = str;
            this.f26101b = ironSourceError;
            this.f26102c = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            mg mgVar = mg.this;
            String str = this.f26100a;
            mgVar.a(str, "onInterstitialAdLoadFailed() error = " + this.f26101b.getErrorMessage());
            this.f26102c.onInterstitialAdLoadFailed(this.f26100a, this.f26101b);
        }
    }

    /* loaded from: classes4.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26104a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyInterstitialListener f26105b;

        c(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f26104a = str;
            this.f26105b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            mg.this.a(this.f26104a, "onInterstitialAdOpened()");
            this.f26105b.onInterstitialAdOpened(this.f26104a);
        }
    }

    /* loaded from: classes4.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26107a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f26108b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyInterstitialListener f26109c;

        d(String str, IronSourceError ironSourceError, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f26107a = str;
            this.f26108b = ironSourceError;
            this.f26109c = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            mg mgVar = mg.this;
            String str = this.f26107a;
            mgVar.a(str, "onInterstitialAdShowFailed() error = " + this.f26108b.getErrorMessage());
            this.f26109c.onInterstitialAdShowFailed(this.f26107a, this.f26108b);
        }
    }

    /* loaded from: classes4.dex */
    class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26111a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyInterstitialListener f26112b;

        e(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f26111a = str;
            this.f26112b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            mg.this.a(this.f26111a, "onInterstitialAdClicked()");
            this.f26112b.onInterstitialAdClicked(this.f26111a);
        }
    }

    /* loaded from: classes4.dex */
    class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26114a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyInterstitialListener f26115b;

        f(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f26114a = str;
            this.f26115b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            mg.this.a(this.f26114a, "onInterstitialAdClosed()");
            this.f26115b.onInterstitialAdClosed(this.f26114a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public mg() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public mg(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        b(iSDemandOnlyInterstitialListener);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdClicked(String str) {
        boolean z10;
        ISDemandOnlyInterstitialListener a10 = a();
        e eVar = new e(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(eVar, z10);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdClosed(String str) {
        boolean z10;
        ISDemandOnlyInterstitialListener a10 = a();
        f fVar = new f(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(fVar, z10);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdLoadFailed(String str, IronSourceError ironSourceError) {
        boolean z10;
        ISDemandOnlyInterstitialListener a10 = a();
        b bVar = new b(str, ironSourceError, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(bVar, z10);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdOpened(String str) {
        boolean z10;
        ISDemandOnlyInterstitialListener a10 = a();
        c cVar = new c(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(cVar, z10);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdReady(String str) {
        boolean z10;
        ISDemandOnlyInterstitialListener a10 = a();
        a aVar = new a(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(aVar, z10);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdShowFailed(String str, IronSourceError ironSourceError) {
        boolean z10;
        ISDemandOnlyInterstitialListener a10 = a();
        d dVar = new d(str, ironSourceError, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(dVar, z10);
    }
}
