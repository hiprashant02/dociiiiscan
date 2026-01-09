package com.cv.docscanner.model;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class RecognizeBottomMenuModel extends com.mikepenz.fastadapter.items.a<RecognizeBottomMenuModel, ViewHolder> {

    /* renamed from: id  reason: collision with root package name */
    public int f12223id;
    public RecognizeMenuEnum recognizeMenuEnum;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<RecognizeBottomMenuModel> {
        ImageView imageSourceView;
        TextView name;

        public ViewHolder(View view) {
            super(view);
            this.name = (TextView) view.findViewById(R.id.label);
            this.imageSourceView = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(RecognizeBottomMenuModel recognizeBottomMenuModel, List list) {
            bindView2(recognizeBottomMenuModel, (List<Object>) list);
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(RecognizeBottomMenuModel recognizeBottomMenuModel, List<Object> list) {
            this.name.setText(recognizeBottomMenuModel.recognizeMenuEnum.getName());
            this.imageSourceView.setImageDrawable(k2.i(recognizeBottomMenuModel.recognizeMenuEnum.getIcon()));
        }

        @Override // sg.b.f
        public void unbindView(RecognizeBottomMenuModel recognizeBottomMenuModel) {
            this.name.setText((CharSequence) null);
        }
    }

    public RecognizeBottomMenuModel(int i10, RecognizeMenuEnum recognizeMenuEnum) {
        this.f12223id = i10;
        this.recognizeMenuEnum = recognizeMenuEnum;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.recognize_menu_item;
    }

    public RecognizeMenuEnum getRecognizeMenuEnum() {
        return this.recognizeMenuEnum;
    }

    @Override // sg.l
    public int getType() {
        return this.f12223id;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
