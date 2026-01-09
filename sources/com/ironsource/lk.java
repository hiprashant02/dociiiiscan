package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.webkit.WebView;
import com.ironsource.wk;
/* loaded from: classes4.dex */
public final class lk extends WebView implements xk {

    /* renamed from: a  reason: collision with root package name */
    private wk f25196a;

    /* renamed from: b  reason: collision with root package name */
    private to f25197b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk(Context context) {
        super(context);
        kotlin.jvm.internal.r.g(context, "context");
    }

    public final void a() {
        this.f25197b = null;
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent event) {
        boolean z10;
        kotlin.jvm.internal.r.g(event, "event");
        if (i10 == 4) {
            to toVar = this.f25197b;
            if (toVar != null && toVar.onBackButtonPressed()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return super.onKeyDown(i10, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(attrs, "attrs");
    }

    public final void a(to toVar) {
        this.f25197b = toVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk(Context context, AttributeSet attrs, int i10) {
        super(context, attrs, i10);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(attrs, "attrs");
    }

    @Override // com.ironsource.xk
    public void a(String script) {
        kotlin.jvm.internal.r.g(script, "script");
        wk wkVar = this.f25196a;
        wk wkVar2 = null;
        if (wkVar == null) {
            kotlin.jvm.internal.r.x("javascriptEngine");
            wkVar = null;
        }
        if (!wkVar.a()) {
            wk wkVar3 = this.f25196a;
            if (wkVar3 == null) {
                kotlin.jvm.internal.r.x("javascriptEngine");
                wkVar3 = null;
            }
            wkVar3.a(this);
        }
        wk wkVar4 = this.f25196a;
        if (wkVar4 == null) {
            kotlin.jvm.internal.r.x("javascriptEngine");
        } else {
            wkVar2 = wkVar4;
        }
        wkVar2.a(script);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lk(Context context, wk javascriptEngine) {
        this(context);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(javascriptEngine, "javascriptEngine");
        this.f25196a = javascriptEngine;
    }

    public /* synthetic */ lk(Context context, wk wkVar, int i10, kotlin.jvm.internal.j jVar) {
        this(context, (i10 & 2) != 0 ? new wk.a(0, 1, null) : wkVar);
    }
}
