package g5;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.Source;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q5 implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnCompleteListener f43339a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Source f43340b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.f f43341c;

    public /* synthetic */ q5(OnCompleteListener onCompleteListener, Source source, com.google.firebase.firestore.f fVar) {
        this.f43339a = onCompleteListener;
        this.f43340b = source;
        this.f43341c = fVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        r5.h(this.f43339a, this.f43340b, this.f43341c, task);
    }
}
