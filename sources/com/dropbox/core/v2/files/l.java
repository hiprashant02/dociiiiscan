package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.MediaInfo;
import com.dropbox.core.v2.files.j;
import com.dropbox.core.v2.files.k;
import com.dropbox.core.v2.files.m;
import com.dropbox.core.v2.files.z;
import com.fasterxml.jackson.core.JsonGenerator;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import z8.b;
/* compiled from: FileMetadata.java */
/* loaded from: classes2.dex */
public class l extends v {

    /* renamed from: e  reason: collision with root package name */
    protected final String f15787e;

    /* renamed from: f  reason: collision with root package name */
    protected final Date f15788f;

    /* renamed from: g  reason: collision with root package name */
    protected final Date f15789g;

    /* renamed from: h  reason: collision with root package name */
    protected final String f15790h;

    /* renamed from: i  reason: collision with root package name */
    protected final long f15791i;

    /* renamed from: j  reason: collision with root package name */
    protected final MediaInfo f15792j;

    /* renamed from: k  reason: collision with root package name */
    protected final z f15793k;

    /* renamed from: l  reason: collision with root package name */
    protected final m f15794l;

    /* renamed from: m  reason: collision with root package name */
    protected final boolean f15795m;

    /* renamed from: n  reason: collision with root package name */
    protected final j f15796n;

    /* renamed from: o  reason: collision with root package name */
    protected final List<z8.b> f15797o;

    /* renamed from: p  reason: collision with root package name */
    protected final Boolean f15798p;

    /* renamed from: q  reason: collision with root package name */
    protected final String f15799q;

    /* renamed from: r  reason: collision with root package name */
    protected final k f15800r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileMetadata.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<l> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15801b = new a();

