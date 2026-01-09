package wf;

import java.util.List;
import wf.m;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.android.billingclient.api.d f54324a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ yf.g f54325b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f54326c;

    public /* synthetic */ p(com.android.billingclient.api.d dVar, yf.g gVar, List list) {
        this.f54324a = dVar;
        this.f54325b = gVar;
        this.f54326c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m.d.e(this.f54324a, this.f54325b, this.f54326c);
    }
}
