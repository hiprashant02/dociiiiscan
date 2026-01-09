package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.r;
import com.ironsource.b9;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
/* compiled from: TypeAdapters.java */
/* loaded from: classes.dex */
public final class m {
    public static final q<com.bykv.vk.openvk.preload.a.h> A;
    public static final r B;
    public static final r C;
    private static q<Class> D;
    private static q<BitSet> E;
    private static q<Boolean> F;
    private static q<Number> G;
    private static q<Number> H;
    private static q<Number> I;
    private static q<AtomicInteger> J;
    private static q<AtomicBoolean> K;
    private static q<AtomicIntegerArray> L;
    private static q<Number> M;
    private static q<Character> N;
    private static q<String> O;
    private static q<StringBuilder> P;
    private static q<StringBuffer> Q;
    private static q<URL> R;
    private static q<URI> S;
    private static q<InetAddress> T;
    private static q<UUID> U;
    private static q<Currency> V;
    private static q<Calendar> W;
    private static q<Locale> X;

    /* renamed from: a  reason: collision with root package name */
    public static final r f10130a;

    /* renamed from: b  reason: collision with root package name */
    public static final r f10131b;

    /* renamed from: c  reason: collision with root package name */
    public static final q<Boolean> f10132c;

    /* renamed from: d  reason: collision with root package name */
    public static final r f10133d;

    /* renamed from: e  reason: collision with root package name */
    public static final r f10134e;

    /* renamed from: f  reason: collision with root package name */
    public static final r f10135f;

    /* renamed from: g  reason: collision with root package name */
    public static final r f10136g;

    /* renamed from: h  reason: collision with root package name */
    public static final r f10137h;

    /* renamed from: i  reason: collision with root package name */
    public static final r f10138i;

    /* renamed from: j  reason: collision with root package name */
    public static final r f10139j;

    /* renamed from: k  reason: collision with root package name */
    public static final q<Number> f10140k;

    /* renamed from: l  reason: collision with root package name */
    public static final r f10141l;

    /* renamed from: m  reason: collision with root package name */
    public static final r f10142m;

    /* renamed from: n  reason: collision with root package name */
    public static final q<BigDecimal> f10143n;

    /* renamed from: o  reason: collision with root package name */
    public static final q<BigInteger> f10144o;

    /* renamed from: p  reason: collision with root package name */
    public static final r f10145p;

    /* renamed from: q  reason: collision with root package name */
    public static final r f10146q;

    /* renamed from: r  reason: collision with root package name */
    public static final r f10147r;

    /* renamed from: s  reason: collision with root package name */
    public static final r f10148s;

    /* renamed from: t  reason: collision with root package name */
    public static final r f10149t;

    /* renamed from: u  reason: collision with root package name */
    public static final r f10150u;

    /* renamed from: v  reason: collision with root package name */
    public static final r f10151v;

    /* renamed from: w  reason: collision with root package name */
    public static final r f10152w;

    /* renamed from: x  reason: collision with root package name */
    public static final r f10153x;

    /* renamed from: y  reason: collision with root package name */
    public static final r f10154y;

    /* renamed from: z  reason: collision with root package name */
    public static final r f10155z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypeAdapters.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.a.m$30  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass30 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10172a;

