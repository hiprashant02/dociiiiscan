package com.ironsource;

import android.util.Pair;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.tf;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public class jc implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    private static final String f24931e = "Content-Type";

    /* renamed from: f  reason: collision with root package name */
    private static final String f24932f = "application/json";

    /* renamed from: a  reason: collision with root package name */
    private tf f24933a;

    /* renamed from: b  reason: collision with root package name */
    String f24934b;

    /* renamed from: c  reason: collision with root package name */
    String f24935c;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<zb> f24936d;

    public jc(tf tfVar, String str, String str2, ArrayList<zb> arrayList) {
        this.f24933a = tfVar;
        this.f24934b = str;
        this.f24935c = str2;
        this.f24936d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        tf.a a10;
        tf.a aVar = new tf.a(this.f24936d);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("Content-Type", "application/json"));
            gq b10 = sg.b(this.f24935c, this.f24934b, arrayList);
            a10 = aVar.a(b10.a()).a(b10.f24602a);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("EventsSender failed to send events - " + e10.getLocalizedMessage());
            a10 = aVar.a(e10 instanceof ho).a(e10);
        }
        tf tfVar = this.f24933a;
        if (tfVar != null) {
            tfVar.a(a10);
        }
    }
}
