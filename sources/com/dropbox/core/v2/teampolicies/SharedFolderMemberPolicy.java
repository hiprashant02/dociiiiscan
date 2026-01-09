package com.dropbox.core.v2.teampolicies;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import q8.c;
import q8.f;
/* loaded from: classes2.dex */
public enum SharedFolderMemberPolicy {
    TEAM,
    ANYONE,
    OTHER;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15861a;

        static {
            int[] iArr = new int[SharedFolderMemberPolicy.values().length];
            f15861a = iArr;
            try {
                iArr[SharedFolderMemberPolicy.TEAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15861a[SharedFolderMemberPolicy.ANYONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static class b extends f<SharedFolderMemberPolicy> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f15862b = new b();

        b() {
        }

        @Override // q8.c
        /* renamed from: s */
        public SharedFolderMemberPolicy a(JsonParser jsonParser) {
            String q10;
            boolean z10;
            SharedFolderMemberPolicy sharedFolderMemberPolicy;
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
                if ("team".equals(q10)) {
                    sharedFolderMemberPolicy = SharedFolderMemberPolicy.TEAM;
                } else if ("anyone".equals(q10)) {
                    sharedFolderMemberPolicy = SharedFolderMemberPolicy.ANYONE;
                } else {
                    sharedFolderMemberPolicy = SharedFolderMemberPolicy.OTHER;
                }
                if (!z10) {
                    c.n(jsonParser);
                    c.e(jsonParser);
                }
                return sharedFolderMemberPolicy;
            }
            throw new JsonParseException(jsonParser, "Required field missing: .tag");
        }

        @Override // q8.c
        /* renamed from: t */
        public void k(SharedFolderMemberPolicy sharedFolderMemberPolicy, JsonGenerator jsonGenerator) {
            int i10 = a.f15861a[sharedFolderMemberPolicy.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    jsonGenerator.G0("other");
                    return;
                } else {
                    jsonGenerator.G0("anyone");
                    return;
                }
            }
            jsonGenerator.G0("team");
        }
    }
}
