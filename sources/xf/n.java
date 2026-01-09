package xf;

import com.lufick.globalappsmodule.billing.ProductSKUType;
import com.lufick.globalappsmodule.exception.GlobalException;
import java.util.List;
import xf.m;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m.b f54806a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GlobalException f54807b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f54808c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ProductSKUType f54809d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ yf.g f54810e;

    public /* synthetic */ n(m.b bVar, GlobalException globalException, List list, ProductSKUType productSKUType, yf.g gVar) {
        this.f54806a = bVar;
        this.f54807b = globalException;
        this.f54808c = list;
        this.f54809d = productSKUType;
        this.f54810e = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54806a.g(this.f54807b, this.f54808c, this.f54809d, this.f54810e);
    }
}
