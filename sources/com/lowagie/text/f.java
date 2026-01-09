package com.lowagie.text;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* compiled from: Chunk.java */
/* loaded from: classes4.dex */
public class f implements j {

    /* renamed from: d  reason: collision with root package name */
    public static final f f28881d = new f("\n");

    /* renamed from: e  reason: collision with root package name */
    public static final f f28882e;

    /* renamed from: a  reason: collision with root package name */
    protected StringBuffer f28883a;

    /* renamed from: b  reason: collision with root package name */
    protected l f28884b;

    /* renamed from: c  reason: collision with root package name */
    protected Map<String, Object> f28885c;

    static {
        f fVar = new f("");
        f28882e = fVar;
        fVar.u();
    }

    public f() {
        this.f28883a = null;
        this.f28884b = null;
        this.f28885c = null;
        this.f28883a = new StringBuffer();
        this.f28884b = new l();
    }

    private f o(String str, Object obj) {
        if (this.f28885c == null) {
            this.f28885c = new HashMap();
        }
        this.f28885c.put(str, obj);
        return this;
    }

    public StringBuffer a(String str) {
        StringBuffer stringBuffer = this.f28883a;
        stringBuffer.append(str);
        return stringBuffer;
    }

    @Override // com.lowagie.text.j
    public boolean d() {
        return true;
    }

    @Override // com.lowagie.text.j
    public boolean e(k kVar) {
        try {
            return kVar.f(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    public Map<String, Object> f() {
        return this.f28885c;
    }

    @Override // com.lowagie.text.j
    public boolean g() {
        return true;
    }

    @Override // com.lowagie.text.j
    public ArrayList<j> h() {
        ArrayList<j> arrayList = new ArrayList<>();
        arrayList.add(this);
        return arrayList;
    }

    public String i() {
        return this.f28883a.toString();
    }

    public l j() {
        return this.f28884b;
    }

    public com.lowagie.text.pdf.w k() {
        Map<String, Object> map = this.f28885c;
        if (map == null) {
            return null;
        }
        return (com.lowagie.text.pdf.w) map.get("HYPHENATION");
    }

    public boolean l() {
        if (this.f28885c != null) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if (this.f28883a.toString().trim().length() == 0 && !this.f28883a.toString().contains("\n") && this.f28885c == null) {
            return true;
        }
        return false;
    }

    public f n(String str) {
        return o("ACTION", new com.lowagie.text.pdf.m0(str));
    }

    public void p(Map<String, Object> map) {
        this.f28885c = map;
    }

    public void q(l lVar) {
        this.f28884b = lVar;
    }

    public f r(com.lowagie.text.pdf.w wVar) {
        return o("HYPHENATION", wVar);
    }

    public f s(String str) {
        return o("LOCALDESTINATION", str);
    }

    public f t(String str) {
        return o("LOCALGOTO", str);
    }

    public String toString() {
        return i();
    }

    @Override // com.lowagie.text.j
    public int type() {
        return 10;
    }

    public f u() {
        return o("NEWPAGE", null);
    }

    public f(String str, l lVar) {
        this.f28883a = null;
        this.f28884b = null;
        this.f28885c = null;
        this.f28883a = new StringBuffer(str);
        this.f28884b = lVar;
    }

    public f(String str) {
        this(str, new l());
    }

    public f(o oVar, float f10, float f11) {
        this("￼", new l());
        o p02 = o.p0(oVar);
        p02.V0(Float.NaN, Float.NaN);
        o("IMAGE", new Object[]{p02, Float.valueOf(f10), Float.valueOf(f11), Boolean.FALSE});
    }
}
