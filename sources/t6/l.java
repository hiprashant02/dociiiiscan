package t6;

import android.content.DialogInterface;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.editor.activity.a f52855a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f52856b;

    public /* synthetic */ l(com.cv.lufick.editor.activity.a aVar, int i10) {
        this.f52855a = aVar;
        this.f52856b = i10;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        com.cv.lufick.editor.activity.a.k(this.f52855a, this.f52856b, dialogInterface);
    }
}
