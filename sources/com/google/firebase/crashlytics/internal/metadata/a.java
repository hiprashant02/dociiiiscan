package com.google.firebase.crashlytics.internal.metadata;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserMetadata f18548a;

    public /* synthetic */ a(UserMetadata userMetadata) {
        this.f18548a = userMetadata;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return UserMetadata.a(this.f18548a);
    }
}
