package com.dropbox.core;

import com.dropbox.core.c;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftTokenRequest;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HashMap;
import n8.e;
import o8.a;
/* compiled from: DbxPKCEManager.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: c  reason: collision with root package name */
    private static final SecureRandom f15508c = new SecureRandom();

    /* renamed from: a  reason: collision with root package name */
    private String f15509a;

    /* renamed from: b  reason: collision with root package name */
    private String f15510b;

    /* compiled from: DbxPKCEManager.java */
    /* loaded from: classes2.dex */
    class a extends c.AbstractC0306c<n8.b> {
        a() {
        }

        @Override // com.dropbox.core.c.AbstractC0306c
        /* renamed from: b */
        public n8.b a(a.b bVar) {
            if (bVar.d() == 200) {
                return (n8.b) c.u(n8.b.f49140j, bVar);
            }
            throw c.A(bVar);
        }
    }

    public b() {
        String b10 = b();
        this.f15509a = b10;
        this.f15510b = a(b10);
    }

    static String a(String str) {
        try {
            return r8.d.k(MessageDigest.getInstance(KeyUtil.HMAC_KEY_HASH_ALGORITHM).digest(str.getBytes("US-ASCII"))).replaceAll("=+$", "");
        } catch (UnsupportedEncodingException e10) {
            throw r8.c.a("Impossible", e10);
        } catch (NoSuchAlgorithmException e11) {
            throw r8.c.a("Impossible", e11);
        }
    }

    String b() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 128; i10++) {
            sb2.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-._~".charAt(f15508c.nextInt(66)));
        }
        return sb2.toString();
    }

    public String c() {
        return this.f15510b;
    }

    public String d() {
        return this.f15509a;
    }

    public n8.b e(e eVar, String str, String str2, String str3, n8.d dVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("grant_type", "authorization_code");
        hashMap.put("code", str);
        hashMap.put(IDToken.LOCALE, eVar.d());
        hashMap.put("client_id", str2);
        hashMap.put(MicrosoftTokenRequest.CODE_VERIFIER, this.f15509a);
        if (str3 != null) {
            hashMap.put("redirect_uri", str3);
        }
        return (n8.b) c.j(eVar, "OfficialDropboxJavaSDKv2", dVar.h(), "oauth2/token", c.z(hashMap), null, new a());
    }

    public b(String str) {
        this.f15509a = str;
        this.f15510b = a(str);
    }
}
