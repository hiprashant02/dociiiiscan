package l9;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
/* compiled from: JsonWriteContext.java */
/* loaded from: classes2.dex */
public class e extends com.fasterxml.jackson.core.d {

    /* renamed from: c  reason: collision with root package name */
    protected final e f48431c;

    /* renamed from: d  reason: collision with root package name */
    protected b f48432d;

    /* renamed from: e  reason: collision with root package name */
    protected e f48433e;

    /* renamed from: f  reason: collision with root package name */
    protected String f48434f;

    /* renamed from: g  reason: collision with root package name */
    protected Object f48435g;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f48436h;

    protected e(int i10, e eVar, b bVar) {
        this.f16109a = i10;
        this.f48431c = eVar;
        this.f48432d = bVar;
        this.f16110b = -1;
    }

    private final void g(b bVar, String str) {
        JsonGenerator jsonGenerator;
        if (bVar.c(str)) {
            Object b10 = bVar.b();
            String str2 = "Duplicate field '" + str + "'";
            if (b10 instanceof JsonGenerator) {
                jsonGenerator = (JsonGenerator) b10;
            } else {
                jsonGenerator = null;
            }
            throw new JsonGenerationException(str2, jsonGenerator);
        }
    }

    public static e l(b bVar) {
        return new e(0, null, bVar);
    }

    protected void h(StringBuilder sb2) {
        int i10 = this.f16109a;
        if (i10 == 2) {
            sb2.append('{');
            if (this.f48434f != null) {
                sb2.append('\"');
                sb2.append(this.f48434f);
                sb2.append('\"');
            } else {
                sb2.append('?');
            }
            sb2.append('}');
        } else if (i10 == 1) {
            sb2.append('[');
            sb2.append(a());
            sb2.append(']');
        } else {
            sb2.append("/");
        }
    }

    public e i() {
        this.f48435g = null;
        return this.f48431c;
    }

    public e j() {
        b a10;
        e eVar = this.f48433e;
        if (eVar == null) {
            b bVar = this.f48432d;
            if (bVar == null) {
                a10 = null;
            } else {
                a10 = bVar.a();
            }
            e eVar2 = new e(1, this, a10);
            this.f48433e = eVar2;
            return eVar2;
        }
        return eVar.m(1);
    }

    public e k() {
        b a10;
        e eVar = this.f48433e;
        if (eVar == null) {
            b bVar = this.f48432d;
            if (bVar == null) {
                a10 = null;
            } else {
                a10 = bVar.a();
            }
            e eVar2 = new e(2, this, a10);
            this.f48433e = eVar2;
            return eVar2;
        }
        return eVar.m(2);
    }

    protected e m(int i10) {
        this.f16109a = i10;
        this.f16110b = -1;
        this.f48434f = null;
        this.f48436h = false;
        this.f48435g = null;
        b bVar = this.f48432d;
        if (bVar != null) {
            bVar.d();
        }
        return this;
    }

    public int n(String str) {
        if (this.f48436h) {
            return 4;
        }
        this.f48436h = true;
        this.f48434f = str;
        b bVar = this.f48432d;
        if (bVar != null) {
            g(bVar, str);
        }
        if (this.f16110b >= 0) {
            return 1;
        }
        return 0;
    }

    public int o() {
        int i10 = this.f16109a;
        if (i10 == 2) {
            if (!this.f48436h) {
                return 5;
            }
            this.f48436h = false;
            this.f16110b++;
            return 2;
        } else if (i10 == 1) {
            int i11 = this.f16110b;
            this.f16110b = i11 + 1;
            if (i11 < 0) {
                return 0;
            }
            return 1;
        } else {
            int i12 = this.f16110b + 1;
            this.f16110b = i12;
            if (i12 == 0) {
                return 0;
            }
            return 3;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        h(sb2);
        return sb2.toString();
    }
}
