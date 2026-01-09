package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.lufick.common.misc.j;
import java.util.List;
import q7.b;
import tg.a;
/* loaded from: classes2.dex */
public class SPEHRecycler extends RecyclerView {
    public SPEHRecycler(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int L1(b bVar, List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (bVar.f50958c == ((b) list.get(i10)).f50958c) {
                return i10;
            }
        }
        return -1;
    }

    public void M1(b bVar, a aVar) {
        List l10 = aVar.l();
        int L1 = L1(bVar, l10);
        int size = l10.size();
        int min = Math.min(L1 + 1, size);
        if (size == min) {
            return;
        }
        C1(min);
    }

    public SPEHRecycler(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        linearLayoutManager.L2(0);
        setLayoutManager(linearLayoutManager);
        setAdapter(new j());
    }
}
