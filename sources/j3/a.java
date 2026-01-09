package j3;

import com.bumptech.glide.load.data.e;
import java.nio.ByteBuffer;
/* compiled from: ByteBufferRewinder.java */
/* loaded from: classes.dex */
public class a implements e<ByteBuffer> {

    /* renamed from: a  reason: collision with root package name */
    private final ByteBuffer f46925a;

    /* compiled from: ByteBufferRewinder.java */
    /* renamed from: j3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0595a implements e.a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.e.a
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        /* renamed from: c */
        public e<ByteBuffer> b(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f46925a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.e
    /* renamed from: c */
    public ByteBuffer a() {
        this.f46925a.position(0);
        return this.f46925a;
    }

    @Override // com.bumptech.glide.load.data.e
    public void b() {
    }
}
