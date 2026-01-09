package l6;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: BSInfoBulletItem.java */
/* loaded from: classes2.dex */
public class f extends l6.a {

    /* renamed from: a  reason: collision with root package name */
    String f48294a;

    /* renamed from: b  reason: collision with root package name */
    int f48295b;

    /* renamed from: c  reason: collision with root package name */
    dh.c f48296c;

    public f(String str) {
        this.f48295b = com.lufick.globalappsmodule.theme.b.f30222f;
        this.f48294a = str;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    public f g(dh.c cVar) {
        this.f48296c = cVar;
        return this;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottomsheetbuilder_list_bullet_point_custom;
    }

    @Override // sg.l
    public int getType() {
        return R.id.divider_bullet_layout;
    }

    public f(String str, int i10) {
        int[] iArr = com.lufick.globalappsmodule.theme.b.f30217a;
        this.f48294a = str;
        this.f48295b = i10;
    }

    /* compiled from: BSInfoBulletItem.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<f> {

        /* renamed from: b  reason: collision with root package name */
        TextView f48297b;

        /* renamed from: c  reason: collision with root package name */
        IconicsImageView f48298c;

        a(View view) {
            super(view);
            this.f48297b = (TextView) view.findViewById(R.id.divider_text);
            this.f48298c = (IconicsImageView) view.findViewById(R.id.info_icon);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(f fVar, List<Object> list) {
            this.f48297b.setText(fVar.f48294a);
            this.f48297b.setTextColor(fVar.f48295b);
            dh.c cVar = fVar.f48296c;
            if (cVar != null) {
                this.f48298c.setIcon(cVar);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(f fVar) {
        }
    }
}
