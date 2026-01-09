package t6;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.editor.activity.a f52842a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f52843b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f52844c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.p f52845d;

    public /* synthetic */ c(com.cv.lufick.editor.activity.a aVar, String str, boolean z10, com.cv.lufick.common.model.p pVar) {
        this.f52842a = aVar;
        this.f52843b = str;
        this.f52844c = z10;
        this.f52845d = pVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String u10;
        u10 = this.f52842a.u(this.f52843b, this.f52844c, this.f52845d);
        return u10;
    }
}
