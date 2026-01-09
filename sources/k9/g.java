package k9;

import java.io.Serializable;
/* compiled from: SerializedString.java */
/* loaded from: classes2.dex */
public class g implements com.fasterxml.jackson.core.g, Serializable {

    /* renamed from: a  reason: collision with root package name */
    protected final String f47548a;

    /* renamed from: b  reason: collision with root package name */
    protected byte[] f47549b;

    public g(String str) {
        if (str != null) {
            this.f47548a = str;
            return;
        }
        throw new IllegalStateException("Null String illegal for SerializedString");
    }

    @Override // com.fasterxml.jackson.core.g
    public final byte[] a() {
        byte[] bArr = this.f47549b;
        if (bArr == null) {
            byte[] c10 = c.d().c(this.f47548a);
            this.f47549b = c10;
            return c10;
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            return this.f47548a.equals(((g) obj).f47548a);
        }
        return false;
    }

    @Override // com.fasterxml.jackson.core.g
    public final String getValue() {
        return this.f47548a;
    }

    public final int hashCode() {
        return this.f47548a.hashCode();
    }

    public final String toString() {
        return this.f47548a;
    }
}
