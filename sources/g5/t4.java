package g5;

import com.cv.docscanner.activity.AppMainActivity;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class t4 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43478a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppMainActivity f43479b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.advancepdfpreview.helper.x2 f43480c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.q f43481d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f43482e;

    public /* synthetic */ t4(ArrayList arrayList, AppMainActivity appMainActivity, com.cv.lufick.advancepdfpreview.helper.x2 x2Var, com.cv.lufick.common.model.q qVar, boolean z10) {
        this.f43478a = arrayList;
        this.f43479b = appMainActivity;
        this.f43480c = x2Var;
        this.f43481d = qVar;
        this.f43482e = z10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object v10;
        v10 = g5.v(this.f43478a, this.f43479b, this.f43480c, this.f43481d, this.f43482e);
        return v10;
    }
}
