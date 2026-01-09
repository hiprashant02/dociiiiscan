package com.ironsource;

import android.os.Handler;
import android.os.Message;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
/* loaded from: classes4.dex */
class qt implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f26896a;

    /* renamed from: b  reason: collision with root package name */
    private final db f26897b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public qt(db dbVar, Handler handler) {
        this.f26897b = dbVar;
        this.f26896a = handler;
    }

    Message a() {
        return new Message();
    }

    @Override // java.lang.Runnable
    public void run() {
        int b10;
        oh ohVar = new oh(this.f26897b.b().getParent(), this.f26897b.b().getName());
        Message a10 = a();
        a10.obj = ohVar;
        String a11 = a(ohVar.getParent());
        if (a11 == null) {
            b10 = 1020;
        } else {
            eb call = a(new db(ohVar, this.f26897b.e(), this.f26897b.a(), this.f26897b.c(), this.f26897b.f(), this.f26897b.d()), a11, 3L).call();
            if (call.b() == 200) {
                b10 = d9.f23952l;
            } else {
                b10 = call.b();
            }
        }
        a10.what = b10;
        this.f26896a.sendMessage(a10);
    }

    yc a(db dbVar, String str, long j10) {
        return new yc(dbVar, str, j10);
    }

    String a(String str) {
        return IronSourceStorageUtils.makeDir(str);
    }
}
