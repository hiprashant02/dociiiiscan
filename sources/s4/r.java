package s4;

import android.view.View;
import com.cv.docscanner.R;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: SocialIconAdapter.java */
/* loaded from: classes.dex */
public class r extends com.mikepenz.fastadapter.items.a<r, a> {

    /* renamed from: a  reason: collision with root package name */
    dh.c f52266a;

    /* renamed from: b  reason: collision with root package name */
    int f52267b;

    public r(dh.c cVar) {
        this.f52266a = cVar;
    }

    public int f() {
        return this.f52267b;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_social_icon;
    }

    @Override // sg.l
    public int getType() {
        return R.id.social_parent;
    }

    public r h(int i10) {
        this.f52267b = i10;
        return this;
    }

    /* compiled from: SocialIconAdapter.java */
    /* loaded from: classes.dex */
    public class a extends b.f<r> {

        /* renamed from: b  reason: collision with root package name */
        IconicsImageView f52268b;

        public a(View view) {
            super(view);
            this.f52268b = (IconicsImageView) view.findViewById(R.id.facebook_icon);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(r rVar, List list) {
            this.f52268b.setIcon(rVar.f52266a);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(r rVar) {
        }
    }
}
