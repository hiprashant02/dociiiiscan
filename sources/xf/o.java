package xf;

import android.view.View;
import com.lufick.globalappsmodule.billing.ProductSKUType;
import java.util.List;
import xf.m;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m.b f54811a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f54812b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ProductSKUType f54813c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ yf.g f54814d;

    public /* synthetic */ o(m.b bVar, List list, ProductSKUType productSKUType, yf.g gVar) {
        this.f54811a = bVar;
        this.f54812b = list;
        this.f54813c = productSKUType;
        this.f54814d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f54811a.f(this.f54812b, this.f54813c, this.f54814d, view);
    }
}
