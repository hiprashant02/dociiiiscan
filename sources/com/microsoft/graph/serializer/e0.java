package com.microsoft.graph.serializer;

import com.google.gson.Gson;
import com.microsoft.graph.http.BaseCollectionPage;
import com.microsoft.graph.http.BaseCollectionResponse;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.ParseException;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.GregorianCalendar;
import java.util.Objects;
import java.util.UUID;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.Duration;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GsonFactory.java */
/* loaded from: classes4.dex */
public final class e0 {

    /* renamed from: a */
    protected static String f40088a = "Parsing issue on ";

    public static /* synthetic */ BaseCollectionPage A(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        return c.a(iVar, type, bVar);
    }

    public static /* synthetic */ BaseCollectionResponse B(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        return d.a(iVar, type, bVar);
    }

    public static /* synthetic */ jg.d C(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        try {
            return jg.d.a(iVar.j());
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ com.google.gson.i D(jg.d dVar, Type type, com.google.gson.n nVar) {
        return new com.google.gson.m(dVar.toString());
    }

    public static /* synthetic */ Boolean E(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        return (Boolean) g.a(iVar, Boolean.class, bVar);
    }

    public static /* synthetic */ String F(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        return (String) g.a(iVar, String.class, bVar);
    }

    public static /* synthetic */ BigDecimal G(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        return (BigDecimal) g.a(iVar, BigDecimal.class, bVar);
    }

    public static /* synthetic */ Integer H(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        return (Integer) g.a(iVar, Integer.class, bVar);
    }

    public static /* synthetic */ Long I(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        return (Long) g.a(iVar, Long.class, bVar);
    }

    public static /* synthetic */ com.google.gson.i J(ng.b bVar, byte[] bArr, Type type, com.google.gson.n nVar) {
        if (bArr == null) {
            return null;
        }
        try {
            return new com.google.gson.m(b.b(bArr));
        } catch (Exception e10) {
            bVar.logError(f40088a + Arrays.toString(bArr), e10);
            return null;
        }
    }

    public static /* synthetic */ UUID K(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        return (UUID) g.a(iVar, UUID.class, bVar);
    }

    public static /* synthetic */ Float L(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        return (Float) g.a(iVar, Float.class, bVar);
    }

    public static /* synthetic */ byte[] M(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        if (iVar == null) {
            return null;
        }
        try {
            return b.a(iVar.j());
        } catch (ParseException e10) {
            bVar.logError(f40088a + iVar.j(), e10);
            return null;
        }
    }

    public static /* synthetic */ com.google.gson.i N(jg.b bVar, Type type, com.google.gson.n nVar) {
        if (bVar == null) {
            return null;
        }
        return new com.google.gson.m(bVar.toString());
    }

    public static /* synthetic */ jg.b O(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        if (iVar == null) {
            return null;
        }
        try {
            return jg.b.a(iVar.j());
        } catch (ParseException e10) {
            bVar.logError(f40088a + iVar.j(), e10);
            return null;
        }
    }

    public static /* synthetic */ com.google.gson.i P(h hVar, EnumSet enumSet, Type type, com.google.gson.n nVar) {
        if (enumSet != null && !enumSet.isEmpty()) {
            return hVar.b(enumSet);
        }
        return null;
    }

    public static /* synthetic */ EnumSet Q(h hVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        if (iVar == null) {
            return null;
        }
        return hVar.a(type, iVar.j());
    }

    public static /* synthetic */ com.google.gson.i R(Duration duration, Type type, com.google.gson.n nVar) {
        return new com.google.gson.m(duration.toString());
    }

    public static /* synthetic */ Duration S(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        try {
            return DatatypeFactory.newInstance().newDuration(iVar.j());
        } catch (Exception unused) {
            return null;
        }
    }

    public static Gson w(ng.b bVar, boolean z10) {
        Objects.requireNonNull(bVar, "parameter logger cannot be null");
        i iVar = new i(bVar);
        k kVar = new k(bVar);
        n nVar = new n(bVar);
        o oVar = new o(bVar);
        p pVar = new p();
        q qVar = new q(bVar);
        h hVar = new h(bVar);
        r rVar = new r(hVar);
        s sVar = new s(hVar);
        u uVar = new u();
        v vVar = new v();
        t tVar = new t(bVar);
        w wVar = new w(bVar);
        x xVar = new x(bVar);
        y yVar = new y();
        z zVar = new z();
        a0 a0Var = new a0(bVar);
        b0 b0Var = new b0(bVar);
        c0 c0Var = new c0(bVar);
        d0 d0Var = new d0(bVar);
        j jVar = new j(bVar);
        l lVar = new l(bVar);
        m mVar = new m(bVar);
        com.google.gson.d dVar = new com.google.gson.d();
        if (z10) {
            dVar.h();
        }
        return dVar.d().e(Boolean.class, a0Var).e(String.class, b0Var).e(Float.class, mVar).e(Integer.class, d0Var).e(BigDecimal.class, c0Var).e(UUID.class, lVar).e(Long.class, jVar).e(OffsetDateTime.class, iVar).e(OffsetDateTime.class, kVar).e(GregorianCalendar.class, iVar).e(GregorianCalendar.class, kVar).e(byte[].class, oVar).e(byte[].class, nVar).e(jg.b.class, pVar).e(jg.b.class, qVar).e(EnumSet.class, rVar).e(EnumSet.class, sVar).e(Duration.class, uVar).e(Duration.class, vVar).g(BaseCollectionPage.class, tVar).g(BaseCollectionPage.class, wVar).g(BaseCollectionResponse.class, xVar).e(jg.d.class, yVar).e(jg.d.class, zVar).f(new FallbackTypeAdapterFactory(bVar)).b();
    }

    public static /* synthetic */ com.google.gson.i x(ng.b bVar, OffsetDateTime offsetDateTime, Type type, com.google.gson.n nVar) {
        if (offsetDateTime == null) {
            return null;
        }
        try {
            return new com.google.gson.m(k0.b(offsetDateTime));
        } catch (Exception e10) {
            bVar.logError(f40088a + offsetDateTime, e10);
            return null;
        }
    }

    public static /* synthetic */ OffsetDateTime y(ng.b bVar, com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        if (iVar == null) {
            return null;
        }
        try {
            return k0.a(iVar.j());
        } catch (ParseException e10) {
            bVar.logError(f40088a + iVar.j(), e10);
            return null;
        }
    }

    public static /* synthetic */ com.google.gson.i z(ng.b bVar, BaseCollectionPage baseCollectionPage, Type type, com.google.gson.n nVar) {
        return c.b(baseCollectionPage, bVar);
    }
}
