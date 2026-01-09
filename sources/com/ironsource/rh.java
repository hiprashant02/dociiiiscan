package com.ironsource;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.sdk.utils.Logger;
/* loaded from: classes4.dex */
public final class rh extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f26939a;

    /* renamed from: b  reason: collision with root package name */
    private a f26940b;

    /* loaded from: classes4.dex */
    public interface a {
        void a(uv uvVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh(Context context) {
        super(context);
        kotlin.jvm.internal.r.g(context, "context");
        this.f26939a = "ISNNativeAdContainer";
    }

    private final uv a() {
        boolean z10;
        boolean z11 = true;
        if (getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (getWindowVisibility() != 0) {
            z11 = false;
        }
        return new uv(z10, z11, isShown());
    }

    public final a getListener$mediationsdk_release() {
        return this.f26940b;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int i10) {
        kotlin.jvm.internal.r.g(changedView, "changedView");
        String str = this.f26939a;
        Logger.i(str, "onVisibilityChanged: " + i10);
        a aVar = this.f26940b;
        if (aVar != null) {
            aVar.a(a());
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        String str = this.f26939a;
        Logger.i(str, "onWindowVisibilityChanged: " + i10);
        a aVar = this.f26940b;
        if (aVar != null) {
            aVar.a(a());
        }
    }

    public final void setListener$mediationsdk_release(a aVar) {
        this.f26940b = aVar;
    }
}
