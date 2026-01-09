package com.lowagie.text.pdf;

import com.inmobi.commons.core.configs.AdConfig;
import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.pdf.z0;
import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PdfSmartCopy.java */
/* loaded from: classes4.dex */
public class d3 extends z0 {
    private Map<a, u1> C0;

    /* compiled from: PdfSmartCopy.java */
    /* loaded from: classes4.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private byte[] f29433a;

        /* renamed from: b  reason: collision with root package name */
        private int f29434b;

        /* renamed from: c  reason: collision with root package name */
        private MessageDigest f29435c;

        /* renamed from: d  reason: collision with root package name */
        private final int f29436d = 100;

        a(h0 h0Var) {
            try {
                this.f29435c = MessageDigest.getInstance("MD5");
                e eVar = new e();
                c(h0Var, 100, eVar);
                this.f29433a = eVar.V();
                this.f29435c = null;
            } catch (Exception e10) {
                throw new ExceptionConverter(e10);
            }
        }

        private void a(p0 p0Var, int i10, e eVar) {
            eVar.q("$A");
            if (i10 > 0) {
                for (int i11 = 0; i11 < p0Var.I(); i11++) {
                    c(p0Var.E(i11), i10, eVar);
                }
                return;
            }
            throw new IOException("Max level reached");
        }

        private void b(d1 d1Var, int i10, e eVar) {
            eVar.q("$D");
            if (i10 > 0) {
                Object[] array = d1Var.A().toArray();
                Arrays.sort(array);
                for (Object obj : array) {
                    c((h2) obj, i10, eVar);
                    c(d1Var.s((a2) obj), i10, eVar);
                }
                return;
            }
            throw new IOException("Max level reached");
        }

        private void c(h2 h2Var, int i10, e eVar) {
            if (i10 > 0) {
                if (h2Var == null) {
                    eVar.q("$Lnull");
                    return;
                }
                h2 m12 = w2.m1(h2Var);
                if (m12.l()) {
                    eVar.q("$B");
                    b((d1) m12, i10 - 1, eVar);
                    this.f29435c.reset();
                    eVar.r(this.f29435c.digest(w2.D1((h0) m12)));
                    return;
                } else if (m12.g()) {
                    b((d1) m12, i10 - 1, eVar);
                    return;
                } else if (m12.f()) {
                    a((p0) m12, i10 - 1, eVar);
                    return;
                } else if (m12.m()) {
                    eVar.q("$S").q(m12.toString());
                    return;
                } else if (m12.i()) {
                    eVar.q("$N").q(m12.toString());
                    return;
                } else {
                    eVar.q("$L").q(m12.toString());
                    return;
                }
            }
            throw new IOException("Max level reached");
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a) || hashCode() != obj.hashCode()) {
                return false;
            }
            return Arrays.equals(this.f29433a, ((a) obj).f29433a);
        }

        public int hashCode() {
            if (this.f29434b == 0) {
                for (byte b10 : this.f29433a) {
                    this.f29434b = (this.f29434b * 31) + (b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                }
            }
            return this.f29434b;
        }
    }

    public d3(com.lowagie.text.i iVar, OutputStream outputStream) {
        super(iVar, outputStream);
        this.C0 = null;
        this.C0 = new HashMap();
    }

    @Override // com.lowagie.text.pdf.z0
    protected u1 F0(g0 g0Var) {
        u1 u1Var;
        h2 v12 = w2.v1(g0Var);
        a aVar = null;
        if (v12 == null) {
            return null;
        }
        boolean z10 = false;
        if (v12.l()) {
            try {
                a aVar2 = new a((h0) v12);
                z10 = true;
                try {
                    u1 u1Var2 = this.C0.get(aVar2);
                    if (u1Var2 != null) {
                        return u1Var2;
                    }
                } catch (IOException unused) {
                }
                aVar = aVar2;
            } catch (IOException unused2) {
            }
        }
        z0.b bVar = new z0.b(g0Var);
        z0.a aVar3 = this.f30130u0.get(bVar);
        if (aVar3 != null) {
            u1Var = aVar3.b();
            if (aVar3.a()) {
                return u1Var;
            }
        } else {
            u1 k10 = this.f29869j.k();
            z0.a aVar4 = new z0.a(k10);
            this.f30130u0.put(bVar, aVar4);
            u1Var = k10;
            aVar3 = aVar4;
        }
        if (v12.g()) {
            if (a2.f29308z8.equals(w2.v1(((d1) v12).s(a2.Tb)))) {
                return u1Var;
            }
        }
        aVar3.c();
        if (z10) {
            this.C0.put(aVar, u1Var);
        }
        E(G0(v12), u1Var);
        return u1Var;
    }
}
