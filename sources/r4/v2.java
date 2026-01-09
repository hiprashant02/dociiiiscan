package r4;

import com.cv.docscanner.activity.NewBatchEditorActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NewBatchEditorActivity f51621a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f51622b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f51623c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f51624d;

    public /* synthetic */ v2(NewBatchEditorActivity newBatchEditorActivity, boolean z10, int i10, int i11) {
        this.f51621a = newBatchEditorActivity;
        this.f51622b = z10;
        this.f51623c = i10;
        this.f51624d = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f51621a.q0(this.f51622b, this.f51623c, this.f51624d);
    }
}
