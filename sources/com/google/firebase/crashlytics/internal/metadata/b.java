package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserMetadata.SerializeableKeysMap f18549a;

    public /* synthetic */ b(UserMetadata.SerializeableKeysMap serializeableKeysMap) {
        this.f18549a = serializeableKeysMap;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Void lambda$scheduleSerializationTaskIfNeeded$0;
        lambda$scheduleSerializationTaskIfNeeded$0 = this.f18549a.lambda$scheduleSerializationTaskIfNeeded$0();
        return lambda$scheduleSerializationTaskIfNeeded$0;
    }
}
