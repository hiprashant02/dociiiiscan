package hl;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.KotlinNothingValueException;
/* compiled from: JsonTreeReader.kt */
/* loaded from: classes5.dex */
public final class l0 {

    /* renamed from: a  reason: collision with root package name */
    private final hl.a f44598a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f44599b;

    /* renamed from: c  reason: collision with root package name */
    private int f44600c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsonTreeReader.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {112}, m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class a extends kotlin.coroutines.jvm.internal.k implements jk.q<xj.c<xj.e0, kotlinx.serialization.json.h>, xj.e0, bk.e<? super kotlinx.serialization.json.h>, Object> {

        /* renamed from: g  reason: collision with root package name */
        int f44601g;

        /* renamed from: h  reason: collision with root package name */
        private /* synthetic */ Object f44602h;

        a(bk.e<? super a> eVar) {
            super(3, eVar);
        }

        @Override // jk.q
        /* renamed from: a */
        public final Object invoke(xj.c<xj.e0, kotlinx.serialization.json.h> cVar, xj.e0 e0Var, bk.e<? super kotlinx.serialization.json.h> eVar) {
            a aVar = new a(eVar);
            aVar.f44602h = cVar;
            return aVar.invokeSuspend(xj.e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f44601g;
            if (i10 != 0) {
                if (i10 == 1) {
                    xj.q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                xj.q.b(obj);
                xj.c cVar = (xj.c) this.f44602h;
                byte E = l0.this.f44598a.E();
                if (E == 1) {
                    return l0.this.j(true);
                }
                if (E == 0) {
                    return l0.this.j(false);
                }
                if (E == 6) {
                    l0 l0Var = l0.this;
                    this.f44601g = 1;
                    obj = l0Var.h(cVar, this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (E == 8) {
                    return l0.this.f();
                } else {
                    hl.a.y(l0.this.f44598a, "Can't begin reading element, unexpected token", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
            return (kotlinx.serialization.json.h) obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsonTreeReader.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.serialization.json.internal.JsonTreeReader", f = "JsonTreeReader.kt", l = {23}, m = "readObject")
    /* loaded from: classes5.dex */
    public static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: f  reason: collision with root package name */
        Object f44604f;

        /* renamed from: g  reason: collision with root package name */
        Object f44605g;

        /* renamed from: h  reason: collision with root package name */
        Object f44606h;

        /* renamed from: i  reason: collision with root package name */
        Object f44607i;

        /* renamed from: j  reason: collision with root package name */
        /* synthetic */ Object f44608j;

        /* renamed from: l  reason: collision with root package name */
        int f44610l;

        b(bk.e<? super b> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f44608j = obj;
            this.f44610l |= Integer.MIN_VALUE;
            return l0.this.h(null, this);
        }
    }

    public l0(kotlinx.serialization.json.f configuration, hl.a lexer) {
        kotlin.jvm.internal.r.g(configuration, "configuration");
        kotlin.jvm.internal.r.g(lexer, "lexer");
        this.f44598a = lexer;
        this.f44599b = configuration.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlinx.serialization.json.h f() {
        boolean z10;
        int i10;
        byte m10 = this.f44598a.m();
        if (this.f44598a.E() != 4) {
            ArrayList arrayList = new ArrayList();
            while (this.f44598a.f()) {
                arrayList.add(e());
                m10 = this.f44598a.m();
                if (m10 != 4) {
                    hl.a aVar = this.f44598a;
                    if (m10 == 9) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i10 = aVar.f44550a;
                    if (!z10) {
                        hl.a.y(aVar, "Expected end of the array or comma", i10, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            if (m10 == 8) {
                this.f44598a.n((byte) 9);
            } else if (m10 == 4) {
                hl.a.y(this.f44598a, "Unexpected trailing comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            return new kotlinx.serialization.json.b(arrayList);
        }
        hl.a.y(this.f44598a, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final kotlinx.serialization.json.h g() {
        return (kotlinx.serialization.json.h) xj.b.b(new xj.a(new a(null)), xj.e0.f54843a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009c -> B:27:0x00a6). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(xj.c<xj.e0, kotlinx.serialization.json.h> r21, bk.e<? super kotlinx.serialization.json.h> r22) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hl.l0.h(xj.c, bk.e):java.lang.Object");
    }

    private final kotlinx.serialization.json.h i() {
        String q10;
        byte n10 = this.f44598a.n((byte) 6);
        if (this.f44598a.E() != 4) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!this.f44598a.f()) {
                    break;
                }
                if (this.f44599b) {
                    q10 = this.f44598a.s();
                } else {
                    q10 = this.f44598a.q();
                }
                this.f44598a.n((byte) 5);
                linkedHashMap.put(q10, e());
                n10 = this.f44598a.m();
                if (n10 != 4) {
                    if (n10 != 7) {
                        hl.a.y(this.f44598a, "Expected end of the object or comma", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            if (n10 == 6) {
                this.f44598a.n((byte) 7);
            } else if (n10 == 4) {
                hl.a.y(this.f44598a, "Unexpected trailing comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            return new kotlinx.serialization.json.u(linkedHashMap);
        }
        hl.a.y(this.f44598a, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlinx.serialization.json.x j(boolean z10) {
        String s10;
        if (!this.f44599b && z10) {
            s10 = this.f44598a.q();
        } else {
            s10 = this.f44598a.s();
        }
        if (!z10 && kotlin.jvm.internal.r.b(s10, "null")) {
            return kotlinx.serialization.json.s.f48187c;
        }
        return new kotlinx.serialization.json.p(s10, z10);
    }

    public final kotlinx.serialization.json.h e() {
        kotlinx.serialization.json.h i10;
        byte E = this.f44598a.E();
        if (E == 1) {
            return j(true);
        }
        if (E == 0) {
            return j(false);
        }
        if (E == 6) {
            int i11 = this.f44600c + 1;
            this.f44600c = i11;
            if (i11 == 200) {
                i10 = g();
            } else {
                i10 = i();
            }
            this.f44600c--;
            return i10;
        } else if (E == 8) {
            return f();
        } else {
            hl.a.y(this.f44598a, "Cannot begin reading element, unexpected token: " + ((int) E), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
