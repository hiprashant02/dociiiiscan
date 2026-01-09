package com.dropbox.core.v2.teampolicies;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import q8.c;
import q8.f;
/* loaded from: classes2.dex */
public enum SharedFolderJoinPolicy {
    FROM_TEAM_ONLY,
    FROM_ANYONE,
    OTHER;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15859a;

        static {
            int[] iArr = new int[SharedFolderJoinPolicy.values().length];
            f15859a = iArr;
            try {
                iArr[SharedFolderJoinPolicy.FROM_TEAM_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15859a[SharedFolderJoinPolicy.FROM_ANYONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends f<SharedFolderJoinPolicy> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15860b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public SharedFolderJoinPolicy a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            SharedFolderJoinPolicy sharedFolderJoinPolicy;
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
                if ("from_team_only".equals(q10)) {
                    sharedFolderJoinPolicy = SharedFolderJoinPolicy.FROM_TEAM_ONLY;
                } else if ("from_anyone".equals(q10)) {
                    sharedFolderJoinPolicy = SharedFolderJoinPolicy.FROM_ANYONE;
                } else {
                    sharedFolderJoinPolicy = SharedFolderJoinPolicy.OTHER;
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return sharedFolderJoinPolicy;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(SharedFolderJoinPolicy sharedFolderJoinPolicy, JsonGenerator jsonGenerator) {
            int i10 = a.f15859a[sharedFolderJoinPolicy.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                } else {
                    jsonGenerator.G0("from_anyone");
                    return;
                }
            }
            jsonGenerator.G0("from_team_only");
        }
    }
}
