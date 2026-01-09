package com.bytedance.adsdk.ugeno.QlQ;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
class LbE {
    static final /* synthetic */ boolean zJ = true;
    private long[] KN;
    private final com.bytedance.adsdk.ugeno.QlQ.Ry LbE;
    private boolean[] QlQ;
    int[] Ry;
    long[] tU;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Ry {
        List<zJ> Ry;
        int tU;

        /* JADX INFO: Access modifiers changed from: package-private */
        public void Ry() {
            this.Ry = null;
            this.tU = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class tU implements Comparable<tU> {
        int Ry;
        int tU;

        private tU() {
        }

        @Override // java.lang.Comparable
        /* renamed from: Ry */
        public int compareTo(tU tUVar) {
            int i10 = this.tU;
            int i11 = tUVar.tU;
            if (i10 != i11) {
                return i10 - i11;
            }
            return this.Ry - tUVar.Ry;
        }

        public String toString() {
            return "Order{order=" + this.tU + ", index=" + this.Ry + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LbE(com.bytedance.adsdk.ugeno.QlQ.Ry ry) {
        this.LbE = ry;
    }

    private int KN(com.bytedance.adsdk.ugeno.QlQ.tU tUVar, boolean z10) {
        if (z10) {
            return tUVar.pjf();
        }
        return tUVar.kj();
    }

    private int LbE(boolean z10) {
        if (z10) {
            return this.LbE.getPaddingBottom();
        }
        return this.LbE.getPaddingEnd();
    }

    private int QlQ(com.bytedance.adsdk.ugeno.QlQ.tU tUVar, boolean z10) {
        if (z10) {
            return tUVar.fzd();
        }
        return tUVar.yN();
    }

    private int zJ(boolean z10) {
        if (z10) {
            return this.LbE.getPaddingTop();
        }
        return this.LbE.getPaddingStart();
    }

    int Ry(long j10) {
        return (int) j10;
    }

    int tU(long j10) {
        return (int) (j10 >> 32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] Ry(View view, int i10, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.LbE.getFlexItemCount();
        List<tU> tU2 = tU(flexItemCount);
        tU tUVar = new tU();
        if (view != null && (layoutParams instanceof com.bytedance.adsdk.ugeno.QlQ.tU)) {
            tUVar.tU = ((com.bytedance.adsdk.ugeno.QlQ.tU) layoutParams).zJ();
        } else {
            tUVar.tU = 1;
        }
        if (i10 != -1 && i10 != flexItemCount) {
            if (i10 < this.LbE.getFlexItemCount()) {
                tUVar.Ry = i10;
                while (i10 < flexItemCount) {
                    tU2.get(i10).Ry++;
                    i10++;
                }
            } else {
                tUVar.Ry = flexItemCount;
            }
        } else {
            tUVar.Ry = flexItemCount;
        }
        tU2.add(tUVar);
        return Ry(flexItemCount + 1, tU2, sparseIntArray);
    }

    long tU(int i10, int i11) {
        return (i10 & 4294967295L) | (i11 << 32);
    }

    private int LbE(com.bytedance.adsdk.ugeno.QlQ.tU tUVar, boolean z10) {
        if (z10) {
            return tUVar.kj();
        }
        return tUVar.pjf();
    }

    private List<tU> tU(int i10) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            tU tUVar = new tU();
            tUVar.tU = ((com.bytedance.adsdk.ugeno.QlQ.tU) this.LbE.Ry(i11).getLayoutParams()).zJ();
            tUVar.Ry = i11;
            arrayList.add(tUVar);
        }
        return arrayList;
    }

    private int zJ(com.bytedance.adsdk.ugeno.QlQ.tU tUVar, boolean z10) {
        if (z10) {
            return tUVar.yN();
        }
        return tUVar.fzd();
    }

    private void zJ(int i10) {
        boolean[] zArr = this.QlQ;
        if (zArr == null) {
            this.QlQ = new boolean[Math.max(i10, 10)];
        } else if (zArr.length < i10) {
            this.QlQ = new boolean[Math.max(zArr.length * 2, i10)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean tU(SparseIntArray sparseIntArray) {
        int flexItemCount = this.LbE.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i10 = 0; i10 < flexItemCount; i10++) {
            View Ry2 = this.LbE.Ry(i10);
            if (Ry2 != null && ((com.bytedance.adsdk.ugeno.QlQ.tU) Ry2.getLayoutParams()).zJ() != sparseIntArray.get(i10)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void tU(Ry ry, int i10, int i11) {
        Ry(ry, i11, i10, Integer.MAX_VALUE, 0, -1, (List<zJ>) null);
    }

    private int tU(boolean z10) {
        if (z10) {
            return this.LbE.getPaddingEnd();
        }
        return this.LbE.getPaddingBottom();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] Ry(SparseIntArray sparseIntArray) {
        int flexItemCount = this.LbE.getFlexItemCount();
        return Ry(flexItemCount, tU(flexItemCount), sparseIntArray);
    }

    private int tU(View view, boolean z10) {
        if (z10) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int[] Ry(int i10, List<tU> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i10];
        int i11 = 0;
        for (tU tUVar : list) {
            int i12 = tUVar.Ry;
            iArr[i11] = i12;
            sparseIntArray.append(i12, tUVar.tU);
            i11++;
        }
        return iArr;
    }

    private int tU(com.bytedance.adsdk.ugeno.QlQ.tU tUVar, boolean z10) {
        if (z10) {
            return tUVar.tU();
        }
        return tUVar.Ry();
    }

    private void tU(int i10, int i11, zJ zJVar, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int i16;
        int i17 = zJVar.QlQ;
        float f10 = zJVar.jOT;
        float f11 = 0.0f;
        if (f10 <= 0.0f || i12 > i17) {
            return;
        }
        float f12 = (i17 - i12) / f10;
        zJVar.QlQ = i13 + zJVar.KN;
        if (!z10) {
            zJVar.ISU = Integer.MIN_VALUE;
        }
        int i18 = 0;
        boolean z11 = false;
        int i19 = 0;
        float f13 = 0.0f;
        while (i18 < zJVar.jC) {
            int i20 = zJVar.f10618kj + i18;
            View tU2 = this.LbE.tU(i20);
            if (tU2 == null || tU2.getVisibility() == 8) {
                i14 = i17;
                i15 = i18;
            } else {
                com.bytedance.adsdk.ugeno.QlQ.tU tUVar = (com.bytedance.adsdk.ugeno.QlQ.tU) tU2.getLayoutParams();
                int flexDirection = this.LbE.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = tU2.getMeasuredHeight();
                    long[] jArr = this.KN;
                    if (jArr != null) {
                        measuredHeight = tU(jArr[i20]);
                    }
                    int measuredWidth = tU2.getMeasuredWidth();
                    long[] jArr2 = this.KN;
                    if (jArr2 != null) {
                        measuredWidth = Ry(jArr2[i20]);
                    }
                    if (this.QlQ[i20] || tUVar.QlQ() <= f11) {
                        i14 = i17;
                        i15 = i18;
                    } else {
                        float QlQ = measuredHeight - (tUVar.QlQ() * f12);
                        if (i18 == zJVar.jC - 1) {
                            QlQ += f13;
                            f13 = f11;
                        }
                        int round = Math.round(QlQ);
                        if (round < tUVar.jC()) {
                            round = tUVar.jC();
                            this.QlQ[i20] = true;
                            zJVar.jOT -= tUVar.QlQ();
                            i14 = i17;
                            i15 = i18;
                            z11 = true;
                        } else {
                            f13 += QlQ - round;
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
                        int Ry2 = Ry(i10, tUVar, zJVar.yN);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        tU2.measure(Ry2, makeMeasureSpec);
                        measuredWidth = tU2.getMeasuredWidth();
                        int measuredHeight2 = tU2.getMeasuredHeight();
                        Ry(i20, Ry2, makeMeasureSpec, tU2);
                        measuredHeight = measuredHeight2;
                    }
                    i16 = Math.max(i19, measuredWidth + tUVar.yN() + tUVar.kj() + this.LbE.Ry(tU2));
                    zJVar.QlQ += measuredHeight + tUVar.fzd() + tUVar.pjf();
                } else {
                    i14 = i17;
                    int i21 = i18;
                    int measuredWidth2 = tU2.getMeasuredWidth();
                    long[] jArr3 = this.KN;
                    if (jArr3 != null) {
                        measuredWidth2 = Ry(jArr3[i20]);
                    }
                    int measuredHeight3 = tU2.getMeasuredHeight();
                    long[] jArr4 = this.KN;
                    if (jArr4 != null) {
                        measuredHeight3 = tU(jArr4[i20]);
                    }
                    if (this.QlQ[i20] || tUVar.QlQ() <= 0.0f) {
                        i15 = i21;
                    } else {
                        float QlQ2 = measuredWidth2 - (tUVar.QlQ() * f12);
                        i15 = i21;
                        if (i15 == zJVar.jC - 1) {
                            QlQ2 += f13;
                            f13 = 0.0f;
                        }
                        int round2 = Math.round(QlQ2);
                        if (round2 < tUVar.ISU()) {
                            round2 = tUVar.ISU();
                            this.QlQ[i20] = true;
                            zJVar.jOT -= tUVar.QlQ();
                            z11 = true;
                        } else {
                            f13 += QlQ2 - round2;
                            double d11 = f13;
                            if (d11 > 1.0d) {
                                round2++;
                                f13 -= 1.0f;
                            } else if (d11 < -1.0d) {
                                round2--;
                                f13 += 1.0f;
                            }
                        }
                        int tU3 = tU(i11, tUVar, zJVar.yN);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        tU2.measure(makeMeasureSpec2, tU3);
                        int measuredWidth3 = tU2.getMeasuredWidth();
                        int measuredHeight4 = tU2.getMeasuredHeight();
                        Ry(i20, makeMeasureSpec2, tU3, tU2);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int max = Math.max(i19, measuredHeight3 + tUVar.fzd() + tUVar.pjf() + this.LbE.Ry(tU2));
                    zJVar.QlQ += measuredWidth2 + tUVar.yN() + tUVar.kj();
                    i16 = max;
                }
                zJVar.ISU = Math.max(zJVar.ISU, i16);
                i19 = i16;
            }
            i18 = i15 + 1;
            i17 = i14;
            f11 = 0.0f;
        }
        int i22 = i17;
        if (!z11 || i22 == zJVar.QlQ) {
            return;
        }
        tU(i10, i11, zJVar, i12, i13, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(Ry ry, int i10, int i11) {
        Ry(ry, i10, i11, Integer.MAX_VALUE, 0, -1, (List<zJ>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void Ry(Ry ry, int i10, int i11, int i12, int i13, int i14, List<zJ> list) {
        int i15;
        Ry ry2;
        int i16;
        int i17;
        int i18;
        List<zJ> list2;
        int i19;
        View view;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27 = i10;
        int i28 = i11;
        int i29 = i14;
        boolean Ry2 = this.LbE.Ry();
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        ArrayList arrayList = list == null ? new ArrayList() : list;
        ry.Ry = arrayList;
        int i30 = i29 == -1 ? 1 : 0;
        int Ry3 = Ry(Ry2);
        int tU2 = tU(Ry2);
        int zJ2 = zJ(Ry2);
        int LbE = LbE(Ry2);
        zJ zJVar = new zJ();
        int i31 = i13;
        zJVar.f10618kj = i31;
        int i32 = tU2 + Ry3;
        zJVar.QlQ = i32;
        int flexItemCount = this.LbE.getFlexItemCount();
        int i33 = i30;
        int i34 = Integer.MIN_VALUE;
        int i35 = 0;
        int i36 = 0;
        int i37 = 0;
        while (true) {
            if (i31 >= flexItemCount) {
                i15 = i36;
                ry2 = ry;
                break;
            }
            View tU3 = this.LbE.tU(i31);
            if (tU3 == null) {
                if (Ry(i31, flexItemCount, zJVar)) {
                    Ry(arrayList, zJVar, i31, i35);
                }
            } else if (tU3.getVisibility() == 8) {
                zJVar.QM++;
                zJVar.jC++;
                if (Ry(i31, flexItemCount, zJVar)) {
                    Ry(arrayList, zJVar, i31, i35);
                }
            } else {
                if (tU3 instanceof CompoundButton) {
                    Ry((CompoundButton) tU3);
                }
                com.bytedance.adsdk.ugeno.QlQ.tU tUVar = (com.bytedance.adsdk.ugeno.QlQ.tU) tU3.getLayoutParams();
                int i38 = flexItemCount;
                if (tUVar.KN() == 4) {
                    zJVar.fzd.add(Integer.valueOf(i31));
                }
                int Ry4 = Ry(tUVar, Ry2);
                if (tUVar.AC() != -1.0f && mode == 1073741824) {
                    Ry4 = Math.round(size * tUVar.AC());
                }
                if (Ry2) {
                    int Ry5 = this.LbE.Ry(i27, i32 + zJ(tUVar, true) + LbE(tUVar, true), Ry4);
                    i16 = size;
                    i17 = mode;
                    int tU4 = this.LbE.tU(i28, zJ2 + LbE + QlQ(tUVar, true) + KN(tUVar, true) + i35, tU(tUVar, true));
                    tU3.measure(Ry5, tU4);
                    Ry(i31, Ry5, tU4, tU3);
                    i18 = Ry5;
                } else {
                    i16 = size;
                    i17 = mode;
                    int Ry6 = this.LbE.Ry(i28, zJ2 + LbE + QlQ(tUVar, false) + KN(tUVar, false) + i35, tU(tUVar, false));
                    int tU5 = this.LbE.tU(i27, zJ(tUVar, false) + i32 + LbE(tUVar, false), Ry4);
                    tU3.measure(Ry6, tU5);
                    Ry(i31, Ry6, tU5, tU3);
                    i18 = tU5;
                }
                Ry(tU3, i31);
                i36 = View.combineMeasuredStates(i36, tU3.getMeasuredState());
                int i39 = i35;
                int i40 = i32;
                zJ zJVar2 = zJVar;
                int i41 = i31;
                list2 = arrayList;
                int i42 = i18;
                if (Ry(tU3, i17, i16, zJVar.QlQ, LbE(tUVar, Ry2) + Ry(tU3, Ry2) + zJ(tUVar, Ry2), tUVar, i41, i37, arrayList.size())) {
                    if (zJVar2.tU() > 0) {
                        Ry(list2, zJVar2, i41 > 0 ? i41 - 1 : 0, i39);
                        i35 = zJVar2.ISU + i39;
                    } else {
                        i35 = i39;
                    }
                    if (Ry2) {
                        if (tUVar.tU() == -1) {
                            com.bytedance.adsdk.ugeno.QlQ.Ry ry3 = this.LbE;
                            i19 = i11;
                            i31 = i41;
                            view = tU3;
                            view.measure(i42, ry3.tU(i19, ry3.getPaddingTop() + this.LbE.getPaddingBottom() + tUVar.fzd() + tUVar.pjf() + i35, tUVar.tU()));
                            Ry(view, i31);
                        } else {
                            i19 = i11;
                            view = tU3;
                            i31 = i41;
                        }
                    } else {
                        i19 = i11;
                        view = tU3;
                        i31 = i41;
                        if (tUVar.Ry() == -1) {
                            com.bytedance.adsdk.ugeno.QlQ.Ry ry4 = this.LbE;
                            view.measure(ry4.Ry(i19, ry4.getPaddingLeft() + this.LbE.getPaddingRight() + tUVar.yN() + tUVar.kj() + i35, tUVar.Ry()), i42);
                            Ry(view, i31);
                        }
                    }
                    zJVar = new zJ();
                    i21 = 1;
                    zJVar.jC = 1;
                    i20 = i40;
                    zJVar.QlQ = i20;
                    zJVar.f10618kj = i31;
                    i23 = Integer.MIN_VALUE;
                    i22 = 0;
                } else {
                    i19 = i11;
                    view = tU3;
                    i31 = i41;
                    zJVar = zJVar2;
                    i20 = i40;
                    i21 = 1;
                    zJVar.jC++;
                    i22 = i37 + 1;
                    i35 = i39;
                    i23 = i34;
                }
                zJVar.FtF = (zJVar.FtF ? 1 : 0) | (tUVar.LbE() != 0.0f ? i21 : 0);
                zJVar.ACI = (zJVar.ACI ? 1 : 0) | (tUVar.QlQ() != 0.0f ? i21 : 0);
                int[] iArr = this.Ry;
                if (iArr != null) {
                    iArr[i31] = list2.size();
                }
                zJVar.QlQ += Ry(view, Ry2) + zJ(tUVar, Ry2) + LbE(tUVar, Ry2);
                zJVar.BOt += tUVar.LbE();
                zJVar.jOT += tUVar.QlQ();
                this.LbE.Ry(view, i31, i22, zJVar);
                int max = Math.max(i23, tU(view, Ry2) + QlQ(tUVar, Ry2) + KN(tUVar, Ry2) + this.LbE.Ry(view));
                zJVar.ISU = Math.max(zJVar.ISU, max);
                if (Ry2) {
                    if (this.LbE.getFlexWrap() != 2) {
                        zJVar.AC = Math.max(zJVar.AC, view.getBaseline() + tUVar.fzd());
                    } else {
                        zJVar.AC = Math.max(zJVar.AC, (view.getMeasuredHeight() - view.getBaseline()) + tUVar.pjf());
                    }
                }
                i24 = i38;
                if (Ry(i31, i24, zJVar)) {
                    Ry(list2, zJVar, i31, i35);
                    i35 += zJVar.ISU;
                }
                i25 = i14;
                if (i25 == -1 || list2.size() <= 0 || list2.get(list2.size() - i21).pjf < i25 || i31 < i25 || i33 != 0) {
                    i26 = i12;
                } else {
                    i35 = -zJVar.Ry();
                    i26 = i12;
                    i33 = i21;
                }
                if (i35 > i26 && i33 != 0) {
                    ry2 = ry;
                    i15 = i36;
                    break;
                }
                i37 = i22;
                i34 = max;
                i31++;
                i27 = i10;
                flexItemCount = i24;
                i28 = i19;
                i32 = i20;
                arrayList = list2;
                size = i16;
                i29 = i25;
                mode = i17;
            }
            i16 = size;
            i17 = mode;
            i19 = i28;
            i25 = i29;
            list2 = arrayList;
            i20 = i32;
            i24 = flexItemCount;
            i31++;
            i27 = i10;
            flexItemCount = i24;
            i28 = i19;
            i32 = i20;
            arrayList = list2;
            size = i16;
            i29 = i25;
            mode = i17;
        }
        ry2.tU = i15;
    }

    private int tU(int i10, com.bytedance.adsdk.ugeno.QlQ.tU tUVar, int i11) {
        com.bytedance.adsdk.ugeno.QlQ.Ry ry = this.LbE;
        int tU2 = ry.tU(i10, ry.getPaddingTop() + this.LbE.getPaddingBottom() + tUVar.fzd() + tUVar.pjf() + i11, tUVar.tU());
        int size = View.MeasureSpec.getSize(tU2);
        if (size > tUVar.BOt()) {
            return View.MeasureSpec.makeMeasureSpec(tUVar.BOt(), View.MeasureSpec.getMode(tU2));
        }
        return size < tUVar.jC() ? View.MeasureSpec.makeMeasureSpec(tUVar.jC(), View.MeasureSpec.getMode(tU2)) : tU2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void tU(int i10, int i11, int i12) {
        int i13;
        int i14;
        int flexDirection = this.LbE.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            i13 = mode;
            i14 = size;
        } else if (flexDirection != 2 && flexDirection != 3) {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
        } else {
            i13 = View.MeasureSpec.getMode(i10);
            i14 = View.MeasureSpec.getSize(i10);
        }
        List<zJ> flexLinesInternal = this.LbE.getFlexLinesInternal();
        if (i13 == 1073741824) {
            int sumOfCrossSize = this.LbE.getSumOfCrossSize() + i12;
            int i15 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).ISU = i14 - i12;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.LbE.getAlignContent();
                if (alignContent == 1) {
                    int i16 = i14 - sumOfCrossSize;
                    zJ zJVar = new zJ();
                    zJVar.ISU = i16;
                    flexLinesInternal.add(0, zJVar);
                } else if (alignContent == 2) {
                    this.LbE.setFlexLines(Ry(flexLinesInternal, i14, sumOfCrossSize));
                } else if (alignContent == 3) {
                    if (sumOfCrossSize < i14) {
                        float size2 = (i14 - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size3 = flexLinesInternal.size();
                        float f10 = 0.0f;
                        while (i15 < size3) {
                            arrayList.add(flexLinesInternal.get(i15));
                            if (i15 != flexLinesInternal.size() - 1) {
                                zJ zJVar2 = new zJ();
                                if (i15 == flexLinesInternal.size() - 2) {
                                    zJVar2.ISU = Math.round(f10 + size2);
                                    f10 = 0.0f;
                                } else {
                                    zJVar2.ISU = Math.round(size2);
                                }
                                int i17 = zJVar2.ISU;
                                f10 += size2 - i17;
                                if (f10 > 1.0f) {
                                    zJVar2.ISU = i17 + 1;
                                    f10 -= 1.0f;
                                } else if (f10 < -1.0f) {
                                    zJVar2.ISU = i17 - 1;
                                    f10 += 1.0f;
                                }
                                arrayList.add(zJVar2);
                            }
                            i15++;
                        }
                        this.LbE.setFlexLines(arrayList);
                    }
                } else if (alignContent == 4) {
                    if (sumOfCrossSize >= i14) {
                        this.LbE.setFlexLines(Ry(flexLinesInternal, i14, sumOfCrossSize));
                        return;
                    }
                    int size4 = (i14 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    zJ zJVar3 = new zJ();
                    zJVar3.ISU = size4;
                    for (zJ zJVar4 : flexLinesInternal) {
                        arrayList2.add(zJVar3);
                        arrayList2.add(zJVar4);
                        arrayList2.add(zJVar3);
                    }
                    this.LbE.setFlexLines(arrayList2);
                } else if (alignContent == 5 && sumOfCrossSize < i14) {
                    float size5 = (i14 - sumOfCrossSize) / flexLinesInternal.size();
                    int size6 = flexLinesInternal.size();
                    float f11 = 0.0f;
                    while (i15 < size6) {
                        zJ zJVar5 = flexLinesInternal.get(i15);
                        float f12 = zJVar5.ISU + size5;
                        if (i15 == flexLinesInternal.size() - 1) {
                            f12 += f11;
                            f11 = 0.0f;
                        }
                        int round = Math.round(f12);
                        f11 += f12 - round;
                        if (f11 > 1.0f) {
                            round++;
                            f11 -= 1.0f;
                        } else if (f11 < -1.0f) {
                            round--;
                            f11 += 1.0f;
                        }
                        zJVar5.ISU = round;
                        i15++;
                    }
                }
            }
        }
    }

    private void Ry(CompoundButton compoundButton) {
        com.bytedance.adsdk.ugeno.QlQ.tU tUVar = (com.bytedance.adsdk.ugeno.QlQ.tU) compoundButton.getLayoutParams();
        int ISU = tUVar.ISU();
        int jC = tUVar.jC();
        Drawable Ry2 = com.bytedance.adsdk.ugeno.ISU.QlQ.Ry(compoundButton);
        int minimumWidth = Ry2 == null ? 0 : Ry2.getMinimumWidth();
        int minimumHeight = Ry2 != null ? Ry2.getMinimumHeight() : 0;
        if (ISU == -1) {
            ISU = minimumWidth;
        }
        tUVar.Ry(ISU);
        if (jC == -1) {
            jC = minimumHeight;
        }
        tUVar.tU(jC);
    }

    private int Ry(boolean z10) {
        if (z10) {
            return this.LbE.getPaddingStart();
        }
        return this.LbE.getPaddingTop();
    }

    private int Ry(View view, boolean z10) {
        if (z10) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private void tU(View view, int i10, int i11) {
        int measuredHeight;
        com.bytedance.adsdk.ugeno.QlQ.tU tUVar = (com.bytedance.adsdk.ugeno.QlQ.tU) view.getLayoutParams();
        int min = Math.min(Math.max(((i10 - tUVar.yN()) - tUVar.kj()) - this.LbE.Ry(view), tUVar.ISU()), tUVar.QM());
        long[] jArr = this.KN;
        if (jArr != null) {
            measuredHeight = tU(jArr[i11]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        Ry(i11, makeMeasureSpec2, makeMeasureSpec, view);
    }

    private int Ry(com.bytedance.adsdk.ugeno.QlQ.tU tUVar, boolean z10) {
        if (z10) {
            return tUVar.Ry();
        }
        return tUVar.tU();
    }

    private boolean Ry(View view, int i10, int i11, int i12, int i13, com.bytedance.adsdk.ugeno.QlQ.tU tUVar, int i14, int i15, int i16) {
        if (this.LbE.getFlexWrap() == 0) {
            return false;
        }
        if (tUVar.jOT()) {
            return true;
        }
        if (i10 == 0) {
            return false;
        }
        int maxLine = this.LbE.getMaxLine();
        if (maxLine == -1 || maxLine > i16 + 1) {
            int Ry2 = this.LbE.Ry(view, i14, i15);
            if (Ry2 > 0) {
                i13 += Ry2;
            }
            return i11 < i12 + i13;
        }
        return false;
    }

    private boolean Ry(int i10, int i11, zJ zJVar) {
        return i10 == i11 - 1 && zJVar.tU() != 0;
    }

    private void Ry(List<zJ> list, zJ zJVar, int i10, int i11) {
        zJVar.yN = i11;
        this.LbE.Ry(zJVar);
        zJVar.pjf = i10;
        list.add(zJVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Ry(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.bytedance.adsdk.ugeno.QlQ.tU r0 = (com.bytedance.adsdk.ugeno.QlQ.tU) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.ISU()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.ISU()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.QM()
            if (r1 <= r3) goto L26
            int r1 = r0.QM()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.jC()
            if (r2 >= r5) goto L32
            int r2 = r0.jC()
            goto L3e
        L32:
            int r5 = r0.BOt()
            if (r2 <= r5) goto L3d
            int r2 = r0.BOt()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L50
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.Ry(r8, r1, r0, r7)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.QlQ.LbE.Ry(android.view.View, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(int i10, int i11) {
        Ry(i10, i11, 0);
    }

    void Ry(int i10, int i11, int i12) {
        int size;
        int paddingLeft;
        int paddingRight;
        zJ(this.LbE.getFlexItemCount());
        if (i12 >= this.LbE.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.LbE.getFlexDirection();
        int flexDirection2 = this.LbE.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
            int largestMainSize = this.LbE.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.LbE.getPaddingLeft();
            paddingRight = this.LbE.getPaddingRight();
        } else if (flexDirection2 != 2 && flexDirection2 != 3) {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
        } else {
            int mode2 = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode2 != 1073741824) {
                size = this.LbE.getLargestMainSize();
            }
            paddingLeft = this.LbE.getPaddingTop();
            paddingRight = this.LbE.getPaddingBottom();
        }
        int i13 = paddingLeft + paddingRight;
        int[] iArr = this.Ry;
        List<zJ> flexLinesInternal = this.LbE.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i14 = iArr != null ? iArr[i12] : 0; i14 < size2; i14++) {
            zJ zJVar = flexLinesInternal.get(i14);
            int i15 = zJVar.QlQ;
            if (i15 < size && zJVar.FtF) {
                Ry(i10, i11, zJVar, size, i13, false);
            } else if (i15 > size && zJVar.ACI) {
                tU(i10, i11, zJVar, size, i13, false);
            }
        }
    }

    private void Ry(int i10, int i11, zJ zJVar, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int i16;
        double d10;
        int i17;
        double d11;
        float f10 = zJVar.BOt;
        float f11 = 0.0f;
        if (f10 <= 0.0f || i12 < (i14 = zJVar.QlQ)) {
            return;
        }
        float f12 = (i12 - i14) / f10;
        zJVar.QlQ = i13 + zJVar.KN;
        if (!z10) {
            zJVar.ISU = Integer.MIN_VALUE;
        }
        int i18 = 0;
        boolean z11 = false;
        int i19 = 0;
        float f13 = 0.0f;
        while (i18 < zJVar.jC) {
            int i20 = zJVar.f10618kj + i18;
            View tU2 = this.LbE.tU(i20);
            if (tU2 == null || tU2.getVisibility() == 8) {
                i15 = i14;
            } else {
                com.bytedance.adsdk.ugeno.QlQ.tU tUVar = (com.bytedance.adsdk.ugeno.QlQ.tU) tU2.getLayoutParams();
                int flexDirection = this.LbE.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = tU2.getMeasuredHeight();
                    long[] jArr = this.KN;
                    if (jArr != null) {
                        measuredHeight = tU(jArr[i20]);
                    }
                    int measuredWidth = tU2.getMeasuredWidth();
                    long[] jArr2 = this.KN;
                    if (jArr2 != null) {
                        measuredWidth = Ry(jArr2[i20]);
                    }
                    if (this.QlQ[i20] || tUVar.LbE() <= f11) {
                        i17 = i14;
                    } else {
                        float LbE = measuredHeight + (tUVar.LbE() * f12);
                        if (i18 == zJVar.jC - 1) {
                            LbE += f13;
                            f13 = f11;
                        }
                        int round = Math.round(LbE);
                        if (round > tUVar.BOt()) {
                            round = tUVar.BOt();
                            this.QlQ[i20] = true;
                            zJVar.BOt -= tUVar.LbE();
                            i17 = i14;
                            z11 = true;
                        } else {
                            f13 += LbE - round;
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
                        int Ry2 = Ry(i10, tUVar, zJVar.yN);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        tU2.measure(Ry2, makeMeasureSpec);
                        measuredWidth = tU2.getMeasuredWidth();
                        int measuredHeight2 = tU2.getMeasuredHeight();
                        Ry(i20, Ry2, makeMeasureSpec, tU2);
                        measuredHeight = measuredHeight2;
                    }
                    i16 = Math.max(i19, measuredWidth + tUVar.yN() + tUVar.kj() + this.LbE.Ry(tU2));
                    zJVar.QlQ += measuredHeight + tUVar.fzd() + tUVar.pjf();
                    i15 = i17;
                } else {
                    int i21 = i14;
                    int measuredWidth2 = tU2.getMeasuredWidth();
                    long[] jArr3 = this.KN;
                    if (jArr3 != null) {
                        measuredWidth2 = Ry(jArr3[i20]);
                    }
                    int measuredHeight3 = tU2.getMeasuredHeight();
                    long[] jArr4 = this.KN;
                    i15 = i21;
                    if (jArr4 != null) {
                        measuredHeight3 = tU(jArr4[i20]);
                    }
                    if (!this.QlQ[i20] && tUVar.LbE() > 0.0f) {
                        float LbE2 = measuredWidth2 + (tUVar.LbE() * f12);
                        if (i18 == zJVar.jC - 1) {
                            LbE2 += f13;
                            f13 = 0.0f;
                        }
                        int round2 = Math.round(LbE2);
                        if (round2 > tUVar.QM()) {
                            round2 = tUVar.QM();
                            this.QlQ[i20] = true;
                            zJVar.BOt -= tUVar.LbE();
                            z11 = true;
                        } else {
                            f13 += LbE2 - round2;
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
                        int tU3 = tU(i11, tUVar, zJVar.yN);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        tU2.measure(makeMeasureSpec2, tU3);
                        int measuredWidth3 = tU2.getMeasuredWidth();
                        int measuredHeight4 = tU2.getMeasuredHeight();
                        Ry(i20, makeMeasureSpec2, tU3, tU2);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int max = Math.max(i19, measuredHeight3 + tUVar.fzd() + tUVar.pjf() + this.LbE.Ry(tU2));
                    zJVar.QlQ += measuredWidth2 + tUVar.yN() + tUVar.kj();
                    i16 = max;
                }
                zJVar.ISU = Math.max(zJVar.ISU, i16);
                i19 = i16;
            }
            i18++;
            i14 = i15;
            f11 = 0.0f;
        }
        int i22 = i14;
        if (!z11 || i22 == zJVar.QlQ) {
            return;
        }
        Ry(i10, i11, zJVar, i12, i13, true);
    }

    private int Ry(int i10, com.bytedance.adsdk.ugeno.QlQ.tU tUVar, int i11) {
        com.bytedance.adsdk.ugeno.QlQ.Ry ry = this.LbE;
        int Ry2 = ry.Ry(i10, ry.getPaddingLeft() + this.LbE.getPaddingRight() + tUVar.yN() + tUVar.kj() + i11, tUVar.Ry());
        int size = View.MeasureSpec.getSize(Ry2);
        if (size > tUVar.QM()) {
            return View.MeasureSpec.makeMeasureSpec(tUVar.QM(), View.MeasureSpec.getMode(Ry2));
        }
        return size < tUVar.ISU() ? View.MeasureSpec.makeMeasureSpec(tUVar.ISU(), View.MeasureSpec.getMode(Ry2)) : Ry2;
    }

    private List<zJ> Ry(List<zJ> list, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        zJ zJVar = new zJ();
        zJVar.ISU = (i10 - i11) / 2;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (i12 == 0) {
                arrayList.add(zJVar);
            }
            arrayList.add(list.get(i12));
            if (i12 == list.size() - 1) {
                arrayList.add(zJVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry() {
        Ry(0);
    }

    void Ry(int i10) {
        View tU2;
        if (i10 >= this.LbE.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.LbE.getFlexDirection();
        if (this.LbE.getAlignItems() == 4) {
            int[] iArr = this.Ry;
            List<zJ> flexLinesInternal = this.LbE.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i11 = iArr != null ? iArr[i10] : 0; i11 < size; i11++) {
                zJ zJVar = flexLinesInternal.get(i11);
                int i12 = zJVar.jC;
                for (int i13 = 0; i13 < i12; i13++) {
                    int i14 = zJVar.f10618kj + i13;
                    if (i13 < this.LbE.getFlexItemCount() && (tU2 = this.LbE.tU(i14)) != null && tU2.getVisibility() != 8) {
                        com.bytedance.adsdk.ugeno.QlQ.tU tUVar = (com.bytedance.adsdk.ugeno.QlQ.tU) tU2.getLayoutParams();
                        if (tUVar.KN() == -1 || tUVar.KN() == 4) {
                            if (flexDirection == 0 || flexDirection == 1) {
                                Ry(tU2, zJVar.ISU, i14);
                            } else if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                            } else {
                                tU(tU2, zJVar.ISU, i14);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (zJ zJVar2 : this.LbE.getFlexLinesInternal()) {
            for (Integer num : zJVar2.fzd) {
                View tU3 = this.LbE.tU(num.intValue());
                if (flexDirection == 0 || flexDirection == 1) {
                    Ry(tU3, zJVar2.ISU, num.intValue());
                } else if (flexDirection != 2 && flexDirection != 3) {
                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                } else {
                    tU(tU3, zJVar2.ISU, num.intValue());
                }
            }
        }
    }

    private void Ry(View view, int i10, int i11) {
        int measuredWidth;
        com.bytedance.adsdk.ugeno.QlQ.tU tUVar = (com.bytedance.adsdk.ugeno.QlQ.tU) view.getLayoutParams();
        int min = Math.min(Math.max(((i10 - tUVar.fzd()) - tUVar.pjf()) - this.LbE.Ry(view), tUVar.jC()), tUVar.BOt());
        long[] jArr = this.KN;
        if (jArr != null) {
            measuredWidth = Ry(jArr[i11]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        Ry(i11, makeMeasureSpec, makeMeasureSpec2, view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(View view, zJ zJVar, int i10, int i11, int i12, int i13) {
        com.bytedance.adsdk.ugeno.QlQ.tU tUVar = (com.bytedance.adsdk.ugeno.QlQ.tU) view.getLayoutParams();
        int alignItems = this.LbE.getAlignItems();
        if (tUVar.KN() != -1) {
            alignItems = tUVar.KN();
        }
        int i14 = zJVar.ISU;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.LbE.getFlexWrap() != 2) {
                    int i15 = i11 + i14;
                    view.layout(i10, (i15 - view.getMeasuredHeight()) - tUVar.pjf(), i12, i15 - tUVar.pjf());
                    return;
                }
                view.layout(i10, (i11 - i14) + view.getMeasuredHeight() + tUVar.fzd(), i12, (i13 - i14) + view.getMeasuredHeight() + tUVar.fzd());
                return;
            } else if (alignItems == 2) {
                int measuredHeight = (((i14 - view.getMeasuredHeight()) + tUVar.fzd()) - tUVar.pjf()) / 2;
                if (this.LbE.getFlexWrap() != 2) {
                    int i16 = i11 + measuredHeight;
                    view.layout(i10, i16, i12, view.getMeasuredHeight() + i16);
                    return;
                }
                int i17 = i11 - measuredHeight;
                view.layout(i10, i17, i12, view.getMeasuredHeight() + i17);
                return;
            } else if (alignItems == 3) {
                if (this.LbE.getFlexWrap() != 2) {
                    int max = Math.max(zJVar.AC - view.getBaseline(), tUVar.fzd());
                    view.layout(i10, i11 + max, i12, i13 + max);
                    return;
                }
                int max2 = Math.max((zJVar.AC - view.getMeasuredHeight()) + view.getBaseline(), tUVar.pjf());
                view.layout(i10, i11 - max2, i12, i13 - max2);
                return;
            } else if (alignItems != 4) {
                return;
            }
        }
        if (this.LbE.getFlexWrap() != 2) {
            view.layout(i10, i11 + tUVar.fzd(), i12, i13 + tUVar.fzd());
        } else {
            view.layout(i10, i11 - tUVar.pjf(), i12, i13 - tUVar.pjf());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(View view, zJ zJVar, boolean z10, int i10, int i11, int i12, int i13) {
        com.bytedance.adsdk.ugeno.QlQ.tU tUVar = (com.bytedance.adsdk.ugeno.QlQ.tU) view.getLayoutParams();
        int alignItems = this.LbE.getAlignItems();
        if (tUVar.KN() != -1) {
            alignItems = tUVar.KN();
        }
        int i14 = zJVar.ISU;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z10) {
                    view.layout(((i10 + i14) - view.getMeasuredWidth()) - tUVar.kj(), i11, ((i12 + i14) - view.getMeasuredWidth()) - tUVar.kj(), i13);
                    return;
                } else {
                    view.layout((i10 - i14) + view.getMeasuredWidth() + tUVar.yN(), i11, (i12 - i14) + view.getMeasuredWidth() + tUVar.yN(), i13);
                    return;
                }
            } else if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i14 - view.getMeasuredWidth()) + com.bytedance.adsdk.ugeno.ISU.KN.Ry(marginLayoutParams)) - com.bytedance.adsdk.ugeno.ISU.KN.tU(marginLayoutParams)) / 2;
                if (!z10) {
                    view.layout(i10 + measuredWidth, i11, i12 + measuredWidth, i13);
                    return;
                } else {
                    view.layout(i10 - measuredWidth, i11, i12 - measuredWidth, i13);
                    return;
                }
            } else if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z10) {
            view.layout(i10 + tUVar.yN(), i11, i12 + tUVar.yN(), i13);
        } else {
            view.layout(i10 - tUVar.kj(), i11, i12 - tUVar.kj(), i13);
        }
    }

    private void Ry(int i10, int i11, int i12, View view) {
        long[] jArr = this.tU;
        if (jArr != null) {
            jArr[i10] = tU(i11, i12);
        }
        long[] jArr2 = this.KN;
        if (jArr2 != null) {
            jArr2[i10] = tU(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
