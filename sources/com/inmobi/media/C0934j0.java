package com.inmobi.media;

import com.inmobi.adquality.models.AdQualityResult;
/* renamed from: com.inmobi.media.j0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0934j0 implements X9 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0994n0 f22602a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f22603b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Wb f22604c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f22605d;

    public C0934j0(C0994n0 c0994n0, boolean z10, Wb wb2, String str) {
        this.f22602a = c0994n0;
        this.f22603b = z10;
        this.f22604c = wb2;
        this.f22605d = str;
    }

    @Override // com.inmobi.media.X9
    public final void a(Object obj) {
        String result = (String) obj;
        kotlin.jvm.internal.r.g(result, "result");
        C0994n0 c0994n0 = this.f22602a;
        c0994n0.a("file saved - " + result + " , isReporting - " + this.f22603b);
        C0994n0 c0994n02 = this.f22602a;
        Wb process = this.f22604c;
        String beacon = this.f22605d;
        boolean z10 = this.f22603b;
        c0994n02.getClass();
        kotlin.jvm.internal.r.g(result, "result");
        kotlin.jvm.internal.r.g(process, "process");
        kotlin.jvm.internal.r.g(beacon, "beacon");
        xj.e0 e0Var = null;
        if (z10) {
            c0994n02.a(new AdQualityResult(result, null, beacon, c0994n02.f22753k.toString()), false);
            return;
        }
        c0994n02.f22748f.remove(process);
        AdQualityResult adQualityResult = c0994n02.f22751i;
        if (adQualityResult != null) {
            adQualityResult.setImageLocation(result);
            e0Var = xj.e0.f54843a;
        }
        if (e0Var == null) {
            c0994n02.f22751i = new AdQualityResult(result, null, beacon, null, 8, null);
        }
        c0994n02.a("file is saved. result - " + c0994n02.f22751i);
        c0994n02.a(true);
    }

    @Override // com.inmobi.media.X9
    public final void onError(Exception exc) {
        C0994n0 c0994n0 = this.f22602a;
        Wb process = this.f22604c;
        c0994n0.getClass();
        kotlin.jvm.internal.r.g(process, "process");
        c0994n0.a(exc, "error in running process - ".concat(Wb.class.getSimpleName()));
        c0994n0.f22748f.remove(process);
        c0994n0.a(true);
    }
}
