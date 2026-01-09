package com.iab.omid.library.ironsrc.internal;

import android.view.View;
import com.iab.omid.library.ironsrc.adsession.FriendlyObstructionPurpose;
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final com.iab.omid.library.ironsrc.weakreference.a f20986a;

    /* renamed from: b  reason: collision with root package name */
    private final String f20987b;

    /* renamed from: c  reason: collision with root package name */
    private final FriendlyObstructionPurpose f20988c;

    /* renamed from: d  reason: collision with root package name */
    private final String f20989d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f20986a = new com.iab.omid.library.ironsrc.weakreference.a(view);
        this.f20987b = view.getClass().getCanonicalName();
        this.f20988c = friendlyObstructionPurpose;
        this.f20989d = str;
    }

    public String a() {
        return this.f20989d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f20988c;
    }

    public com.iab.omid.library.ironsrc.weakreference.a c() {
        return this.f20986a;
    }

    public String d() {
        return this.f20987b;
    }
}
