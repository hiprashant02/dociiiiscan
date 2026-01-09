package g5;

import android.app.Activity;
import g5.t0;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f42872a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f42873b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f42874c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f42875d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Activity f42876e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ArrayList f42877f;

    public /* synthetic */ a1(ArrayList arrayList, boolean z10, ArrayList arrayList2, ArrayList arrayList3, Activity activity, ArrayList arrayList4) {
        this.f42872a = arrayList;
        this.f42873b = z10;
        this.f42874c = arrayList2;
        this.f42875d = arrayList3;
        this.f42876e = activity;
        this.f42877f = arrayList4;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return t0.b.e(this.f42872a, this.f42873b, this.f42874c, this.f42875d, this.f42876e, this.f42877f);
    }
}
