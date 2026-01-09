package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.og;
/* loaded from: classes4.dex */
public class pg extends og.a<ISDemandOnlyRewardedVideoListener> implements ISDemandOnlyRewardedVideoListener {

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26649a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f26650b;

        a(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f26649a = str;
            this.f26650b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            pg.this.a(this.f26649a, "onRewardedVideoAdLoadSuccess()");
            this.f26650b.onRewardedVideoAdLoadSuccess(this.f26649a);
        }
    }

    /* loaded from: classes4.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26652a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f26653b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f26654c;

        b(String str, IronSourceError ironSourceError, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f26652a = str;
            this.f26653b = ironSourceError;
            this.f26654c = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            pg pgVar = pg.this;
            String str = this.f26652a;
            pgVar.a(str, "onRewardedVideoAdLoadFailed() error = " + this.f26653b.getErrorMessage());
            this.f26654c.onRewardedVideoAdLoadFailed(this.f26652a, this.f26653b);
        }
    }

    /* loaded from: classes4.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26656a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f26657b;

        c(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f26656a = str;
            this.f26657b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            pg.this.a(this.f26656a, "onRewardedVideoAdOpened()");
            this.f26657b.onRewardedVideoAdOpened(this.f26656a);
        }
    }

    /* loaded from: classes4.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26659a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f26660b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f26661c;

        d(String str, IronSourceError ironSourceError, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f26659a = str;
            this.f26660b = ironSourceError;
            this.f26661c = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            pg pgVar = pg.this;
            String str = this.f26659a;
            pgVar.a(str, "onRewardedVideoAdShowFailed() error = " + this.f26660b.getErrorMessage());
            this.f26661c.onRewardedVideoAdShowFailed(this.f26659a, this.f26660b);
        }
    }

    /* loaded from: classes4.dex */
    class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26663a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f26664b;

        e(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f26663a = str;
            this.f26664b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            pg.this.a(this.f26663a, "onRewardedVideoAdClicked()");
            this.f26664b.onRewardedVideoAdClicked(this.f26663a);
        }
    }

    /* loaded from: classes4.dex */
    class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26666a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f26667b;

        f(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f26666a = str;
            this.f26667b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            pg.this.a(this.f26666a, "onRewardedVideoAdRewarded()");
            this.f26667b.onRewardedVideoAdRewarded(this.f26666a);
        }
    }

    /* loaded from: classes4.dex */
    class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26669a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f26670b;

        g(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f26669a = str;
            this.f26670b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            pg.this.a(this.f26669a, "onRewardedVideoAdClosed()");
            this.f26670b.onRewardedVideoAdClosed(this.f26669a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public pg() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public pg(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        b(iSDemandOnlyRewardedVideoListener);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdClicked(String str) {
        boolean z10;
        ISDemandOnlyRewardedVideoListener a10 = a();
        e eVar = new e(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(eVar, z10);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdClosed(String str) {
        boolean z10;
        ISDemandOnlyRewardedVideoListener a10 = a();
        g gVar = new g(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(gVar, z10);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdLoadFailed(String str, IronSourceError ironSourceError) {
        boolean z10;
        ISDemandOnlyRewardedVideoListener a10 = a();
        b bVar = new b(str, ironSourceError, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(bVar, z10);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdLoadSuccess(String str) {
        boolean z10;
        ISDemandOnlyRewardedVideoListener a10 = a();
        a aVar = new a(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(aVar, z10);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdOpened(String str) {
        boolean z10;
        ISDemandOnlyRewardedVideoListener a10 = a();
        c cVar = new c(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(cVar, z10);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdRewarded(String str) {
        boolean z10;
        ISDemandOnlyRewardedVideoListener a10 = a();
        f fVar = new f(str, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(fVar, z10);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdShowFailed(String str, IronSourceError ironSourceError) {
        boolean z10;
        ISDemandOnlyRewardedVideoListener a10 = a();
        d dVar = new d(str, ironSourceError, a10);
        if (a10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(dVar, z10);
    }
}
