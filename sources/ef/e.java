package ef;

import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayNativeAd f42018a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdInfo f42019b;

    public /* synthetic */ e(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo) {
        this.f42018a = levelPlayNativeAd;
        this.f42019b = adInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LevelPlayNativeAd.a(this.f42018a, this.f42019b);
    }
}
