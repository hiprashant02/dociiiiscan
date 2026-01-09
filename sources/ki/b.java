package ki;

import cl.h;
import el.f;
import gl.a2;
import gl.f2;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.v0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ki.a;
import ki.c;
import ki.d;
import ki.e;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
/* compiled from: FirstPartyData.kt */
@h
/* loaded from: classes4.dex */
public final class b {
    public static final C0612b Companion = new C0612b(null);
    private Map<String, String> _customData;
    private volatile ki.a _demographic;
    private volatile c _location;
    private volatile d _revenue;
    private volatile e _sessionContext;

    /* compiled from: FirstPartyData.kt */
    /* loaded from: classes4.dex */
    public static final class a implements i0<b> {
        public static final a INSTANCE;
        public static final /* synthetic */ f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.fpd.FirstPartyData", aVar, 5);
            q1Var.l("session_context", true);
            q1Var.l("demographic", true);
            q1Var.l("location", true);
            q1Var.l("revenue", true);
            q1Var.l("custom_data", true);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            f2 f2Var = f2.f43867a;
            return new cl.c[]{dl.a.s(e.a.INSTANCE), dl.a.s(a.C0611a.INSTANCE), dl.a.s(c.a.INSTANCE), dl.a.s(d.a.INSTANCE), dl.a.s(new v0(f2Var, f2Var))};
        }

        @Override // cl.c, cl.i, cl.b
        public f getDescriptor() {
            return descriptor;
        }

        @Override // gl.i0
        public cl.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        @Override // cl.b
        public b deserialize(fl.e decoder) {
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            int i10;
            Object obj5;
            r.g(decoder, "decoder");
            f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            Object obj6 = null;
            if (c10.n()) {
                obj5 = c10.D(descriptor2, 0, e.a.INSTANCE, null);
                obj = c10.D(descriptor2, 1, a.C0611a.INSTANCE, null);
                obj2 = c10.D(descriptor2, 2, c.a.INSTANCE, null);
                obj3 = c10.D(descriptor2, 3, d.a.INSTANCE, null);
                f2 f2Var = f2.f43867a;
                obj4 = c10.D(descriptor2, 4, new v0(f2Var, f2Var), null);
                i10 = 31;
            } else {
                boolean z10 = true;
                int i11 = 0;
                Object obj7 = null;
                Object obj8 = null;
                Object obj9 = null;
                Object obj10 = null;
                while (z10) {
                    int E = c10.E(descriptor2);
                    if (E == -1) {
                        z10 = false;
                    } else if (E == 0) {
                        obj6 = c10.D(descriptor2, 0, e.a.INSTANCE, obj6);
                        i11 |= 1;
                    } else if (E == 1) {
                        obj7 = c10.D(descriptor2, 1, a.C0611a.INSTANCE, obj7);
                        i11 |= 2;
                    } else if (E == 2) {
                        obj8 = c10.D(descriptor2, 2, c.a.INSTANCE, obj8);
                        i11 |= 4;
                    } else if (E == 3) {
                        obj9 = c10.D(descriptor2, 3, d.a.INSTANCE, obj9);
                        i11 |= 8;
                    } else if (E != 4) {
                        throw new UnknownFieldException(E);
                    } else {
                        f2 f2Var2 = f2.f43867a;
                        obj10 = c10.D(descriptor2, 4, new v0(f2Var2, f2Var2), obj10);
                        i11 |= 16;
                    }
                }
                obj = obj7;
                obj2 = obj8;
                obj3 = obj9;
                obj4 = obj10;
                Object obj11 = obj6;
                i10 = i11;
                obj5 = obj11;
            }
            c10.b(descriptor2);
            return new b(i10, (e) obj5, (ki.a) obj, (c) obj2, (d) obj3, (Map) obj4, null);
        }

        @Override // cl.i
        public void serialize(fl.f encoder, b value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            f descriptor2 = getDescriptor();
            fl.d c10 = encoder.c(descriptor2);
            b.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }
    }

    /* compiled from: FirstPartyData.kt */
    /* renamed from: ki.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0612b {
        private C0612b() {
        }

        public /* synthetic */ C0612b(j jVar) {
            this();
        }

        public final cl.c<b> serializer() {
            return a.INSTANCE;
        }
    }

    public b() {
    }

    public static final void write$Self(b self, fl.d output, f serialDesc) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z14 = false;
        if (output.m(serialDesc, 0) || self._sessionContext != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.k(serialDesc, 0, e.a.INSTANCE, self._sessionContext);
        }
        if (output.m(serialDesc, 1) || self._demographic != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            output.k(serialDesc, 1, a.C0611a.INSTANCE, self._demographic);
        }
        if (output.m(serialDesc, 2) || self._location != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            output.k(serialDesc, 2, c.a.INSTANCE, self._location);
        }
        if (output.m(serialDesc, 3) || self._revenue != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            output.k(serialDesc, 3, d.a.INSTANCE, self._revenue);
        }
        if (output.m(serialDesc, 4) || self._customData != null) {
            z14 = true;
        }
        if (z14) {
            f2 f2Var = f2.f43867a;
            output.k(serialDesc, 4, new v0(f2Var, f2Var), self._customData);
        }
    }

    public final synchronized void clearAll() {
        this._sessionContext = null;
        this._demographic = null;
        this._location = null;
        this._revenue = null;
        Map<String, String> map = this._customData;
        if (map != null) {
            map.clear();
        }
        this._customData = null;
    }

    public final synchronized Map<String, String> getCustomData() {
        Map<String, String> map;
        map = this._customData;
        if (map == null) {
            map = new ConcurrentHashMap<>();
            this._customData = map;
        }
        return map;
    }

    public final synchronized ki.a getDemographic() {
        ki.a aVar;
        aVar = this._demographic;
        if (aVar == null) {
            aVar = new ki.a();
            this._demographic = aVar;
        }
        return aVar;
    }

    public final synchronized c getLocation() {
        c cVar;
        cVar = this._location;
        if (cVar == null) {
            cVar = new c();
            this._location = cVar;
        }
        return cVar;
    }

    public final synchronized d getRevenue() {
        d dVar;
        dVar = this._revenue;
        if (dVar == null) {
            dVar = new d();
            this._revenue = dVar;
        }
        return dVar;
    }

    public final synchronized e getSessionContext() {
        e eVar;
        eVar = this._sessionContext;
        if (eVar == null) {
            eVar = new e();
            this._sessionContext = eVar;
        }
        return eVar;
    }

    public /* synthetic */ b(int i10, e eVar, ki.a aVar, c cVar, d dVar, Map map, a2 a2Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.INSTANCE.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this._sessionContext = null;
        } else {
            this._sessionContext = eVar;
        }
        if ((i10 & 2) == 0) {
            this._demographic = null;
        } else {
            this._demographic = aVar;
        }
        if ((i10 & 4) == 0) {
            this._location = null;
        } else {
            this._location = cVar;
        }
        if ((i10 & 8) == 0) {
            this._revenue = null;
        } else {
            this._revenue = dVar;
        }
        if ((i10 & 16) == 0) {
            this._customData = null;
        } else {
            this._customData = map;
        }
    }

    private static /* synthetic */ void get_customData$annotations() {
    }

    private static /* synthetic */ void get_demographic$annotations() {
    }

    private static /* synthetic */ void get_location$annotations() {
    }

    private static /* synthetic */ void get_revenue$annotations() {
    }

    private static /* synthetic */ void get_sessionContext$annotations() {
    }
}
