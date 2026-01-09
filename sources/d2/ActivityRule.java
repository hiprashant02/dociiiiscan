package d2;

import java.util.Set;
import kotlin.jvm.internal.r;
/* compiled from: ActivityRule.kt */
/* loaded from: classes.dex */
public final class ActivityRule extends EmbeddingRule {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f41274a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<a> f41275b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityRule)) {
            return false;
        }
        ActivityRule activityRule = (ActivityRule) obj;
        if (r.b(this.f41275b, activityRule.f41275b) && this.f41274a == activityRule.f41274a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f41275b.hashCode() * 31) + Boolean.hashCode(this.f41274a);
    }
}
