package com.cv.lufick.qrgenratorpro.edit_qr_activity.edit_color_qr;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.h;
import com.cv.docscanner.R;
import com.cv.lufick.qrgenratorpro.qr_frame_data.GradientColor;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class ColorItem extends com.mikepenz.fastadapter.items.a<ColorItem, ViewHolder> {
    String color = "#FFFFFF";
    Context context;
    GradientColor gradientColor;
    String imgPath;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<ColorItem> {
        FrameLayout colorBackgroundFrame;
        FrameLayout frameLayout;
        ImageView gradientImage;

        public ViewHolder(View view) {
            super(view);
            this.frameLayout = (FrameLayout) view.findViewById(R.id.color);
            this.colorBackgroundFrame = (FrameLayout) view.findViewById(R.id.color_background);
            this.gradientImage = (ImageView) view.findViewById(R.id.gradient_image);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(ColorItem colorItem, List list) {
            bindView2(colorItem, (List<Object>) list);
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(ColorItem colorItem, List<Object> list) {
            this.frameLayout.setBackgroundColor(Color.parseColor(colorItem.color));
            if (colorItem.isSelected()) {
                ((com.mikepenz.fastadapter.items.a) colorItem).mEnabled = false;
                this.colorBackgroundFrame.setBackgroundResource(R.drawable.qr_type_item_background);
            } else {
                ((com.mikepenz.fastadapter.items.a) colorItem).mEnabled = true;
                this.colorBackgroundFrame.setBackgroundResource(R.drawable.edit_qr_color_background);
            }
            if (!TextUtils.isEmpty(colorItem.imgPath)) {
                this.gradientImage.setVisibility(0);
                h u10 = com.bumptech.glide.b.u(colorItem.context);
                u10.u("file:///android_asset/gradient/" + colorItem.imgPath).I0(this.gradientImage);
                return;
            }
            this.gradientImage.setVisibility(8);
        }

        @Override // sg.b.f
        public void unbindView(ColorItem colorItem) {
            this.frameLayout.setBackgroundColor(0);
        }
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.edit_qr_color_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.color_item;
    }

    public ColorItem withGradientColor(Context context, GradientColor gradientColor, String str) {
        this.gradientColor = gradientColor;
        this.imgPath = str;
        this.context = context;
        return this;
    }

    public ColorItem withSolidColor(String str) {
        this.color = str;
        return this;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
