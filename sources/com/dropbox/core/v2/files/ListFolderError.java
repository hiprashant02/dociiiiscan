package com.dropbox.core.v2.files;

import com.dropbox.core.v2.fileproperties.TemplateError;
import com.dropbox.core.v2.files.LookupError;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class ListFolderError {

    /* renamed from: d  reason: collision with root package name */
    public static final ListFolderError f15658d = new ListFolderError().f(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15659a;

    /* renamed from: b  reason: collision with root package name */
    private LookupError f15660b;

    /* renamed from: c  reason: collision with root package name */
    private TemplateError f15661c;

    /* loaded from: classes2.dex */
    public enum Tag {
        PATH,
        TEMPLATE_ERROR,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15662a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15662a = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15662a[Tag.TEMPLATE_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15662a[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends q8.f<ListFolderError> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15663b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public ListFolderError a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            ListFolderError listFolderError;
            if (jsonParser.s() == JsonToken.VALUE_STRING) {
                q10 = q8.c.i(jsonParser);
                jsonParser.c0();
                z10 = true;
            } else {
                q8.c.h(jsonParser);
                q10 = q8.a.q(jsonParser);
                z10 = false;
            }
            if (q10 != null) {
                if ("path".equals(q10)) {
                    q8.c.f("path", jsonParser);
                    listFolderError = ListFolderError.c(LookupError.b.f15675b.a(jsonParser));
                } else if ("template_error".equals(q10)) {
                    q8.c.f("template_error", jsonParser);
                    listFolderError = ListFolderError.e(TemplateError.b.f15618b.a(jsonParser));
                } else {
                    listFolderError = ListFolderError.f15658d;
                }
                if (!z10) {
                    q8.c.n(jsonParser);
                    q8.c.e(jsonParser);
                }
                return listFolderError;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(ListFolderError listFolderError, JsonGenerator jsonGenerator) {
            int i10 = a.f15662a[listFolderError.d().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                }
                jsonGenerator.C0();
                r("template_error", jsonGenerator);
                jsonGenerator.t("template_error");
                TemplateError.b.f15618b.k(listFolderError.f15661c, jsonGenerator);
                jsonGenerator.s();
                return;
            }
            jsonGenerator.C0();
            r("path", jsonGenerator);
            jsonGenerator.t("path");
            LookupError.b.f15675b.k(listFolderError.f15660b, jsonGenerator);
            jsonGenerator.s();
        }
    }

    private ListFolderError() {
    }

    public static ListFolderError c(LookupError lookupError) {
        if (lookupError != null) {
            return new ListFolderError().g(Tag.PATH, lookupError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    public static ListFolderError e(TemplateError templateError) {
        if (templateError != null) {
            return new ListFolderError().h(Tag.TEMPLATE_ERROR, templateError);
        }
        throw new IllegalArgumentException("Value is null");
    }

    private ListFolderError f(Tag tag) {
        ListFolderError listFolderError = new ListFolderError();
        listFolderError.f15659a = tag;
        return listFolderError;
    }

    private ListFolderError g(Tag tag, LookupError lookupError) {
        ListFolderError listFolderError = new ListFolderError();
        listFolderError.f15659a = tag;
        listFolderError.f15660b = lookupError;
        return listFolderError;
    }

    private ListFolderError h(Tag tag, TemplateError templateError) {
        ListFolderError listFolderError = new ListFolderError();
        listFolderError.f15659a = tag;
        listFolderError.f15661c = templateError;
        return listFolderError;
    }

    public Tag d() {
        return this.f15659a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof ListFolderError)) {
            return false;
        }
        ListFolderError listFolderError = (ListFolderError) obj;
        Tag tag = this.f15659a;
        if (tag != listFolderError.f15659a) {
            return false;
        }
        int i10 = a.f15662a[tag.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return true;
                }
                return false;
            }
            TemplateError templateError = this.f15661c;
            TemplateError templateError2 = listFolderError.f15661c;
            if (templateError == templateError2 || templateError.equals(templateError2)) {
                return true;
            }
            return false;
        }
        LookupError lookupError = this.f15660b;
        LookupError lookupError2 = listFolderError.f15660b;
        if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15659a, this.f15660b, this.f15661c});
    }

    public String toString() {
        return b.f15663b.j(this, false);
    }
}
