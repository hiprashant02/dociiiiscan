package com.cv.lufick.common.helper;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import at.grabner.circleprogress.CircleProgressView;
import at.grabner.circleprogress.TextMode;
import com.cv.docscanner.R;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: ProgressHelper.java */
/* loaded from: classes2.dex */
public class k3 implements l3 {

    /* renamed from: a  reason: collision with root package name */
    Activity f13492a;

    /* renamed from: d  reason: collision with root package name */
    androidx.appcompat.app.c f13495d;

    /* renamed from: e  reason: collision with root package name */
    TextView f13496e;

    /* renamed from: f  reason: collision with root package name */
    TextView f13497f;

    /* renamed from: g  reason: collision with root package name */
    CircleProgressView f13498g;

    /* renamed from: c  reason: collision with root package name */
    public boolean f13494c = false;

    /* renamed from: i  reason: collision with root package name */
    public int f13500i = 0;

    /* renamed from: j  reason: collision with root package name */
    public int f13501j = 1;

    /* renamed from: k  reason: collision with root package name */
    private String f13502k = "";

    /* renamed from: l  reason: collision with root package name */
    private AtomicBoolean f13503l = new AtomicBoolean(false);

    /* renamed from: m  reason: collision with root package name */
    public boolean f13504m = false;

    /* renamed from: b  reason: collision with root package name */
    public boolean f13493b = false;

    /* renamed from: h  reason: collision with root package name */
    public boolean f13499h = false;

    public k3(Activity activity) {
        this.f13492a = activity;
    }

    public static void g(CircleProgressView circleProgressView) {
        try {
            circleProgressView.setOuterContourSize(0.0f);
            circleProgressView.setInnerContourSize(0.0f);
            circleProgressView.setBarStrokeCap(Paint.Cap.ROUND);
            circleProgressView.setBarColor(com.lufick.globalappsmodule.theme.b.f(), q3.b(R.color.red_500));
            circleProgressView.setSpinBarColor(com.lufick.globalappsmodule.theme.b.f());
            circleProgressView.setShowTextWhileSpinning(false);
            circleProgressView.setText("");
            circleProgressView.setTextMode(TextMode.TEXT);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(DialogInterface dialogInterface, int i10) {
        this.f13494c = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x004e -> B:29:0x0051). Please submit an issue!!! */
    /* renamed from: l */
    public void h(String str, boolean z10) {
        TextView textView;
        try {
            CircleProgressView circleProgressView = this.f13498g;
            if (circleProgressView != null) {
                if (z10) {
                    circleProgressView.t(this.f13500i, 300L);
                    this.f13498g.setMaxValue(this.f13501j);
                    r2.j("ProgressHelper: progress| value:" + this.f13500i + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + this.f13501j + "|text" + str, 3);
                } else {
                    circleProgressView.F();
                    r2.j("ProgressHelper: set mode to spin", 3);
                }
            }
        } catch (Exception e10) {
            Log.e("ProgressHelper", "Error:", e10);
        }
        try {
            if (!TextUtils.isEmpty(str) && (textView = this.f13496e) != null) {
                textView.setText(str);
            } else {
                TextView textView2 = this.f13496e;
                if (textView2 != null) {
                    textView2.setText(R.string.please_wait_progress);
                }
            }
            if (this.f13499h && !TextUtils.isEmpty(this.f13502k)) {
                TextView textView3 = this.f13497f;
                textView3.setText(Math.min(this.f13500i, this.f13501j) + "/" + this.f13501j + this.f13502k);
            }
        } catch (Exception e11) {
            Log.e("ProgressHelper", "Error:", e11);
        }
    }

    @Override // com.cv.lufick.common.helper.l3
    public void a(int i10) {
        if (this.f13504m) {
            return;
        }
        this.f13501j = i10;
    }

    @Override // com.cv.lufick.common.helper.l3
    public void b(int i10, final String str, final boolean z10) {
        if (this.f13504m || e0.N(this.f13492a)) {
            return;
        }
        try {
            f(i10);
            this.f13492a.runOnUiThread(new Runnable() { // from class: com.cv.lufick.common.helper.j3
                @Override // java.lang.Runnable
                public final void run() {
                    k3.this.h(str, z10);
                }
            });
        } catch (Exception e10) {
            Log.e("ProgressHelper", "Error:", e10);
        }
    }

    public void e() {
        this.f13503l.set(true);
        try {
            w4.F(this.f13492a);
            androidx.appcompat.app.c cVar = this.f13495d;
            if (cVar != null) {
                cVar.dismiss();
            }
        } catch (Exception unused) {
        }
    }

    public synchronized void f(int i10) {
        this.f13500i += i10;
    }

    public k3 j() {
        try {
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (this.f13503l.get()) {
            return this;
        }
        if (e0.N(this.f13492a)) {
            return this;
        }
        View inflate = this.f13492a.getLayoutInflater().inflate(R.layout.progress_loading_layout, (ViewGroup) null);
        this.f13496e = (TextView) inflate.findViewById(R.id.progress_text);
        this.f13497f = (TextView) inflate.findViewById(R.id.warning_progress_text);
        CircleProgressView circleProgressView = (CircleProgressView) inflate.findViewById(R.id.progress_view_ring);
        this.f13498g = circleProgressView;
        g(circleProgressView);
        this.f13498g.F();
        if (this.f13499h) {
            this.f13497f.setVisibility(0);
            this.f13497f.setText(q3.e(R.string.please_do_not_minimize_or_close_the_app_while_processing));
            this.f13502k = " | " + q3.e(R.string.please_do_not_minimize_or_close_the_app_while_processing);
            w4.G(this.f13492a);
        } else {
            this.f13497f.setVisibility(8);
        }
        bb.b d10 = new bb.b(this.f13492a).v(inflate).d(false);
        if (this.f13493b) {
            d10.q(q3.e(R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.cv.lufick.common.helper.i3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    k3.this.i(dialogInterface, i10);
                }
            });
        }
        this.f13495d = d10.w();
        return this;
    }

    public void k(String str, boolean z10) {
        b(0, str, z10);
    }
}
