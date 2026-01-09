package oi;

import android.nfc.Tag;
import java.util.concurrent.ExecutorService;
import oi.b;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class i implements b.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wi.a f49563a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f49564b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ExecutorService f49565c;

    public /* synthetic */ i(wi.a aVar, a aVar2, ExecutorService executorService) {
        this.f49563a = aVar;
        this.f49564b = aVar2;
        this.f49565c = executorService;
    }

    @Override // oi.b.a
    public final void a(Tag tag) {
        j.a(this.f49563a, this.f49564b, this.f49565c, tag);
    }
}
