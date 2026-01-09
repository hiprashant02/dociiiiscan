package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;
/* compiled from: FirebaseOptions.java */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final String f19410a;

    /* renamed from: b  reason: collision with root package name */
    private final String f19411b;

    /* renamed from: c  reason: collision with root package name */
    private final String f19412c;

    /* renamed from: d  reason: collision with root package name */
    private final String f19413d;

    /* renamed from: e  reason: collision with root package name */
    private final String f19414e;

    /* renamed from: f  reason: collision with root package name */
    private final String f19415f;

    /* renamed from: g  reason: collision with root package name */
    private final String f19416g;

    private k(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(str), "ApplicationId must be set.");
        this.f19411b = str;
        this.f19410a = str2;
        this.f19412c = str3;
        this.f19413d = str4;
        this.f19414e = str5;
        this.f19415f = str6;
        this.f19416g = str7;
    }

    public static k a(Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String string = stringResourceValueReader.getString("google_app_id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new k(string, stringResourceValueReader.getString("google_api_key"), stringResourceValueReader.getString("firebase_database_url"), stringResourceValueReader.getString("ga_trackingId"), stringResourceValueReader.getString("gcm_defaultSenderId"), stringResourceValueReader.getString("google_storage_bucket"), stringResourceValueReader.getString("project_id"));
    }

    public String b() {
        return this.f19410a;
    }

    public String c() {
        return this.f19411b;
    }

    public String d() {
        return this.f19414e;
    }

    public String e() {
        return this.f19416g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (!Objects.equal(this.f19411b, kVar.f19411b) || !Objects.equal(this.f19410a, kVar.f19410a) || !Objects.equal(this.f19412c, kVar.f19412c) || !Objects.equal(this.f19413d, kVar.f19413d) || !Objects.equal(this.f19414e, kVar.f19414e) || !Objects.equal(this.f19415f, kVar.f19415f) || !Objects.equal(this.f19416g, kVar.f19416g)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Objects.hashCode(this.f19411b, this.f19410a, this.f19412c, this.f19413d, this.f19414e, this.f19415f, this.f19416g);
    }

    public String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.f19411b).add("apiKey", this.f19410a).add("databaseUrl", this.f19412c).add("gcmSenderId", this.f19414e).add("storageBucket", this.f19415f).add("projectId", this.f19416g).toString();
    }
}
