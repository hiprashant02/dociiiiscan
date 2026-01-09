package com.iab.omid.library.inmobi.internal;

import android.view.View;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final com.iab.omid.library.inmobi.weakreference.a f20851a;

    /* renamed from: b  reason: collision with root package name */
    private final String f20852b;

    /* renamed from: c  reason: collision with root package name */
    private final FriendlyObstructionPurpose f20853c;

    /* renamed from: d  reason: collision with root package name */
    private final String f20854d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f20851a = new com.iab.omid.library.inmobi.weakreference.a(view);
        this.f20852b = view.getClass().getCanonicalName();
        this.f20853c = friendlyObstructionPurpose;
        this.f20854d = str;
    }

    public String a() {
        return this.f20854d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f20853c;
    }

    public com.iab.omid.library.inmobi.weakreference.a c() {
        return this.f20851a;
    }

    public String d() {
        return this.f20852b;
    }
}
