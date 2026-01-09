package io.grpc;

import com.google.common.base.i;
import com.ironsource.b9;
import io.grpc.j;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.Immutable;
/* compiled from: CallOptions.java */
@Immutable
/* loaded from: classes5.dex */
public final class c {

    /* renamed from: k  reason: collision with root package name */
    public static final c f45281k = new c();

    /* renamed from: a  reason: collision with root package name */
    private q f45282a;

    /* renamed from: b  reason: collision with root package name */
    private Executor f45283b;

    /* renamed from: c  reason: collision with root package name */
    private String f45284c;

    /* renamed from: d  reason: collision with root package name */
    private b f45285d;

    /* renamed from: e  reason: collision with root package name */
    private String f45286e;

    /* renamed from: f  reason: collision with root package name */
    private Object[][] f45287f;

    /* renamed from: g  reason: collision with root package name */
    private List<j.a> f45288g;

    /* renamed from: h  reason: collision with root package name */
    private Boolean f45289h;

    /* renamed from: i  reason: collision with root package name */
    private Integer f45290i;

    /* renamed from: j  reason: collision with root package name */
    private Integer f45291j;

    /* compiled from: CallOptions.java */
    /* loaded from: classes5.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final String f45292a;

        /* renamed from: b  reason: collision with root package name */
        private final T f45293b;

        private a(String str, T t10) {
            this.f45292a = str;
            this.f45293b = t10;
        }

        public static <T> a<T> b(String str) {
            com.google.common.base.o.o(str, "debugString");
            return new a<>(str, null);
        }

        public String toString() {
            return this.f45292a;
        }
    }

    private c() {
        this.f45288g = Collections.emptyList();
        this.f45287f = (Object[][]) Array.newInstance(Object.class, 0, 2);
    }

    public String a() {
        return this.f45284c;
    }

    public String b() {
        return this.f45286e;
    }

    public b c() {
        return this.f45285d;
    }

    public q d() {
        return this.f45282a;
    }

    public Executor e() {
        return this.f45283b;
    }

    public Integer f() {
        return this.f45290i;
    }

    public Integer g() {
        return this.f45291j;
    }

    public <T> T h(a<T> aVar) {
        com.google.common.base.o.o(aVar, b9.h.W);
        int i10 = 0;
        while (true) {
            Object[][] objArr = this.f45287f;
            if (i10 >= objArr.length) {
                return (T) ((a) aVar).f45293b;
            }
            if (aVar.equals(objArr[i10][0])) {
                return (T) this.f45287f[i10][1];
            }
            i10++;
        }
    }

    public List<j.a> i() {
        return this.f45288g;
    }

    public boolean j() {
        return Boolean.TRUE.equals(this.f45289h);
    }

    public c k(b bVar) {
        c cVar = new c(this);
        cVar.f45285d = bVar;
        return cVar;
    }

    public c l(q qVar) {
        c cVar = new c(this);
        cVar.f45282a = qVar;
        return cVar;
    }

    public c m(Executor executor) {
        c cVar = new c(this);
        cVar.f45283b = executor;
        return cVar;
    }

    public c n(int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.h(z10, "invalid maxsize %s", i10);
        c cVar = new c(this);
        cVar.f45290i = Integer.valueOf(i10);
        return cVar;
    }

    public c o(int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.h(z10, "invalid maxsize %s", i10);
        c cVar = new c(this);
        cVar.f45291j = Integer.valueOf(i10);
        return cVar;
    }

    public <T> c p(a<T> aVar, T t10) {
        int i10;
        com.google.common.base.o.o(aVar, b9.h.W);
        com.google.common.base.o.o(t10, "value");
        c cVar = new c(this);
        int i11 = 0;
        while (true) {
            Object[][] objArr = this.f45287f;
            if (i11 < objArr.length) {
                if (aVar.equals(objArr[i11][0])) {
                    break;
                }
                i11++;
            } else {
                i11 = -1;
                break;
            }
        }
        int length = this.f45287f.length;
        if (i11 == -1) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, length + i10, 2);
        cVar.f45287f = objArr2;
        Object[][] objArr3 = this.f45287f;
        System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
        if (i11 == -1) {
            Object[][] objArr4 = cVar.f45287f;
            int length2 = this.f45287f.length;
            Object[] objArr5 = new Object[2];
            objArr5[0] = aVar;
            objArr5[1] = t10;
            objArr4[length2] = objArr5;
        } else {
            Object[][] objArr6 = cVar.f45287f;
            Object[] objArr7 = new Object[2];
            objArr7[0] = aVar;
            objArr7[1] = t10;
            objArr6[i11] = objArr7;
        }
        return cVar;
    }

    public c q(j.a aVar) {
        c cVar = new c(this);
        ArrayList arrayList = new ArrayList(this.f45288g.size() + 1);
        arrayList.addAll(this.f45288g);
        arrayList.add(aVar);
        cVar.f45288g = Collections.unmodifiableList(arrayList);
        return cVar;
    }

    public c r() {
        c cVar = new c(this);
        cVar.f45289h = Boolean.TRUE;
        return cVar;
    }

    public c s() {
        c cVar = new c(this);
        cVar.f45289h = Boolean.FALSE;
        return cVar;
    }

    public String toString() {
        Class<?> cls;
        i.b d10 = com.google.common.base.i.c(this).d("deadline", this.f45282a).d("authority", this.f45284c).d("callCredentials", this.f45285d);
        Executor executor = this.f45283b;
        if (executor != null) {
            cls = executor.getClass();
        } else {
            cls = null;
        }
        return d10.d("executor", cls).d("compressorName", this.f45286e).d("customOptions", Arrays.deepToString(this.f45287f)).e("waitForReady", j()).d("maxInboundMessageSize", this.f45290i).d("maxOutboundMessageSize", this.f45291j).d("streamTracerFactories", this.f45288g).toString();
    }

    private c(c cVar) {
        this.f45288g = Collections.emptyList();
        this.f45282a = cVar.f45282a;
        this.f45284c = cVar.f45284c;
        this.f45285d = cVar.f45285d;
        this.f45283b = cVar.f45283b;
        this.f45286e = cVar.f45286e;
        this.f45287f = cVar.f45287f;
        this.f45289h = cVar.f45289h;
        this.f45290i = cVar.f45290i;
        this.f45291j = cVar.f45291j;
        this.f45288g = cVar.f45288g;
    }
}
