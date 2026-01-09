package y4;

import android.view.View;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.p4;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: ConversionFileListModal.java */
/* loaded from: classes2.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0751a> implements p4 {
    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0751a getViewHolder(View view) {
        return new C0751a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_conversion_file_list_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_conversion_list_layout;
    }

    /* compiled from: ConversionFileListModal.java */
    /* renamed from: y4.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0751a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        IconicsImageView f55034b;

        public C0751a(View view) {
            super(view);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.icon_img);
            this.f55034b = iconicsImageView;
            iconicsImageView.setIcon(k2.d(CommunityMaterial.Icon.cmd_chevron_right, 28, 8).k(com.lufick.globalappsmodule.theme.b.f30222f));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
        }
    }
}
