package io.opentelemetry.api.baggage;

import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public interface BaggageEntryMetadata {
    static BaggageEntryMetadata create(String str) {
        return ImmutableEntryMetadata.create(str);
    }

    static BaggageEntryMetadata empty() {
        return ImmutableEntryMetadata.EMPTY;
    }

    String getValue();
}
