package kotlin.jvm.internal;
/* compiled from: PropertyReference.java */
/* loaded from: classes5.dex */
public abstract class c0 extends e implements pk.j {

    /* renamed from: b  reason: collision with root package name */
    private final boolean f48042b;

    public c0() {
        this.f48042b = false;
    }

    @Override // kotlin.jvm.internal.e
    public pk.b compute() {
        if (this.f48042b) {
            return this;
        }
        return super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (getOwner().equals(c0Var.getOwner()) && getName().equals(c0Var.getName()) && getSignature().equals(c0Var.getSignature()) && r.b(getBoundReceiver(), c0Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof pk.j)) {
            return false;
        } else {
            return obj.equals(compute());
        }
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.e
    /* renamed from: i */
    public pk.j getReflected() {
        if (!this.f48042b) {
            return (pk.j) super.getReflected();
        }
        throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
    }

    public String toString() {
        pk.b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    public c0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.f48042b = (i10 & 2) == 2;
    }
}
