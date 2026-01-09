package com.cv.lufick.qrgenratorpro.edit_qr_activity.edit_dots_qr;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.h;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class EditDotsItem extends com.mikepenz.fastadapter.items.a<EditDotsItem, ViewHolder> {
    Boolean circle;
    Context context;
    String imgPath;
    Boolean roundRect;
    Float scale;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<EditDotsItem> {
        FrameLayout frameLayout;
        ImageView imageView;

        public ViewHolder(View view) {
            super(view);
            this.imageView = (ImageView) view.findViewById(R.id.edit_dots_img_view);
            this.frameLayout = (FrameLayout) view.findViewById(R.id.edit_dots_frame);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(EditDotsItem editDotsItem, List list) {
            bindView2(editDotsItem, (List<Object>) list);
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(EditDotsItem editDotsItem, List<Object> list) {
            h u10 = com.bumptech.glide.b.u(editDotsItem.context);
            u10.u("file:///android_asset/dots/" + editDotsItem.imgPath).I0(this.imageView);
            if (editDotsItem.isSelected()) {
                ((com.mikepenz.fastadapter.items.a) editDotsItem).mEnabled = false;
                this.frameLayout.setBackgroundResource(R.drawable.qr_type_item_background);
                return;
            }
            ((com.mikepenz.fastadapter.items.a) editDotsItem).mEnabled = true;
            this.frameLayout.setBackgroundResource(0);
        }

        @Override // sg.b.f
        public void unbindView(EditDotsItem editDotsItem) {
            this.imageView.setImageBitmap(null);
        }
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.edit_dots_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.edit_dots;
    }

    public EditDotsItem withImgPath(String str, Context context, Boolean bool, Boolean bool2, Float f10) {
        this.imgPath = str;
        this.context = context;
        this.circle = bool;
        this.roundRect = bool2;
        this.scale = f10;
        return this;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
