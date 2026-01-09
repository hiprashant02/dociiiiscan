package xf;

import java.util.List;
import xf.m;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m.b f54815a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ yf.g f54816b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f54817c;

    public /* synthetic */ p(m.b bVar, yf.g gVar, List list) {
        this.f54815a = bVar;
        this.f54816b = gVar;
        this.f54817c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54815a.h(this.f54816b, this.f54817c);
    }
}
