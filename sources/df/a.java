package df;

import com.ironsource.adapters.ironsource.nativeAd.IronSourceNativeAdAdapter;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import org.json.JSONObject;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IronSourceNativeAdAdapter f41440a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f41441b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ NativeAdSmashListener f41442c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f41443d;

    public /* synthetic */ a(IronSourceNativeAdAdapter ironSourceNativeAdAdapter, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener, String str) {
        this.f41440a = ironSourceNativeAdAdapter;
        this.f41441b = jSONObject;
        this.f41442c = nativeAdSmashListener;
        this.f41443d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IronSourceNativeAdAdapter.a(this.f41440a, this.f41441b, this.f41442c, this.f41443d);
    }
}
