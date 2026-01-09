package com.cv.docscanner.model;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.w4;
import g5.q7;
import java.util.List;
import sg.b;
import sg.l;
/* loaded from: classes2.dex */
public class BatchPageAdjustmentViewModel extends com.mikepenz.fastadapter.items.a<BatchPageAdjustmentViewModel, ViewHolder> implements bh.a<BatchPageAdjustmentViewModel, l> {
    public q7 newBatchEditModal;

    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<BatchPageAdjustmentViewModel> {
        ImageView thumbnail;
        TextView titleTxt;

        public ViewHolder(View view) {
            super(view);
            this.thumbnail = (ImageView) view.findViewById(R.id.imageView);
            this.titleTxt = (TextView) view.findViewById(R.id.name_txt);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(BatchPageAdjustmentViewModel batchPageAdjustmentViewModel, List list) {
            bindView2(batchPageAdjustmentViewModel, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(BatchPageAdjustmentViewModel batchPageAdjustmentViewModel) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(BatchPageAdjustmentViewModel batchPageAdjustmentViewModel, List<Object> list) {
            com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).u(batchPageAdjustmentViewModel.newBatchEditModal.l()).m0(w4.C0(batchPageAdjustmentViewModel.newBatchEditModal.l())).c().V0(0.1f).I0(this.thumbnail);
            this.titleTxt.setText(String.valueOf(getAbsoluteAdapterPosition() + 1));
        }
    }

    public BatchPageAdjustmentViewModel(q7 q7Var) {
        this.newBatchEditModal = q7Var;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.batch_page_adjustment_view_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    @Override // bh.a
    public boolean isDraggable() {
        return true;
    }

    /* renamed from: withIsDraggable */
    public BatchPageAdjustmentViewModel m2withIsDraggable(boolean z10) {
        return this;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
