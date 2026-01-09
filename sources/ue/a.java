package ue;

import java.lang.reflect.Array;
/* compiled from: BarcodeMatrix.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b[] f53704a;

    /* renamed from: b  reason: collision with root package name */
    private int f53705b;

    /* renamed from: c  reason: collision with root package name */
    private final int f53706c;

    /* renamed from: d  reason: collision with root package name */
    private final int f53707d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i10, int i11) {
        b[] bVarArr = new b[i10];
        this.f53704a = bVarArr;
        int length = bVarArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.f53704a[i12] = new b(((i11 + 4) * 17) + 1);
        }
        this.f53707d = i11 * 17;
        this.f53706c = i10;
        this.f53705b = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b a() {
        return this.f53704a[this.f53705b];
    }

    public byte[][] b(int i10, int i11) {
        byte[][] bArr = (byte[][]) Array.newInstance(Byte.TYPE, this.f53706c * i11, this.f53707d * i10);
        int i12 = this.f53706c * i11;
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[(i12 - i13) - 1] = this.f53704a[i13 / i11].b(i10);
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f53705b++;
    }
}
