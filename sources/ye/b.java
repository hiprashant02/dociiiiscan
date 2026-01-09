package ye;

import com.inmobi.ads.InMobiBanner;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InMobiBanner f55200a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ jk.a f55201b;

    public /* synthetic */ b(InMobiBanner inMobiBanner, jk.a aVar) {
        this.f55200a = inMobiBanner;
        this.f55201b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InMobiBanner.a(this.f55200a, this.f55201b);
    }
}
