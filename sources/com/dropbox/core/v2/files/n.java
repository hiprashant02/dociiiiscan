package com.dropbox.core.v2.files;

import com.box.androidsdk.content.models.BoxFolder;
import com.dropbox.core.v2.files.o;
import com.fasterxml.jackson.core.JsonGenerator;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import z8.b;
/* compiled from: FolderMetadata.java */
/* loaded from: classes2.dex */
public class n extends v {

    /* renamed from: e  reason: collision with root package name */
    protected final String f15805e;

    /* renamed from: f  reason: collision with root package name */
    protected final String f15806f;

    /* renamed from: g  reason: collision with root package name */
    protected final o f15807g;

    /* renamed from: h  reason: collision with root package name */
    protected final List<z8.b> f15808h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FolderMetadata.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<n> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15809b = new a();

        a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
            if (com.box.androidsdk.content.models.BoxFolder.TYPE.equals(r1) != false) goto L75;
         */
        @Override // q8.e
        /* renamed from: u */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.dropbox.core.v2.files.n s(com.fasterxml.jackson.core.JsonParser r12, boolean r13) {
            /*
                Method dump skipped, instructions count: 303
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.v2.files.n.a.s(com.fasterxml.jackson.core.JsonParser, boolean):com.dropbox.core.v2.files.n");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(n nVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            r(BoxFolder.TYPE, jsonGenerator);
            jsonGenerator.t("name");
            q8.d.f().k(nVar.f15845a, jsonGenerator);
            jsonGenerator.t("id");
            q8.d.f().k(nVar.f15805e, jsonGenerator);
            if (nVar.f15846b != null) {
                jsonGenerator.t("path_lower");
                q8.d.d(q8.d.f()).k(nVar.f15846b, jsonGenerator);
            }
            if (nVar.f15847c != null) {
                jsonGenerator.t("path_display");
                q8.d.d(q8.d.f()).k(nVar.f15847c, jsonGenerator);
            }
            if (nVar.f15848d != null) {
                jsonGenerator.t("parent_shared_folder_id");
                q8.d.d(q8.d.f()).k(nVar.f15848d, jsonGenerator);
            }
            if (nVar.f15806f != null) {
                jsonGenerator.t("shared_folder_id");
                q8.d.d(q8.d.f()).k(nVar.f15806f, jsonGenerator);
            }
            if (nVar.f15807g != null) {
                jsonGenerator.t("sharing_info");
                q8.d.e(o.a.f15814b).k(nVar.f15807g, jsonGenerator);
            }
            if (nVar.f15808h != null) {
                jsonGenerator.t("property_groups");
                q8.d.d(q8.d.c(b.a.f55833b)).k(nVar.f15808h, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public n(String str, String str2, String str3, String str4, String str5, String str6, o oVar, List<z8.b> list) {
        super(str, str3, str4, str5);
        if (str2 != null) {
            if (str2.length() >= 1) {
                this.f15805e = str2;
                if (str6 != null && !Pattern.matches("[-_0-9a-zA-Z:]+", str6)) {
                    throw new IllegalArgumentException("String 'sharedFolderId' does not match pattern");
                }
                this.f15806f = str6;
                this.f15807g = oVar;
                if (list != null) {
                    for (z8.b bVar : list) {
                        if (bVar == null) {
                            throw new IllegalArgumentException("An item in list 'propertyGroups' is null");
                        }
                    }
                }
                this.f15808h = list;
                return;
            }
            throw new IllegalArgumentException("String 'id' is shorter than 1");
        }
        throw new IllegalArgumentException("Required value for 'id' is null");
    }

    @Override // com.dropbox.core.v2.files.v
    public String a() {
        return this.f15846b;
    }

    @Override // com.dropbox.core.v2.files.v
    public String b() {
        return a.f15809b.j(this, true);
    }

    @Override // com.dropbox.core.v2.files.v
    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        o oVar;
        o oVar2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        n nVar = (n) obj;
        String str11 = this.f15845a;
        String str12 = nVar.f15845a;
        if ((str11 == str12 || str11.equals(str12)) && (((str = this.f15805e) == (str2 = nVar.f15805e) || str.equals(str2)) && (((str3 = this.f15846b) == (str4 = nVar.f15846b) || (str3 != null && str3.equals(str4))) && (((str5 = this.f15847c) == (str6 = nVar.f15847c) || (str5 != null && str5.equals(str6))) && (((str7 = this.f15848d) == (str8 = nVar.f15848d) || (str7 != null && str7.equals(str8))) && (((str9 = this.f15806f) == (str10 = nVar.f15806f) || (str9 != null && str9.equals(str10))) && ((oVar = this.f15807g) == (oVar2 = nVar.f15807g) || (oVar != null && oVar.equals(oVar2))))))))) {
            List<z8.b> list = this.f15808h;
            List<z8.b> list2 = nVar.f15808h;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.files.v
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f15805e, this.f15806f, this.f15807g, this.f15808h});
    }

    @Override // com.dropbox.core.v2.files.v
    public String toString() {
        return a.f15809b.j(this, false);
    }
}
