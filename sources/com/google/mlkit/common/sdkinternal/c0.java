package com.google.mlkit.common.sdkinternal;

import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c0 implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ c0 f20170a = new c0();

    private /* synthetic */ c0() {
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }
}
