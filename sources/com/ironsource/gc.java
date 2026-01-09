package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class gc {

    /* renamed from: a  reason: collision with root package name */
    static final String f24485a = "ironbeast";

    /* renamed from: b  reason: collision with root package name */
    static final String f24486b = "outcome";

    /* renamed from: c  reason: collision with root package name */
    static final int f24487c = 3;

    /* renamed from: d  reason: collision with root package name */
    static final int f24488d = 2;

    /* renamed from: e  reason: collision with root package name */
    static final int f24489e = 0;

    gc() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e a(String str, int i10) {
        if (f24485a.equals(str)) {
            return new mk(i10);
        }
        if (f24486b.equals(str)) {
            return new xo(i10);
        }
        if (i10 == 2) {
            return new mk(i10);
        }
        if (i10 == 3) {
            return new xo(i10);
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
        logger.log(ironSourceTag, "EventsFormatterFactory failed to instantiate a formatter (type: " + str + ", adUnit: " + i10 + ")", 2);
        return null;
    }
}
