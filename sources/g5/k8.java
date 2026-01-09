package g5;

import android.content.DialogInterface;
import java.util.List;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k8 implements DialogInterface.OnShowListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f43205a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f43206b;

    public /* synthetic */ k8(List list, int i10) {
        this.f43205a = list;
        this.f43206b = i10;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        o8.a(this.f43205a, this.f43206b, dialogInterface);
    }
}
