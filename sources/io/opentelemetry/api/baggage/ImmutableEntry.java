package io.opentelemetry.api.baggage;

import javax.annotation.concurrent.Immutable;
/* JADX INFO: Access modifiers changed from: package-private */
@Immutable
/* loaded from: classes5.dex */
public abstract class ImmutableEntry implements BaggageEntry {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static ImmutableEntry create(String str, BaggageEntryMetadata baggageEntryMetadata) {
        return new AutoValue_ImmutableEntry(str, baggageEntryMetadata);
    }
}
