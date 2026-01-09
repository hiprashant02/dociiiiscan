package com.microsoft.services.msa;

import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OAuthErrorResponse.java */
/* loaded from: classes4.dex */
public class i implements k {

    /* renamed from: a  reason: collision with root package name */
    private final OAuth$ErrorType f40212a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40213b;

    /* renamed from: c  reason: collision with root package name */
    private final String f40214c;

    /* compiled from: OAuthErrorResponse.java */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final OAuth$ErrorType f40215a;

        /* renamed from: b  reason: collision with root package name */
        private String f40216b;

        /* renamed from: c  reason: collision with root package name */
        private String f40217c;

        public b(OAuth$ErrorType oAuth$ErrorType) {
            if (oAuth$ErrorType != null) {
                this.f40215a = oAuth$ErrorType;
                return;
            }
            throw new AssertionError();
        }

        public i d() {
            return new i(this);
        }

        public b e(String str) {
            this.f40216b = str;
            return this;
        }

        public b f(String str) {
            this.f40217c = str;
            return this;
        }
    }

    public static i b(JSONObject jSONObject) {
        try {
            try {
                b bVar = new b(OAuth$ErrorType.valueOf(jSONObject.getString("error").toUpperCase()));
                if (jSONObject.has("error_description")) {
                    try {
                        bVar.e(jSONObject.getString("error_description"));
                    } catch (JSONException e10) {
                        throw new LiveAuthException("An error occured on the client during the operation.", e10);
                    }
                }
                if (jSONObject.has("error_uri")) {
                    try {
                        bVar.f(jSONObject.getString("error_uri"));
                    } catch (JSONException e11) {
                        throw new LiveAuthException("An error occured on the client during the operation.", e11);
                    }
                }
                return bVar.d();
            } catch (IllegalArgumentException e12) {
                throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e12);
            } catch (NullPointerException e13) {
                throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e13);
            }
        } catch (JSONException e14) {
            throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e14);
        }
    }

    public static boolean f(JSONObject jSONObject) {
        return jSONObject.has("error");
    }

    @Override // com.microsoft.services.msa.k
    public void a(l lVar) {
        lVar.d(this);
    }

    public OAuth$ErrorType c() {
        return this.f40212a;
    }

    public String d() {
        return this.f40213b;
    }

    public String e() {
        return this.f40214c;
    }

    public String toString() {
        return String.format("OAuthErrorResponse [error=%s, errorDescription=%s, errorUri=%s]", this.f40212a.toString().toLowerCase(Locale.US), this.f40213b, this.f40214c);
    }

    private i(b bVar) {
        this.f40212a = bVar.f40215a;
        this.f40213b = bVar.f40216b;
        this.f40214c = bVar.f40217c;
    }
}
