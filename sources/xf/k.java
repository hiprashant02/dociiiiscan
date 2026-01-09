package xf;

import com.android.billingclient.api.Purchase;
import xf.m;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m.a f54789a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Purchase f54790b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ wf.a f54791c;

    public /* synthetic */ k(m.a aVar, Purchase purchase, wf.a aVar2) {
        this.f54789a = aVar;
        this.f54790b = purchase;
        this.f54791c = aVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54789a.i(this.f54790b, this.f54791c);
    }
}
