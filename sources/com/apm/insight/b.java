package com.apm.insight;

import android.text.TextUtils;
import com.ironsource.zk;
import org.json.JSONArray;
/* compiled from: CrashCallbackWrapper.java */
/* loaded from: classes.dex */
public final class b implements ICrashCallback, IOOMCallback {

    /* renamed from: a  reason: collision with root package name */
    private IOOMCallback f8751a;

    /* renamed from: b  reason: collision with root package name */
    private ICrashCallback f8752b;

    /* renamed from: c  reason: collision with root package name */
    private String f8753c;

    public b(String str, ICrashCallback iCrashCallback) {
        this.f8753c = str;
        this.f8752b = iCrashCallback;
    }

    public final void a(CrashType crashType, Throwable th2, Thread thread, long j10, JSONArray jSONArray) {
        if (this.f8751a == null || jSONArray == null) {
            return;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (TextUtils.equals(a.a(jSONArray.optJSONObject(i10), "header", zk.f28659b), this.f8753c)) {
                this.f8751a.onCrash(crashType, th2, thread, j10);
            }
        }
    }

    @Override // com.apm.insight.ICrashCallback
    public final void onCrash(CrashType crashType, String str, Thread thread) {
    }

    @Override // com.apm.insight.IOOMCallback
    public final void onCrash(CrashType crashType, Throwable th2, Thread thread, long j10) {
    }

    public b(String str, IOOMCallback iOOMCallback) {
        this.f8753c = str;
        this.f8751a = iOOMCallback;
    }

    public final void a(CrashType crashType, String str, Thread thread, JSONArray jSONArray) {
        if (this.f8752b == null || jSONArray == null) {
            return;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (TextUtils.equals(a.a(jSONArray.optJSONObject(i10), "header", zk.f28659b), this.f8753c)) {
                this.f8752b.onCrash(crashType, str, thread);
            }
        }
    }

    public final void a(CrashType crashType, String str, String str2, String str3) {
        d a10;
        if (this.f8752b == null || (a10 = d.a(this.f8753c)) == null || !a10.a(str3, str2)) {
            return;
        }
        this.f8752b.onCrash(crashType, str, null);
    }
}
