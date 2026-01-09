package com.cv.lufick.common.model;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.NewBatchEditorActivity;
import com.cv.lufick.common.enums.BottomItemsEnum;
import com.cv.lufick.common.helper.k2;
import java.util.List;
import sg.b;
/* compiled from: BatchEditorCropListModal.java */
/* loaded from: classes2.dex */
public class b extends com.mikepenz.fastadapter.items.a<b, a> {

    /* renamed from: a  reason: collision with root package name */
    public BottomItemsEnum f13785a;

    /* renamed from: b  reason: collision with root package name */
    NewBatchEditorActivity f13786b;

    public b(BottomItemsEnum bottomItemsEnum, NewBatchEditorActivity newBatchEditorActivity) {
        this.f13785a = bottomItemsEnum;
        this.f13786b = newBatchEditorActivity;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottom_recycle_view_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: BatchEditorCropListModal.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<b> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f13787b;

        /* renamed from: c  reason: collision with root package name */
        TextView f13788c;

        /* renamed from: d  reason: collision with root package name */
        View f13789d;

        public a(View view) {
            super(view);
            this.f13789d = view;
            this.f13787b = (ImageView) view.findViewById(R.id.icon_image);
            this.f13788c = (TextView) view.findViewById(R.id.icon_name);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(b bVar, List<Object> list) {
            this.f13788c.setText(bVar.f13785a.toString());
            if (bVar.isSelected()) {
                this.f13788c.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                this.f13787b.setImageDrawable(k2.i(bVar.f13785a.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30219c).D(8));
            } else {
                this.f13788c.setTextColor(com.lufick.globalappsmodule.theme.b.f30222f);
                this.f13787b.setImageDrawable(k2.i(bVar.f13785a.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30222f).D(8));
            }
            if (!bVar.f13786b.f11272r.f43309b) {
                this.f13789d.setAlpha(1.0f);
            } else {
                this.f13789d.setAlpha(0.6f);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(b bVar) {
        }
    }
}
