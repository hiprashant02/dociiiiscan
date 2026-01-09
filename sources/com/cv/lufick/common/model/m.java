package com.cv.lufick.common.model;

import android.view.View;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* compiled from: DeviderModel.java */
/* loaded from: classes2.dex */
public class m extends com.mikepenz.fastadapter.items.a<m, a> {
    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_devider_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.deviderContainer;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isSelectable() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: DeviderModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<m> {
        public a(View view) {
            super(view);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(m mVar) {
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(m mVar, List<Object> list) {
        }
    }
}
