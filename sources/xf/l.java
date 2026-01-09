package xf;

import com.lufick.globalappsmodule.exception.GlobalException;
import xf.m;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m.a f54792a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GlobalException f54793b;

    public /* synthetic */ l(m.a aVar, GlobalException globalException) {
        this.f54792a = aVar;
        this.f54793b = globalException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m.a.f(this.f54792a, this.f54793b);
    }
}
