package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import java.util.Date;
/* loaded from: classes4.dex */
public class zl implements SegmentListener {

    /* renamed from: a */
    private SegmentListener f28663a;

    /* renamed from: b */
    private final b f28664b;

    /* renamed from: c */
    protected long f28665c;

    /* loaded from: classes4.dex */
    public class b extends Thread {

        /* renamed from: a */
        private Handler f28666a;

        private b() {
            zl.this = r1;
        }

        public Handler a() {
            return this.f28666a;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f28666a = new Handler();
            Looper.loop();
        }
    }

    public zl() {
        b bVar = new b();
        this.f28664b = bVar;
        bVar.start();
        this.f28665c = new Date().getTime();
    }

    @Override // com.ironsource.mediationsdk.sdk.SegmentListener
    public void onSegmentReceived(String str) {
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.CALLBACK;
        logger.log(ironSourceTag, "onSegmentReceived(" + str + ")", 1);
        if (a((Object) this.f28663a)) {
            a((Runnable) new y20(this, str));
        }
    }

    public void a(SegmentListener segmentListener) {
        this.f28663a = segmentListener;
    }

    protected void a(Runnable runnable) {
        Handler a10;
        b bVar = this.f28664b;
        if (bVar == null || (a10 = bVar.a()) == null) {
            return;
        }
        a10.post(runnable);
    }

    public /* synthetic */ void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f28663a.onSegmentReceived(str);
    }

    protected boolean a(Object obj) {
        return (obj == null || this.f28664b == null) ? false : true;
    }
}
