package u4;

import android.content.DialogInterface;
import androidx.camera.core.i1;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d0 implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0 f53341a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i1 f53342b;

    public /* synthetic */ d0(g0 g0Var, i1 i1Var) {
        this.f53341a = g0Var;
        this.f53342b = i1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f53341a.W(this.f53342b, dialogInterface);
    }
}
