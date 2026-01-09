package com.google.firebase.crashlytics.internal.send;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import ga.g;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f18552a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CrashlyticsReportWithSessionId f18553b;

    public /* synthetic */ b(TaskCompletionSource taskCompletionSource, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId) {
        this.f18552a = taskCompletionSource;
        this.f18553b = crashlyticsReportWithSessionId;
    }

    @Override // ga.g
    public final void a(Exception exc) {
        ReportQueue.a(this.f18552a, this.f18553b, exc);
    }
}
