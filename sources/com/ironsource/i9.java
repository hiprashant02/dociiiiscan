package com.ironsource;
/* loaded from: classes4.dex */
public final class i9 implements lf {

    /* renamed from: a  reason: collision with root package name */
    private final String f24785a;

    /* renamed from: b  reason: collision with root package name */
    private final String f24786b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f24787c;

    /* renamed from: d  reason: collision with root package name */
    private final fp f24788d;

    public i9() {
        this(null, null, false, null, 15, null);
    }

    @Override // com.ironsource.lf
    public fp a() {
        return this.f24788d;
    }

    @Override // com.ironsource.lf
    public String b() {
        return this.f24786b;
    }

    @Override // com.ironsource.lf
    public String c() {
        return this.f24785a;
    }

    @Override // com.ironsource.lf
    public boolean d() {
        return this.f24787c;
    }

    public i9(String controllerUrl, String cacheFolder, boolean z10, fp rootFolder) {
        kotlin.jvm.internal.r.g(controllerUrl, "controllerUrl");
        kotlin.jvm.internal.r.g(cacheFolder, "cacheFolder");
        kotlin.jvm.internal.r.g(rootFolder, "rootFolder");
        this.f24785a = controllerUrl;
        this.f24786b = cacheFolder;
        this.f24787c = z10;
        this.f24788d = rootFolder;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ i9(java.lang.String r2, java.lang.String r3, boolean r4, com.ironsource.fp r5, int r6, kotlin.jvm.internal.j r7) {
        /*
            r1 = this;
            r7 = r6 & 1
            java.lang.String r0 = ""
            if (r7 == 0) goto L7
            r2 = r0
        L7:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            r3 = r0
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L11
            r4 = 0
        L11:
            r6 = r6 & 8
            if (r6 == 0) goto L1a
            com.ironsource.fp r5 = new com.ironsource.fp
            r5.<init>(r2)
        L1a:
            r1.<init>(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.i9.<init>(java.lang.String, java.lang.String, boolean, com.ironsource.fp, int, kotlin.jvm.internal.j):void");
    }
}
