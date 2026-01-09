package d3;
/* compiled from: ByteArrayAdapter.java */
/* loaded from: classes.dex */
public final class f implements a<byte[]> {
    @Override // d3.a
    public int a() {
        return 1;
    }

    @Override // d3.a
    /* renamed from: c */
    public int b(byte[] bArr) {
        return bArr.length;
    }

    @Override // d3.a
    /* renamed from: d */
    public byte[] newArray(int i10) {
        return new byte[i10];
    }

    @Override // d3.a
    public String getTag() {
        return "ByteArrayPool";
    }
}
