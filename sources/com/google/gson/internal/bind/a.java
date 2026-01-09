package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.m;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
/* compiled from: JsonTreeReader.java */
/* loaded from: classes2.dex */
public final class a extends com.google.gson.stream.a {

    /* renamed from: e  reason: collision with root package name */
    private static final Reader f20059e = new C0373a();

    /* renamed from: f  reason: collision with root package name */
    private static final Object f20060f = new Object();

    /* renamed from: a  reason: collision with root package name */
    private Object[] f20061a;

    /* renamed from: b  reason: collision with root package name */
    private int f20062b;

    /* renamed from: c  reason: collision with root package name */
    private String[] f20063c;

    /* renamed from: d  reason: collision with root package name */
    private int[] f20064d;

    /* compiled from: JsonTreeReader.java */
    /* renamed from: com.google.gson.internal.bind.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0373a extends Reader {
        C0373a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsonTreeReader.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20065a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f20065a = iArr;
            try {
                iArr[JsonToken.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20065a[JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20065a[JsonToken.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20065a[JsonToken.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public a(i iVar) {
        super(f20059e);
        this.f20061a = new Object[32];
        this.f20062b = 0;
        this.f20063c = new String[32];
        this.f20064d = new int[32];
        q(iVar);
    }

    private void b(JsonToken jsonToken) {
        if (peek() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + peek() + locationString());
    }

    private String d(boolean z10) {
        String str;
        b(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) f()).next();
        String str2 = (String) entry.getKey();
        String[] strArr = this.f20063c;
        int i10 = this.f20062b - 1;
        if (z10) {
            str = "<skipped>";
        } else {
            str = str2;
        }
        strArr[i10] = str;
        q(entry.getValue());
        return str2;
    }

    private Object f() {
        return this.f20061a[this.f20062b - 1];
    }

    private String getPath(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f20062b;
            if (i10 < i11) {
                Object[] objArr = this.f20061a;
                Object obj = objArr[i10];
                if (obj instanceof f) {
                    i10++;
                    if (i10 < i11 && (objArr[i10] instanceof Iterator)) {
                        int i12 = this.f20064d[i10];
                        if (z10 && i12 > 0 && (i10 == i11 - 1 || i10 == i11 - 2)) {
                            i12--;
                        }
                        sb2.append('[');
                        sb2.append(i12);
                        sb2.append(']');
                    }
                } else if ((obj instanceof k) && (i10 = i10 + 1) < i11 && (objArr[i10] instanceof Iterator)) {
                    sb2.append('.');
                    String str = this.f20063c[i10];
                    if (str != null) {
                        sb2.append(str);
                    }
                }
                i10++;
            } else {
                return sb2.toString();
            }
        }
    }

    private Object k() {
        Object[] objArr = this.f20061a;
        int i10 = this.f20062b - 1;
        this.f20062b = i10;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    private String locationString() {
        return " at path " + getPath();
    }

    private void q(Object obj) {
        int i10 = this.f20062b;
        Object[] objArr = this.f20061a;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            this.f20061a = Arrays.copyOf(objArr, i11);
            this.f20064d = Arrays.copyOf(this.f20064d, i11);
            this.f20063c = (String[]) Arrays.copyOf(this.f20063c, i11);
        }
        Object[] objArr2 = this.f20061a;
        int i12 = this.f20062b;
        this.f20062b = i12 + 1;
        objArr2[i12] = obj;
    }

    @Override // com.google.gson.stream.a
    public void beginArray() {
        b(JsonToken.BEGIN_ARRAY);
        q(((f) f()).iterator());
        this.f20064d[this.f20062b - 1] = 0;
    }

    @Override // com.google.gson.stream.a
    public void beginObject() {
        b(JsonToken.BEGIN_OBJECT);
        q(((k) f()).r().iterator());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i c() {
        JsonToken peek = peek();
        if (peek != JsonToken.NAME && peek != JsonToken.END_ARRAY && peek != JsonToken.END_OBJECT && peek != JsonToken.END_DOCUMENT) {
            i iVar = (i) f();
            skipValue();
            return iVar;
        }
        throw new IllegalStateException("Unexpected " + peek + " when reading a JsonElement.");
    }

    @Override // com.google.gson.stream.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f20061a = new Object[]{f20060f};
        this.f20062b = 1;
    }

    @Override // com.google.gson.stream.a
    public void endArray() {
        b(JsonToken.END_ARRAY);
        k();
        k();
        int i10 = this.f20062b;
        if (i10 > 0) {
            int[] iArr = this.f20064d;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // com.google.gson.stream.a
    public void endObject() {
        b(JsonToken.END_OBJECT);
        this.f20063c[this.f20062b - 1] = null;
        k();
        k();
        int i10 = this.f20062b;
        if (i10 > 0) {
            int[] iArr = this.f20064d;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // com.google.gson.stream.a
    public String getPreviousPath() {
        return getPath(true);
    }

    @Override // com.google.gson.stream.a
    public boolean hasNext() {
        JsonToken peek = peek();
        if (peek != JsonToken.END_OBJECT && peek != JsonToken.END_ARRAY && peek != JsonToken.END_DOCUMENT) {
            return true;
        }
        return false;
    }

    public void n() {
        b(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) f()).next();
        q(entry.getValue());
        q(new m((String) entry.getKey()));
    }

    @Override // com.google.gson.stream.a
    public boolean nextBoolean() {
        b(JsonToken.BOOLEAN);
        boolean b10 = ((m) k()).b();
        int i10 = this.f20062b;
        if (i10 > 0) {
            int[] iArr = this.f20064d;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return b10;
    }

    @Override // com.google.gson.stream.a
    public double nextDouble() {
        JsonToken peek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (peek != jsonToken && peek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + peek + locationString());
        }
        double o10 = ((m) f()).o();
        if (!isLenient() && (Double.isNaN(o10) || Double.isInfinite(o10))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + o10);
        }
        k();
        int i10 = this.f20062b;
        if (i10 > 0) {
            int[] iArr = this.f20064d;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return o10;
    }

    @Override // com.google.gson.stream.a
    public int nextInt() {
        JsonToken peek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (peek != jsonToken && peek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + peek + locationString());
        }
        int e10 = ((m) f()).e();
        k();
        int i10 = this.f20062b;
        if (i10 > 0) {
            int[] iArr = this.f20064d;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return e10;
    }

    @Override // com.google.gson.stream.a
    public long nextLong() {
        JsonToken peek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (peek != jsonToken && peek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + peek + locationString());
        }
        long i10 = ((m) f()).i();
        k();
        int i11 = this.f20062b;
        if (i11 > 0) {
            int[] iArr = this.f20064d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return i10;
    }

    @Override // com.google.gson.stream.a
    public String nextName() {
        return d(false);
    }

    @Override // com.google.gson.stream.a
    public void nextNull() {
        b(JsonToken.NULL);
        k();
        int i10 = this.f20062b;
        if (i10 > 0) {
            int[] iArr = this.f20064d;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // com.google.gson.stream.a
    public String nextString() {
        JsonToken peek = peek();
        JsonToken jsonToken = JsonToken.STRING;
        if (peek != jsonToken && peek != JsonToken.NUMBER) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + peek + locationString());
        }
        String j10 = ((m) k()).j();
        int i10 = this.f20062b;
        if (i10 > 0) {
            int[] iArr = this.f20064d;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return j10;
    }

    @Override // com.google.gson.stream.a
    public JsonToken peek() {
        if (this.f20062b == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object f10 = f();
        if (f10 instanceof Iterator) {
            boolean z10 = this.f20061a[this.f20062b - 2] instanceof k;
            Iterator it2 = (Iterator) f10;
            if (it2.hasNext()) {
                if (z10) {
                    return JsonToken.NAME;
                }
                q(it2.next());
                return peek();
            } else if (z10) {
                return JsonToken.END_OBJECT;
            } else {
                return JsonToken.END_ARRAY;
            }
        } else if (f10 instanceof k) {
            return JsonToken.BEGIN_OBJECT;
        } else {
            if (f10 instanceof f) {
                return JsonToken.BEGIN_ARRAY;
            }
            if (f10 instanceof m) {
                m mVar = (m) f10;
                if (mVar.t()) {
                    return JsonToken.STRING;
                }
                if (mVar.q()) {
                    return JsonToken.BOOLEAN;
                }
                if (mVar.s()) {
                    return JsonToken.NUMBER;
                }
                throw new AssertionError();
            } else if (f10 instanceof j) {
                return JsonToken.NULL;
            } else {
                if (f10 == f20060f) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new MalformedJsonException("Custom JsonElement subclass " + f10.getClass().getName() + " is not supported");
            }
        }
    }

    @Override // com.google.gson.stream.a
    public void skipValue() {
        int i10 = b.f20065a[peek().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        k();
                        int i11 = this.f20062b;
                        if (i11 > 0) {
                            int[] iArr = this.f20064d;
                            int i12 = i11 - 1;
                            iArr[i12] = iArr[i12] + 1;
                            return;
                        }
                        return;
                    }
                    return;
                }
                endObject();
                return;
            }
            endArray();
            return;
        }
        d(true);
    }

    @Override // com.google.gson.stream.a
    public String toString() {
        return a.class.getSimpleName() + locationString();
    }

    @Override // com.google.gson.stream.a
    public String getPath() {
        return getPath(false);
    }
}