        static {
            int[] iArr = new int[com.bykv.vk.openvk.preload.a.d.b.values().length];
            f10172a = iArr;
            try {
                iArr[com.bykv.vk.openvk.preload.a.d.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10172a[com.bykv.vk.openvk.preload.a.d.b.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10172a[com.bykv.vk.openvk.preload.a.d.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10172a[com.bykv.vk.openvk.preload.a.d.b.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10172a[com.bykv.vk.openvk.preload.a.d.b.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10172a[com.bykv.vk.openvk.preload.a.d.b.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10172a[com.bykv.vk.openvk.preload.a.d.b.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10172a[com.bykv.vk.openvk.preload.a.d.b.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10172a[com.bykv.vk.openvk.preload.a.d.b.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10172a[com.bykv.vk.openvk.preload.a.d.b.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    static {
        q<Class> a10 = new q<Class>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.1
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Class cls) {
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Class a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }
        }.a();
        D = a10;
        f10130a = a(Class.class, a10);
        q<BitSet> a11 = new q<BitSet>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.12
            /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
                if (java.lang.Integer.parseInt(r1) != 0) goto L15;
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
                r5 = false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
                if (r7.m() != 0) goto L15;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private static java.util.BitSet b(com.bykv.vk.openvk.preload.a.d.a r7) {
                /*
                    java.util.BitSet r0 = new java.util.BitSet
                    r0.<init>()
                    r7.a()
                    com.bykv.vk.openvk.preload.a.d.b r1 = r7.f()
                    r2 = 0
                    r3 = r2
                Le:
                    com.bykv.vk.openvk.preload.a.d.b r4 = com.bykv.vk.openvk.preload.a.d.b.END_ARRAY
                    if (r1 == r4) goto L67
                    int[] r4 = com.bykv.vk.openvk.preload.a.b.a.m.AnonymousClass30.f10172a
                    int r5 = r1.ordinal()
                    r4 = r4[r5]
                    r5 = 1
                    if (r4 == r5) goto L55
                    r6 = 2
                    if (r4 == r6) goto L50
                    r6 = 3
                    if (r4 != r6) goto L40
                    java.lang.String r1 = r7.h()
                    int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L30
                    if (r1 == 0) goto L2e
                    goto L5b
                L2e:
                    r5 = r2
                    goto L5b
                L30:
                    com.bykv.vk.openvk.preload.a.o r7 = new com.bykv.vk.openvk.preload.a.o
                    java.lang.String r0 = java.lang.String.valueOf(r1)
                    java.lang.String r1 = "Error: Expecting: bitset number value (1, 0), Found: "
                    java.lang.String r0 = r1.concat(r0)
                    r7.<init>(r0)
                    throw r7
                L40:
                    com.bykv.vk.openvk.preload.a.o r7 = new com.bykv.vk.openvk.preload.a.o
                    java.lang.String r0 = java.lang.String.valueOf(r1)
                    java.lang.String r1 = "Invalid bitset value type: "
                    java.lang.String r0 = r1.concat(r0)
                    r7.<init>(r0)
                    throw r7
                L50:
                    boolean r5 = r7.i()
                    goto L5b
                L55:
                    int r1 = r7.m()
                    if (r1 == 0) goto L2e
                L5b:
                    if (r5 == 0) goto L60
                    r0.set(r3)
                L60:
                    int r3 = r3 + 1
                    com.bykv.vk.openvk.preload.a.d.b r1 = r7.f()
                    goto Le
                L67:
                    r7.b()
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.b.a.m.AnonymousClass12.b(com.bykv.vk.openvk.preload.a.d.a):java.util.BitSet");
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ BitSet a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return b(aVar);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, BitSet bitSet) {
                BitSet bitSet2 = bitSet;
                cVar.d();
                int length = bitSet2.length();
                for (int i10 = 0; i10 < length; i10++) {
                    cVar.a(bitSet2.get(i10) ? 1L : 0L);
                }
                cVar.e();
            }
        }.a();
        E = a11;
        f10131b = a(BitSet.class, a11);
        F = new q<Boolean>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.23
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Boolean bool) {
                cVar.a(bool);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Boolean a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                com.bykv.vk.openvk.preload.a.d.b f10 = aVar.f();
                if (f10 == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                } else if (f10 == com.bykv.vk.openvk.preload.a.d.b.STRING) {
                    return Boolean.valueOf(Boolean.parseBoolean(aVar.h()));
                } else {
                    return Boolean.valueOf(aVar.i());
                }
            }
        };
        f10132c = new q<Boolean>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.31
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Boolean bool) {
                Boolean bool2 = bool;
                cVar.b(bool2 == null ? "null" : bool2.toString());
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Boolean a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Boolean.valueOf(aVar.h());
            }
        };
        f10133d = a(Boolean.TYPE, Boolean.class, F);
        q<Number> qVar = new q<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.32
            private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Byte.valueOf((byte) aVar.m());
                } catch (NumberFormatException e10) {
                    throw new o(e10);
                }
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return b(aVar);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Number number) {
                cVar.a(number);
            }
        };
        G = qVar;
        f10134e = a(Byte.TYPE, Byte.class, qVar);
        q<Number> qVar2 = new q<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.33
            private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Short.valueOf((short) aVar.m());
                } catch (NumberFormatException e10) {
                    throw new o(e10);
                }
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return b(aVar);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Number number) {
                cVar.a(number);
            }
        };
        H = qVar2;
        f10135f = a(Short.TYPE, Short.class, qVar2);
        q<Number> qVar3 = new q<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.34
            private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Integer.valueOf(aVar.m());
                } catch (NumberFormatException e10) {
                    throw new o(e10);
                }
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return b(aVar);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Number number) {
                cVar.a(number);
            }
        };
        I = qVar3;
        f10136g = a(Integer.TYPE, Integer.class, qVar3);
        q<AtomicInteger> a12 = new q<AtomicInteger>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.35
            private static AtomicInteger b(com.bykv.vk.openvk.preload.a.d.a aVar) {
                try {
                    return new AtomicInteger(aVar.m());
                } catch (NumberFormatException e10) {
                    throw new o(e10);
                }
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ AtomicInteger a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return b(aVar);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, AtomicInteger atomicInteger) {
                cVar.a(atomicInteger.get());
            }
        }.a();
        J = a12;
        f10137h = a(AtomicInteger.class, a12);
        q<AtomicBoolean> a13 = new q<AtomicBoolean>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.36
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, AtomicBoolean atomicBoolean) {
                cVar.d(atomicBoolean.get());
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ AtomicBoolean a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return new AtomicBoolean(aVar.i());
            }
        }.a();
        K = a13;
        f10138i = a(AtomicBoolean.class, a13);
        q<AtomicIntegerArray> a14 = new q<AtomicIntegerArray>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.2
            private static AtomicIntegerArray b(com.bykv.vk.openvk.preload.a.d.a aVar) {
                ArrayList arrayList = new ArrayList();
                aVar.a();
                while (aVar.e()) {
                    try {
                        arrayList.add(Integer.valueOf(aVar.m()));
                    } catch (NumberFormatException e10) {
                        throw new o(e10);
                    }
                }
                aVar.b();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i10 = 0; i10 < size; i10++) {
                    atomicIntegerArray.set(i10, ((Integer) arrayList.get(i10)).intValue());
                }
                return atomicIntegerArray;
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ AtomicIntegerArray a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return b(aVar);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, AtomicIntegerArray atomicIntegerArray) {
                AtomicIntegerArray atomicIntegerArray2 = atomicIntegerArray;
                cVar.d();
                int length = atomicIntegerArray2.length();
                for (int i10 = 0; i10 < length; i10++) {
                    cVar.a(atomicIntegerArray2.get(i10));
                }
                cVar.e();
            }
        }.a();
        L = a14;
        f10139j = a(AtomicIntegerArray.class, a14);
        f10140k = new q<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.3
            private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Long.valueOf(aVar.l());
                } catch (NumberFormatException e10) {
                    throw new o(e10);
                }
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return b(aVar);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Number number) {
                cVar.a(number);
            }
        };
        new q<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.4
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Number number) {
                cVar.a(number);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Float.valueOf((float) aVar.k());
            }
        };
        new q<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.5
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Number number) {
                cVar.a(number);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Double.valueOf(aVar.k());
            }
        };
        q<Number> qVar4 = new q<Number>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.6
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Number number) {
                cVar.a(number);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                com.bykv.vk.openvk.preload.a.d.b f10 = aVar.f();
                int i10 = AnonymousClass30.f10172a[f10.ordinal()];
                if (i10 == 1 || i10 == 3) {
                    return new com.bykv.vk.openvk.preload.a.b.f(aVar.h());
                }
                if (i10 == 4) {
                    aVar.j();
                    return null;
                }
                throw new o("Expecting number, got: ".concat(String.valueOf(f10)));
            }
        };
        M = qVar4;
        f10141l = a(Number.class, qVar4);
        q<Character> qVar5 = new q<Character>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.7
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Character ch2) {
                Character ch3 = ch2;
                cVar.b(ch3 == null ? null : String.valueOf(ch3));
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Character a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                String h10 = aVar.h();
                if (h10.length() == 1) {
                    return Character.valueOf(h10.charAt(0));
                }
                throw new o("Expecting character, got: ".concat(h10));
            }
        };
        N = qVar5;
        f10142m = a(Character.TYPE, Character.class, qVar5);
        O = new q<String>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.8
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, String str) {
                cVar.b(str);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ String a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                com.bykv.vk.openvk.preload.a.d.b f10 = aVar.f();
                if (f10 == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                } else if (f10 == com.bykv.vk.openvk.preload.a.d.b.BOOLEAN) {
                    return Boolean.toString(aVar.i());
                } else {
                    return aVar.h();
                }
            }
        };
        f10143n = new q<BigDecimal>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.9
            private static BigDecimal b(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return new BigDecimal(aVar.h());
                } catch (NumberFormatException e10) {
                    throw new o(e10);
                }
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ BigDecimal a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return b(aVar);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, BigDecimal bigDecimal) {
                cVar.a(bigDecimal);
            }
        };
        f10144o = new q<BigInteger>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.10
            private static BigInteger b(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return new BigInteger(aVar.h());
                } catch (NumberFormatException e10) {
                    throw new o(e10);
                }
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ BigInteger a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return b(aVar);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, BigInteger bigInteger) {
                cVar.a(bigInteger);
            }
        };
        f10145p = a(String.class, O);
        q<StringBuilder> qVar6 = new q<StringBuilder>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.11
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, StringBuilder sb2) {
                StringBuilder sb3 = sb2;
                cVar.b(sb3 == null ? null : sb3.toString());
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ StringBuilder a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return new StringBuilder(aVar.h());
            }
        };
        P = qVar6;
        f10146q = a(StringBuilder.class, qVar6);
        q<StringBuffer> qVar7 = new q<StringBuffer>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.13
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, StringBuffer stringBuffer) {
                StringBuffer stringBuffer2 = stringBuffer;
                cVar.b(stringBuffer2 == null ? null : stringBuffer2.toString());
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ StringBuffer a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return new StringBuffer(aVar.h());
            }
        };
        Q = qVar7;
        f10147r = a(StringBuffer.class, qVar7);
        q<URL> qVar8 = new q<URL>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.14
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, URL url) {
                URL url2 = url;
                cVar.b(url2 == null ? null : url2.toExternalForm());
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ URL a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                String h10 = aVar.h();
                if ("null".equals(h10)) {
                    return null;
                }
                return new URL(h10);
            }
        };
        R = qVar8;
        f10148s = a(URL.class, qVar8);
        q<URI> qVar9 = new q<URI>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.15
            private static URI b(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    String h10 = aVar.h();
                    if ("null".equals(h10)) {
                        return null;
                    }
                    return new URI(h10);
                } catch (URISyntaxException e10) {
                    throw new com.bykv.vk.openvk.preload.a.i(e10);
                }
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ URI a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return b(aVar);
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, URI uri) {
                URI uri2 = uri;
                cVar.b(uri2 == null ? null : uri2.toASCIIString());
            }
        };
        S = qVar9;
        f10149t = a(URI.class, qVar9);
        q<InetAddress> qVar10 = new q<InetAddress>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.16
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, InetAddress inetAddress) {
                InetAddress inetAddress2 = inetAddress;
                cVar.b(inetAddress2 == null ? null : inetAddress2.getHostAddress());
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ InetAddress a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return InetAddress.getByName(aVar.h());
            }
        };
        T = qVar10;
        f10150u = b(InetAddress.class, qVar10);
        q<UUID> qVar11 = new q<UUID>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.17
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, UUID uuid) {
                UUID uuid2 = uuid;
                cVar.b(uuid2 == null ? null : uuid2.toString());
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ UUID a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return UUID.fromString(aVar.h());
            }
        };
        U = qVar11;
        f10151v = a(UUID.class, qVar11);
        q<Currency> a15 = new q<Currency>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.18
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Currency currency) {
                cVar.b(currency.getCurrencyCode());
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Currency a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                return Currency.getInstance(aVar.h());
            }
        }.a();
        V = a15;
        f10152w = a(Currency.class, a15);
        f10153x = new r() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.19
            @Override // com.bykv.vk.openvk.preload.a.r
            public final <T> q<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                if (aVar.a() != Timestamp.class) {
                    return null;
                }
                final q<T> a16 = dVar.a((Class) Date.class);
                return (q<T>) new q<Timestamp>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.19.1
                    @Override // com.bykv.vk.openvk.preload.a.q
                    public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Timestamp timestamp) {
                        a16.a(cVar, timestamp);
                    }

                    @Override // com.bykv.vk.openvk.preload.a.q
                    public final /* synthetic */ Timestamp a(com.bykv.vk.openvk.preload.a.d.a aVar2) {
                        Date date = (Date) a16.a(aVar2);
                        if (date != null) {
                            return new Timestamp(date.getTime());
                        }
                        return null;
                    }
                };
            }
        };
        final q<Calendar> qVar12 = new q<Calendar>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.20
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Calendar calendar) {
                Calendar calendar2 = calendar;
                if (calendar2 == null) {
                    cVar.h();
                    return;
                }
                cVar.f();
                cVar.a("year");
                cVar.a(calendar2.get(1));
                cVar.a("month");
                cVar.a(calendar2.get(2));
                cVar.a("dayOfMonth");
                cVar.a(calendar2.get(5));
                cVar.a("hourOfDay");
                cVar.a(calendar2.get(11));
                cVar.a("minute");
                cVar.a(calendar2.get(12));
                cVar.a("second");
                cVar.a(calendar2.get(13));
                cVar.g();
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Calendar a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                aVar.c();
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (aVar.f() != com.bykv.vk.openvk.preload.a.d.b.END_OBJECT) {
                    String g10 = aVar.g();
                    int m10 = aVar.m();
                    if ("year".equals(g10)) {
                        i10 = m10;
                    } else if ("month".equals(g10)) {
                        i11 = m10;
                    } else if ("dayOfMonth".equals(g10)) {
                        i12 = m10;
                    } else if ("hourOfDay".equals(g10)) {
                        i13 = m10;
                    } else if ("minute".equals(g10)) {
                        i14 = m10;
                    } else if ("second".equals(g10)) {
                        i15 = m10;
                    }
                }
                aVar.d();
                return new GregorianCalendar(i10, i11, i12, i13, i14, i15);
            }
        };
        W = qVar12;
        f10154y = new r() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.28
            @Override // com.bykv.vk.openvk.preload.a.r
            public final <T> q<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                Class<? super T> a16 = aVar.a();
                if (a16 != r1 && a16 != r2) {
                    return null;
                }
                return qVar12;
            }

            public final String toString() {
                return "Factory[type=" + r1.getName() + "+" + r2.getName() + ",adapter=" + qVar12 + b9.i.f23668e;
            }
        };
        q<Locale> qVar13 = new q<Locale>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.21
            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Locale locale) {
                Locale locale2 = locale;
                cVar.b(locale2 == null ? null : locale2.toString());
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final /* synthetic */ Locale a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(aVar.h(), "_");
                String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (nextToken2 == null && nextToken3 == null) {
                    return new Locale(nextToken);
                }
                if (nextToken3 == null) {
                    return new Locale(nextToken, nextToken2);
                }
                return new Locale(nextToken, nextToken2, nextToken3);
            }
        };
        X = qVar13;
        f10155z = a(Locale.class, qVar13);
        q<com.bykv.vk.openvk.preload.a.h> qVar14 = new q<com.bykv.vk.openvk.preload.a.h>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.22
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.bykv.vk.openvk.preload.a.q
            /* renamed from: b */
            public com.bykv.vk.openvk.preload.a.h a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                switch (AnonymousClass30.f10172a[aVar.f().ordinal()]) {
                    case 1:
                        return new com.bykv.vk.openvk.preload.a.m(new com.bykv.vk.openvk.preload.a.b.f(aVar.h()));
                    case 2:
                        return new com.bykv.vk.openvk.preload.a.m(Boolean.valueOf(aVar.i()));
                    case 3:
                        return new com.bykv.vk.openvk.preload.a.m(aVar.h());
                    case 4:
                        aVar.j();
                        return com.bykv.vk.openvk.preload.a.j.f10331a;
                    case 5:
                        com.bykv.vk.openvk.preload.a.f fVar = new com.bykv.vk.openvk.preload.a.f();
                        aVar.a();
                        while (aVar.e()) {
                            fVar.a(a(aVar));
                        }
                        aVar.b();
                        return fVar;
                    case 6:
                        com.bykv.vk.openvk.preload.a.k kVar = new com.bykv.vk.openvk.preload.a.k();
                        aVar.c();
                        while (aVar.e()) {
                            kVar.a(aVar.g(), a(aVar));
                        }
                        aVar.d();
                        return kVar;
                    default:
                        throw new IllegalArgumentException();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.bykv.vk.openvk.preload.a.q
            public void a(com.bykv.vk.openvk.preload.a.d.c cVar, com.bykv.vk.openvk.preload.a.h hVar) {
                if (hVar != null && !(hVar instanceof com.bykv.vk.openvk.preload.a.j)) {
                    boolean z10 = hVar instanceof com.bykv.vk.openvk.preload.a.m;
                    if (z10) {
                        if (z10) {
                            com.bykv.vk.openvk.preload.a.m mVar = (com.bykv.vk.openvk.preload.a.m) hVar;
                            if (mVar.h()) {
                                cVar.a(mVar.a());
                                return;
                            } else if (mVar.g()) {
                                cVar.d(mVar.f());
                                return;
                            } else {
                                cVar.b(mVar.b());
                                return;
                            }
                        }
                        throw new IllegalStateException("Not a JSON Primitive: ".concat(String.valueOf(hVar)));
                    }
                    boolean z11 = hVar instanceof com.bykv.vk.openvk.preload.a.f;
                    if (z11) {
                        cVar.d();
                        if (z11) {
                            Iterator<com.bykv.vk.openvk.preload.a.h> it2 = ((com.bykv.vk.openvk.preload.a.f) hVar).iterator();
                            while (it2.hasNext()) {
                                a(cVar, it2.next());
                            }
                            cVar.e();
                            return;
                        }
                        throw new IllegalStateException("Not a JSON Array: ".concat(String.valueOf(hVar)));
                    }
                    boolean z12 = hVar instanceof com.bykv.vk.openvk.preload.a.k;
                    if (z12) {
                        cVar.f();
                        if (z12) {
                            for (Map.Entry<String, com.bykv.vk.openvk.preload.a.h> entry : ((com.bykv.vk.openvk.preload.a.k) hVar).g()) {
                                cVar.a(entry.getKey());
                                a(cVar, entry.getValue());
                            }
                            cVar.g();
                            return;
                        }
                        throw new IllegalStateException("Not a JSON Object: ".concat(String.valueOf(hVar)));
                    }
                    throw new IllegalArgumentException("Couldn't write " + hVar.getClass());
                }
                cVar.h();
            }
        };
        A = qVar14;
        B = b(com.bykv.vk.openvk.preload.a.h.class, qVar14);
        C = new r() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.24
            @Override // com.bykv.vk.openvk.preload.a.r
            public final <T> q<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                Class a16 = aVar.a();
                if (Enum.class.isAssignableFrom(a16) && a16 != Enum.class) {
                    if (!a16.isEnum()) {
                        a16 = (Class<? super Object>) a16.getSuperclass();
                    }
                    return new a(a16);
                }
                return null;
            }
        };
    }

