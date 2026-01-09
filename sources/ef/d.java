package ef;

import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.logger.IronSourceError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayNativeAd f42016a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IronSourceError f42017b;

    public /* synthetic */ d(LevelPlayNativeAd levelPlayNativeAd, IronSourceError ironSourceError) {
        this.f42016a = levelPlayNativeAd;
        this.f42017b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LevelPlayNativeAd.a(this.f42016a, this.f42017b);
    }
}
