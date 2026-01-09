package pm;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes5.dex */
class e {

    /* loaded from: classes5.dex */
    static class a implements h {

        /* renamed from: a  reason: collision with root package name */
        private km.a f50468a;

        /* renamed from: b  reason: collision with root package name */
        private final org.bouncycastle.asn1.q f50469b;

        /* renamed from: c  reason: collision with root package name */
        private g f50470c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(km.a aVar, org.bouncycastle.asn1.q qVar, g gVar) {
            this.f50468a = aVar;
            this.f50469b = qVar;
            this.f50470c = gVar;
        }

        @Override // pm.h
        public org.bouncycastle.asn1.q getContentType() {
            return this.f50469b;
        }

        @Override // pm.h
        public InputStream getInputStream() {
            return this.f50470c.getInputStream();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b0 a(org.bouncycastle.asn1.x xVar, km.a aVar, h hVar) {
        return b(xVar, aVar, hVar, null);
    }

    static b0 b(org.bouncycastle.asn1.x xVar, km.a aVar, h hVar, pm.a aVar2) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != xVar.size(); i10++) {
            c(arrayList, rl.s.i(xVar.u(i10)), aVar, hVar, aVar2);
        }
        return new b0(arrayList);
    }

    private static void c(List list, rl.s sVar, km.a aVar, h hVar, pm.a aVar2) {
        Object xVar;
        ol.c h10 = sVar.h();
        if (h10 instanceof rl.j) {
            xVar = new s((rl.j) h10, aVar, hVar, aVar2);
        } else if (h10 instanceof rl.g) {
            xVar = new m((rl.g) h10, aVar, hVar, aVar2);
        } else if (h10 instanceof rl.i) {
            p.h(list, (rl.i) h10, aVar, hVar, aVar2);
            return;
        } else if (h10 instanceof rl.p) {
            xVar = new x((rl.p) h10, aVar, hVar, aVar2);
        } else {
            return;
        }
        list.add(xVar);
    }
}
