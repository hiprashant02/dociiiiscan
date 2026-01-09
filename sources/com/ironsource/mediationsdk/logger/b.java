package com.ironsource.mediationsdk.logger;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
/* loaded from: classes4.dex */
public class b extends IronSourceLogger {

    /* renamed from: e  reason: collision with root package name */
    private static final String f25767e = "publisher";

    /* renamed from: c  reason: collision with root package name */
    private LogListener f25768c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f25769d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f25770a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceLogger.IronSourceTag f25771b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f25772c;

        a(String str, IronSourceLogger.IronSourceTag ironSourceTag, int i10) {
            this.f25770a = str;
            this.f25771b = ironSourceTag;
            this.f25772c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f25768c != null && this.f25770a != null) {
                b.this.f25768c.onLog(this.f25771b, this.f25770a, this.f25772c);
            }
        }
    }

    private b() {
        super("publisher");
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i10) {
        a aVar = new a(str, ironSourceTag, i10);
        if (this.f25769d) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(aVar);
        } else {
            IronSourceThreadManager.INSTANCE.postPublisherCallback(aVar);
        }
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th2) {
        if (th2 != null) {
            log(ironSourceTag, th2.getMessage(), 3);
        }
    }

    public b(LogListener logListener, int i10) {
        super("publisher", i10);
        this.f25768c = logListener;
        this.f25769d = false;
    }

    public void a(LogListener logListener) {
        this.f25768c = logListener;
    }

    public void a(boolean z10) {
        this.f25769d = z10;
    }
}
