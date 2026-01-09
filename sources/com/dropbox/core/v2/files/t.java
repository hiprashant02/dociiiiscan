package com.dropbox.core.v2.files;

import com.box.androidsdk.content.models.BoxIterator;
import com.dropbox.core.v2.files.v;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.List;
/* compiled from: ListFolderResult.java */
/* loaded from: classes2.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    protected final List<v> f15837a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f15838b;

    /* renamed from: c  reason: collision with root package name */
    protected final boolean f15839c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListFolderResult.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<t> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15840b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public t s(JsonParser jsonParser, boolean z10) {
            String str;
            List list = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                String str2 = null;
                Boolean bool = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if (BoxIterator.FIELD_ENTRIES.equals(r10)) {
                        list = (List) q8.d.c(v.a.f15849b).a(jsonParser);
                    } else if ("cursor".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if ("has_more".equals(r10)) {
                        bool = q8.d.a().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (list != null) {
                    if (str2 != null) {
                        if (bool != null) {
                            t tVar = new t(list, str2, bool.booleanValue());
                            if (!z10) {
                                q8.c.e(jsonParser);
                            }
                            q8.b.a(tVar, tVar.d());
                            return tVar;
                        }
                        throw new JsonParseException(jsonParser, "Required field \"has_more\" missing.");
                    }
                    throw new JsonParseException(jsonParser, "Required field \"cursor\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"entries\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(t tVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t(BoxIterator.FIELD_ENTRIES);
            q8.d.c(v.a.f15849b).k(tVar.f15837a, jsonGenerator);
            jsonGenerator.t("cursor");
            q8.d.f().k(tVar.f15838b, jsonGenerator);
            jsonGenerator.t("has_more");
            q8.d.a().k(Boolean.valueOf(tVar.f15839c), jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public t(List<v> list, String str, boolean z10) {
        if (list != null) {
            for (v vVar : list) {
                if (vVar == null) {
                    throw new IllegalArgumentException("An item in list 'entries' is null");
                }
            }
            this.f15837a = list;
            if (str != null) {
                if (str.length() >= 1) {
                    this.f15838b = str;
                    this.f15839c = z10;
                    return;
                }
                throw new IllegalArgumentException("String 'cursor' is shorter than 1");
            }
            throw new IllegalArgumentException("Required value for 'cursor' is null");
        }
        throw new IllegalArgumentException("Required value for 'entries' is null");
    }

    public String a() {
        return this.f15838b;
    }

    public List<v> b() {
        return this.f15837a;
    }

    public boolean c() {
        return this.f15839c;
    }

    public String d() {
        return a.f15840b.j(this, true);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        t tVar = (t) obj;
        List<v> list = this.f15837a;
        List<v> list2 = tVar.f15837a;
        if ((list == list2 || list.equals(list2)) && (((str = this.f15838b) == (str2 = tVar.f15838b) || str.equals(str2)) && this.f15839c == tVar.f15839c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15837a, this.f15838b, Boolean.valueOf(this.f15839c)});
    }

    public String toString() {
        return a.f15840b.j(this, false);
    }
}
