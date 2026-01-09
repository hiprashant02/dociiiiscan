package l9;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
/* compiled from: JsonReadContext.java */
/* loaded from: classes2.dex */
public final class d extends com.fasterxml.jackson.core.d {

    /* renamed from: c  reason: collision with root package name */
    protected final d f48424c;

    /* renamed from: d  reason: collision with root package name */
    protected b f48425d;

    /* renamed from: e  reason: collision with root package name */
    protected d f48426e;

    /* renamed from: f  reason: collision with root package name */
    protected String f48427f;

    /* renamed from: g  reason: collision with root package name */
    protected Object f48428g;

    /* renamed from: h  reason: collision with root package name */
    protected int f48429h;

    /* renamed from: i  reason: collision with root package name */
    protected int f48430i;

    public d(d dVar, b bVar, int i10, int i11, int i12) {
        this.f48424c = dVar;
        this.f48425d = bVar;
        this.f16109a = i10;
        this.f48429h = i11;
        this.f48430i = i12;
        this.f16110b = -1;
    }

    private void g(b bVar, String str) {
        JsonParser jsonParser;
        if (bVar.c(str)) {
            Object b10 = bVar.b();
            if (b10 instanceof JsonGenerator) {
                jsonParser = (JsonParser) b10;
            } else {
                jsonParser = null;
            }
            throw new JsonParseException(jsonParser, "Duplicate field '" + str + "'");
        }
    }

    public static d k(b bVar) {
        return new d(null, bVar, 0, 1, 0);
    }

    public d h() {
        this.f48428g = null;
        return this.f48424c;
    }

    public d i(int i10, int i11) {
        b a10;
        d dVar = this.f48426e;
        if (dVar == null) {
            b bVar = this.f48425d;
            if (bVar == null) {
                a10 = null;
            } else {
                a10 = bVar.a();
            }
            dVar = new d(this, a10, 1, i10, i11);
            this.f48426e = dVar;
        } else {
            dVar.p(1, i10, i11);
        }
        return dVar;
    }

    public d j(int i10, int i11) {
        b a10;
        d dVar = this.f48426e;
        if (dVar == null) {
            b bVar = this.f48425d;
            if (bVar == null) {
                a10 = null;
            } else {
                a10 = bVar.a();
            }
            d dVar2 = new d(this, a10, 2, i10, i11);
            this.f48426e = dVar2;
            return dVar2;
        }
        dVar.p(2, i10, i11);
        return dVar;
    }

    public boolean l() {
        int i10 = this.f16110b + 1;
        this.f16110b = i10;
        if (this.f16109a != 0 && i10 > 0) {
            return true;
        }
        return false;
    }

    public String m() {
        return this.f48427f;
    }

    public d n() {
        return this.f48424c;
    }

    public com.fasterxml.jackson.core.c o(Object obj) {
        return new com.fasterxml.jackson.core.c(obj, -1L, this.f48429h, this.f48430i);
    }

    protected void p(int i10, int i11, int i12) {
        this.f16109a = i10;
        this.f16110b = -1;
        this.f48429h = i11;
        this.f48430i = i12;
        this.f48427f = null;
        this.f48428g = null;
        b bVar = this.f48425d;
        if (bVar != null) {
            bVar.d();
        }
    }

    public void q(String str) {
        this.f48427f = str;
        b bVar = this.f48425d;
        if (bVar != null) {
            g(bVar, str);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        int i10 = this.f16109a;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    sb2.append('{');
                    if (this.f48427f != null) {
                        sb2.append('\"');
                        k9.a.a(sb2, this.f48427f);
                        sb2.append('\"');
                    } else {
                        sb2.append('?');
                    }
                    sb2.append('}');
                }
            } else {
                sb2.append('[');
                sb2.append(a());
                sb2.append(']');
            }
        } else {
            sb2.append("/");
        }
        return sb2.toString();
    }
}
