package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import java.net.HttpURLConnection;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements SuccessContinuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HttpURLConnection f19806a;

    public /* synthetic */ q(HttpURLConnection httpURLConnection) {
        this.f19806a = httpURLConnection;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        return r.a(this.f19806a, (com.google.firebase.installations.f) obj);
    }
}