    public static <TT> r a(final com.bykv.vk.openvk.preload.a.c.a<TT> aVar, final q<TT> qVar) {
        return new r() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.25
            @Override // com.bykv.vk.openvk.preload.a.r
            public final <T> q<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar2) {
                if (aVar2.equals(com.bykv.vk.openvk.preload.a.c.a.this)) {
                    return qVar;
                }
                return null;
            }
        };
    }

    private static <T1> r b(final Class<T1> cls, final q<T1> qVar) {
        return new r() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.29
            @Override // com.bykv.vk.openvk.preload.a.r
            public final <T2> q<T2> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T2> aVar) {
                final Class<? super T2> a10 = aVar.a();
                if (!cls.isAssignableFrom(a10)) {
                    return null;
                }
                return (q<T2>) new q<T1>() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.29.1
                    @Override // com.bykv.vk.openvk.preload.a.q
                    public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T1 t12) {
                        qVar.a(cVar, t12);
                    }

                    @Override // com.bykv.vk.openvk.preload.a.q
                    public final T1 a(com.bykv.vk.openvk.preload.a.d.a aVar2) {
                        T1 t12 = (T1) qVar.a(aVar2);
                        if (t12 == null || a10.isInstance(t12)) {
                            return t12;
                        }
                        throw new o("Expected a " + a10.getName() + " but was " + t12.getClass().getName());
                    }
                };
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + qVar + b9.i.f23668e;
            }
        };
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static final class a<T extends Enum<T>> extends q<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, T> f10173a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private final Map<T, String> f10174b = new HashMap();

        public a(Class<T> cls) {
            T[] enumConstants;
            try {
                for (T t10 : cls.getEnumConstants()) {
                    String name = t10.name();
                    com.bykv.vk.openvk.preload.a.a.b bVar = (com.bykv.vk.openvk.preload.a.a.b) cls.getField(name).getAnnotation(com.bykv.vk.openvk.preload.a.a.b.class);
                    if (bVar != null) {
                        name = bVar.a();
                        for (String str : bVar.b()) {
                            this.f10173a.put(str, t10);
                        }
                    }
                    this.f10173a.put(name, t10);
                    this.f10174b.put(t10, name);
                }
            } catch (NoSuchFieldException e10) {
                throw new AssertionError(e10);
            }
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) {
            Enum r32 = (Enum) obj;
            cVar.b(r32 == null ? null : this.f10174b.get(r32));
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) {
            if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            return this.f10173a.get(aVar.h());
        }
    }

    public static <TT> r a(final Class<TT> cls, final q<TT> qVar) {
        return new r() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.26
            @Override // com.bykv.vk.openvk.preload.a.r
            public final <T> q<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                if (aVar.a() == cls) {
                    return qVar;
                }
                return null;
            }

            public final String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + qVar + b9.i.f23668e;
            }
        };
    }

    public static <TT> r a(final Class<TT> cls, final Class<TT> cls2, final q<? super TT> qVar) {
        return new r() { // from class: com.bykv.vk.openvk.preload.a.b.a.m.27
            @Override // com.bykv.vk.openvk.preload.a.r
            public final <T> q<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                Class<? super T> a10 = aVar.a();
                if (a10 != cls && a10 != cls2) {
                    return null;
                }
                return qVar;
            }

            public final String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + qVar + b9.i.f23668e;
            }
        };
    }
}
