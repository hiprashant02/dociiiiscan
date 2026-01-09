package pm;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
/* loaded from: classes5.dex */
public class f implements g {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.asn1.q f50471a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f50472b;

    public f(org.bouncycastle.asn1.q qVar, byte[] bArr) {
        this.f50471a = qVar;
        this.f50472b = bArr;
    }

    @Override // pm.g
    public InputStream getInputStream() {
        return new ByteArrayInputStream(this.f50472b);
    }

    public f(byte[] bArr) {
        this(rl.a.f51961n2, bArr);
    }
}
