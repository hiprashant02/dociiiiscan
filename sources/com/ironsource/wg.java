package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.b9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class wg extends FrameLayout implements wh {

    /* renamed from: b  reason: collision with root package name */
    private static final String f28247b = "IronSourceAdContainer";

    /* renamed from: a  reason: collision with root package name */
    private bh f28248a;

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28249a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f28250b;

        a(String str, String str2) {
            this.f28249a = str;
            this.f28250b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            wg wgVar = wg.this;
            wgVar.removeView(wgVar.f28248a.getPresentingView());
            wg.this.f28248a.a(this.f28249a, this.f28250b);
            wg.this.f28248a = null;
        }
    }

    public wg(Context context) {
        super(context);
    }

    private void b() {
        JSONObject jSONObject;
        try {
            jSONObject = this.f28248a.c().a().getJSONObject(vg.f28091p).getJSONObject(vg.f28094s);
        } catch (Exception e10) {
            o9.d().a(e10);
            jSONObject = new JSONObject();
        }
        jSONObject.put("adViewId", this.f28248a.b());
        this.f28248a.c().a(b9.g.S, jSONObject);
    }

    @Override // com.ironsource.wh
    public void c(JSONObject jSONObject, String str, String str2) {
        this.f28248a.c(jSONObject, str, str2);
    }

    @Override // com.ironsource.wh
    public WebView getPresentingView() {
        return this.f28248a.getPresentingView();
    }

    public ug getSize() {
        bh bhVar = this.f28248a;
        if (bhVar != null) {
            return bhVar.d();
        }
        return new ug();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        Logger.i(f28247b, "onVisibilityChanged: " + i10);
        bh bhVar = this.f28248a;
        if (bhVar == null) {
            return;
        }
        try {
            bhVar.c().a(vg.f28086k, i10, isShown());
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        Logger.i(f28247b, "onWindowVisibilityChanged: " + i10);
        bh bhVar = this.f28248a;
        if (bhVar == null) {
            return;
        }
        try {
            bhVar.c().a(vg.f28087l, i10, isShown());
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public wg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.ironsource.wh
    public void b(JSONObject jSONObject, String str, String str2) {
        this.f28248a.b(jSONObject, str, str2);
    }

    public wg(bh bhVar, Context context) {
        super(context);
        setLayoutParams(new FrameLayout.LayoutParams(bhVar.d().c(), bhVar.d().a()));
        this.f28248a = bhVar;
        addView(bhVar.getPresentingView());
    }

    public void a() {
        bh bhVar = this.f28248a;
        if (bhVar == null || bhVar.c() == null) {
            throw new Exception("mAdPresenter or mAdPresenter.getAdViewLogic() are null");
        }
        b();
    }

    @Override // com.ironsource.wh
    public synchronized void a(String str, String str2) {
        bh bhVar = this.f28248a;
        if (bhVar != null && bhVar.c() != null && this.f28248a.getPresentingView() != null) {
            this.f28248a.c().e();
            ig.f24794a.d(new a(str, str2));
        }
    }

    @Override // com.ironsource.wh
    public void a(String str, String str2, String str3) {
        bh bhVar = this.f28248a;
        if (bhVar == null) {
            return;
        }
        bhVar.a(str, str2, str3);
    }

    @Override // com.ironsource.wh
    public void a(JSONObject jSONObject, String str, String str2) {
        this.f28248a.a(jSONObject, str, str2);
    }
}
