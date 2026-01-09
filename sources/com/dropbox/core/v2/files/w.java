package com.dropbox.core.v2.files;

import com.box.androidsdk.content.models.BoxRepresentation;
import com.dropbox.core.v2.files.h;
import com.dropbox.core.v2.files.q;
import com.fasterxml.jackson.core.JsonGenerator;
import java.util.Date;
/* compiled from: PhotoMetadata.java */
/* loaded from: classes2.dex */
public class w extends u {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoMetadata.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<w> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15850b = new a();

        a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
            if ("photo".equals(r1) != false) goto L39;
         */
        @Override // q8.e
        /* renamed from: u */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.dropbox.core.v2.files.w s(com.fasterxml.jackson.core.JsonParser r6, boolean r7) {
            /*
                r5 = this;
                r0 = 0
                if (r7 != 0) goto L12
                q8.c.h(r6)
                java.lang.String r1 = q8.a.q(r6)
                java.lang.String r2 = "photo"
                boolean r2 = r2.equals(r1)
                if (r2 == 0) goto L13
            L12:
                r1 = r0
            L13:
                if (r1 != 0) goto L7d
                r1 = r0
                r2 = r1
            L17:
                com.fasterxml.jackson.core.JsonToken r3 = r6.s()
                com.fasterxml.jackson.core.JsonToken r4 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
                if (r3 != r4) goto L6b
                java.lang.String r3 = r6.r()
                r6.c0()
                java.lang.String r4 = "dimensions"
                boolean r4 = r4.equals(r3)
                if (r4 == 0) goto L3b
                com.dropbox.core.v2.files.h$a r0 = com.dropbox.core.v2.files.h.a.f15769b
                q8.e r0 = q8.d.e(r0)
                java.lang.Object r0 = r0.a(r6)
                com.dropbox.core.v2.files.h r0 = (com.dropbox.core.v2.files.h) r0
                goto L17
            L3b:
                java.lang.String r4 = "location"
                boolean r4 = r4.equals(r3)
                if (r4 == 0) goto L50
                com.dropbox.core.v2.files.q$a r1 = com.dropbox.core.v2.files.q.a.f15823b
                q8.e r1 = q8.d.e(r1)
                java.lang.Object r1 = r1.a(r6)
                com.dropbox.core.v2.files.q r1 = (com.dropbox.core.v2.files.q) r1
                goto L17
            L50:
                java.lang.String r4 = "time_taken"
                boolean r3 = r4.equals(r3)
                if (r3 == 0) goto L67
                q8.c r2 = q8.d.g()
                q8.c r2 = q8.d.d(r2)
                java.lang.Object r2 = r2.a(r6)
                java.util.Date r2 = (java.util.Date) r2
                goto L17
            L67:
                q8.c.o(r6)
                goto L17
            L6b:
                com.dropbox.core.v2.files.w r3 = new com.dropbox.core.v2.files.w
                r3.<init>(r0, r1, r2)
                if (r7 != 0) goto L75
                q8.c.e(r6)
            L75:
                java.lang.String r6 = r3.a()
                q8.b.a(r3, r6)
                return r3
            L7d:
                com.fasterxml.jackson.core.JsonParseException r7 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "No subtype found that matches tag: \""
                r0.append(r2)
                r0.append(r1)
                java.lang.String r1 = "\""
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r7.<init>(r6, r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.v2.files.w.a.s(com.fasterxml.jackson.core.JsonParser, boolean):com.dropbox.core.v2.files.w");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(w wVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            r("photo", jsonGenerator);
            if (wVar.f15841a != null) {
                jsonGenerator.t(BoxRepresentation.BoxRepPropertiesMap.FIELD_PROPERTIES_DIMENSIONS);
                q8.d.e(h.a.f15769b).k(wVar.f15841a, jsonGenerator);
            }
            if (wVar.f15842b != null) {
                jsonGenerator.t("location");
                q8.d.e(q.a.f15823b).k(wVar.f15842b, jsonGenerator);
            }
            if (wVar.f15843c != null) {
                jsonGenerator.t("time_taken");
                q8.d.d(q8.d.g()).k(wVar.f15843c, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public w(h hVar, q qVar, Date date) {
        super(hVar, qVar, date);
    }

    @Override // com.dropbox.core.v2.files.u
    public String a() {
        return a.f15850b.j(this, true);
    }

    @Override // com.dropbox.core.v2.files.u
    public boolean equals(Object obj) {
        q qVar;
        q qVar2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        w wVar = (w) obj;
        h hVar = this.f15841a;
        h hVar2 = wVar.f15841a;
        if ((hVar == hVar2 || (hVar != null && hVar.equals(hVar2))) && ((qVar = this.f15842b) == (qVar2 = wVar.f15842b) || (qVar != null && qVar.equals(qVar2)))) {
            Date date = this.f15843c;
            Date date2 = wVar.f15843c;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.files.u
    public int hashCode() {
        return getClass().toString().hashCode();
    }

    @Override // com.dropbox.core.v2.files.u
    public String toString() {
        return a.f15850b.j(this, false);
    }

    public w() {
        this(null, null, null);
    }
}
