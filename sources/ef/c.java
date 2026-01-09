package ef;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayNativeAd f42012a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdapterNativeAdData f42013b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AdapterNativeAdViewBinder f42014c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AdInfo f42015d;

    public /* synthetic */ c(LevelPlayNativeAd levelPlayNativeAd, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder, AdInfo adInfo) {
        this.f42012a = levelPlayNativeAd;
        this.f42013b = adapterNativeAdData;
        this.f42014c = adapterNativeAdViewBinder;
        this.f42015d = adInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LevelPlayNativeAd.a(this.f42012a, this.f42013b, this.f42014c, this.f42015d);
    }
}
