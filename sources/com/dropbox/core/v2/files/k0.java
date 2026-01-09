package com.dropbox.core.v2.files;

import com.box.androidsdk.content.models.BoxRepresentation;
import com.dropbox.core.v2.files.h;
import com.dropbox.core.v2.files.q;
import com.fasterxml.jackson.core.JsonGenerator;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.Date;
/* compiled from: VideoMetadata.java */
/* loaded from: classes2.dex */
public class k0 extends u {

    /* renamed from: d  reason: collision with root package name */
    protected final Long f15785d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoMetadata.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<k0> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15786b = new a();

        a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
            if ("video".equals(r1) != false) goto L45;
         */
        @Override // q8.e
        /* renamed from: u */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.dropbox.core.v2.files.k0 s(com.fasterxml.jackson.core.JsonParser r7, boolean r8) {
            /*
                r6 = this;
                r0 = 0
                if (r8 != 0) goto L12
                q8.c.h(r7)
                java.lang.String r1 = q8.a.q(r7)
                java.lang.String r2 = "video"
                boolean r2 = r2.equals(r1)
                if (r2 == 0) goto L13
            L12:
                r1 = r0
            L13:
                if (r1 != 0) goto L95
                r1 = r0
                r2 = r1
                r3 = r2
            L18:
                com.fasterxml.jackson.core.JsonToken r4 = r7.s()
                com.fasterxml.jackson.core.JsonToken r5 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
                if (r4 != r5) goto L83
                java.lang.String r4 = r7.r()
                r7.c0()
                java.lang.String r5 = "dimensions"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L3c
                com.dropbox.core.v2.files.h$a r0 = com.dropbox.core.v2.files.h.a.f15769b
                q8.e r0 = q8.d.e(r0)
                java.lang.Object r0 = r0.a(r7)
                com.dropbox.core.v2.files.h r0 = (com.dropbox.core.v2.files.h) r0
                goto L18
            L3c:
                java.lang.String r5 = "location"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L51
                com.dropbox.core.v2.files.q$a r1 = com.dropbox.core.v2.files.q.a.f15823b
                q8.e r1 = q8.d.e(r1)
                java.lang.Object r1 = r1.a(r7)
                com.dropbox.core.v2.files.q r1 = (com.dropbox.core.v2.files.q) r1
                goto L18
            L51:
                java.lang.String r5 = "time_taken"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L68
                q8.c r2 = q8.d.g()
                q8.c r2 = q8.d.d(r2)
                java.lang.Object r2 = r2.a(r7)
                java.util.Date r2 = (java.util.Date) r2
                goto L18
            L68:
                java.lang.String r5 = "duration"
                boolean r4 = r5.equals(r4)
                if (r4 == 0) goto L7f
                q8.c r3 = q8.d.i()
                q8.c r3 = q8.d.d(r3)
                java.lang.Object r3 = r3.a(r7)
                java.lang.Long r3 = (java.lang.Long) r3
                goto L18
            L7f:
                q8.c.o(r7)
                goto L18
            L83:
                com.dropbox.core.v2.files.k0 r4 = new com.dropbox.core.v2.files.k0
                r4.<init>(r0, r1, r2, r3)
                if (r8 != 0) goto L8d
                q8.c.e(r7)
            L8d:
                java.lang.String r7 = r4.a()
                q8.b.a(r4, r7)
                return r4
            L95:
                com.fasterxml.jackson.core.JsonParseException r8 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "No subtype found that matches tag: \""
                r0.append(r2)
                r0.append(r1)
                java.lang.String r1 = "\""
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r7, r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.v2.files.k0.a.s(com.fasterxml.jackson.core.JsonParser, boolean):com.dropbox.core.v2.files.k0");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(k0 k0Var, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            r("video", jsonGenerator);
            if (k0Var.f15841a != null) {
                jsonGenerator.t(BoxRepresentation.BoxRepPropertiesMap.FIELD_PROPERTIES_DIMENSIONS);
                q8.d.e(h.a.f15769b).k(k0Var.f15841a, jsonGenerator);
            }
            if (k0Var.f15842b != null) {
                jsonGenerator.t("location");
                q8.d.e(q.a.f15823b).k(k0Var.f15842b, jsonGenerator);
            }
            if (k0Var.f15843c != null) {
                jsonGenerator.t("time_taken");
                q8.d.d(q8.d.g()).k(k0Var.f15843c, jsonGenerator);
            }
            if (k0Var.f15785d != null) {
                jsonGenerator.t(IronSourceConstants.EVENTS_DURATION);
                q8.d.d(q8.d.i()).k(k0Var.f15785d, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public k0(h hVar, q qVar, Date date, Long l10) {
        super(hVar, qVar, date);
        this.f15785d = l10;
    }

    @Override // com.dropbox.core.v2.files.u
    public String a() {
        return a.f15786b.j(this, true);
    }

    @Override // com.dropbox.core.v2.files.u
    public boolean equals(Object obj) {
        q qVar;
        q qVar2;
        Date date;
        Date date2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        k0 k0Var = (k0) obj;
        h hVar = this.f15841a;
        h hVar2 = k0Var.f15841a;
        if ((hVar == hVar2 || (hVar != null && hVar.equals(hVar2))) && (((qVar = this.f15842b) == (qVar2 = k0Var.f15842b) || (qVar != null && qVar.equals(qVar2))) && ((date = this.f15843c) == (date2 = k0Var.f15843c) || (date != null && date.equals(date2))))) {
            Long l10 = this.f15785d;
            Long l11 = k0Var.f15785d;
            if (l10 == l11) {
                return true;
            }
            if (l10 != null && l10.equals(l11)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.files.u
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f15785d});
    }

    @Override // com.dropbox.core.v2.files.u
    public String toString() {
        return a.f15786b.j(this, false);
    }

    public k0() {
        this(null, null, null, null);
    }
}
