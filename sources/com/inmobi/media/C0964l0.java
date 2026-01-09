package com.inmobi.media;

import android.graphics.Bitmap;
import com.inmobi.adquality.models.AdQualityControl;
import java.io.ByteArrayOutputStream;
/* renamed from: com.inmobi.media.l0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0964l0 implements X9 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0994n0 f22649a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ T1 f22650b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f22651c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ La f22652d;

    public C0964l0(C0994n0 c0994n0, T1 t12, boolean z10, La la2) {
        this.f22649a = c0994n0;
        this.f22650b = t12;
        this.f22651c = z10;
        this.f22652d = la2;
    }

    @Override // com.inmobi.media.X9
    public final void a(Object obj) {
        String beacon;
        Bitmap bitmap = (Bitmap) obj;
        C0994n0 c0994n0 = this.f22649a;
        T1 process = this.f22650b;
        boolean z10 = this.f22651c;
        La la2 = this.f22652d;
        c0994n0.getClass();
        kotlin.jvm.internal.r.g(process, "process");
        c0994n0.a("Screen shot result received - isReporting - " + z10);
        c0994n0.f22748f.remove(process);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap != null) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (bitmap != null && la2 != null) {
            la2.f21687a.b("window.mraidview.broadcastEvent('ScreenshotSuccess')");
        }
        if (!z10) {
            AdQualityControl adQualityControl = c0994n0.f22749g;
            if (adQualityControl != null && (beacon = adQualityControl.getBeacon()) != null) {
                c0994n0.a("saving to file - beacon - ".concat(beacon));
                kotlin.jvm.internal.r.d(byteArray);
                c0994n0.a(beacon, byteArray, false);
            }
        } else {
            String str = c0994n0.f22752j;
            kotlin.jvm.internal.r.d(byteArray);
            c0994n0.a(str, byteArray, true);
        }
        c0994n0.f22754l.set(false);
    }

    @Override // com.inmobi.media.X9
    public final void onError(Exception exc) {
        C0994n0 c0994n0 = this.f22649a;
        T1 process = this.f22650b;
        c0994n0.getClass();
        kotlin.jvm.internal.r.g(process, "process");
        c0994n0.a(exc, "error in running process - ".concat(process.getClass().getSimpleName()));
        c0994n0.f22748f.remove(process);
        c0994n0.a(true);
    }
}
