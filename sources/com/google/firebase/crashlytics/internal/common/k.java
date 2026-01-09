package com.google.firebase.crashlytics.internal.common;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SessionReportingCoordinator f18544a;

    public /* synthetic */ k(SessionReportingCoordinator sessionReportingCoordinator) {
        this.f18544a = sessionReportingCoordinator;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return Boolean.valueOf(SessionReportingCoordinator.a(this.f18544a, task));
    }
}
