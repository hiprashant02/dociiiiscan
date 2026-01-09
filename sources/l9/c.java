package l9;

import com.fasterxml.jackson.core.JsonGenerator;
/* compiled from: JsonGeneratorImpl.java */
/* loaded from: classes2.dex */
public abstract class c extends j9.a {

    /* renamed from: r  reason: collision with root package name */
    protected static final int[] f48418r = k9.a.e();

    /* renamed from: m  reason: collision with root package name */
    protected final k9.b f48419m;

    /* renamed from: n  reason: collision with root package name */
    protected int[] f48420n;

    /* renamed from: o  reason: collision with root package name */
    protected int f48421o;

    /* renamed from: p  reason: collision with root package name */
    protected com.fasterxml.jackson.core.g f48422p;

    /* renamed from: q  reason: collision with root package name */
    protected boolean f48423q;

    public c(k9.b bVar, int i10, com.fasterxml.jackson.core.e eVar) {
        super(i10, eVar);
        this.f48420n = f48418r;
        this.f48422p = n9.d.f49193f;
        this.f48419m = bVar;
        if (JsonGenerator.Feature.ESCAPE_NON_ASCII.enabledIn(i10)) {
            this.f48421o = 127;
        }
        this.f48423q = !JsonGenerator.Feature.QUOTE_FIELD_NAMES.enabledIn(i10);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public final void I0(String str, String str2) {
        t(str);
        G0(str2);
    }

    public JsonGenerator a1(com.fasterxml.jackson.core.g gVar) {
        this.f48422p = gVar;
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public JsonGenerator f(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f48421o = i10;
        return this;
    }
}
