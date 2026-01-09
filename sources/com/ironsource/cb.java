package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes4.dex */
public final class cb {

    /* renamed from: a  reason: collision with root package name */
    public static final cb f23827a = new cb();

    private cb() {
    }

    public final boolean a(IronSourceError ironSourceError) {
        if (ironSourceError == null) {
            return false;
        }
        int errorCode = ironSourceError.getErrorCode();
        if (errorCode != 524 && errorCode != 530) {
            return false;
        }
        return true;
    }
}
