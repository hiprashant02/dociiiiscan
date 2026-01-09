package dn;

import java.security.PrivateKey;
import java.util.Map;
/* loaded from: classes5.dex */
public class b implements PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private final PrivateKey f41534a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Object> f41535b;

    public PrivateKey a() {
        return this.f41534a;
    }

    public boolean equals(Object obj) {
        PrivateKey privateKey;
        if (obj instanceof b) {
            privateKey = this.f41534a;
            obj = ((b) obj).f41534a;
        } else {
            privateKey = this.f41534a;
        }
        return privateKey.equals(obj);
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.f41534a.getAlgorithm();
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return this.f41534a.getEncoded();
    }

    @Override // java.security.Key
    public String getFormat() {
        return this.f41534a.getFormat();
    }

    public int hashCode() {
        return this.f41534a.hashCode();
    }

    public String toString() {
        Object obj;
        if (this.f41535b.containsKey("label")) {
            obj = this.f41535b.get("label");
        } else {
            obj = this.f41534a;
        }
        return obj.toString();
    }
}
