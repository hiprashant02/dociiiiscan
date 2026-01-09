package nc;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Map;
import lc.f;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JsonValueObjectEncoderContext.java */
/* loaded from: classes2.dex */
public final class e implements lc.d, f {

    /* renamed from: a  reason: collision with root package name */
    private e f49251a = null;

    /* renamed from: b  reason: collision with root package name */
    private boolean f49252b = true;

    /* renamed from: c  reason: collision with root package name */
    private final JsonWriter f49253c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Class<?>, lc.c<?>> f49254d;

    /* renamed from: e  reason: collision with root package name */
    private final Map<Class<?>, lc.e<?>> f49255e;

    /* renamed from: f  reason: collision with root package name */
    private final lc.c<Object> f49256f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f49257g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Writer writer, Map<Class<?>, lc.c<?>> map, Map<Class<?>, lc.e<?>> map2, lc.c<Object> cVar, boolean z10) {
        this.f49253c = new JsonWriter(writer);
        this.f49254d = map;
        this.f49255e = map2;
        this.f49256f = cVar;
        this.f49257g = z10;
    }

    private boolean k(Object obj) {
        if (obj != null && !obj.getClass().isArray() && !(obj instanceof Collection) && !(obj instanceof Date) && !(obj instanceof Enum) && !(obj instanceof Number)) {
            return false;
        }
        return true;
    }

    private e n(String str, Object obj) {
        p();
        this.f49253c.name(str);
        if (obj == null) {
            this.f49253c.nullValue();
            return this;
        }
        return c(obj, false);
    }

    private e o(String str, Object obj) {
        if (obj == null) {
            return this;
        }
        p();
        this.f49253c.name(str);
        return c(obj, false);
    }

    private void p() {
        if (this.f49252b) {
            e eVar = this.f49251a;
            if (eVar != null) {
                eVar.p();
                this.f49251a.f49252b = false;
                this.f49251a = null;
                this.f49253c.endObject();
                return;
            }
            return;
        }
        throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
    }

    public e a(int i10) {
        p();
        this.f49253c.value(i10);
        return this;
    }

    public e b(long j10) {
        p();
        this.f49253c.value(j10);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e c(Object obj, boolean z10) {
        int[] iArr;
        Class<?> cls;
        int i10 = 0;
        if (z10 && k(obj)) {
            Object[] objArr = new Object[1];
            if (obj == null) {
                cls = null;
            } else {
                cls = obj.getClass();
            }
            objArr[0] = cls;
            throw new EncodingException(String.format("%s cannot be encoded inline", objArr));
        } else if (obj == null) {
            this.f49253c.nullValue();
            return this;
        } else if (obj instanceof Number) {
            this.f49253c.value((Number) obj);
            return this;
        } else if (obj.getClass().isArray()) {
            if (obj instanceof byte[]) {
                return j((byte[]) obj);
            }
            this.f49253c.beginArray();
            if (obj instanceof int[]) {
                int length = ((int[]) obj).length;
                while (i10 < length) {
                    this.f49253c.value(iArr[i10]);
                    i10++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length2 = jArr.length;
                while (i10 < length2) {
                    b(jArr[i10]);
                    i10++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length3 = dArr.length;
                while (i10 < length3) {
                    this.f49253c.value(dArr[i10]);
                    i10++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length4 = zArr.length;
                while (i10 < length4) {
                    this.f49253c.value(zArr[i10]);
                    i10++;
                }
            } else if (obj instanceof Number[]) {
                for (Number number : (Number[]) obj) {
                    c(number, false);
                }
            } else {
                for (Object obj2 : (Object[]) obj) {
                    c(obj2, false);
                }
            }
            this.f49253c.endArray();
            return this;
        } else if (obj instanceof Collection) {
            this.f49253c.beginArray();
            for (Object obj3 : (Collection) obj) {
                c(obj3, false);
            }
            this.f49253c.endArray();
            return this;
        } else if (obj instanceof Map) {
            this.f49253c.beginObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                try {
                    g((String) key, entry.getValue());
                } catch (ClassCastException e10) {
                    throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                }
            }
            this.f49253c.endObject();
            return this;
        } else {
            lc.c<?> cVar = this.f49254d.get(obj.getClass());
            if (cVar != null) {
                return m(cVar, obj, z10);
            }
            lc.e<?> eVar = this.f49255e.get(obj.getClass());
            if (eVar != null) {
                eVar.encode(obj, this);
                return this;
            } else if (obj instanceof Enum) {
                add(((Enum) obj).name());
                return this;
            } else {
                return m(this.f49256f, obj, z10);
            }
        }
    }

    @Override // lc.f
    /* renamed from: d */
    public e add(String str) {
        p();
        this.f49253c.value(str);
        return this;
    }

    public e e(String str, int i10) {
        p();
        this.f49253c.name(str);
        return a(i10);
    }

    public e f(String str, long j10) {
        p();
        this.f49253c.name(str);
        return b(j10);
    }

    public e g(String str, Object obj) {
        if (this.f49257g) {
            return o(str, obj);
        }
        return n(str, obj);
    }

    public e h(String str, boolean z10) {
        p();
        this.f49253c.name(str);
        return add(z10);
    }

    @Override // lc.f
    /* renamed from: i */
    public e add(boolean z10) {
        p();
        this.f49253c.value(z10);
        return this;
    }

    public e j(byte[] bArr) {
        p();
        if (bArr == null) {
            this.f49253c.nullValue();
        } else {
            this.f49253c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        p();
        this.f49253c.flush();
    }

    e m(lc.c<Object> cVar, Object obj, boolean z10) {
        if (!z10) {
            this.f49253c.beginObject();
        }
        cVar.encode(obj, this);
        if (!z10) {
            this.f49253c.endObject();
        }
        return this;
    }

    @Override // lc.d
    public lc.d add(lc.b bVar, Object obj) {
        return g(bVar.b(), obj);
    }

    @Override // lc.d
    public lc.d add(lc.b bVar, int i10) {
        return e(bVar.b(), i10);
    }

    @Override // lc.d
    public lc.d add(lc.b bVar, long j10) {
        return f(bVar.b(), j10);
    }

    @Override // lc.d
    public lc.d add(lc.b bVar, boolean z10) {
        return h(bVar.b(), z10);
    }
}
