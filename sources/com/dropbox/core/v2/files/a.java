package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.WriteMode;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.ironsource.b9;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import z8.b;
/* compiled from: CommitInfo.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15727a;

    /* renamed from: b  reason: collision with root package name */
    protected final WriteMode f15728b;

    /* renamed from: c  reason: collision with root package name */
    protected final boolean f15729c;

    /* renamed from: d  reason: collision with root package name */
    protected final Date f15730d;

    /* renamed from: e  reason: collision with root package name */
    protected final boolean f15731e;

    /* renamed from: f  reason: collision with root package name */
    protected final List<z8.b> f15732f;

    /* renamed from: g  reason: collision with root package name */
    protected final boolean f15733g;

    /* compiled from: CommitInfo.java */
    /* renamed from: com.dropbox.core.v2.files.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0309a {

        /* renamed from: a  reason: collision with root package name */
        protected final String f15734a;

        /* renamed from: b  reason: collision with root package name */
        protected WriteMode f15735b;

        /* renamed from: c  reason: collision with root package name */
        protected boolean f15736c;

        /* renamed from: d  reason: collision with root package name */
        protected Date f15737d;

        /* renamed from: e  reason: collision with root package name */
        protected boolean f15738e;

        /* renamed from: f  reason: collision with root package name */
        protected List<z8.b> f15739f;

        /* renamed from: g  reason: collision with root package name */
        protected boolean f15740g;

        protected C0309a(String str) {
            if (str != null) {
                if (Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
                    this.f15734a = str;
                    this.f15735b = WriteMode.f15721c;
                    this.f15736c = false;
                    this.f15737d = null;
                    this.f15738e = false;
                    this.f15739f = null;
                    this.f15740g = false;
                    return;
                }
                throw new IllegalArgumentException("String 'path' does not match pattern");
            }
            throw new IllegalArgumentException("Required value for 'path' is null");
        }

        public a a() {
            return new a(this.f15734a, this.f15735b, this.f15736c, this.f15737d, this.f15738e, this.f15739f, this.f15740g);
        }

        public C0309a b(Boolean bool) {
            if (bool != null) {
                this.f15736c = bool.booleanValue();
            } else {
                this.f15736c = false;
            }
            return this;
        }

        public C0309a c(WriteMode writeMode) {
            if (writeMode != null) {
                this.f15735b = writeMode;
            } else {
                this.f15735b = WriteMode.f15721c;
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommitInfo.java */
    /* loaded from: classes2.dex */
    public static class b extends q8.e<a> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15741b = new b();

        b() {
        }

        @Override // q8.e
        /* renamed from: u */
        public a s(JsonParser jsonParser, boolean z10) {
            String str;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                WriteMode writeMode = WriteMode.f15721c;
                Boolean bool = Boolean.FALSE;
                String str2 = null;
                Date date = null;
                List list = null;
                WriteMode writeMode2 = writeMode;
                Boolean bool2 = bool;
                Boolean bool3 = bool2;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("path".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if (b9.a.f23519t.equals(r10)) {
                        writeMode2 = WriteMode.b.f15726b.a(jsonParser);
                    } else if ("autorename".equals(r10)) {
                        bool = q8.d.a().a(jsonParser);
                    } else if ("client_modified".equals(r10)) {
                        date = (Date) q8.d.d(q8.d.g()).a(jsonParser);
                    } else if ("mute".equals(r10)) {
                        bool2 = q8.d.a().a(jsonParser);
                    } else if ("property_groups".equals(r10)) {
                        list = (List) q8.d.d(q8.d.c(b.a.f55833b)).a(jsonParser);
                    } else if ("strict_conflict".equals(r10)) {
                        bool3 = q8.d.a().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    a aVar = new a(str2, writeMode2, bool.booleanValue(), date, bool2.booleanValue(), list, bool3.booleanValue());
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(aVar, aVar.b());
                    return aVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"path\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(a aVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("path");
            q8.d.f().k(aVar.f15727a, jsonGenerator);
            jsonGenerator.t(b9.a.f23519t);
            WriteMode.b.f15726b.k(aVar.f15728b, jsonGenerator);
            jsonGenerator.t("autorename");
            q8.d.a().k(Boolean.valueOf(aVar.f15729c), jsonGenerator);
            if (aVar.f15730d != null) {
                jsonGenerator.t("client_modified");
                q8.d.d(q8.d.g()).k(aVar.f15730d, jsonGenerator);
            }
            jsonGenerator.t("mute");
            q8.d.a().k(Boolean.valueOf(aVar.f15731e), jsonGenerator);
            if (aVar.f15732f != null) {
                jsonGenerator.t("property_groups");
                q8.d.d(q8.d.c(b.a.f55833b)).k(aVar.f15732f, jsonGenerator);
            }
            jsonGenerator.t("strict_conflict");
            q8.d.a().k(Boolean.valueOf(aVar.f15733g), jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public a(String str, WriteMode writeMode, boolean z10, Date date, boolean z11, List<z8.b> list, boolean z12) {
        if (str != null) {
            if (Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
                this.f15727a = str;
                if (writeMode != null) {
                    this.f15728b = writeMode;
                    this.f15729c = z10;
                    this.f15730d = r8.c.b(date);
                    this.f15731e = z11;
                    if (list != null) {
                        for (z8.b bVar : list) {
                            if (bVar == null) {
                                throw new IllegalArgumentException("An item in list 'propertyGroups' is null");
                            }
                        }
                    }
                    this.f15732f = list;
                    this.f15733g = z12;
                    return;
                }
                throw new IllegalArgumentException("Required value for 'mode' is null");
            }
            throw new IllegalArgumentException("String 'path' does not match pattern");
        }
        throw new IllegalArgumentException("Required value for 'path' is null");
    }

    public static C0309a a(String str) {
        return new C0309a(str);
    }

    public String b() {
        return b.f15741b.j(this, true);
    }

    public boolean equals(Object obj) {
        WriteMode writeMode;
        WriteMode writeMode2;
        Date date;
        Date date2;
        List<z8.b> list;
        List<z8.b> list2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f15727a;
        String str2 = aVar.f15727a;
        if ((str == str2 || str.equals(str2)) && (((writeMode = this.f15728b) == (writeMode2 = aVar.f15728b) || writeMode.equals(writeMode2)) && this.f15729c == aVar.f15729c && (((date = this.f15730d) == (date2 = aVar.f15730d) || (date != null && date.equals(date2))) && this.f15731e == aVar.f15731e && (((list = this.f15732f) == (list2 = aVar.f15732f) || (list != null && list.equals(list2))) && this.f15733g == aVar.f15733g)))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15727a, this.f15728b, Boolean.valueOf(this.f15729c), this.f15730d, Boolean.valueOf(this.f15731e), this.f15732f, Boolean.valueOf(this.f15733g)});
    }

    public String toString() {
        return b.f15741b.j(this, false);
    }
}
