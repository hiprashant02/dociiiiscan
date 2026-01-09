package j3;

import com.bumptech.glide.load.engine.t;
import t3.k;
/* compiled from: BytesResource.java */
/* loaded from: classes.dex */
public class b implements t<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f46926a;

    public b(byte[] bArr) {
        this.f46926a = (byte[]) k.d(bArr);
    }

    @Override // com.bumptech.glide.load.engine.t
    /* renamed from: a */
    public byte[] get() {
        return this.f46926a;
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<byte[]> b() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return this.f46926a.length;
    }

    @Override // com.bumptech.glide.load.engine.t
    public void recycle() {
    }
}
