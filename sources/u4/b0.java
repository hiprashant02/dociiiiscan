package u4;

import androidx.camera.core.i1;
import com.google.android.gms.tasks.OnFailureListener;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0 implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0 f53332a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i1 f53333b;

    public /* synthetic */ b0(g0 g0Var, i1 i1Var) {
        this.f53332a = g0Var;
        this.f53333b = i1Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        this.f53332a.U(this.f53333b, exc);
    }
}
