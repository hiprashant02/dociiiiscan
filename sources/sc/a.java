package sc;

import com.google.firebase.firestore.model.k;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_IndexEntry.java */
/* loaded from: classes2.dex */
public final class a extends e {

    /* renamed from: a  reason: collision with root package name */
    private final int f52367a;

    /* renamed from: b  reason: collision with root package name */
    private final k f52368b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f52369c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f52370d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i10, k kVar, byte[] bArr, byte[] bArr2) {
        this.f52367a = i10;
        if (kVar != null) {
            this.f52368b = kVar;
            if (bArr != null) {
                this.f52369c = bArr;
                if (bArr2 != null) {
                    this.f52370d = bArr2;
                    return;
                }
                throw new NullPointerException("Null directionalValue");
            }
            throw new NullPointerException("Null arrayValue");
        }
        throw new NullPointerException("Null documentKey");
    }

    @Override // sc.e
    public byte[] c() {
        return this.f52369c;
    }

    @Override // sc.e
    public byte[] d() {
        return this.f52370d;
    }

    @Override // sc.e
    public k e() {
        return this.f52368b;
    }

    public boolean equals(Object obj) {
        byte[] c10;
        byte[] d10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f52367a == eVar.f() && this.f52368b.equals(eVar.e())) {
            byte[] bArr = this.f52369c;
            boolean z10 = eVar instanceof a;
            if (z10) {
                c10 = ((a) eVar).f52369c;
            } else {
                c10 = eVar.c();
            }
            if (Arrays.equals(bArr, c10)) {
                byte[] bArr2 = this.f52370d;
                if (z10) {
                    d10 = ((a) eVar).f52370d;
                } else {
                    d10 = eVar.d();
                }
                if (Arrays.equals(bArr2, d10)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // sc.e
    public int f() {
        return this.f52367a;
    }

    public int hashCode() {
        return ((((((this.f52367a ^ 1000003) * 1000003) ^ this.f52368b.hashCode()) * 1000003) ^ Arrays.hashCode(this.f52369c)) * 1000003) ^ Arrays.hashCode(this.f52370d);
    }

    public String toString() {
        return "IndexEntry{indexId=" + this.f52367a + ", documentKey=" + this.f52368b + ", arrayValue=" + Arrays.toString(this.f52369c) + ", directionalValue=" + Arrays.toString(this.f52370d) + "}";
    }
}
