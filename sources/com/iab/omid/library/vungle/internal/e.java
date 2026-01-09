package com.iab.omid.library.vungle.internal;

import android.view.View;
import com.iab.omid.library.vungle.adsession.FriendlyObstructionPurpose;
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final com.iab.omid.library.vungle.weakreference.a f21121a;

    /* renamed from: b  reason: collision with root package name */
    private final String f21122b;

    /* renamed from: c  reason: collision with root package name */
    private final FriendlyObstructionPurpose f21123c;

    /* renamed from: d  reason: collision with root package name */
    private final String f21124d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f21121a = new com.iab.omid.library.vungle.weakreference.a(view);
        this.f21122b = view.getClass().getCanonicalName();
        this.f21123c = friendlyObstructionPurpose;
        this.f21124d = str;
    }

    public String a() {
        return this.f21124d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f21123c;
    }

    public com.iab.omid.library.vungle.weakreference.a c() {
        return this.f21121a;
    }

    public String d() {
        return this.f21122b;
    }
}
