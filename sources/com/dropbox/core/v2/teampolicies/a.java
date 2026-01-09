package com.dropbox.core.v2.teampolicies;

import com.dropbox.core.v2.teampolicies.SharedFolderJoinPolicy;
import com.dropbox.core.v2.teampolicies.SharedFolderMemberPolicy;
import com.dropbox.core.v2.teampolicies.SharedLinkCreatePolicy;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import q8.b;
import q8.c;
import q8.e;
/* compiled from: TeamSharingPolicies.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected final SharedFolderMemberPolicy f15865a;

    /* renamed from: b  reason: collision with root package name */
    protected final SharedFolderJoinPolicy f15866b;

    /* renamed from: c  reason: collision with root package name */
    protected final SharedLinkCreatePolicy f15867c;

    /* compiled from: TeamSharingPolicies.java */
    /* renamed from: com.dropbox.core.v2.teampolicies.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0310a extends e<a> {

        /* renamed from: b  reason: collision with root package name */
        public static final C0310a f15868b = new C0310a();

        @Override // q8.e
        /* renamed from: u */
        public a s(JsonParser jsonParser, boolean z10) {
            String str;
            SharedFolderMemberPolicy sharedFolderMemberPolicy = null;
            if (!z10) {
                c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                SharedFolderJoinPolicy sharedFolderJoinPolicy = null;
                SharedLinkCreatePolicy sharedLinkCreatePolicy = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("shared_folder_member_policy".equals(r10)) {
                        sharedFolderMemberPolicy = SharedFolderMemberPolicy.b.f15862b.a(jsonParser);
                    } else if ("shared_folder_join_policy".equals(r10)) {
                        sharedFolderJoinPolicy = SharedFolderJoinPolicy.b.f15860b.a(jsonParser);
                    } else if ("shared_link_create_policy".equals(r10)) {
                        sharedLinkCreatePolicy = SharedLinkCreatePolicy.b.f15864b.a(jsonParser);
                    } else {
                        c.o(jsonParser);
                    }
                }
                if (sharedFolderMemberPolicy != null) {
                    if (sharedFolderJoinPolicy != null) {
                        if (sharedLinkCreatePolicy != null) {
                            a aVar = new a(sharedFolderMemberPolicy, sharedFolderJoinPolicy, sharedLinkCreatePolicy);
                            if (!z10) {
                                c.e(jsonParser);
                            }
                            b.a(aVar, aVar.a());
                            return aVar;
                        }
                        throw new JsonParseException(jsonParser, "Required field \"shared_link_create_policy\" missing.");
                    }
                    throw new JsonParseException(jsonParser, "Required field \"shared_folder_join_policy\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"shared_folder_member_policy\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(a aVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("shared_folder_member_policy");
            SharedFolderMemberPolicy.b.f15862b.k(aVar.f15865a, jsonGenerator);
            jsonGenerator.t("shared_folder_join_policy");
            SharedFolderJoinPolicy.b.f15860b.k(aVar.f15866b, jsonGenerator);
            jsonGenerator.t("shared_link_create_policy");
            SharedLinkCreatePolicy.b.f15864b.k(aVar.f15867c, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public a(SharedFolderMemberPolicy sharedFolderMemberPolicy, SharedFolderJoinPolicy sharedFolderJoinPolicy, SharedLinkCreatePolicy sharedLinkCreatePolicy) {
        if (sharedFolderMemberPolicy != null) {
            this.f15865a = sharedFolderMemberPolicy;
            if (sharedFolderJoinPolicy != null) {
                this.f15866b = sharedFolderJoinPolicy;
                if (sharedLinkCreatePolicy != null) {
                    this.f15867c = sharedLinkCreatePolicy;
                    return;
                }
                throw new IllegalArgumentException("Required value for 'sharedLinkCreatePolicy' is null");
            }
            throw new IllegalArgumentException("Required value for 'sharedFolderJoinPolicy' is null");
        }
        throw new IllegalArgumentException("Required value for 'sharedFolderMemberPolicy' is null");
    }

    public String a() {
        return C0310a.f15868b.j(this, true);
    }

    public boolean equals(Object obj) {
        SharedFolderJoinPolicy sharedFolderJoinPolicy;
        SharedFolderJoinPolicy sharedFolderJoinPolicy2;
        SharedLinkCreatePolicy sharedLinkCreatePolicy;
        SharedLinkCreatePolicy sharedLinkCreatePolicy2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        a aVar = (a) obj;
        SharedFolderMemberPolicy sharedFolderMemberPolicy = this.f15865a;
        SharedFolderMemberPolicy sharedFolderMemberPolicy2 = aVar.f15865a;
        if ((sharedFolderMemberPolicy == sharedFolderMemberPolicy2 || sharedFolderMemberPolicy.equals(sharedFolderMemberPolicy2)) && (((sharedFolderJoinPolicy = this.f15866b) == (sharedFolderJoinPolicy2 = aVar.f15866b) || sharedFolderJoinPolicy.equals(sharedFolderJoinPolicy2)) && ((sharedLinkCreatePolicy = this.f15867c) == (sharedLinkCreatePolicy2 = aVar.f15867c) || sharedLinkCreatePolicy.equals(sharedLinkCreatePolicy2)))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15865a, this.f15866b, this.f15867c});
    }

    public String toString() {
        return C0310a.f15868b.j(this, false);
    }
}
