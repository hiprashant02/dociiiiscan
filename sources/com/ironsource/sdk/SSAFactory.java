package com.ironsource.sdk;

import android.app.Activity;
import android.content.Context;
import com.ironsource.hr;
import com.ironsource.wj;
@Deprecated
/* loaded from: classes4.dex */
public class SSAFactory {
    public static hr getPublisherInstance(Activity activity) {
        return wj.b((Context) activity);
    }

    public static hr getPublisherTestInstance(Activity activity, int i10) {
        return wj.a(activity, i10);
    }
}
