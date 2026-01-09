package h6;

import android.view.View;
import android.widget.ImageView;
import com.cv.docscanner.R;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.List;
import sg.b;
/* compiled from: TagsSettingModel.java */
/* loaded from: classes2.dex */
public class w extends com.mikepenz.fastadapter.items.a<w, a> {
    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.tag_setting_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.tag_setting_card;
    }

    /* compiled from: TagsSettingModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<w> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f44321b;

        public a(View view) {
            super(view);
            this.f44321b = (ImageView) view.findViewById(R.id.setting_icon);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(w wVar, List<Object> list) {
            this.f44321b.setImageDrawable(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon.cmd_close).F(20).c(com.lufick.globalappsmodule.theme.b.f30230n).k(com.lufick.globalappsmodule.theme.b.f30222f).D(3).L(10));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(w wVar) {
        }
    }
}
