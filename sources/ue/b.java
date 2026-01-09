package ue;
/* compiled from: BarcodeRow.java */
/* loaded from: classes2.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f53708a;

    /* renamed from: b  reason: collision with root package name */
    private int f53709b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(int i10) {
        this.f53708a = new byte[i10];
    }

    private void c(int i10, boolean z10) {
        this.f53708a[i10] = z10 ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z10, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.f53709b;
            this.f53709b = i12 + 1;
            c(i12, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] b(int i10) {
        int length = this.f53708a.length * i10;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = this.f53708a[i11 / i10];
        }
        return bArr;
    }
}
