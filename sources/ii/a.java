package ii;

import com.ironsource.cm;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoader;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cm f45174a;

    public /* synthetic */ a(cm cmVar) {
        this.f45174a = cmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterstitialAdLoader.b(this.f45174a);
    }
}
