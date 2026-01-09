package ub;

import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public final class m extends j {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ j f53589b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ t f53590c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(t tVar, TaskCompletionSource taskCompletionSource, j jVar) {
        super(taskCompletionSource);
        this.f53590c = tVar;
        this.f53589b = jVar;
    }

    @Override // ub.j
    public final void a() {
        t.m(this.f53590c, this.f53589b);
    }
}
