package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.proto.Protobuf;
import com.ironsource.b9;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProtobufDataEncoderContext.java */
/* loaded from: classes2.dex */
public final class d implements lc.d {

    /* renamed from: f */
    private static final Charset f18606f = Charset.forName("UTF-8");

    /* renamed from: g */
    private static final lc.b f18607g = lc.b.a(b9.h.W).b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

    /* renamed from: h */
    private static final lc.b f18608h = lc.b.a("value").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

    /* renamed from: i */
    private static final lc.c<Map.Entry<Object, Object>> f18609i = new c();

    /* renamed from: a */
    private OutputStream f18610a;

    /* renamed from: b */
    private final Map<Class<?>, lc.c<?>> f18611b;

    /* renamed from: c */
    private final Map<Class<?>, lc.e<?>> f18612c;

    /* renamed from: d */
    private final lc.c<Object> f18613d;

    /* renamed from: e */
    private final f f18614e = new f(this);

    /* compiled from: ProtobufDataEncoderContext.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f18615a;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            f18615a = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18615a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18615a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public d(OutputStream outputStream, Map<Class<?>, lc.c<?>> map, Map<Class<?>, lc.e<?>> map2, lc.c<Object> cVar) {
        this.f18610a = outputStream;
        this.f18611b = map;
        this.f18612c = map2;
        this.f18613d = cVar;
    }

    private static ByteBuffer k(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> long l(lc.c<T> cVar, T t10) {
        b bVar = new b();
        try {
            OutputStream outputStream = this.f18610a;
            this.f18610a = bVar;
            cVar.encode(t10, this);
            this.f18610a = outputStream;
            long b10 = bVar.b();
            bVar.close();
            return b10;
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private <T> d m(lc.c<T> cVar, lc.b bVar, T t10, boolean z10) {
        long l10 = l(cVar, t10);
        if (z10 && l10 == 0) {
            return this;
        }
        s((q(bVar) << 3) | 2);
        t(l10);
        cVar.encode(t10, this);
        return this;
    }

    private <T> d n(lc.e<T> eVar, lc.b bVar, T t10, boolean z10) {
        this.f18614e.b(bVar, z10);
        eVar.encode(t10, this.f18614e);
        return this;
    }

    private static Protobuf p(lc.b bVar) {
        Protobuf protobuf = (Protobuf) bVar.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static int q(lc.b bVar) {
        Protobuf protobuf = (Protobuf) bVar.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public static /* synthetic */ void r(Map.Entry entry, lc.d dVar) {
        dVar.add(f18607g, entry.getKey());
        dVar.add(f18608h, entry.getValue());
    }

    private void s(int i10) {
        while ((i10 & (-128)) != 0) {
            this.f18610a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f18610a.write(i10 & 127);
    }

    private void t(long j10) {
        while (((-128) & j10) != 0) {
            this.f18610a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f18610a.write(((int) j10) & 127);
    }

    @Override // lc.d
    /* renamed from: b */
    public d add(lc.b bVar, int i10) {
        return c(bVar, i10, true);
    }

    d c(lc.b bVar, int i10, boolean z10) {
        if (z10 && i10 == 0) {
            return this;
        }
        Protobuf p10 = p(bVar);
        int i11 = a.f18615a[p10.intEncoding().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    s((p10.tag() << 3) | 5);
                    this.f18610a.write(k(4).putInt(i10).array());
                }
            } else {
                s(p10.tag() << 3);
                s((i10 << 1) ^ (i10 >> 31));
            }
        } else {
            s(p10.tag() << 3);
            s(i10);
        }
        return this;
    }

    @Override // lc.d
    /* renamed from: d */
    public d add(lc.b bVar, long j10) {
        return e(bVar, j10, true);
    }

    d e(lc.b bVar, long j10, boolean z10) {
        if (z10 && j10 == 0) {
            return this;
        }
        Protobuf p10 = p(bVar);
        int i10 = a.f18615a[p10.intEncoding().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    s((p10.tag() << 3) | 1);
                    this.f18610a.write(k(8).putLong(j10).array());
                }
            } else {
                s(p10.tag() << 3);
                t((j10 >> 63) ^ (j10 << 1));
            }
        } else {
            s(p10.tag() << 3);
            t(j10);
        }
        return this;
    }

    @Override // lc.d
    /* renamed from: f */
    public d add(lc.b bVar, boolean z10) {
        return g(bVar, z10, true);
    }

    public d g(lc.b bVar, boolean z10, boolean z11) {
        return c(bVar, z10 ? 1 : 0, z11);
    }

    lc.d h(lc.b bVar, double d10, boolean z10) {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        s((q(bVar) << 3) | 1);
        this.f18610a.write(k(8).putDouble(d10).array());
        return this;
    }

    lc.d i(lc.b bVar, float f10, boolean z10) {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        s((q(bVar) << 3) | 5);
        this.f18610a.write(k(4).putFloat(f10).array());
        return this;
    }

    public lc.d j(lc.b bVar, Object obj, boolean z10) {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z10 && charSequence.length() == 0) {
                return this;
            }
            s((q(bVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f18606f);
            s(bytes.length);
            this.f18610a.write(bytes);
            return this;
        } else if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                j(bVar, obj2, false);
            }
            return this;
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                m(f18609i, bVar, entry, false);
            }
            return this;
        } else if (obj instanceof Double) {
            return h(bVar, ((Double) obj).doubleValue(), z10);
        } else {
            if (obj instanceof Float) {
                return i(bVar, ((Float) obj).floatValue(), z10);
            }
            if (obj instanceof Number) {
                return e(bVar, ((Number) obj).longValue(), z10);
            }
            if (obj instanceof Boolean) {
                return g(bVar, ((Boolean) obj).booleanValue(), z10);
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z10 && bArr.length == 0) {
                    return this;
                }
                s((q(bVar) << 3) | 2);
                s(bArr.length);
                this.f18610a.write(bArr);
                return this;
            }
            lc.c<?> cVar = this.f18611b.get(obj.getClass());
            if (cVar != null) {
                return m(cVar, bVar, obj, z10);
            }
            lc.e<?> eVar = this.f18612c.get(obj.getClass());
            if (eVar != null) {
                return n(eVar, bVar, obj, z10);
            }
            if (obj instanceof oc.a) {
                return add(bVar, ((oc.a) obj).getNumber());
            }
            if (obj instanceof Enum) {
                return add(bVar, ((Enum) obj).ordinal());
            }
            return m(this.f18613d, bVar, obj, z10);
        }
    }

    public d o(Object obj) {
        if (obj == null) {
            return this;
        }
        lc.c<?> cVar = this.f18611b.get(obj.getClass());
        if (cVar != null) {
            cVar.encode(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    @Override // lc.d
    public lc.d add(lc.b bVar, Object obj) {
        return j(bVar, obj, true);
    }
}
