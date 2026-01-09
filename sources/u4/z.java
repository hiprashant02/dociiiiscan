package u4;

import androidx.camera.core.i1;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class z implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0 f53435a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i1 f53436b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f53437c;

    public /* synthetic */ z(g0 g0Var, i1 i1Var, boolean z10) {
        this.f53435a = g0Var;
        this.f53436b = i1Var;
        this.f53437c = z10;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        this.f53435a.S(this.f53436b, this.f53437c, task);
    }
}
