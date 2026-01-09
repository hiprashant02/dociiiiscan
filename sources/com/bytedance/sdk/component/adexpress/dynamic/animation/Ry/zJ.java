package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes.dex */
public class zJ {
    private static volatile zJ Ry;

    private zJ() {
    }

    public static zJ Ry() {
        if (Ry == null) {
            synchronized (zJ.class) {
                if (Ry == null) {
                    Ry = new zJ();
                }
            }
        }
        return Ry;
    }

    public LbE Ry(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        if (ry == null) {
            return null;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).setClipChildren(false);
        }
        if (view.getParent().getParent() != null) {
            ((ViewGroup) view.getParent().getParent()).setClipChildren(false);
        }
        if ("scale".equals(ry.QM())) {
            return new jOT(view, ry);
        }
        if ("translate".equals(ry.QM())) {
            return new kj(view, ry);
        }
        if ("ripple".equals(ry.QM())) {
            return new jC(view, ry);
        }
        if ("marquee".equals(ry.QM())) {
            return new ISU(view, ry);
        }
        if ("waggle".equals(ry.QM())) {
            return new pjf(view, ry);
        }
        if ("shine".equals(ry.QM())) {
            return new AC(view, ry);
        }
        if ("swing".equals(ry.QM())) {
            return new fzd(view, ry);
        }
        if ("fade".equals(ry.QM())) {
            return new Ry(view, ry);
        }
        if ("rubIn".equals(ry.QM())) {
            return new BOt(view, ry);
        }
        if ("rotate".equals(ry.QM())) {
            return new QM(view, ry);
        }
        if ("cutIn".equals(ry.QM())) {
            return new KN(view, ry);
        }
        if ("stretch".equals(ry.QM())) {
            return new yN(view, ry);
        }
        if ("bounce".equals(ry.QM())) {
            return new QlQ(view, ry);
        }
        return null;
    }
}
