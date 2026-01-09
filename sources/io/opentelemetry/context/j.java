package io.opentelemetry.context;

import io.opentelemetry.context.StrictContextStorage;
import java.util.function.Predicate;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class j implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return StrictContextStorage.PendingScopes.a((StrictContextStorage.CallerStackTrace) obj);
    }
}
