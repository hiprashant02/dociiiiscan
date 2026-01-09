package ia;

import java.util.Arrays;
/* compiled from: EncodedPayload.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final ga.b f45116a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f45117b;

    public h(ga.b bVar, byte[] bArr) {
        if (bVar != null) {
            if (bArr != null) {
                this.f45116a = bVar;
                this.f45117b = bArr;
                return;
            }
            throw new NullPointerException("bytes is null");
        }
        throw new NullPointerException("encoding is null");
    }

    public byte[] a() {
        return this.f45117b;
    }

    public ga.b b() {
        return this.f45116a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (!this.f45116a.equals(hVar.f45116a)) {
            return false;
        }
        return Arrays.equals(this.f45117b, hVar.f45117b);
    }

    public int hashCode() {
        return ((this.f45116a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f45117b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f45116a + ", bytes=[...]}";
    }
}
