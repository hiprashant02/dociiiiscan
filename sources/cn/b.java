package cn;

import java.security.spec.AlgorithmParameterSpec;
/* loaded from: classes5.dex */
public class b implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f8178a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f8179b;

    public b(byte[] bArr) {
        this(bArr, null);
    }

    public b(byte[] bArr, byte[] bArr2) {
        this.f8178a = oo.a.e(bArr);
        this.f8179b = oo.a.e(bArr2);
    }
}
