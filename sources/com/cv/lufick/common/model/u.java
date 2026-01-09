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
/* compiled from: NewBatchBottomViewModal.java */
/* loaded from: classes2.dex */
public class u extends com.mikepenz.fastadapter.items.a<u, a> {

    /* renamed from: a  reason: collision with root package name */
    public BottomItemsEnum f13991a;

    /* renamed from: b  reason: collision with root package name */
    NewBatchEditorActivity f13992b;

    public u(BottomItemsEnum bottomItemsEnum, NewBatchEditorActivity newBatchEditorActivity) {
        this.f13991a = bottomItemsEnum;
        this.f13992b = newBatchEditorActivity;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.new_batch_bottom_view_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: NewBatchBottomViewModal.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<u> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f13993b;

        /* renamed from: c  reason: collision with root package name */
        TextView f13994c;

        /* renamed from: d  reason: collision with root package name */
        View f13995d;

        public a(View view) {
            super(view);
            this.f13995d = view;
            this.f13993b = (ImageView) view.findViewById(R.id.icon_image);
            this.f13994c = (TextView) view.findViewById(R.id.icon_name);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(u uVar, List<Object> list) {
            this.f13994c.setText(uVar.f13991a.toString());
            if (uVar.isSelected() && uVar.f13991a == BottomItemsEnum.COLOR) {
                this.f13994c.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                this.f13993b.setImageDrawable(k2.i(uVar.f13991a.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30219c).D(6));
            } else {
                this.f13994c.setTextColor(com.lufick.globalappsmodule.theme.b.f30222f);
                this.f13993b.setImageDrawable(k2.i(uVar.f13991a.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30222f).D(6));
            }
            if (!uVar.f13992b.f11272r.f43309b) {
                this.f13995d.setAlpha(1.0f);
                this.f13995d.setEnabled(true);
                return;
            }
            this.f13995d.setAlpha(0.6f);
            this.f13995d.setEnabled(false);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(u uVar) {
        }
    }
}
