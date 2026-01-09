package com.dropbox.core.v2.fileproperties;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import q8.c;
import q8.d;
import q8.f;
/* loaded from: classes2.dex */
public final class TemplateFilterBase {

    /* renamed from: c  reason: collision with root package name */
    public static final TemplateFilterBase f15619c = new TemplateFilterBase().d(Tag.OTHER);

    /* renamed from: a  reason: collision with root package name */
    private Tag f15620a;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f15621b;

    /* loaded from: classes2.dex */
    public enum Tag {
        FILTER_SOME,
        OTHER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15622a;

        static {
            int[] iArr = new int[Tag.values().length];
            f15622a = iArr;
            try {
                iArr[Tag.FILTER_SOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15622a[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends f<TemplateFilterBase> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15623b = new b();

        @Override // q8.c
        /* renamed from: s */
        public TemplateFilterBase a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            TemplateFilterBase templateFilterBase;
            if (jsonParser.s() == JsonToken.VALUE_STRING) {
                q10 = c.i(jsonParser);
                jsonParser.c0();
                z10 = true;
            } else {
                c.h(jsonParser);
                q10 = q8.a.q(jsonParser);
                z10 = false;
            }
            if (q10 != null) {
                if ("filter_some".equals(q10)) {
                    c.f("filter_some", jsonParser);
                    templateFilterBase = TemplateFilterBase.b((List) d.c(d.f()).a(jsonParser));
                } else {
                    templateFilterBase = TemplateFilterBase.f15619c;
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return templateFilterBase;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(TemplateFilterBase templateFilterBase, JsonGenerator jsonGenerator) {
            if (a.f15622a[templateFilterBase.c().ordinal()] != 1) {
                jsonGenerator.G0("other");
                return;
            }
            jsonGenerator.C0();
            r("filter_some", jsonGenerator);
            jsonGenerator.t("filter_some");
            d.c(d.f()).k(templateFilterBase.f15621b, jsonGenerator);
            jsonGenerator.s();
        }
    }

    private TemplateFilterBase() {
    }

    public static TemplateFilterBase b(List<String> list) {
        if (list != null) {
            if (list.size() >= 1) {
                for (String str : list) {
                    if (str != null) {
                        if (str.length() >= 1) {
                            if (!Pattern.matches("(/|ptid:).*", str)) {
                                throw new IllegalArgumentException("Stringan item in list does not match pattern");
                            }
                        } else {
                            throw new IllegalArgumentException("Stringan item in list is shorter than 1");
                        }
                    } else {
                        throw new IllegalArgumentException("An item in list is null");
                    }
                }
                return new TemplateFilterBase().e(Tag.FILTER_SOME, list);
            }
            throw new IllegalArgumentException("List has fewer than 1 items");
        }
        throw new IllegalArgumentException("Value is null");
    }

    private TemplateFilterBase d(Tag tag) {
        TemplateFilterBase templateFilterBase = new TemplateFilterBase();
        templateFilterBase.f15620a = tag;
        return templateFilterBase;
    }

    private TemplateFilterBase e(Tag tag, List<String> list) {
        TemplateFilterBase templateFilterBase = new TemplateFilterBase();
        templateFilterBase.f15620a = tag;
        templateFilterBase.f15621b = list;
        return templateFilterBase;
    }

    public Tag c() {
        return this.f15620a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof TemplateFilterBase)) {
            return false;
        }
        TemplateFilterBase templateFilterBase = (TemplateFilterBase) obj;
        Tag tag = this.f15620a;
        if (tag != templateFilterBase.f15620a) {
            return false;
        }
        int i10 = a.f15622a[tag.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return true;
            }
            return false;
        }
        List<String> list = this.f15621b;
        List<String> list2 = templateFilterBase.f15621b;
        if (list == list2 || list.equals(list2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15620a, this.f15621b});
    }

    public String toString() {
        return b.f15623b.j(this, false);
    }
}
