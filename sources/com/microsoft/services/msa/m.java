package com.microsoft.services.msa;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OAuthSuccessfulResponse.java */
/* loaded from: classes4.dex */
public class m implements k {

    /* renamed from: a  reason: collision with root package name */
    private final String f40218a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40219b;

    /* renamed from: c  reason: collision with root package name */
    private final int f40220c;

    /* renamed from: d  reason: collision with root package name */
    private final String f40221d;

    /* renamed from: e  reason: collision with root package name */
    private final String f40222e;

    /* renamed from: f  reason: collision with root package name */
    private final OAuth$TokenType f40223f;

    /* compiled from: OAuthSuccessfulResponse.java */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f40224a;

        /* renamed from: b  reason: collision with root package name */
        private String f40225b;

        /* renamed from: c  reason: collision with root package name */
        private int f40226c = -1;

        /* renamed from: d  reason: collision with root package name */
        private String f40227d;

        /* renamed from: e  reason: collision with root package name */
        private String f40228e;

        /* renamed from: f  reason: collision with root package name */
        private final OAuth$TokenType f40229f;

        public b(String str, OAuth$TokenType oAuth$TokenType) {
            if (str != null) {
                if (!TextUtils.isEmpty(str)) {
                    if (oAuth$TokenType != null) {
                        this.f40224a = str;
                        this.f40229f = oAuth$TokenType;
                        return;
                    }
                    throw new AssertionError();
                }
                throw new AssertionError();
            }
            throw new AssertionError();
        }

        public b g(String str) {
            this.f40225b = str;
            return this;
        }

        public m h() {
            return new m(this);
        }

        public b i(int i10) {
            this.f40226c = i10;
            return this;
        }

        public b j(String str) {
            this.f40227d = str;
            return this;
        }

        public b k(String str) {
            this.f40228e = str;
            return this;
        }
    }

    public static m b(Map<String, String> map) {
        String str = map.get("access_token");
        String str2 = map.get("token_type");
        if (str != null) {
            if (str2 != null) {
                try {
                    b bVar = new b(str, OAuth$TokenType.valueOf(str2.toUpperCase()));
                    String str3 = map.get("authentication_token");
                    if (str3 != null) {
                        bVar.g(str3);
                    }
                    String str4 = map.get("expires_in");
                    if (str4 != null) {
                        try {
                            bVar.i(Integer.parseInt(str4));
                        } catch (NumberFormatException e10) {
                            throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e10);
                        }
                    }
                    String str5 = map.get("scope");
                    if (str5 != null) {
                        bVar.k(str5);
                    }
                    return bVar.h();
                } catch (IllegalArgumentException e11) {
                    throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e11);
                }
            }
            throw new AssertionError();
        }
        throw new AssertionError();
    }

    public static m c(JSONObject jSONObject) {
        if (n(jSONObject)) {
            try {
                try {
                    try {
                        b bVar = new b(jSONObject.getString("access_token"), OAuth$TokenType.valueOf(jSONObject.getString("token_type").toUpperCase()));
                        if (jSONObject.has("authentication_token")) {
                            try {
                                bVar.g(jSONObject.getString("authentication_token"));
                            } catch (JSONException e10) {
                                throw new LiveAuthException("An error occured on the client during the operation.", e10);
                            }
                        }
                        if (jSONObject.has("refresh_token")) {
                            try {
                                bVar.j(jSONObject.getString("refresh_token"));
                            } catch (JSONException e11) {
                                throw new LiveAuthException("An error occured on the client during the operation.", e11);
                            }
                        }
                        if (jSONObject.has("expires_in")) {
                            try {
                                bVar.i(jSONObject.getInt("expires_in"));
                            } catch (JSONException e12) {
                                throw new LiveAuthException("An error occured on the client during the operation.", e12);
                            }
                        }
                        if (jSONObject.has("scope")) {
                            try {
                                bVar.k(jSONObject.getString("scope"));
                            } catch (JSONException e13) {
                                throw new LiveAuthException("An error occured on the client during the operation.", e13);
                            }
                        }
                        return bVar.h();
                    } catch (IllegalArgumentException e14) {
                        throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e14);
                    } catch (NullPointerException e15) {
                        throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e15);
                    }
                } catch (JSONException e16) {
                    throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e16);
                }
            } catch (JSONException e17) {
                throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e17);
            }
        }
        throw new AssertionError();
    }

    public static boolean n(JSONObject jSONObject) {
        if (jSONObject.has("access_token") && jSONObject.has("token_type")) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.services.msa.k
    public void a(l lVar) {
        lVar.c(this);
    }

    public String d() {
        return this.f40218a;
    }

    public String e() {
        return this.f40219b;
    }

    public int f() {
        return this.f40220c;
    }

    public String g() {
        return this.f40221d;
    }

    public String h() {
        return this.f40222e;
    }

    public OAuth$TokenType i() {
        return this.f40223f;
    }

    public boolean j() {
        String str = this.f40219b;
        if (str != null && !TextUtils.isEmpty(str)) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (this.f40220c != -1) {
            return true;
        }
        return false;
    }

    public boolean l() {
        String str = this.f40221d;
        if (str != null && !TextUtils.isEmpty(str)) {
            return true;
        }
        return false;
    }

    public boolean m() {
        String str = this.f40222e;
        if (str != null && !TextUtils.isEmpty(str)) {
            return true;
        }
        return false;
    }

    public String toString() {
        return String.format("OAuthSuccessfulResponse [accessToken=%s, authenticationToken=%s, tokenType=%s, refreshToken=%s, expiresIn=%s, scope=%s]", this.f40218a, this.f40219b, this.f40223f, this.f40221d, Integer.valueOf(this.f40220c), this.f40222e);
    }

    private m(b bVar) {
        this.f40218a = bVar.f40224a;
        this.f40219b = bVar.f40225b;
        this.f40223f = bVar.f40229f;
        this.f40221d = bVar.f40227d;
        this.f40220c = bVar.f40226c;
        this.f40222e = bVar.f40228e;
    }
}
