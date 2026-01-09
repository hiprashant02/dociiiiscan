package com.ironsource;

import android.app.Activity;
import android.content.Context;
import com.ironsource.fh;
import com.ironsource.mediationsdk.logger.IronLog;
/* loaded from: classes4.dex */
public class u5 {

    /* renamed from: a  reason: collision with root package name */
    public static u5 f27911a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f27912a;

        static {
            int[] iArr = new int[fh.a.values().length];
            f27912a = iArr;
            try {
                iArr[fh.a.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27912a[fh.a.Device.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27912a[fh.a.Controller.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static u5 a() {
        u5 u5Var = f27911a;
        return u5Var == null ? new u5() : u5Var;
    }

    public boolean a(Activity activity) {
        if (a.f27912a[jk.e().b().ordinal()] != 3) {
            return false;
        }
        try {
            com.ironsource.sdk.controller.v vVar = (com.ironsource.sdk.controller.v) wj.b((Context) activity).a().j();
            if (vVar != null) {
                vVar.k("back");
                return true;
            }
            return true;
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return false;
        }
    }
}
