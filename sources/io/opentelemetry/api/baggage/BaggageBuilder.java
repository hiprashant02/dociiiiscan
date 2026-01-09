package io.opentelemetry.api.baggage;
/* loaded from: classes5.dex */
public interface BaggageBuilder {
    Baggage build();

    default BaggageBuilder put(String str, String str2) {
        return put(str, str2, BaggageEntryMetadata.empty());
    }

    BaggageBuilder put(String str, String str2, BaggageEntryMetadata baggageEntryMetadata);

    BaggageBuilder remove(String str);
}
