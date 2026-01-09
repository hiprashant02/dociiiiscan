package g3;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import g3.o;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
/* compiled from: ByteArrayLoader.java */
/* loaded from: classes.dex */
public class b<Data> implements o<byte[], Data> {

    /* renamed from: a  reason: collision with root package name */
    private final InterfaceC0543b<Data> f42748a;

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: g3.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0543b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    public b(InterfaceC0543b<Data> interfaceC0543b) {
        this.f42748a = interfaceC0543b;
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<Data> a(byte[] bArr, int i10, int i11, b3.d dVar) {
        return new o.a<>(new s3.d(bArr), new c(bArr, this.f42748a));
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(byte[] bArr) {
        return true;
    }

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class a implements p<byte[], ByteBuffer> {

        /* compiled from: ByteArrayLoader.java */
        /* renamed from: g3.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0542a implements InterfaceC0543b<ByteBuffer> {
            C0542a() {
            }

            @Override // g3.b.InterfaceC0543b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // g3.b.InterfaceC0543b
            /* renamed from: c */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // g3.p
        public o<byte[], ByteBuffer> e(s sVar) {
            return new b(new C0542a());
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f42750a;

        /* renamed from: b  reason: collision with root package name */
        private final InterfaceC0543b<Data> f42751b;

        c(byte[] bArr, InterfaceC0543b<Data> interfaceC0543b) {
            this.f42750a = bArr;
            this.f42751b = interfaceC0543b;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class<Data> a() {
            return this.f42751b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, d.a<? super Data> aVar) {
            aVar.f((Data) this.f42751b.b(this.f42750a));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class d implements p<byte[], InputStream> {

        /* compiled from: ByteArrayLoader.java */
        /* loaded from: classes.dex */
        class a implements InterfaceC0543b<InputStream> {
            a() {
            }

            @Override // g3.b.InterfaceC0543b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // g3.b.InterfaceC0543b
            /* renamed from: c */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // g3.p
        public o<byte[], InputStream> e(s sVar) {
            return new b(new a());
        }

        @Override // g3.p
        public void d() {
        }
    }
}