        a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
            if ("file".equals(r2) != false) goto L147;
         */
        @Override // q8.e
        /* renamed from: u */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.dropbox.core.v2.files.l s(com.fasterxml.jackson.core.JsonParser r26, boolean r27) {
            /*
                Method dump skipped, instructions count: 598
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.v2.files.l.a.s(com.fasterxml.jackson.core.JsonParser, boolean):com.dropbox.core.v2.files.l");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(l lVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            r("file", jsonGenerator);
            jsonGenerator.t("name");
            q8.d.f().k(lVar.f15845a, jsonGenerator);
            jsonGenerator.t("id");
            q8.d.f().k(lVar.f15787e, jsonGenerator);
            jsonGenerator.t("client_modified");
            q8.d.g().k(lVar.f15788f, jsonGenerator);
            jsonGenerator.t("server_modified");
            q8.d.g().k(lVar.f15789g, jsonGenerator);
            jsonGenerator.t("rev");
            q8.d.f().k(lVar.f15790h, jsonGenerator);
            jsonGenerator.t("size");
            q8.d.i().k(Long.valueOf(lVar.f15791i), jsonGenerator);
            if (lVar.f15846b != null) {
                jsonGenerator.t("path_lower");
                q8.d.d(q8.d.f()).k(lVar.f15846b, jsonGenerator);
            }
            if (lVar.f15847c != null) {
                jsonGenerator.t("path_display");
                q8.d.d(q8.d.f()).k(lVar.f15847c, jsonGenerator);
            }
            if (lVar.f15848d != null) {
                jsonGenerator.t("parent_shared_folder_id");
                q8.d.d(q8.d.f()).k(lVar.f15848d, jsonGenerator);
            }
            if (lVar.f15792j != null) {
                jsonGenerator.t("media_info");
                q8.d.d(MediaInfo.b.f15680b).k(lVar.f15792j, jsonGenerator);
            }
            if (lVar.f15793k != null) {
                jsonGenerator.t("symlink_info");
                q8.d.e(z.a.f15856b).k(lVar.f15793k, jsonGenerator);
            }
            if (lVar.f15794l != null) {
                jsonGenerator.t("sharing_info");
                q8.d.e(m.a.f15804b).k(lVar.f15794l, jsonGenerator);
            }
            jsonGenerator.t("is_downloadable");
            q8.d.a().k(Boolean.valueOf(lVar.f15795m), jsonGenerator);
            if (lVar.f15796n != null) {
                jsonGenerator.t("export_info");
                q8.d.e(j.a.f15776b).k(lVar.f15796n, jsonGenerator);
            }
            if (lVar.f15797o != null) {
                jsonGenerator.t("property_groups");
                q8.d.d(q8.d.c(b.a.f55833b)).k(lVar.f15797o, jsonGenerator);
            }
            if (lVar.f15798p != null) {
                jsonGenerator.t("has_explicit_shared_members");
                q8.d.d(q8.d.a()).k(lVar.f15798p, jsonGenerator);
            }
            if (lVar.f15799q != null) {
                jsonGenerator.t("content_hash");
                q8.d.d(q8.d.f()).k(lVar.f15799q, jsonGenerator);
            }
            if (lVar.f15800r != null) {
                jsonGenerator.t("file_lock_info");
                q8.d.e(k.a.f15784b).k(lVar.f15800r, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public l(String str, String str2, Date date, Date date2, String str3, long j10, String str4, String str5, String str6, MediaInfo mediaInfo, z zVar, m mVar, boolean z10, j jVar, List<z8.b> list, Boolean bool, String str7, k kVar) {
        super(str, str4, str5, str6);
        if (str2 != null) {
            if (str2.length() >= 1) {
                this.f15787e = str2;
                if (date != null) {
                    this.f15788f = r8.c.b(date);
                    if (date2 != null) {
                        this.f15789g = r8.c.b(date2);
                        if (str3 != null) {
                            if (str3.length() >= 9) {
                                if (Pattern.matches("[0-9a-f]+", str3)) {
                                    this.f15790h = str3;
                                    this.f15791i = j10;
                                    this.f15792j = mediaInfo;
                                    this.f15793k = zVar;
                                    this.f15794l = mVar;
                                    this.f15795m = z10;
                                    this.f15796n = jVar;
                                    if (list != null) {
                                        for (z8.b bVar : list) {
                                            if (bVar == null) {
                                                throw new IllegalArgumentException("An item in list 'propertyGroups' is null");
                                            }
                                        }
                                    }
                                    this.f15797o = list;
                                    this.f15798p = bool;
                                    if (str7 != null) {
                                        if (str7.length() >= 64) {
                                            if (str7.length() > 64) {
                                                throw new IllegalArgumentException("String 'contentHash' is longer than 64");
                                            }
                                        } else {
                                            throw new IllegalArgumentException("String 'contentHash' is shorter than 64");
                                        }
                                    }
                                    this.f15799q = str7;
                                    this.f15800r = kVar;
                                    return;
                                }
                                throw new IllegalArgumentException("String 'rev' does not match pattern");
                            }
                            throw new IllegalArgumentException("String 'rev' is shorter than 9");
                        }
                        throw new IllegalArgumentException("Required value for 'rev' is null");
                    }
                    throw new IllegalArgumentException("Required value for 'serverModified' is null");
                }
                throw new IllegalArgumentException("Required value for 'clientModified' is null");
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
        return a.f15801b.j(this, true);
    }

    public String c() {
        return this.f15845a;
    }

    public Date d() {
        return this.f15789g;
    }

    public long e() {
        return this.f15791i;
    }

    @Override // com.dropbox.core.v2.files.v
    public boolean equals(Object obj) {
        String str;
        String str2;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        z zVar;
        z zVar2;
        m mVar;
        m mVar2;
        j jVar;
        j jVar2;
        List<z8.b> list;
        List<z8.b> list2;
        Boolean bool;
        Boolean bool2;
        String str11;
        String str12;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        l lVar = (l) obj;
        String str13 = this.f15845a;
        String str14 = lVar.f15845a;
        if ((str13 == str14 || str13.equals(str14)) && (((str = this.f15787e) == (str2 = lVar.f15787e) || str.equals(str2)) && (((date = this.f15788f) == (date2 = lVar.f15788f) || date.equals(date2)) && (((date3 = this.f15789g) == (date4 = lVar.f15789g) || date3.equals(date4)) && (((str3 = this.f15790h) == (str4 = lVar.f15790h) || str3.equals(str4)) && this.f15791i == lVar.f15791i && (((str5 = this.f15846b) == (str6 = lVar.f15846b) || (str5 != null && str5.equals(str6))) && (((str7 = this.f15847c) == (str8 = lVar.f15847c) || (str7 != null && str7.equals(str8))) && (((str9 = this.f15848d) == (str10 = lVar.f15848d) || (str9 != null && str9.equals(str10))) && (((mediaInfo = this.f15792j) == (mediaInfo2 = lVar.f15792j) || (mediaInfo != null && mediaInfo.equals(mediaInfo2))) && (((zVar = this.f15793k) == (zVar2 = lVar.f15793k) || (zVar != null && zVar.equals(zVar2))) && (((mVar = this.f15794l) == (mVar2 = lVar.f15794l) || (mVar != null && mVar.equals(mVar2))) && this.f15795m == lVar.f15795m && (((jVar = this.f15796n) == (jVar2 = lVar.f15796n) || (jVar != null && jVar.equals(jVar2))) && (((list = this.f15797o) == (list2 = lVar.f15797o) || (list != null && list.equals(list2))) && (((bool = this.f15798p) == (bool2 = lVar.f15798p) || (bool != null && bool.equals(bool2))) && ((str11 = this.f15799q) == (str12 = lVar.f15799q) || (str11 != null && str11.equals(str12))))))))))))))))) {
            k kVar = this.f15800r;
            k kVar2 = lVar.f15800r;
            if (kVar == kVar2) {
                return true;
            }
            if (kVar != null && kVar.equals(kVar2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.files.v
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f15787e, this.f15788f, this.f15789g, this.f15790h, Long.valueOf(this.f15791i), this.f15792j, this.f15793k, this.f15794l, Boolean.valueOf(this.f15795m), this.f15796n, this.f15797o, this.f15798p, this.f15799q, this.f15800r});
    }

    @Override // com.dropbox.core.v2.files.v
    public String toString() {
        return a.f15801b.j(this, false);
    }
}
