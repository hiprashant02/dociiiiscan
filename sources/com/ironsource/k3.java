package com.ironsource;

import com.ironsource.m3;
import com.ironsource.mediationsdk.IronSource;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public final class k3 implements l3 {

    /* renamed from: a  reason: collision with root package name */
    private final String f24995a;

    /* renamed from: b  reason: collision with root package name */
    private final String f24996b;

    /* renamed from: c  reason: collision with root package name */
    private final IronSource.AD_UNIT f24997c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f24998d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f24999e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f25000f;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f25001a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f25002b = 1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f25003c = 1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f25004d = 1;

        private a() {
        }
    }

    public k3(String version, String instanceId, IronSource.AD_UNIT adFormat, boolean z10, boolean z11, boolean z12) {
        kotlin.jvm.internal.r.g(version, "version");
        kotlin.jvm.internal.r.g(instanceId, "instanceId");
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        this.f24995a = version;
        this.f24996b = instanceId;
        this.f24997c = adFormat;
        this.f24998d = z10;
        this.f24999e = z11;
        this.f25000f = z12;
    }

    @Override // com.ironsource.l3
    public ArrayList<n3> a() {
        ArrayList<n3> arrayList = new ArrayList<>();
        arrayList.add(new m3.v(this.f24995a));
        arrayList.add(new m3.x(this.f24996b));
        arrayList.add(new m3.a(this.f24997c));
        if (this.f24998d) {
            arrayList.add(new m3.p(1));
        }
        if (this.f24999e) {
            arrayList.add(new m3.e(1));
        }
        if (this.f25000f) {
            arrayList.add(new m3.o(1));
        }
        return arrayList;
    }

    public /* synthetic */ k3(String str, String str2, IronSource.AD_UNIT ad_unit, boolean z10, boolean z11, boolean z12, int i10, kotlin.jvm.internal.j jVar) {
        this(str, str2, ad_unit, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? true : z11, (i10 & 32) != 0 ? true : z12);
    }
}
