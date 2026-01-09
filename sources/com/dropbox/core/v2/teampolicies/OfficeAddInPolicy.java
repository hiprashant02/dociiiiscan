package com.dropbox.core.v2.teampolicies;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import q8.c;
import q8.f;
/* loaded from: classes2.dex */
public enum OfficeAddInPolicy {
    DISABLED,
    ENABLED,
    OTHER;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15857a;

        static {
            int[] iArr = new int[OfficeAddInPolicy.values().length];
            f15857a = iArr;
            try {
                iArr[OfficeAddInPolicy.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15857a[OfficeAddInPolicy.ENABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends f<OfficeAddInPolicy> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15858b = new b();

        @Override // q8.c
        /* renamed from: s */
        public OfficeAddInPolicy a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            OfficeAddInPolicy officeAddInPolicy;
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
                if ("disabled".equals(q10)) {
                    officeAddInPolicy = OfficeAddInPolicy.DISABLED;
                } else if ("enabled".equals(q10)) {
                    officeAddInPolicy = OfficeAddInPolicy.ENABLED;
                } else {
                    officeAddInPolicy = OfficeAddInPolicy.OTHER;
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return officeAddInPolicy;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(OfficeAddInPolicy officeAddInPolicy, JsonGenerator jsonGenerator) {
            int i10 = a.f15857a[officeAddInPolicy.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                } else {
                    jsonGenerator.G0("enabled");
                    return;
                }
            }
            jsonGenerator.G0("disabled");
        }
    }
}
