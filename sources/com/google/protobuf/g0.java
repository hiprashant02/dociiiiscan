package com.google.protobuf;
/* compiled from: LazyFieldLite.java */
/* loaded from: classes2.dex */
public class g0 {
    private static final r EMPTY_REGISTRY = r.getEmptyRegistry();
    private k delayedBytes;
    private r extensionRegistry;
    private volatile k memoizedBytes;
    protected volatile t0 value;

    public g0() {
    }

    public g0(r rVar, k kVar) {
        checkArguments(rVar, kVar);
        this.extensionRegistry = rVar;
        this.delayedBytes = kVar;
    }

    private static void checkArguments(r rVar, k kVar) {
        if (rVar != null) {
            if (kVar != null) {
                return;
            }
            throw new NullPointerException("found null ByteString");
        }
        throw new NullPointerException("found null ExtensionRegistry");
    }

    public static g0 fromValue(t0 t0Var) {
        g0 g0Var = new g0();
        g0Var.setValue(t0Var);
        return g0Var;
    }

    private static t0 mergeValueAndBytes(t0 t0Var, k kVar, r rVar) {
        try {
            return t0Var.toBuilder().mergeFrom(kVar, rVar).build();
        } catch (InvalidProtocolBufferException unused) {
            return t0Var;
        }
    }

    public void clear() {
        this.delayedBytes = null;
        this.value = null;
        this.memoizedBytes = null;
    }

    public boolean containsDefaultInstance() {
        k kVar;
        k kVar2 = this.memoizedBytes;
        k kVar3 = k.EMPTY;
        if (kVar2 != kVar3 && (this.value != null || ((kVar = this.delayedBytes) != null && kVar != kVar3))) {
            return false;
        }
        return true;
    }

    protected void ensureInitialized(t0 t0Var) {
        if (this.value != null) {
            return;
        }
        synchronized (this) {
            if (this.value != null) {
                return;
            }
            try {
                if (this.delayedBytes != null) {
                    this.value = t0Var.getParserForType().parseFrom(this.delayedBytes, this.extensionRegistry);
                    this.memoizedBytes = this.delayedBytes;
                } else {
                    this.value = t0Var;
                    this.memoizedBytes = k.EMPTY;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.value = t0Var;
                this.memoizedBytes = k.EMPTY;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        t0 t0Var = this.value;
        t0 t0Var2 = g0Var.value;
        if (t0Var == null && t0Var2 == null) {
            return toByteString().equals(g0Var.toByteString());
        }
        if (t0Var != null && t0Var2 != null) {
            return t0Var.equals(t0Var2);
        }
        if (t0Var != null) {
            return t0Var.equals(g0Var.getValue(t0Var.getDefaultInstanceForType()));
        }
        return getValue(t0Var2.getDefaultInstanceForType()).equals(t0Var2);
    }

    public int getSerializedSize() {
        if (this.memoizedBytes != null) {
            return this.memoizedBytes.size();
        }
        k kVar = this.delayedBytes;
        if (kVar != null) {
            return kVar.size();
        }
        if (this.value != null) {
            return this.value.getSerializedSize();
        }
        return 0;
    }

    public t0 getValue(t0 t0Var) {
        ensureInitialized(t0Var);
        return this.value;
    }

    public int hashCode() {
        return 1;
    }

    public void merge(g0 g0Var) {
        k kVar;
        if (g0Var.containsDefaultInstance()) {
            return;
        }
        if (containsDefaultInstance()) {
            set(g0Var);
            return;
        }
        if (this.extensionRegistry == null) {
            this.extensionRegistry = g0Var.extensionRegistry;
        }
        k kVar2 = this.delayedBytes;
        if (kVar2 != null && (kVar = g0Var.delayedBytes) != null) {
            this.delayedBytes = kVar2.concat(kVar);
        } else if (this.value == null && g0Var.value != null) {
            setValue(mergeValueAndBytes(g0Var.value, this.delayedBytes, this.extensionRegistry));
        } else if (this.value != null && g0Var.value == null) {
            setValue(mergeValueAndBytes(this.value, g0Var.delayedBytes, g0Var.extensionRegistry));
        } else {
            setValue(this.value.toBuilder().mergeFrom(g0Var.value).build());
        }
    }

    public void mergeFrom(l lVar, r rVar) {
        if (containsDefaultInstance()) {
            setByteString(lVar.readBytes(), rVar);
            return;
        }
        if (this.extensionRegistry == null) {
            this.extensionRegistry = rVar;
        }
        k kVar = this.delayedBytes;
        if (kVar != null) {
            setByteString(kVar.concat(lVar.readBytes()), this.extensionRegistry);
            return;
        }
        try {
            setValue(this.value.toBuilder().mergeFrom(lVar, rVar).build());
        } catch (InvalidProtocolBufferException unused) {
        }
    }

    public void set(g0 g0Var) {
        this.delayedBytes = g0Var.delayedBytes;
        this.value = g0Var.value;
        this.memoizedBytes = g0Var.memoizedBytes;
        r rVar = g0Var.extensionRegistry;
        if (rVar != null) {
            this.extensionRegistry = rVar;
        }
    }

    public void setByteString(k kVar, r rVar) {
        checkArguments(rVar, kVar);
        this.delayedBytes = kVar;
        this.extensionRegistry = rVar;
        this.value = null;
        this.memoizedBytes = null;
    }

    public t0 setValue(t0 t0Var) {
        t0 t0Var2 = this.value;
        this.delayedBytes = null;
        this.memoizedBytes = null;
        this.value = t0Var;
        return t0Var2;
    }

    public k toByteString() {
        if (this.memoizedBytes != null) {
            return this.memoizedBytes;
        }
        k kVar = this.delayedBytes;
        if (kVar != null) {
            return kVar;
        }
        synchronized (this) {
            if (this.memoizedBytes != null) {
                return this.memoizedBytes;
            }
            if (this.value == null) {
                this.memoizedBytes = k.EMPTY;
            } else {
                this.memoizedBytes = this.value.toByteString();
            }
            return this.memoizedBytes;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeTo(Writer writer, int i10) {
        if (this.memoizedBytes != null) {
            writer.writeBytes(i10, this.memoizedBytes);
            return;
        }
        k kVar = this.delayedBytes;
        if (kVar != null) {
            writer.writeBytes(i10, kVar);
        } else if (this.value != null) {
            writer.writeMessage(i10, this.value);
        } else {
            writer.writeBytes(i10, k.EMPTY);
        }
    }
}
