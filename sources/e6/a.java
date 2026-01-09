package e6;

import android.view.View;
import android.widget.ImageView;
import com.cv.docscanner.R;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import dh.c;
import java.util.List;
import sg.b;
/* compiled from: AddAccountRowModel.java */
/* loaded from: classes2.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0514a> {
    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0514a getViewHolder(View view) {
        return new C0514a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.add_account_row_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.add_account_parent_layout;
    }

    /* compiled from: AddAccountRowModel.java */
    /* renamed from: e6.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0514a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f41904b;

        public C0514a(View view) {
            super(view);
            this.f41904b = (ImageView) view.findViewById(R.id.cloud_logo);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            this.f41904b.setImageDrawable(new c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon.cmd_account_plus).k(com.lufick.globalappsmodule.theme.b.f()).D(4).L(24));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
        }
    }
}
