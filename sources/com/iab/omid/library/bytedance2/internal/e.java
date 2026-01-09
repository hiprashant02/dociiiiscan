package com.iab.omid.library.bytedance2.internal;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final com.iab.omid.library.bytedance2.weakreference.a f20722a;

    /* renamed from: b  reason: collision with root package name */
    private final String f20723b;

    /* renamed from: c  reason: collision with root package name */
    private final FriendlyObstructionPurpose f20724c;

    /* renamed from: d  reason: collision with root package name */
    private final String f20725d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f20722a = new com.iab.omid.library.bytedance2.weakreference.a(view);
        this.f20723b = view.getClass().getCanonicalName();
        this.f20724c = friendlyObstructionPurpose;
        this.f20725d = str;
    }

    public String a() {
        return this.f20725d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f20724c;
    }

    public com.iab.omid.library.bytedance2.weakreference.a c() {
        return this.f20722a;
    }

    public String d() {
        return this.f20723b;
    }
}
