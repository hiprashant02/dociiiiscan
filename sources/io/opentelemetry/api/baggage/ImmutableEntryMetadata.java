package io.opentelemetry.api.baggage;

import io.opentelemetry.api.internal.ValidationUtil;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
abstract class ImmutableEntryMetadata implements BaggageEntryMetadata {
    static final ImmutableEntryMetadata EMPTY = create("");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ImmutableEntryMetadata create(String str) {
        if (str == null) {
            ValidationUtil.log("metadata is null");
            return EMPTY;
        }
        return new AutoValue_ImmutableEntryMetadata(str);
    }

    @Override // io.opentelemetry.api.baggage.BaggageEntryMetadata
    public abstract String getValue();
}
