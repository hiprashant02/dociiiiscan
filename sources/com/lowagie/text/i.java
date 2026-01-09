package com.lowagie.text;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;
/* compiled from: Document.java */
/* loaded from: classes4.dex */
public class i implements AutoCloseable, g {

    /* renamed from: q  reason: collision with root package name */
    private static final String f28910q;

    /* renamed from: r  reason: collision with root package name */
    private static final String f28911r;

    /* renamed from: s  reason: collision with root package name */
    public static boolean f28912s;

    /* renamed from: t  reason: collision with root package name */
    public static boolean f28913t;

    /* renamed from: u  reason: collision with root package name */
    public static float f28914u;

    /* renamed from: a  reason: collision with root package name */
    private List<g> f28915a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f28916b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f28917c;

    /* renamed from: d  reason: collision with root package name */
    protected e0 f28918d;

    /* renamed from: e  reason: collision with root package name */
    protected float f28919e;

    /* renamed from: f  reason: collision with root package name */
    protected float f28920f;

    /* renamed from: g  reason: collision with root package name */
    protected float f28921g;

    /* renamed from: h  reason: collision with root package name */
    protected float f28922h;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f28923i;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f28924j;

    /* renamed from: k  reason: collision with root package name */
    protected String f28925k;

    /* renamed from: l  reason: collision with root package name */
    protected String f28926l;

    /* renamed from: m  reason: collision with root package name */
    protected String f28927m;

    /* renamed from: n  reason: collision with root package name */
    protected int f28928n;

    /* renamed from: o  reason: collision with root package name */
    protected int f28929o;

    /* renamed from: p  reason: collision with root package name */
    String f28930p;

    static {
        String V = V();
        f28910q = V;
        f28911r = "OpenPDF " + V;
        f28912s = true;
        f28913t = false;
        f28914u = 0.86f;
    }

    public i() {
        this(PageSize.A4);
    }

    public static String T() {
        return f28911r;
    }

    private static String V() {
        String str = "UNKNOWN";
        try {
            InputStream resourceAsStream = i.class.getClassLoader().getResourceAsStream("com/lowagie/text/version.properties");
            if (resourceAsStream != null) {
                Properties properties = new Properties();
                properties.load(resourceAsStream);
                str = properties.getProperty("bundleVersion", "UNKNOWN");
            }
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
        } catch (IOException unused) {
        }
        return str;
    }

    public static String y() {
        return "OpenPDF";
    }

    public void B0(String str) {
        this.f28930p = str;
    }

    public float C0() {
        return this.f28918d.F(this.f28921g);
    }

    public float G0(float f10) {
        return this.f28918d.F(this.f28921g + f10);
    }

    public boolean a0() {
        return this.f28923i;
    }

    @Override // com.lowagie.text.g
    public void b() {
        if (!this.f28917c) {
            this.f28916b = true;
        }
        for (g gVar : this.f28915a) {
            gVar.c(this.f28918d);
            gVar.k(this.f28919e, this.f28920f, this.f28921g, this.f28922h);
            gVar.b();
        }
    }

    @Override // com.lowagie.text.g
    public boolean c(e0 e0Var) {
        this.f28918d = e0Var;
        for (g gVar : this.f28915a) {
            gVar.c(e0Var);
        }
        return true;
    }

    public float c0() {
        return this.f28918d.A(this.f28919e);
    }

    @Override // java.lang.AutoCloseable, com.lowagie.text.g
    public void close() {
        if (!this.f28917c) {
            this.f28916b = false;
            this.f28917c = true;
        }
        for (g gVar : this.f28915a) {
            gVar.close();
        }
    }

    @Override // com.lowagie.text.g
    public boolean d() {
        if (this.f28916b && !this.f28917c) {
            for (g gVar : this.f28915a) {
                gVar.d();
            }
            return true;
        }
        return false;
    }

    @Override // com.lowagie.text.k
    public boolean f(j jVar) {
        if (!this.f28917c) {
            if (!this.f28916b && jVar.d()) {
                throw new DocumentException(p003if.a.a("the.document.is.not.open.yet.you.can.only.add.meta.information"));
            }
            if (jVar instanceof e) {
                this.f28929o = ((e) jVar).z(this.f28929o);
            }
            boolean z10 = false;
            for (g gVar : this.f28915a) {
                z10 |= gVar.f(jVar);
            }
            if (jVar instanceof w) {
                w wVar = (w) jVar;
                if (!wVar.b()) {
                    wVar.c();
                }
            }
            return z10;
        }
        throw new DocumentException(p003if.a.a("the.document.has.been.closed.you.can.t.add.any.elements"));
    }

    public float i0(float f10) {
        return this.f28918d.A(this.f28919e + f10);
    }

    public boolean isOpen() {
        return this.f28916b;
    }

    @Override // com.lowagie.text.g
    public boolean k(float f10, float f11, float f12, float f13) {
        this.f28919e = f10;
        this.f28920f = f11;
        this.f28921g = f12;
        this.f28922h = f13;
        for (g gVar : this.f28915a) {
            gVar.k(f10, f11, f12, f13);
        }
        return true;
    }

    public boolean n() {
        try {
            return f(new b0(6, new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy").format(new Date())));
        } catch (DocumentException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public float o0() {
        return this.f28919e;
    }

    public void q(g gVar) {
        this.f28915a.add(gVar);
    }

    public float q0() {
        return this.f28918d.C(this.f28920f);
    }

    public boolean r() {
        return s(T());
    }

    public boolean s(String str) {
        return f(new b0(5, str));
    }

    public float s0(float f10) {
        return this.f28918d.C(this.f28920f + f10);
    }

    public float t() {
        return this.f28918d.x(this.f28922h);
    }

    public float u(float f10) {
        return this.f28918d.x(this.f28922h + f10);
    }

    public float u0() {
        return this.f28920f;
    }

    public String v() {
        return this.f28930p;
    }

    public int w() {
        return this.f28928n;
    }

    public e0 x() {
        return this.f28918d;
    }

    public i(e0 e0Var) {
        this(e0Var, 36.0f, 36.0f, 36.0f, 36.0f);
    }

    public i(e0 e0Var, float f10, float f11, float f12, float f13) {
        this.f28915a = new ArrayList();
        this.f28923i = false;
        this.f28924j = false;
        this.f28925k = null;
        this.f28926l = null;
        this.f28927m = null;
        this.f28928n = 0;
        this.f28929o = 0;
        this.f28930p = "dflt";
        this.f28918d = e0Var;
        this.f28919e = f10;
        this.f28920f = f11;
        this.f28921g = f12;
        this.f28922h = f13;
    }
}
