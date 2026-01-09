package com.bytedance.sdk.openadsdk.zJ;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class KN extends ScrollView {
    private final BOt Ry;
    private final com.bytedance.sdk.openadsdk.core.QlQ.QlQ tU;

    public KN(Context context, BOt bOt) {
        super(context);
        this.Ry = bOt;
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        this.tU = qlQ;
        qlQ.setOrientation(1);
        addView(qlQ, new FrameLayout.LayoutParams(-1, -2));
        if (bOt.jC() == 0) {
            Ry();
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setVerticalScrollBarEnabled(false);
    }

    private void Ry() {
        if (this.Ry.jC() != 0) {
            return;
        }
        this.Ry.Ry(uV.zJ(getContext()), uV.LbE(getContext()));
    }

    private void tU(List<FilterWord> list) {
        float f10;
        this.tU.removeAllViews();
        for (int i10 = 0; i10 < list.size(); i10++) {
            FilterWord filterWord = list.get(i10);
            if (filterWord != null) {
                this.tU.addView(new ISU(getContext(), filterWord, this.Ry));
            }
            if (i10 < list.size() - 1) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                Context context = getContext();
                if (this.Ry.QM()) {
                    f10 = 16.0f;
                } else {
                    f10 = 8.0f;
                }
                int zJ = uV.zJ(context, f10);
                layoutParams.topMargin = zJ;
                layoutParams.bottomMargin = zJ;
                this.tU.addView(new jOT(getContext()), layoutParams);
            }
        }
    }

    private static List<FilterWord> zJ(List<FilterWord> list) {
        if (list != null && !list.isEmpty()) {
            int i10 = 0;
            int i11 = -1;
            for (int i12 = 0; i12 < list.size(); i12++) {
                if (list.get(i12).hasSecondOptions()) {
                    i11 = i12;
                }
            }
            if (i11 != -1 && i11 <= list.size()) {
                i10 = i11;
            }
            FilterWord filterWord = list.get(i10);
            Iterator<FilterWord> it2 = list.iterator();
            while (it2.hasNext()) {
                FilterWord next = it2.next();
                if (!next.hasSecondOptions()) {
                    filterWord.addOption(next);
                    it2.remove();
                }
            }
            return list;
        }
        return null;
    }

    public void Ry(List<FilterWord> list) {
        List<FilterWord> zJ = zJ(list);
        if (zJ == null) {
            return;
        }
        tU(zJ);
    }
}
