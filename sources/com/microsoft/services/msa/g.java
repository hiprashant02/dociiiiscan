package com.microsoft.services.msa;

import android.net.Uri;
/* compiled from: MicrosoftOAuthConfig.java */
/* loaded from: classes4.dex */
public class g implements h {

    /* renamed from: e  reason: collision with root package name */
    private static g f40207e;

    /* renamed from: a  reason: collision with root package name */
    private Uri f40208a = Uri.parse("https://login.live.com/oauth20_authorize.srf");

    /* renamed from: b  reason: collision with root package name */
    private Uri f40209b = Uri.parse("https://login.live.com/oauth20_desktop.srf");

    /* renamed from: c  reason: collision with root package name */
    private Uri f40210c = Uri.parse("https://login.live.com/oauth20_logout.srf");

    /* renamed from: d  reason: collision with root package name */
    private Uri f40211d = Uri.parse("https://login.live.com/oauth20_token.srf");

    public static g a() {
        if (f40207e == null) {
            f40207e = new g();
        }
        return f40207e;
    }

    @Override // com.microsoft.services.msa.h
    public Uri getAuthorizeUri() {
        return this.f40208a;
    }

    @Override // com.microsoft.services.msa.h
    public Uri getDesktopUri() {
        return this.f40209b;
    }

    @Override // com.microsoft.services.msa.h
    public Uri getLogoutUri() {
        return this.f40210c;
    }

    @Override // com.microsoft.services.msa.h
    public Uri getTokenUri() {
        return this.f40211d;
    }
}
