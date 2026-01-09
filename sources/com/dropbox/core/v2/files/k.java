package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.Date;
/* compiled from: FileLockMetadata.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    protected final Boolean f15780a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f15781b;

    /* renamed from: c  reason: collision with root package name */
    protected final String f15782c;

    /* renamed from: d  reason: collision with root package name */
    protected final Date f15783d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileLockMetadata.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<k> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15784b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public k s(JsonParser jsonParser, boolean z10) {
            String str;
            Boolean bool = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                Date date = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("is_lockholder".equals(r10)) {
                        bool = (Boolean) q8.d.d(q8.d.a()).a(jsonParser);
                    } else if ("lockholder_name".equals(r10)) {
                        str2 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else if ("lockholder_account_id".equals(r10)) {
                        str3 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else if ("created".equals(r10)) {
                        date = (Date) q8.d.d(q8.d.g()).a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                k kVar = new k(bool, str2, str3, date);
                if (!z10) {
                    q8.c.e(jsonParser);
                }
                q8.b.a(kVar, kVar.a());
                return kVar;
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(k kVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            if (kVar.f15780a != null) {
                jsonGenerator.t("is_lockholder");
                q8.d.d(q8.d.a()).k(kVar.f15780a, jsonGenerator);
            }
            if (kVar.f15781b != null) {
                jsonGenerator.t("lockholder_name");
                q8.d.d(q8.d.f()).k(kVar.f15781b, jsonGenerator);
            }
            if (kVar.f15782c != null) {
                jsonGenerator.t("lockholder_account_id");
                q8.d.d(q8.d.f()).k(kVar.f15782c, jsonGenerator);
            }
            if (kVar.f15783d != null) {
                jsonGenerator.t("created");
                q8.d.d(q8.d.g()).k(kVar.f15783d, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public k(Boolean bool, String str, String str2, Date date) {
        this.f15780a = bool;
        this.f15781b = str;
        if (str2 != null) {
            if (str2.length() >= 40) {
                if (str2.length() > 40) {
                    throw new IllegalArgumentException("String 'lockholderAccountId' is longer than 40");
                }
            } else {
                throw new IllegalArgumentException("String 'lockholderAccountId' is shorter than 40");
            }
        }
        this.f15782c = str2;
        this.f15783d = r8.c.b(date);
    }

    public String a() {
        return a.f15784b.j(this, true);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        k kVar = (k) obj;
        Boolean bool = this.f15780a;
        Boolean bool2 = kVar.f15780a;
        if ((bool == bool2 || (bool != null && bool.equals(bool2))) && (((str = this.f15781b) == (str2 = kVar.f15781b) || (str != null && str.equals(str2))) && ((str3 = this.f15782c) == (str4 = kVar.f15782c) || (str3 != null && str3.equals(str4))))) {
            Date date = this.f15783d;
            Date date2 = kVar.f15783d;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15780a, this.f15781b, this.f15782c, this.f15783d});
    }

    public String toString() {
        return a.f15784b.j(this, false);
    }

    public k() {
        this(null, null, null, null);
    }
}
