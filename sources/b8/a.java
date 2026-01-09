package b8;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.w4;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import dh.c;
import java.util.List;
import sg.b;
/* compiled from: CopiedItemModel.java */
/* loaded from: classes2.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0114a> {

    /* renamed from: a  reason: collision with root package name */
    private String f7611a;

    public String g() {
        return this.f7611a;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.copied_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.copied_item_view_lauout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public C0114a getViewHolder(View view) {
        return new C0114a(view);
    }

    public void i(String str) {
        this.f7611a = str;
    }

    /* compiled from: CopiedItemModel.java */
    /* renamed from: b8.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0114a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        public ImageView f7612b;

        /* renamed from: c  reason: collision with root package name */
        public ImageButton f7613c;

        /* renamed from: d  reason: collision with root package name */
        public ImageButton f7614d;

        /* renamed from: e  reason: collision with root package name */
        public ImageButton f7615e;

        /* renamed from: f  reason: collision with root package name */
        public RelativeLayout f7616f;

        public C0114a(View view) {
            super(view);
            this.f7612b = (ImageView) view.findViewById(R.id.copied_item_view);
            this.f7616f = (RelativeLayout) view.findViewById(R.id.copied_item_view_lauout);
            this.f7613c = (ImageButton) view.findViewById(R.id.copied_item_view_paste);
            this.f7614d = (ImageButton) view.findViewById(R.id.copied_item_view_save);
            this.f7615e = (ImageButton) view.findViewById(R.id.copied_item_view_delete);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            com.bumptech.glide.b.u(this.f7612b.getContext()).u(aVar.f7611a).m0(w4.C0(aVar.f7611a)).I0(this.f7612b);
            this.f7613c.setImageDrawable(new c(this.f7612b.getContext(), CommunityMaterial.Icon.cmd_clipboard_text_outline).D(3).k(com.lufick.globalappsmodule.theme.b.f30222f));
            this.f7614d.setImageDrawable(new c(this.f7612b.getContext(), CommunityMaterial.Icon2.cmd_image_move).D(2).k(com.lufick.globalappsmodule.theme.b.f30222f));
            this.f7615e.setImageDrawable(new c(this.f7612b.getContext(), CommunityMaterial.Icon3.cmd_trash_can_outline).D(3).k(com.lufick.globalappsmodule.theme.b.f30222f));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
        }
    }
}
