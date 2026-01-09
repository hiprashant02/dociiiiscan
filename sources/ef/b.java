package ef;

import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayNativeAd f42010a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdInfo f42011b;

    public /* synthetic */ b(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo) {
        this.f42010a = levelPlayNativeAd;
        this.f42011b = adInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LevelPlayNativeAd.b(this.f42010a, this.f42011b);
    }
}
