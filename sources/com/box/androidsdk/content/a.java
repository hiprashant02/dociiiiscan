package com.box.androidsdk.content;

import com.box.androidsdk.content.models.BoxSession;
/* compiled from: BoxApi.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected BoxSession f9288a;

    /* renamed from: b  reason: collision with root package name */
    protected String f9289b = "https://api.box.com/2.0";

    /* renamed from: c  reason: collision with root package name */
    protected String f9290c = "https://upload.box.com/api/2.0";

    public a(BoxSession boxSession) {
        this.f9288a = boxSession;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String a() {
        BoxSession boxSession = this.f9288a;
        if (boxSession != null && boxSession.getAuthInfo() != null && this.f9288a.getAuthInfo().e() != null) {
            return String.format("https://upload.%s/api/2.0", this.f9288a.getAuthInfo().e());
        }
        return this.f9290c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String b() {
        BoxSession boxSession = this.f9288a;
        if (boxSession != null && boxSession.getAuthInfo() != null && this.f9288a.getAuthInfo().e() != null) {
            return String.format("https://api.%s/2.0", this.f9288a.getAuthInfo().e());
        }
        return this.f9289b;
    }
}
