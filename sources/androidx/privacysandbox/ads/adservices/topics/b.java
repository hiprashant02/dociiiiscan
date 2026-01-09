package androidx.privacysandbox.ads.adservices.topics;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.r;
/* compiled from: GetTopicsResponse.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final List<c> f5986a;

    public b(List<c> topics) {
        r.g(topics, "topics");
        this.f5986a = topics;
    }

    public final List<c> a() {
        return this.f5986a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f5986a.size() != bVar.f5986a.size()) {
            return false;
        }
        return r.b(new HashSet(this.f5986a), new HashSet(bVar.f5986a));
    }

    public int hashCode() {
        return Objects.hash(this.f5986a);
    }

    public String toString() {
        return "Topics=" + this.f5986a;
    }
}
