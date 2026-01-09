package g5;

import com.cv.lufick.common.ViewTypeModels.ViewLayout;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class la implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ma f43230a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewLayout f43231b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ float f43232c;

    public /* synthetic */ la(ma maVar, ViewLayout viewLayout, float f10) {
        this.f43230a = maVar;
        this.f43231b = viewLayout;
        this.f43232c = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ma.a(this.f43230a, this.f43231b, this.f43232c);
    }
}
