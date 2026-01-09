package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.view.a0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FlexboxHelper.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.android.flexbox.a f16654a;

    /* renamed from: b  reason: collision with root package name */
    private boolean[] f16655b;

    /* renamed from: c  reason: collision with root package name */
    int[] f16656c;

    /* renamed from: d  reason: collision with root package name */
    long[] f16657d;

    /* renamed from: e  reason: collision with root package name */
    private long[] f16658e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FlexboxHelper.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        List<c> f16659a;

        /* renamed from: b  reason: collision with root package name */
        int f16660b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            this.f16659a = null;
            this.f16660b = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(com.google.android.flexbox.a aVar) {
        this.f16654a = aVar;
    }

    private int A(boolean z10) {
        if (z10) {
            return this.f16654a.getPaddingBottom();
        }
        return this.f16654a.getPaddingEnd();
    }

    private int B(boolean z10) {
        if (z10) {
            return this.f16654a.getPaddingEnd();
        }
        return this.f16654a.getPaddingBottom();
    }

    private int C(boolean z10) {
        if (z10) {
            return this.f16654a.getPaddingTop();
        }
        return this.f16654a.getPaddingStart();
    }

    private int D(boolean z10) {
        if (z10) {
            return this.f16654a.getPaddingStart();
        }
        return this.f16654a.getPaddingTop();
    }

    private int E(View view, boolean z10) {
        if (z10) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int F(View view, boolean z10) {
        if (z10) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private boolean G(int i10, int i11, c cVar) {
        if (i10 == i11 - 1 && cVar.c() != 0) {
            return true;
        }
        return false;
    }

    private boolean H(View view, int i10, int i11, int i12, int i13, b bVar, int i14, int i15, int i16) {
        if (this.f16654a.getFlexWrap() == 0) {
            return false;
        }
        if (bVar.a0()) {
            return true;
        }
        if (i10 == 0) {
            return false;
        }
        int maxLine = this.f16654a.getMaxLine();
        if (maxLine != -1 && maxLine <= i16 + 1) {
            return false;
        }
        int k10 = this.f16654a.k(view, i14, i15);
        if (k10 > 0) {
            i13 += k10;
        }
        if (i11 >= i12 + i13) {
            return false;
        }
        return true;
    }

    private void L(int i10, int i11, c cVar, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int i16;
        int i17 = cVar.f16640e;
        float f10 = cVar.f16646k;
        float f11 = 0.0f;
        if (f10 > 0.0f && i12 <= i17) {
            float f12 = (i17 - i12) / f10;
            cVar.f16640e = i13 + cVar.f16641f;
            if (!z10) {
                cVar.f16642g = Integer.MIN_VALUE;
            }
            int i18 = 0;
            boolean z11 = false;
            int i19 = 0;
            float f13 = 0.0f;
            while (i18 < cVar.f16643h) {
                int i20 = cVar.f16650o + i18;
                View i21 = this.f16654a.i(i20);
                if (i21 != null && i21.getVisibility() != 8) {
                    b bVar = (b) i21.getLayoutParams();
                    int flexDirection = this.f16654a.getFlexDirection();
                    if (flexDirection != 0 && flexDirection != 1) {
                        int measuredHeight = i21.getMeasuredHeight();
                        long[] jArr = this.f16658e;
                        if (jArr != null) {
                            measuredHeight = q(jArr[i20]);
                        }
                        int measuredWidth = i21.getMeasuredWidth();
                        long[] jArr2 = this.f16658e;
                        if (jArr2 != null) {
                            measuredWidth = r(jArr2[i20]);
                        }
                        if (!this.f16655b[i20] && bVar.s() > f11) {
                            float s10 = measuredHeight - (bVar.s() * f12);
                            if (i18 == cVar.f16643h - 1) {
                                s10 += f13;
                                f13 = f11;
                            }
                            int round = Math.round(s10);
                            if (round < bVar.f1()) {
                                round = bVar.f1();
                                this.f16655b[i20] = true;
                                cVar.f16646k -= bVar.s();
                                i14 = i17;
                                i15 = i18;
                                z11 = true;
                            } else {
                                f13 += s10 - round;
                                i14 = i17;
                                i15 = i18;
                                double d10 = f13;
                                if (d10 > 1.0d) {
                                    round++;
                                    f13 -= 1.0f;
                                } else if (d10 < -1.0d) {
                                    round--;
                                    f13 += 1.0f;
                                }
                            }
                            int t10 = t(i10, bVar, cVar.f16648m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                            i21.measure(t10, makeMeasureSpec);
                            measuredWidth = i21.getMeasuredWidth();
                            int measuredHeight2 = i21.getMeasuredHeight();
                            Q(i20, t10, makeMeasureSpec, i21);
                            this.f16654a.j(i20, i21);
                            measuredHeight = measuredHeight2;
                        } else {
                            i14 = i17;
                            i15 = i18;
                        }
                        i16 = Math.max(i19, measuredWidth + bVar.G0() + bVar.b1() + this.f16654a.g(i21));
                        cVar.f16640e += measuredHeight + bVar.w() + bVar.C0();
                    } else {
                        i14 = i17;
                        int i22 = i18;
                        int measuredWidth2 = i21.getMeasuredWidth();
                        long[] jArr3 = this.f16658e;
                        if (jArr3 != null) {
                            measuredWidth2 = r(jArr3[i20]);
                        }
                        int measuredHeight3 = i21.getMeasuredHeight();
                        long[] jArr4 = this.f16658e;
                        if (jArr4 != null) {
                            measuredHeight3 = q(jArr4[i20]);
                        }
                        if (!this.f16655b[i20] && bVar.s() > 0.0f) {
                            float s11 = measuredWidth2 - (bVar.s() * f12);
                            i15 = i22;
                            if (i15 == cVar.f16643h - 1) {
                                s11 += f13;
                                f13 = 0.0f;
                            }
                            int round2 = Math.round(s11);
                            if (round2 < bVar.u()) {
                                round2 = bVar.u();
                                this.f16655b[i20] = true;
                                cVar.f16646k -= bVar.s();
                                z11 = true;
                            } else {
                                f13 += s11 - round2;
                                double d11 = f13;
                                if (d11 > 1.0d) {
                                    round2++;
                                    f13 -= 1.0f;
                                } else if (d11 < -1.0d) {
                                    round2--;
                                    f13 += 1.0f;
                                }
                            }
                            int s12 = s(i11, bVar, cVar.f16648m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            i21.measure(makeMeasureSpec2, s12);
                            int measuredWidth3 = i21.getMeasuredWidth();
                            int measuredHeight4 = i21.getMeasuredHeight();
                            Q(i20, makeMeasureSpec2, s12, i21);
                            this.f16654a.j(i20, i21);
                            measuredWidth2 = measuredWidth3;
                            measuredHeight3 = measuredHeight4;
                        } else {
                            i15 = i22;
                        }
                        int max = Math.max(i19, measuredHeight3 + bVar.w() + bVar.C0() + this.f16654a.g(i21));
                        cVar.f16640e += measuredWidth2 + bVar.G0() + bVar.b1();
                        i16 = max;
                    }
                    cVar.f16642g = Math.max(cVar.f16642g, i16);
                    i19 = i16;
                } else {
                    i14 = i17;
                    i15 = i18;
                }
                i18 = i15 + 1;
                i17 = i14;
                f11 = 0.0f;
            }
            int i23 = i17;
            if (z11 && i23 != cVar.f16640e) {
                L(i10, i11, cVar, i12, i13, true);
            }
        }
    }

    private void M(View view, int i10, int i11) {
        int measuredHeight;
        b bVar = (b) view.getLayoutParams();
        int min = Math.min(Math.max(((i10 - bVar.G0()) - bVar.b1()) - this.f16654a.g(view), bVar.u()), bVar.i0());
        long[] jArr = this.f16658e;
        if (jArr != null) {
            measuredHeight = q(jArr[i11]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        Q(i11, makeMeasureSpec2, makeMeasureSpec, view);
        this.f16654a.j(i11, view);
    }

    private void N(View view, int i10, int i11) {
        int measuredWidth;
        b bVar = (b) view.getLayoutParams();
        int min = Math.min(Math.max(((i10 - bVar.w()) - bVar.C0()) - this.f16654a.g(view), bVar.f1()), bVar.k1());
        long[] jArr = this.f16658e;
        if (jArr != null) {
            measuredWidth = r(jArr[i11]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        Q(i11, makeMeasureSpec, makeMeasureSpec2, view);
        this.f16654a.j(i11, view);
    }

    private void Q(int i10, int i11, int i12, View view) {
        long[] jArr = this.f16657d;
        if (jArr != null) {
            jArr[i10] = K(i11, i12);
        }
        long[] jArr2 = this.f16658e;
        if (jArr2 != null) {
            jArr2[i10] = K(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private void a(List<c> list, c cVar, int i10, int i11) {
        cVar.f16648m = i11;
        this.f16654a.h(cVar);
        cVar.f16651p = i10;
        list.add(cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void g(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.b r0 = (com.google.android.flexbox.b) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.u()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.u()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.i0()
            if (r1 <= r3) goto L26
            int r1 = r0.i0()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.f1()
            if (r2 >= r5) goto L32
            int r2 = r0.f1()
            goto L3e
        L32:
            int r5 = r0.k1()
            if (r2 <= r5) goto L3d
            int r2 = r0.k1()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.Q(r8, r1, r0, r7)
            com.google.android.flexbox.a r0 = r6.f16654a
            r0.j(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.d.g(android.view.View, int):void");
    }

    private void k(int i10) {
        boolean[] zArr = this.f16655b;
        if (zArr == null) {
            this.f16655b = new boolean[Math.max(i10, 10)];
        } else if (zArr.length < i10) {
            this.f16655b = new boolean[Math.max(zArr.length * 2, i10)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    private void o(CompoundButton compoundButton) {
        int minimumWidth;
        b bVar = (b) compoundButton.getLayoutParams();
        int u10 = bVar.u();
        int f12 = bVar.f1();
        Drawable a10 = androidx.core.widget.c.a(compoundButton);
        int i10 = 0;
        if (a10 == null) {
            minimumWidth = 0;
        } else {
            minimumWidth = a10.getMinimumWidth();
        }
        if (a10 != null) {
            i10 = a10.getMinimumHeight();
        }
        if (u10 == -1) {
            u10 = minimumWidth;
        }
        bVar.B0(u10);
        if (f12 == -1) {
            f12 = i10;
        }
        bVar.x(f12);
    }

    private void p(int i10, int i11, c cVar, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int i16;
        double d10;
        int i17;
        double d11;
        float f10 = cVar.f16645j;
        float f11 = 0.0f;
        if (f10 > 0.0f && i12 >= (i14 = cVar.f16640e)) {
            float f12 = (i12 - i14) / f10;
            cVar.f16640e = i13 + cVar.f16641f;
            if (!z10) {
                cVar.f16642g = Integer.MIN_VALUE;
            }
            int i18 = 0;
            boolean z11 = false;
            int i19 = 0;
            float f13 = 0.0f;
            while (i18 < cVar.f16643h) {
                int i20 = cVar.f16650o + i18;
                View i21 = this.f16654a.i(i20);
                if (i21 != null && i21.getVisibility() != 8) {
                    b bVar = (b) i21.getLayoutParams();
                    int flexDirection = this.f16654a.getFlexDirection();
                    if (flexDirection != 0 && flexDirection != 1) {
                        int measuredHeight = i21.getMeasuredHeight();
                        long[] jArr = this.f16658e;
                        if (jArr != null) {
                            measuredHeight = q(jArr[i20]);
                        }
                        int measuredWidth = i21.getMeasuredWidth();
                        long[] jArr2 = this.f16658e;
                        if (jArr2 != null) {
                            measuredWidth = r(jArr2[i20]);
                        }
                        if (!this.f16655b[i20] && bVar.y() > f11) {
                            float y10 = measuredHeight + (bVar.y() * f12);
                            if (i18 == cVar.f16643h - 1) {
                                y10 += f13;
                                f13 = f11;
                            }
                            int round = Math.round(y10);
                            if (round > bVar.k1()) {
                                round = bVar.k1();
                                this.f16655b[i20] = true;
                                cVar.f16645j -= bVar.y();
                                i17 = i14;
                                z11 = true;
                            } else {
                                f13 += y10 - round;
                                i17 = i14;
                                double d12 = f13;
                                if (d12 > 1.0d) {
                                    round++;
                                    d11 = d12 - 1.0d;
                                } else if (d12 < -1.0d) {
                                    round--;
                                    d11 = d12 + 1.0d;
                                }
                                f13 = (float) d11;
                            }
                            int t10 = t(i10, bVar, cVar.f16648m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                            i21.measure(t10, makeMeasureSpec);
                            measuredWidth = i21.getMeasuredWidth();
                            int measuredHeight2 = i21.getMeasuredHeight();
                            Q(i20, t10, makeMeasureSpec, i21);
                            this.f16654a.j(i20, i21);
                            measuredHeight = measuredHeight2;
                        } else {
                            i17 = i14;
                        }
                        i16 = Math.max(i19, measuredWidth + bVar.G0() + bVar.b1() + this.f16654a.g(i21));
                        cVar.f16640e += measuredHeight + bVar.w() + bVar.C0();
                        i15 = i17;
                    } else {
                        int i22 = i14;
                        int measuredWidth2 = i21.getMeasuredWidth();
                        long[] jArr3 = this.f16658e;
                        if (jArr3 != null) {
                            measuredWidth2 = r(jArr3[i20]);
                        }
                        int measuredHeight3 = i21.getMeasuredHeight();
                        long[] jArr4 = this.f16658e;
                        i15 = i22;
                        if (jArr4 != null) {
                            measuredHeight3 = q(jArr4[i20]);
                        }
                        if (!this.f16655b[i20] && bVar.y() > 0.0f) {
                            float y11 = measuredWidth2 + (bVar.y() * f12);
                            if (i18 == cVar.f16643h - 1) {
                                y11 += f13;
                                f13 = 0.0f;
                            }
                            int round2 = Math.round(y11);
                            if (round2 > bVar.i0()) {
                                round2 = bVar.i0();
                                this.f16655b[i20] = true;
                                cVar.f16645j -= bVar.y();
                                z11 = true;
                            } else {
                                f13 += y11 - round2;
                                double d13 = f13;
                                if (d13 > 1.0d) {
                                    round2++;
                                    d10 = d13 - 1.0d;
                                } else if (d13 < -1.0d) {
                                    round2--;
                                    d10 = d13 + 1.0d;
                                }
                                f13 = (float) d10;
                            }
                            int s10 = s(i11, bVar, cVar.f16648m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            i21.measure(makeMeasureSpec2, s10);
                            int measuredWidth3 = i21.getMeasuredWidth();
                            int measuredHeight4 = i21.getMeasuredHeight();
                            Q(i20, makeMeasureSpec2, s10, i21);
                            this.f16654a.j(i20, i21);
                            measuredWidth2 = measuredWidth3;
                            measuredHeight3 = measuredHeight4;
                        }
                        int max = Math.max(i19, measuredHeight3 + bVar.w() + bVar.C0() + this.f16654a.g(i21));
                        cVar.f16640e += measuredWidth2 + bVar.G0() + bVar.b1();
                        i16 = max;
                    }
                    cVar.f16642g = Math.max(cVar.f16642g, i16);
                    i19 = i16;
                } else {
                    i15 = i14;
                }
                i18++;
                i14 = i15;
                f11 = 0.0f;
            }
            int i23 = i14;
            if (z11 && i23 != cVar.f16640e) {
                p(i10, i11, cVar, i12, i13, true);
            }
        }
    }

    private int s(int i10, b bVar, int i11) {
        com.google.android.flexbox.a aVar = this.f16654a;
        int f10 = aVar.f(i10, aVar.getPaddingTop() + this.f16654a.getPaddingBottom() + bVar.w() + bVar.C0() + i11, bVar.getHeight());
        int size = View.MeasureSpec.getSize(f10);
        if (size > bVar.k1()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.k1(), View.MeasureSpec.getMode(f10));
        }
        if (size < bVar.f1()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.f1(), View.MeasureSpec.getMode(f10));
        }
        return f10;
    }

    private int t(int i10, b bVar, int i11) {
        com.google.android.flexbox.a aVar = this.f16654a;
        int d10 = aVar.d(i10, aVar.getPaddingLeft() + this.f16654a.getPaddingRight() + bVar.G0() + bVar.b1() + i11, bVar.getWidth());
        int size = View.MeasureSpec.getSize(d10);
        if (size > bVar.i0()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.i0(), View.MeasureSpec.getMode(d10));
        }
        if (size < bVar.u()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.u(), View.MeasureSpec.getMode(d10));
        }
        return d10;
    }

    private int u(b bVar, boolean z10) {
        if (z10) {
            return bVar.C0();
        }
        return bVar.b1();
    }

    private int v(b bVar, boolean z10) {
        if (z10) {
            return bVar.b1();
        }
        return bVar.C0();
    }

    private int w(b bVar, boolean z10) {
        if (z10) {
            return bVar.w();
        }
        return bVar.G0();
    }

    private int x(b bVar, boolean z10) {
        if (z10) {
            return bVar.G0();
        }
        return bVar.w();
    }

    private int y(b bVar, boolean z10) {
        if (z10) {
            return bVar.getHeight();
        }
        return bVar.getWidth();
    }

    private int z(b bVar, boolean z10) {
        if (z10) {
            return bVar.getWidth();
        }
        return bVar.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I(View view, c cVar, int i10, int i11, int i12, int i13) {
        b bVar = (b) view.getLayoutParams();
        int alignItems = this.f16654a.getAlignItems();
        if (bVar.r() != -1) {
            alignItems = bVar.r();
        }
        int i14 = cVar.f16642g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3) {
                        if (alignItems != 4) {
                            return;
                        }
                    } else if (this.f16654a.getFlexWrap() != 2) {
                        int max = Math.max(cVar.f16647l - view.getBaseline(), bVar.w());
                        view.layout(i10, i11 + max, i12, i13 + max);
                        return;
                    } else {
                        int max2 = Math.max((cVar.f16647l - view.getMeasuredHeight()) + view.getBaseline(), bVar.C0());
                        view.layout(i10, i11 - max2, i12, i13 - max2);
                        return;
                    }
                } else {
                    int measuredHeight = (((i14 - view.getMeasuredHeight()) + bVar.w()) - bVar.C0()) / 2;
                    if (this.f16654a.getFlexWrap() != 2) {
                        int i15 = i11 + measuredHeight;
                        view.layout(i10, i15, i12, view.getMeasuredHeight() + i15);
                        return;
                    }
                    int i16 = i11 - measuredHeight;
                    view.layout(i10, i16, i12, view.getMeasuredHeight() + i16);
                    return;
                }
            } else if (this.f16654a.getFlexWrap() != 2) {
                int i17 = i11 + i14;
                view.layout(i10, (i17 - view.getMeasuredHeight()) - bVar.C0(), i12, i17 - bVar.C0());
                return;
            } else {
                view.layout(i10, (i11 - i14) + view.getMeasuredHeight() + bVar.w(), i12, (i13 - i14) + view.getMeasuredHeight() + bVar.w());
                return;
            }
        }
        if (this.f16654a.getFlexWrap() != 2) {
            view.layout(i10, i11 + bVar.w(), i12, i13 + bVar.w());
        } else {
            view.layout(i10, i11 - bVar.C0(), i12, i13 - bVar.C0());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(View view, c cVar, boolean z10, int i10, int i11, int i12, int i13) {
        b bVar = (b) view.getLayoutParams();
        int alignItems = this.f16654a.getAlignItems();
        if (bVar.r() != -1) {
            alignItems = bVar.r();
        }
        int i14 = cVar.f16642g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3 && alignItems != 4) {
                        return;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int measuredWidth = (((i14 - view.getMeasuredWidth()) + a0.b(marginLayoutParams)) - a0.a(marginLayoutParams)) / 2;
                    if (!z10) {
                        view.layout(i10 + measuredWidth, i11, i12 + measuredWidth, i13);
                        return;
                    } else {
                        view.layout(i10 - measuredWidth, i11, i12 - measuredWidth, i13);
                        return;
                    }
                }
            } else if (!z10) {
                view.layout(((i10 + i14) - view.getMeasuredWidth()) - bVar.b1(), i11, ((i12 + i14) - view.getMeasuredWidth()) - bVar.b1(), i13);
                return;
            } else {
                view.layout((i10 - i14) + view.getMeasuredWidth() + bVar.G0(), i11, (i12 - i14) + view.getMeasuredWidth() + bVar.G0(), i13);
                return;
            }
        }
        if (!z10) {
            view.layout(i10 + bVar.G0(), i11, i12 + bVar.G0(), i13);
        } else {
            view.layout(i10 - bVar.b1(), i11, i12 - bVar.b1(), i13);
        }
    }

    long K(int i10, int i11) {
        return (i10 & 4294967295L) | (i11 << 32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O() {
        P(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void P(int i10) {
        int i11;
        View i12;
        if (i10 >= this.f16654a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f16654a.getFlexDirection();
        if (this.f16654a.getAlignItems() == 4) {
            int[] iArr = this.f16656c;
            if (iArr != null) {
                i11 = iArr[i10];
            } else {
                i11 = 0;
            }
            List<c> flexLinesInternal = this.f16654a.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            while (i11 < size) {
                c cVar = flexLinesInternal.get(i11);
                int i13 = cVar.f16643h;
                for (int i14 = 0; i14 < i13; i14++) {
                    int i15 = cVar.f16650o + i14;
                    if (i14 < this.f16654a.getFlexItemCount() && (i12 = this.f16654a.i(i15)) != null && i12.getVisibility() != 8) {
                        b bVar = (b) i12.getLayoutParams();
                        if (bVar.r() == -1 || bVar.r() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                                }
                                M(i12, cVar.f16642g, i15);
                            } else {
                                N(i12, cVar.f16642g, i15);
                            }
                        }
                    }
                }
                i11++;
            }
            return;
        }
        for (c cVar2 : this.f16654a.getFlexLinesInternal()) {
            for (Integer num : cVar2.f16649n) {
                View i16 = this.f16654a.i(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                    }
                    M(i16, cVar2.f16642g, num.intValue());
                } else {
                    N(i16, cVar2.f16642g, num.intValue());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public void b(a aVar, int i10, int i11, int i12, int i13, int i14, List<c> list) {
        ArrayList arrayList;
        int i15;
        int i16;
        a aVar2;
        int i17;
        int i18;
        int i19;
        List<c> list2;
        int i20;
        View view;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31 = i10;
        int i32 = i11;
        int i33 = i14;
        boolean l10 = this.f16654a.l();
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (list == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = list;
        }
        aVar.f16659a = arrayList;
        if (i33 == -1) {
            i15 = 1;
        } else {
            i15 = 0;
        }
        int D = D(l10);
        int B = B(l10);
        int C = C(l10);
        int A = A(l10);
        c cVar = new c();
        int i34 = i13;
        cVar.f16650o = i34;
        int i35 = B + D;
        cVar.f16640e = i35;
        int flexItemCount = this.f16654a.getFlexItemCount();
        int i36 = i15;
        int i37 = Integer.MIN_VALUE;
        int i38 = 0;
        int i39 = 0;
        int i40 = 0;
        while (true) {
            if (i34 < flexItemCount) {
                View i41 = this.f16654a.i(i34);
                if (i41 == null) {
                    if (G(i34, flexItemCount, cVar)) {
                        a(arrayList, cVar, i34, i38);
                    }
                } else if (i41.getVisibility() == 8) {
                    cVar.f16644i++;
                    cVar.f16643h++;
                    if (G(i34, flexItemCount, cVar)) {
                        a(arrayList, cVar, i34, i38);
                    }
                } else {
                    if (i41 instanceof CompoundButton) {
                        o((CompoundButton) i41);
                    }
                    b bVar = (b) i41.getLayoutParams();
                    int i42 = flexItemCount;
                    if (bVar.r() == 4) {
                        cVar.f16649n.add(Integer.valueOf(i34));
                    }
                    int z10 = z(bVar, l10);
                    if (bVar.V() != -1.0f && mode == 1073741824) {
                        z10 = Math.round(size * bVar.V());
                    }
                    if (l10) {
                        int d10 = this.f16654a.d(i31, i35 + x(bVar, true) + v(bVar, true), z10);
                        i17 = size;
                        i18 = mode;
                        int f10 = this.f16654a.f(i32, C + A + w(bVar, true) + u(bVar, true) + i38, y(bVar, true));
                        i41.measure(d10, f10);
                        Q(i34, d10, f10, i41);
                        i19 = d10;
                    } else {
                        i17 = size;
                        i18 = mode;
                        int d11 = this.f16654a.d(i32, C + A + w(bVar, false) + u(bVar, false) + i38, y(bVar, false));
                        int f11 = this.f16654a.f(i31, x(bVar, false) + i35 + v(bVar, false), z10);
                        i41.measure(d11, f11);
                        Q(i34, d11, f11, i41);
                        i19 = f11;
                    }
                    this.f16654a.j(i34, i41);
                    g(i41, i34);
                    i39 = View.combineMeasuredStates(i39, i41.getMeasuredState());
                    int i43 = i38;
                    int i44 = i35;
                    c cVar2 = cVar;
                    int i45 = i34;
                    list2 = arrayList;
                    int i46 = i19;
                    if (H(i41, i18, i17, cVar.f16640e, v(bVar, l10) + F(i41, l10) + x(bVar, l10), bVar, i45, i40, arrayList.size())) {
                        if (cVar2.c() > 0) {
                            if (i45 > 0) {
                                i30 = i45 - 1;
                            } else {
                                i30 = 0;
                            }
                            a(list2, cVar2, i30, i43);
                            i38 = cVar2.f16642g + i43;
                        } else {
                            i38 = i43;
                        }
                        if (l10) {
                            if (bVar.getHeight() == -1) {
                                com.google.android.flexbox.a aVar3 = this.f16654a;
                                i20 = i11;
                                i34 = i45;
                                view = i41;
                                view.measure(i46, aVar3.f(i20, aVar3.getPaddingTop() + this.f16654a.getPaddingBottom() + bVar.w() + bVar.C0() + i38, bVar.getHeight()));
                                g(view, i34);
                            } else {
                                i20 = i11;
                                view = i41;
                                i34 = i45;
                            }
                        } else {
                            i20 = i11;
                            view = i41;
                            i34 = i45;
                            if (bVar.getWidth() == -1) {
                                com.google.android.flexbox.a aVar4 = this.f16654a;
                                view.measure(aVar4.d(i20, aVar4.getPaddingLeft() + this.f16654a.getPaddingRight() + bVar.G0() + bVar.b1() + i38, bVar.getWidth()), i46);
                                g(view, i34);
                            }
                        }
                        cVar = new c();
                        i22 = 1;
                        cVar.f16643h = 1;
                        i21 = i44;
                        cVar.f16640e = i21;
                        cVar.f16650o = i34;
                        i24 = Integer.MIN_VALUE;
                        i23 = 0;
                    } else {
                        i20 = i11;
                        view = i41;
                        i34 = i45;
                        cVar = cVar2;
                        i21 = i44;
                        i22 = 1;
                        cVar.f16643h++;
                        i23 = i40 + 1;
                        i38 = i43;
                        i24 = i37;
                    }
                    boolean z11 = cVar.f16652q;
                    if (bVar.y() != 0.0f) {
                        i25 = i22;
                    } else {
                        i25 = 0;
                    }
                    cVar.f16652q = (z11 ? 1 : 0) | i25;
                    boolean z12 = cVar.f16653r;
                    if (bVar.s() != 0.0f) {
                        i26 = i22;
                    } else {
                        i26 = 0;
                    }
                    cVar.f16653r = (z12 ? 1 : 0) | i26;
                    int[] iArr = this.f16656c;
                    if (iArr != null) {
                        iArr[i34] = list2.size();
                    }
                    cVar.f16640e += F(view, l10) + x(bVar, l10) + v(bVar, l10);
                    cVar.f16645j += bVar.y();
                    cVar.f16646k += bVar.s();
                    this.f16654a.c(view, i34, i23, cVar);
                    int max = Math.max(i24, E(view, l10) + w(bVar, l10) + u(bVar, l10) + this.f16654a.g(view));
                    cVar.f16642g = Math.max(cVar.f16642g, max);
                    if (l10) {
                        if (this.f16654a.getFlexWrap() != 2) {
                            cVar.f16647l = Math.max(cVar.f16647l, view.getBaseline() + bVar.w());
                        } else {
                            cVar.f16647l = Math.max(cVar.f16647l, (view.getMeasuredHeight() - view.getBaseline()) + bVar.C0());
                        }
                    }
                    i27 = i42;
                    if (G(i34, i27, cVar)) {
                        a(list2, cVar, i34, i38);
                        i38 += cVar.f16642g;
                    }
                    i28 = i14;
                    if (i28 != -1 && list2.size() > 0 && list2.get(list2.size() - i22).f16651p >= i28 && i34 >= i28 && i36 == 0) {
                        i38 = -cVar.a();
                        i29 = i12;
                        i36 = i22;
                    } else {
                        i29 = i12;
                    }
                    if (i38 > i29 && i36 != 0) {
                        aVar2 = aVar;
                        i16 = i39;
                        break;
                    }
                    i40 = i23;
                    i37 = max;
                    i34++;
                    i31 = i10;
                    flexItemCount = i27;
                    i32 = i20;
                    i35 = i21;
                    arrayList = list2;
                    size = i17;
                    i33 = i28;
                    mode = i18;
                }
                i17 = size;
                i18 = mode;
                i20 = i32;
                i28 = i33;
                list2 = arrayList;
                i21 = i35;
                i27 = flexItemCount;
                i34++;
                i31 = i10;
                flexItemCount = i27;
                i32 = i20;
                i35 = i21;
                arrayList = list2;
                size = i17;
                i33 = i28;
                mode = i18;
            } else {
                i16 = i39;
                aVar2 = aVar;
                break;
            }
        }
        aVar2.f16660b = i16;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(a aVar, int i10, int i11, int i12, int i13, List<c> list) {
        b(aVar, i10, i11, i12, i13, -1, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(a aVar, int i10, int i11, int i12, int i13, List<c> list) {
        b(aVar, i10, i11, i12, 0, i13, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(a aVar, int i10, int i11, int i12, int i13, List<c> list) {
        b(aVar, i11, i10, i12, i13, -1, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(a aVar, int i10, int i11, int i12, int i13, List<c> list) {
        b(aVar, i11, i10, i12, 0, i13, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(List<c> list, int i10) {
        int i11 = this.f16656c[i10];
        if (i11 == -1) {
            i11 = 0;
        }
        if (list.size() > i11) {
            list.subList(i11, list.size()).clear();
        }
        int[] iArr = this.f16656c;
        int length = iArr.length - 1;
        if (i10 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i10, length, -1);
        }
        long[] jArr = this.f16657d;
        int length2 = jArr.length - 1;
        if (i10 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i10, length2, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(int i10, int i11) {
        j(i10, i11, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(int i10, int i11, int i12) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i13;
        k(this.f16654a.getFlexItemCount());
        if (i12 >= this.f16654a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f16654a.getFlexDirection();
        int flexDirection2 = this.f16654a.getFlexDirection();
        if (flexDirection2 != 0 && flexDirection2 != 1) {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode != 1073741824) {
                size = this.f16654a.getLargestMainSize();
            }
            paddingLeft = this.f16654a.getPaddingTop();
            paddingRight = this.f16654a.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
            int largestMainSize = this.f16654a.getLargestMainSize();
            if (mode2 != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.f16654a.getPaddingLeft();
            paddingRight = this.f16654a.getPaddingRight();
        }
        int i14 = paddingLeft + paddingRight;
        int[] iArr = this.f16656c;
        if (iArr != null) {
            i13 = iArr[i12];
        } else {
            i13 = 0;
        }
        List<c> flexLinesInternal = this.f16654a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i13 < size2) {
            c cVar = flexLinesInternal.get(i13);
            int i15 = cVar.f16640e;
            if (i15 < size && cVar.f16652q) {
                p(i10, i11, cVar, size, i14, false);
            } else if (i15 > size && cVar.f16653r) {
                L(i10, i11, cVar, size, i14, false);
            }
            i13++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(int i10) {
        int[] iArr = this.f16656c;
        if (iArr == null) {
            this.f16656c = new int[Math.max(i10, 10)];
        } else if (iArr.length < i10) {
            this.f16656c = Arrays.copyOf(this.f16656c, Math.max(iArr.length * 2, i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(int i10) {
        long[] jArr = this.f16657d;
        if (jArr == null) {
            this.f16657d = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.f16657d = Arrays.copyOf(this.f16657d, Math.max(jArr.length * 2, i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(int i10) {
        long[] jArr = this.f16658e;
        if (jArr == null) {
            this.f16658e = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.f16658e = Arrays.copyOf(this.f16658e, Math.max(jArr.length * 2, i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int q(long j10) {
        return (int) (j10 >> 32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int r(long j10) {
        return (int) j10;
    }
}
