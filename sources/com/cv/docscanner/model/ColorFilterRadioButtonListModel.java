package com.cv.docscanner.model;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class ColorFilterRadioButtonListModel extends com.mikepenz.fastadapter.items.a<ColorFilterRadioButtonListModel, ViewHolder> {
    public ColorOptionEnum colorOptionEnum;
    public int imageSrc;

    /* loaded from: classes2.dex */
    public class ViewHolder extends b.f<ColorFilterRadioButtonListModel> {
        MaterialCardView imageCard;
        TextView pdfImageName;
        ImageView thumbnail;

        public ViewHolder(View view) {
            super(view);
            this.thumbnail = (ImageView) view.findViewById(R.id.thumbnail);
            this.pdfImageName = (TextView) view.findViewById(R.id.pdfImageName);
            this.imageCard = (MaterialCardView) view.findViewById(R.id.imageCard);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(ColorFilterRadioButtonListModel colorFilterRadioButtonListModel, List list) {
            bindView2(colorFilterRadioButtonListModel, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(ColorFilterRadioButtonListModel colorFilterRadioButtonListModel) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(ColorFilterRadioButtonListModel colorFilterRadioButtonListModel, List<Object> list) {
            this.thumbnail.setImageResource(colorFilterRadioButtonListModel.imageSrc);
            this.pdfImageName.setText(colorFilterRadioButtonListModel.colorOptionEnum.getName());
            if (colorFilterRadioButtonListModel.isSelected()) {
                this.imageCard.setStrokeWidth(q3.c(2));
                this.imageCard.setStrokeColor(com.lufick.globalappsmodule.theme.b.f());
                return;
            }
            this.imageCard.setStrokeWidth(q3.c(1));
            this.imageCard.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30230n);
        }
    }

    public ColorFilterRadioButtonListModel(ColorOptionEnum colorOptionEnum, int i10) {
        this.imageSrc = i10;
        this.colorOptionEnum = colorOptionEnum;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_color_filter_list_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.imageCard;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
