package com.box.androidsdk.content.auth;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.auth.c;
import com.box.androidsdk.content.models.BoxMDMData;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import com.box.androidsdk.content.requests.q;
import java.util.Locale;
import w2.g;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BoxApiAuthentication.java */
/* loaded from: classes.dex */
public class b extends com.box.androidsdk.content.a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BoxApiAuthentication.java */
    /* loaded from: classes.dex */
    public class a extends BoxRequest.b {
        a(BoxRequest boxRequest) {
            super(boxRequest);
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest.b
        public boolean g(BoxRequest boxRequest, com.box.androidsdk.content.requests.b bVar, BoxException boxException) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BoxApiAuthentication.java */
    /* renamed from: com.box.androidsdk.content.auth.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0154b extends BoxRequest<c.h, C0154b> {
        public C0154b(BoxSession boxSession, String str, String str2, String str3, String str4) {
            super(c.h.class, str, boxSession);
            this.mRequestMethod = BoxRequest.Methods.POST;
            setContentType(BoxRequest.ContentTypes.URL_ENCODED);
            this.mBodyMap.put("grant_type", "authorization_code");
            this.mBodyMap.put("code", str2);
            this.mBodyMap.put("client_id", str3);
            this.mBodyMap.put("client_secret", str4);
            if (boxSession.getDeviceId() != null) {
                a(boxSession.getDeviceId(), boxSession.getDeviceName());
            }
            if (boxSession.getManagementData() != null) {
                b(boxSession.getManagementData());
            }
            if (boxSession.getRefreshTokenExpiresAt() != null) {
                c(boxSession.getRefreshTokenExpiresAt().longValue());
            }
        }

        public C0154b a(String str, String str2) {
            if (!g.g(str)) {
                this.mBodyMap.put("box_device_id", str);
            }
            if (!g.g(str2)) {
                this.mBodyMap.put("box_device_name", str2);
            }
            return this;
        }

        public C0154b b(BoxMDMData boxMDMData) {
            if (boxMDMData != null) {
                this.mBodyMap.put(BoxMDMData.BOX_MDM_DATA, boxMDMData.toJson());
            }
            return this;
        }

        public C0154b c(long j10) {
            this.mBodyMap.put("box_refresh_token_expires_at", Long.toString(j10));
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BoxApiAuthentication.java */
    /* loaded from: classes.dex */
    public static class c extends BoxRequest<c.h, c> {
        public c(BoxSession boxSession, String str, String str2, String str3, String str4) {
            super(c.h.class, str, boxSession);
            this.mContentType = BoxRequest.ContentTypes.URL_ENCODED;
            this.mRequestMethod = BoxRequest.Methods.POST;
            this.mBodyMap.put("grant_type", "refresh_token");
            this.mBodyMap.put("refresh_token", str2);
            this.mBodyMap.put("client_id", str3);
            this.mBodyMap.put("client_secret", str4);
            if (boxSession.getDeviceId() != null) {
                a(boxSession.getDeviceId(), boxSession.getDeviceName());
            }
            if (boxSession.getRefreshTokenExpiresAt() != null) {
                b(boxSession.getRefreshTokenExpiresAt().longValue());
            }
        }

        public c a(String str, String str2) {
            if (!g.g(str)) {
                this.mBodyMap.put("box_device_id", str);
            }
            if (!g.g(str2)) {
                this.mBodyMap.put("box_device_name", str2);
            }
            return this;
        }

        public c b(long j10) {
            this.mBodyMap.put("box_refresh_token_expires_at", Long.toString(j10));
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.box.androidsdk.content.requests.BoxRequest
        public void onSendCompleted(q<c.h> qVar) {
            super.onSendCompleted(qVar);
            if (qVar.c()) {
                qVar.b().n(this.mSession.getUser());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BoxApiAuthentication.java */
    /* loaded from: classes.dex */
    public static class d extends BoxRequest<c.h, d> {
        public d(BoxSession boxSession, String str, String str2, String str3, String str4) {
            super(c.h.class, str, boxSession);
            this.mRequestMethod = BoxRequest.Methods.POST;
            setContentType(BoxRequest.ContentTypes.URL_ENCODED);
            this.mBodyMap.put("client_id", str3);
            this.mBodyMap.put("client_secret", str4);
            this.mBodyMap.put("token", str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(BoxSession boxSession) {
        super(boxSession);
        this.f9289b = "https://api.box.com";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.box.androidsdk.content.a
    public String b() {
        BoxSession boxSession = this.f9288a;
        if (boxSession != null && boxSession.getAuthInfo() != null && this.f9288a.getAuthInfo().e() != null) {
            return String.format("https://api.%s", this.f9288a.getAuthInfo().e());
        }
        return super.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0154b c(String str, String str2, String str3) {
        return new C0154b(this.f9288a, e(), str, str2, str3);
    }

    protected String d() {
        return String.format(Locale.ENGLISH, "%s/oauth2/revoke", b());
    }

    protected String e() {
        return String.format(Locale.ENGLISH, "%s/oauth2/token", b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c f(String str, String str2, String str3) {
        return new c(this.f9288a, e(), str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d g(String str, String str2, String str3) {
        d dVar = new d(this.f9288a, d(), str, str2, str3);
        dVar.setRequestHandler(new a(dVar));
        return dVar;
    }
}
