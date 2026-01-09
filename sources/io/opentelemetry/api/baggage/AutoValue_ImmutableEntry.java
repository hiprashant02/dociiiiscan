package io.opentelemetry.api.baggage;
/* loaded from: classes5.dex */
final class AutoValue_ImmutableEntry extends ImmutableEntry {
    private final BaggageEntryMetadata metadata;
    private final String value;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ImmutableEntry(String str, BaggageEntryMetadata baggageEntryMetadata) {
        if (str != null) {
            this.value = str;
            if (baggageEntryMetadata != null) {
                this.metadata = baggageEntryMetadata;
                return;
            }
            throw new NullPointerException("Null metadata");
        }
        throw new NullPointerException("Null value");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableEntry)) {
            return false;
        }
        ImmutableEntry immutableEntry = (ImmutableEntry) obj;
        if (this.value.equals(immutableEntry.getValue()) && this.metadata.equals(immutableEntry.getMetadata())) {
            return true;
        }
        return false;
    }

    @Override // io.opentelemetry.api.baggage.BaggageEntry
    public BaggageEntryMetadata getMetadata() {
        return this.metadata;
    }

    @Override // io.opentelemetry.api.baggage.BaggageEntry
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return ((this.value.hashCode() ^ 1000003) * 1000003) ^ this.metadata.hashCode();
    }

    public String toString() {
        return "ImmutableEntry{value=" + this.value + ", metadata=" + this.metadata + "}";
    }
}
