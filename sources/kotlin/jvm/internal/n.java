package kotlin.jvm.internal;
/* compiled from: FunctionReference.java */
/* loaded from: classes5.dex */
public class n extends e implements m, pk.f {
    private final int arity;
    private final int flags;

    public n(int i10) {
        this(i10, e.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.e
    protected pk.b computeReflected() {
        return g0.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (getName().equals(nVar.getName()) && getSignature().equals(nVar.getSignature()) && this.flags == nVar.flags && this.arity == nVar.arity && r.b(getBoundReceiver(), nVar.getBoundReceiver()) && r.b(getOwner(), nVar.getOwner())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof pk.f)) {
            return false;
        } else {
            return obj.equals(compute());
        }
    }

    @Override // kotlin.jvm.internal.m
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        int hashCode;
        if (getOwner() == null) {
            hashCode = 0;
        } else {
            hashCode = getOwner().hashCode() * 31;
        }
        return ((hashCode + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // pk.f
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // pk.f
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // pk.f
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // pk.f
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.e, pk.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        pk.b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public n(int i10, Object obj) {
        this(i10, obj, null, null, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.e
    public pk.f getReflected() {
        return (pk.f) super.getReflected();
    }

    public n(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
        this.flags = i11 >> 1;
    }
}
