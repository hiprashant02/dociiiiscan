package zf;

import com.android.billingclient.api.Purchase;
import zf.e;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e.a f56734a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Purchase f56735b;

    public /* synthetic */ d(e.a aVar, Purchase purchase) {
        this.f56734a = aVar;
        this.f56735b = purchase;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f56734a.e(this.f56735b);
    }
}
