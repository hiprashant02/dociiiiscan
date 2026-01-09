package com.nineoldandroids.animation;

import android.view.View;
import java.util.HashMap;
import java.util.Map;
/* compiled from: ObjectAnimator.java */
/* loaded from: classes2.dex */
public final class g extends k {
    private static final Map<String, uh.c> G;
    private Object D;
    private String E;
    private uh.c F;

    static {
        HashMap hashMap = new HashMap();
        G = hashMap;
        hashMap.put("alpha", h.f40337a);
        hashMap.put("pivotX", h.f40338b);
        hashMap.put("pivotY", h.f40339c);
        hashMap.put("translationX", h.f40340d);
        hashMap.put("translationY", h.f40341e);
        hashMap.put("rotation", h.f40342f);
        hashMap.put("rotationX", h.f40343g);
        hashMap.put("rotationY", h.f40344h);
        hashMap.put("scaleX", h.f40345i);
        hashMap.put("scaleY", h.f40346j);
        hashMap.put("scrollX", h.f40347k);
        hashMap.put("scrollY", h.f40348l);
        hashMap.put("x", h.f40349m);
        hashMap.put("y", h.f40350n);
    }

    public g() {
    }

    public static g B(Object obj, String str, float... fArr) {
        g gVar = new g(obj, str);
        gVar.w(fArr);
        return gVar;
    }

    @Override // com.nineoldandroids.animation.k
    /* renamed from: A */
    public g p() {
        return (g) super.mo10clone();
    }

    @Override // com.nineoldandroids.animation.k
    /* renamed from: C */
    public g v(long j10) {
        super.setDuration(j10);
        return this;
    }

    public void D(uh.c cVar) {
        i[] iVarArr = this.f40395r;
        if (iVarArr != null) {
            i iVar = iVarArr[0];
            String g10 = iVar.g();
            iVar.m(cVar);
            this.f40396s.remove(g10);
            this.f40396s.put(this.E, iVar);
        }
        if (this.F != null) {
            this.E = cVar.b();
        }
        this.F = cVar;
        this.f40388k = false;
    }

    public void E(String str) {
        i[] iVarArr = this.f40395r;
        if (iVarArr != null) {
            i iVar = iVarArr[0];
            String g10 = iVar.g();
            iVar.o(str);
            this.f40396s.remove(g10);
            this.f40396s.put(str, iVar);
        }
        this.E = str;
        this.f40388k = false;
    }

    @Override // com.nineoldandroids.animation.k
    void m(float f10) {
        super.m(f10);
        int length = this.f40395r.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f40395r[i10].k(this.D);
        }
    }

    @Override // com.nineoldandroids.animation.a
    public void setTarget(Object obj) {
        Object obj2 = this.D;
        if (obj2 != obj) {
            this.D = obj;
            if (obj2 != null && obj != null && obj2.getClass() == obj.getClass()) {
                return;
            }
            this.f40388k = false;
        }
    }

    @Override // com.nineoldandroids.animation.a
    public void setupEndValues() {
        t();
        int length = this.f40395r.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f40395r[i10].p(this.D);
        }
    }

    @Override // com.nineoldandroids.animation.a
    public void setupStartValues() {
        t();
        int length = this.f40395r.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f40395r[i10].u(this.D);
        }
    }

    @Override // com.nineoldandroids.animation.k, com.nineoldandroids.animation.a
    public void start() {
        super.start();
    }

    @Override // com.nineoldandroids.animation.k
    void t() {
        if (!this.f40388k) {
            if (this.F == null && wh.a.f54332q && (this.D instanceof View)) {
                Map<String, uh.c> map = G;
                if (map.containsKey(this.E)) {
                    D(map.get(this.E));
                }
            }
            int length = this.f40395r.length;
            for (int i10 = 0; i10 < length; i10++) {
                this.f40395r[i10].s(this.D);
            }
            super.t();
        }
    }

    @Override // com.nineoldandroids.animation.k
    public String toString() {
        String str = "ObjectAnimator@" + Integer.toHexString(hashCode()) + ", target " + this.D;
        if (this.f40395r != null) {
            for (int i10 = 0; i10 < this.f40395r.length; i10++) {
                str = str + "\n    " + this.f40395r[i10].toString();
            }
        }
        return str;
    }

    @Override // com.nineoldandroids.animation.k
    public void w(float... fArr) {
        i[] iVarArr = this.f40395r;
        if (iVarArr != null && iVarArr.length != 0) {
            super.w(fArr);
            return;
        }
        uh.c cVar = this.F;
        if (cVar != null) {
            x(i.j(cVar, fArr));
        } else {
            x(i.i(this.E, fArr));
        }
    }

    private g(Object obj, String str) {
        this.D = obj;
        E(str);
    }
}
