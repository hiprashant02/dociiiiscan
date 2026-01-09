package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.ironsource.sdk.controller.v;
import com.ironsource.sdk.utils.Logger;
import java.lang.reflect.Method;
import java.security.AccessControlException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private static final String f27153b = "b";

    /* renamed from: a  reason: collision with root package name */
    private final v.r f27154a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(v.r rVar) {
        this.f27154a = rVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        v.r rVar = this.f27154a;
        if (rVar != null) {
            rVar.c(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str) {
        v.r rVar = this.f27154a;
        if (rVar != null) {
            rVar.d(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(String str, String str2) {
        if (this.f27154a == null) {
            Logger.e(f27153b, "!!! nativeAPI == null !!!");
            return;
        }
        Method declaredMethod = v.r.class.getDeclaredMethod(str, String.class);
        if (declaredMethod.isAnnotationPresent(JavascriptInterface.class)) {
            declaredMethod.invoke(this.f27154a, str2);
            return;
        }
        throw new AccessControlException("Trying to access a private function: " + str);
    }
}
