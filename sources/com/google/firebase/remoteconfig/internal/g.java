package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: ConfigContainer.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: g  reason: collision with root package name */
    private static final Date f19751g = new Date(0);

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f19752a;

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f19753b;

    /* renamed from: c  reason: collision with root package name */
    private Date f19754c;

    /* renamed from: d  reason: collision with root package name */
    private JSONArray f19755d;

    /* renamed from: e  reason: collision with root package name */
    private JSONObject f19756e;

    /* renamed from: f  reason: collision with root package name */
    private long f19757f;

    /* compiled from: ConfigContainer.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private JSONObject f19758a;

        /* renamed from: b  reason: collision with root package name */
        private Date f19759b;

        /* renamed from: c  reason: collision with root package name */
        private JSONArray f19760c;

        /* renamed from: d  reason: collision with root package name */
        private JSONObject f19761d;

        /* renamed from: e  reason: collision with root package name */
        private long f19762e;

        public g a() {
            return new g(this.f19758a, this.f19759b, this.f19760c, this.f19761d, this.f19762e);
        }

        public b b(JSONObject jSONObject) {
            try {
                this.f19758a = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b c(JSONArray jSONArray) {
            try {
                this.f19760c = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b d(Date date) {
            this.f19759b = date;
            return this;
        }

        public b e(JSONObject jSONObject) {
            try {
                this.f19761d = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b f(long j10) {
            this.f19762e = j10;
            return this;
        }

        private b() {
            this.f19758a = new JSONObject();
            this.f19759b = g.f19751g;
            this.f19760c = new JSONArray();
            this.f19761d = new JSONObject();
            this.f19762e = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g b(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        return new g(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), optJSONObject, jSONObject.optLong("template_version_number_key"));
    }

    private static g c(JSONObject jSONObject) {
        return b(new JSONObject(jSONObject.toString()));
    }

    public static b j() {
        return new b();
    }

    public JSONArray d() {
        return this.f19755d;
    }

    public Set<String> e(g gVar) {
        JSONObject f10 = c(gVar.f19752a).f();
        HashSet hashSet = new HashSet();
        Iterator<String> keys = f().keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!gVar.f().has(next)) {
                hashSet.add(next);
            } else if (!f().get(next).equals(gVar.f().get(next))) {
                hashSet.add(next);
            } else if ((h().has(next) && !gVar.h().has(next)) || (!h().has(next) && gVar.h().has(next))) {
                hashSet.add(next);
            } else if (h().has(next) && gVar.h().has(next) && !h().getJSONObject(next).toString().equals(gVar.h().getJSONObject(next).toString())) {
                hashSet.add(next);
            } else {
                f10.remove(next);
            }
        }
        Iterator<String> keys2 = f10.keys();
        while (keys2.hasNext()) {
            hashSet.add(keys2.next());
        }
        return hashSet;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        return this.f19752a.toString().equals(((g) obj).toString());
    }

    public JSONObject f() {
        return this.f19753b;
    }

    public Date g() {
        return this.f19754c;
    }

    public JSONObject h() {
        return this.f19756e;
    }

    public int hashCode() {
        return this.f19752a.hashCode();
    }

    public long i() {
        return this.f19757f;
    }

    public String toString() {
        return this.f19752a.toString();
    }

    private g(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j10) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j10);
        this.f19753b = jSONObject;
        this.f19754c = date;
        this.f19755d = jSONArray;
        this.f19756e = jSONObject2;
        this.f19757f = j10;
        this.f19752a = jSONObject3;
    }
}
