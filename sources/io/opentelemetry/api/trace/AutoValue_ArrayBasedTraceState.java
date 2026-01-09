package io.opentelemetry.api.trace;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class AutoValue_ArrayBasedTraceState extends ArrayBasedTraceState {
    private final List<String> entries;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ArrayBasedTraceState(List<String> list) {
        if (list != null) {
            this.entries = list;
            return;
        }
        throw new NullPointerException("Null entries");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ArrayBasedTraceState) {
            return this.entries.equals(((ArrayBasedTraceState) obj).getEntries());
        }
        return false;
    }

    @Override // io.opentelemetry.api.trace.ArrayBasedTraceState
    List<String> getEntries() {
        return this.entries;
    }

    public int hashCode() {
        return this.entries.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ArrayBasedTraceState{entries=" + this.entries + "}";
    }
}
