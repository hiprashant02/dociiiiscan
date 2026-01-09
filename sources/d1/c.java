package d1;

import java.nio.ByteBuffer;
/* compiled from: Table.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    protected int f41268a;

    /* renamed from: b  reason: collision with root package name */
    protected ByteBuffer f41269b;

    /* renamed from: c  reason: collision with root package name */
    private int f41270c;

    /* renamed from: d  reason: collision with root package name */
    private int f41271d;

    /* renamed from: e  reason: collision with root package name */
    d f41272e = d.a();

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(int i10) {
        return i10 + this.f41269b.getInt(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int b(int i10) {
        if (i10 < this.f41271d) {
            return this.f41269b.getShort(this.f41270c + i10);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(int i10, ByteBuffer byteBuffer) {
        this.f41269b = byteBuffer;
        if (byteBuffer != null) {
            this.f41268a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f41270c = i11;
            this.f41271d = this.f41269b.getShort(i11);
            return;
        }
        this.f41268a = 0;
        this.f41270c = 0;
        this.f41271d = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int d(int i10) {
        int i11 = i10 + this.f41268a;
        return i11 + this.f41269b.getInt(i11) + 4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e(int i10) {
        int i11 = i10 + this.f41268a;
        return this.f41269b.getInt(i11 + this.f41269b.getInt(i11));
    }
}
