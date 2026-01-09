package e9;

import com.dropbox.core.v2.teampolicies.OfficeAddInPolicy;
import com.dropbox.core.v2.teampolicies.a;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: FullTeam.java */
/* loaded from: classes2.dex */
public class d extends f {

    /* renamed from: c  reason: collision with root package name */
    protected final com.dropbox.core.v2.teampolicies.a f41944c;

    /* renamed from: d  reason: collision with root package name */
    protected final OfficeAddInPolicy f41945d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FullTeam.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<d> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f41946b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public d s(JsonParser jsonParser, boolean z10) {
            String str;
            String str2 = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                String str3 = null;
                com.dropbox.core.v2.teampolicies.a aVar = null;
                OfficeAddInPolicy officeAddInPolicy = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("id".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if ("name".equals(r10)) {
                        str3 = q8.d.f().a(jsonParser);
                    } else if ("sharing_policies".equals(r10)) {
                        aVar = a.C0310a.f15868b.a(jsonParser);
                    } else if ("office_addin_policy".equals(r10)) {
                        officeAddInPolicy = OfficeAddInPolicy.b.f15858b.a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    if (str3 != null) {
                        if (aVar != null) {
                            if (officeAddInPolicy != null) {
                                d dVar = new d(str2, str3, aVar, officeAddInPolicy);
                                if (!z10) {
                                    q8.c.e(jsonParser);
                                }
                                q8.b.a(dVar, dVar.a());
                                return dVar;
                            }
                            throw new JsonParseException(jsonParser, "Required field \"office_addin_policy\" missing.");
                        }
                        throw new JsonParseException(jsonParser, "Required field \"sharing_policies\" missing.");
                    }
                    throw new JsonParseException(jsonParser, "Required field \"name\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"id\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(d dVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("id");
            q8.d.f().k(dVar.f41953a, jsonGenerator);
            jsonGenerator.t("name");
            q8.d.f().k(dVar.f41954b, jsonGenerator);
            jsonGenerator.t("sharing_policies");
            a.C0310a.f15868b.k(dVar.f41944c, jsonGenerator);
            jsonGenerator.t("office_addin_policy");
            OfficeAddInPolicy.b.f15858b.k(dVar.f41945d, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public d(String str, String str2, com.dropbox.core.v2.teampolicies.a aVar, OfficeAddInPolicy officeAddInPolicy) {
        super(str, str2);
        if (aVar != null) {
            this.f41944c = aVar;
            if (officeAddInPolicy != null) {
                this.f41945d = officeAddInPolicy;
                return;
            }
            throw new IllegalArgumentException("Required value for 'officeAddinPolicy' is null");
        }
        throw new IllegalArgumentException("Required value for 'sharingPolicies' is null");
    }

    public String a() {
        return a.f41946b.j(this, true);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        com.dropbox.core.v2.teampolicies.a aVar;
        com.dropbox.core.v2.teampolicies.a aVar2;
        OfficeAddInPolicy officeAddInPolicy;
        OfficeAddInPolicy officeAddInPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        d dVar = (d) obj;
        String str3 = this.f41953a;
        String str4 = dVar.f41953a;
        if ((str3 == str4 || str3.equals(str4)) && (((str = this.f41954b) == (str2 = dVar.f41954b) || str.equals(str2)) && (((aVar = this.f41944c) == (aVar2 = dVar.f41944c) || aVar.equals(aVar2)) && ((officeAddInPolicy = this.f41945d) == (officeAddInPolicy2 = dVar.f41945d) || officeAddInPolicy.equals(officeAddInPolicy2))))) {
            return true;
        }
        return false;
    }

    @Override // e9.f
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f41944c, this.f41945d});
    }

    public String toString() {
        return a.f41946b.j(this, false);
    }
}
