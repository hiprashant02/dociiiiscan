package xf;

import java.util.List;
import xf.m;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m.c f54818a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f54819b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ yf.f f54820c;

    public /* synthetic */ q(m.c cVar, List list, yf.f fVar) {
        this.f54818a = cVar;
        this.f54819b = list;
        this.f54820c = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54818a.c(this.f54819b, this.f54820c);
    }
}
