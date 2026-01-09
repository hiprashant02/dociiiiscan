package pb;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
final class k implements rb.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Activity f50206a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(l lVar, Activity activity) {
        this.f50206a = activity;
    }

    @Override // rb.a
    public final void a(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        this.f50206a.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }
}
