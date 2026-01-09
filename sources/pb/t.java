package pb;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.install.InstallException;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
final class t extends s {

    /* renamed from: d  reason: collision with root package name */
    private final String f50224d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ u f50225e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, TaskCompletionSource taskCompletionSource, String str) {
        super(uVar, new qb.p("OnRequestInstallCallback"), taskCompletionSource);
        this.f50225e = uVar;
        this.f50224d = str;
    }

    @Override // pb.s, qb.m
    public final void G(Bundle bundle) {
        int i10;
        int i11;
        super.G(bundle);
        i10 = bundle.getInt("error.code", -2);
        if (i10 != 0) {
            TaskCompletionSource taskCompletionSource = this.f50222b;
            i11 = bundle.getInt("error.code", -2);
            taskCompletionSource.trySetException(new InstallException(i11));
            return;
        }
        this.f50222b.trySetResult(u.d(this.f50225e, bundle, this.f50224d));
    }
}
