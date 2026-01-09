package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
/* loaded from: classes3.dex */
public class SnackbarContentLayout extends LinearLayout implements a {

    /* renamed from: a  reason: collision with root package name */
    private TextView f17742a;

    /* renamed from: b  reason: collision with root package name */
    private Button f17743b;

    /* renamed from: c  reason: collision with root package name */
    private final TimeInterpolator f17744c;

    /* renamed from: d  reason: collision with root package name */
    private int f17745d;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17744c = gb.a.g(context, R$attr.motionEasingEmphasizedInterpolator, ta.a.f52952b);
    }

    private static void d(View view, int i10, int i11) {
        if (g1.V(view)) {
            g1.E0(view, g1.G(view), i10, g1.F(view), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    private boolean e(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f17742a.getPaddingTop() == i11 && this.f17742a.getPaddingBottom() == i12) {
            return z10;
        }
        d(this.f17742a, i11, i12);
        return true;
    }

    @Override // com.google.android.material.snackbar.a
    public void a(int i10, int i11) {
        this.f17742a.setAlpha(0.0f);
        long j10 = i11;
        long j11 = i10;
        this.f17742a.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f17744c).setStartDelay(j11).start();
        if (this.f17743b.getVisibility() == 0) {
            this.f17743b.setAlpha(0.0f);
            this.f17743b.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f17744c).setStartDelay(j11).start();
        }
    }

    @Override // com.google.android.material.snackbar.a
    public void b(int i10, int i11) {
        this.f17742a.setAlpha(1.0f);
        long j10 = i11;
        long j11 = i10;
        this.f17742a.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f17744c).setStartDelay(j11).start();
        if (this.f17743b.getVisibility() == 0) {
            this.f17743b.setAlpha(1.0f);
            this.f17743b.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f17744c).setStartDelay(j11).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(float f10) {
        if (f10 != 1.0f) {
            this.f17743b.setTextColor(ab.a.i(ab.a.d(this, R$attr.colorSurface), this.f17743b.getCurrentTextColor(), f10));
        }
    }

    public Button getActionView() {
        return this.f17743b;
    }

    public TextView getMessageView() {
        return this.f17742a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f17742a = (TextView) findViewById(R$id.snackbar_text);
        this.f17743b = (Button) findViewById(R$id.snackbar_action);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (e(1, r0, r0 - r2) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
        if (e(0, r0, r0) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
        if (r1 == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
        super.onMeasure(r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r8, int r9) {
        /*
            r7 = this;
            super.onMeasure(r8, r9)
            int r0 = r7.getOrientation()
            r1 = 1
            if (r0 != r1) goto Lb
            return
        Lb:
            android.content.res.Resources r0 = r7.getResources()
            int r2 = com.google.android.material.R$dimen.design_snackbar_padding_vertical_2lines
            int r0 = r0.getDimensionPixelSize(r2)
            android.content.res.Resources r2 = r7.getResources()
            int r3 = com.google.android.material.R$dimen.design_snackbar_padding_vertical
            int r2 = r2.getDimensionPixelSize(r3)
            android.widget.TextView r3 = r7.f17742a
            android.text.Layout r3 = r3.getLayout()
            r4 = 0
            if (r3 == 0) goto L30
            int r3 = r3.getLineCount()
            if (r3 <= r1) goto L30
            r3 = r1
            goto L31
        L30:
            r3 = r4
        L31:
            if (r3 == 0) goto L4a
            int r5 = r7.f17745d
            if (r5 <= 0) goto L4a
            android.widget.Button r5 = r7.f17743b
            int r5 = r5.getMeasuredWidth()
            int r6 = r7.f17745d
            if (r5 <= r6) goto L4a
            int r2 = r0 - r2
            boolean r0 = r7.e(r1, r0, r2)
            if (r0 == 0) goto L55
            goto L56
        L4a:
            if (r3 == 0) goto L4d
            goto L4e
        L4d:
            r0 = r2
        L4e:
            boolean r0 = r7.e(r4, r0, r0)
            if (r0 == 0) goto L55
            goto L56
        L55:
            r1 = r4
        L56:
            if (r1 == 0) goto L5b
            super.onMeasure(r8, r9)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarContentLayout.onMeasure(int, int):void");
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f17745d = i10;
    }
}
