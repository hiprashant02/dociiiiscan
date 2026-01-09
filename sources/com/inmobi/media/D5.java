package com.inmobi.media;

import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class D5 {

    /* renamed from: a  reason: collision with root package name */
    public final JSONObject f21381a;

    /* renamed from: b  reason: collision with root package name */
    public final JSONArray f21382b;

    /* renamed from: c  reason: collision with root package name */
    public final C1170z6 f21383c;

    public D5(JSONObject vitals, JSONArray logs, C1170z6 data) {
        kotlin.jvm.internal.r.g(vitals, "vitals");
        kotlin.jvm.internal.r.g(logs, "logs");
        kotlin.jvm.internal.r.g(data, "data");
        this.f21381a = vitals;
        this.f21382b = logs;
        this.f21383c = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D5)) {
            return false;
        }
        D5 d52 = (D5) obj;
        if (kotlin.jvm.internal.r.b(this.f21381a, d52.f21381a) && kotlin.jvm.internal.r.b(this.f21382b, d52.f21382b) && kotlin.jvm.internal.r.b(this.f21383c, d52.f21383c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f21382b.hashCode();
        return this.f21383c.hashCode() + ((hashCode + (this.f21381a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "IncompleteLogData(vitals=" + this.f21381a + ", logs=" + this.f21382b + ", data=" + this.f21383c + ')';
    }
}
