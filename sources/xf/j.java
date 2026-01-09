package xf;

import com.lufick.globalappsmodule.exception.GlobalException;
import xf.m;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m.a f54786a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GlobalException f54787b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ wf.a f54788c;

    public /* synthetic */ j(m.a aVar, GlobalException globalException, wf.a aVar2) {
        this.f54786a = aVar;
        this.f54787b = globalException;
        this.f54788c = aVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54786a.g(this.f54787b, this.f54788c);
    }
}
