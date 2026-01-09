package g5;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import g5.r5;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class p5 implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r5 f43306a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r5.a f43307b;

    public /* synthetic */ p5(r5 r5Var, r5.a aVar) {
        this.f43306a = r5Var;
        this.f43307b = aVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        r5.a(this.f43306a, this.f43307b, task);
    }
}
