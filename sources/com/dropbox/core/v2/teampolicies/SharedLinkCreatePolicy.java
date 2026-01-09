package com.dropbox.core.v2.teampolicies;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import q8.c;
import q8.f;
/* loaded from: classes2.dex */
public enum SharedLinkCreatePolicy {
    DEFAULT_PUBLIC,
    DEFAULT_TEAM_ONLY,
    TEAM_ONLY,
    OTHER;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15863a;

        static {
            int[] iArr = new int[SharedLinkCreatePolicy.values().length];
            f15863a = iArr;
            try {
                iArr[SharedLinkCreatePolicy.DEFAULT_PUBLIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15863a[SharedLinkCreatePolicy.DEFAULT_TEAM_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15863a[SharedLinkCreatePolicy.TEAM_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends f<SharedLinkCreatePolicy> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15864b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public SharedLinkCreatePolicy a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            SharedLinkCreatePolicy sharedLinkCreatePolicy;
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
                if ("default_public".equals(q10)) {
                    sharedLinkCreatePolicy = SharedLinkCreatePolicy.DEFAULT_PUBLIC;
                } else if ("default_team_only".equals(q10)) {
                    sharedLinkCreatePolicy = SharedLinkCreatePolicy.DEFAULT_TEAM_ONLY;
                } else if ("team_only".equals(q10)) {
                    sharedLinkCreatePolicy = SharedLinkCreatePolicy.TEAM_ONLY;
                } else {
                    sharedLinkCreatePolicy = SharedLinkCreatePolicy.OTHER;
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return sharedLinkCreatePolicy;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(SharedLinkCreatePolicy sharedLinkCreatePolicy, JsonGenerator jsonGenerator) {
            int i10 = a.f15863a[sharedLinkCreatePolicy.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        jsonGenerator.G0("other");
                        return;
                    } else {
                        jsonGenerator.G0("team_only");
                        return;
                    }
                }
                jsonGenerator.G0("default_team_only");
                return;
            }
            jsonGenerator.G0("default_public");
        }
    }
}
