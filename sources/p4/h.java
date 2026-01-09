package p4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.activity.TagActivity;
import com.cv.docscanner.model.TagsAddNewModel;
import com.cv.lufick.common.helper.a0;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.p4;
import com.cv.lufick.common.misc.t;
import g5.g8;
import h6.v;
import h6.w;
import java.util.ArrayList;
import java.util.List;
import sg.b;
import sg.l;
import xg.k;
/* compiled from: TagsHorizontalView.java */
/* loaded from: classes.dex */
public class h extends com.mikepenz.fastadapter.items.a<h, a> implements p4, bh.a {

    /* renamed from: a */
    public com.cv.docscanner.common.a f50037a;

    /* renamed from: b */
    public List<com.mikepenz.fastadapter.items.a> f50038b = new ArrayList();

    /* renamed from: c */
    private boolean f50039c = false;

    public h(com.cv.docscanner.common.a aVar) {
        this.f50037a = aVar;
        i();
    }

    private void j() {
        s6.a.f52285a = com.cv.lufick.common.model.f.f13847d;
        to.c.d().p(new t());
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.tags_horinzontal_view;
    }

    @Override // sg.l
    public int getType() {
        return R.id.tag_line_view;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public a getViewHolder(View view) {
        return new a(view);
    }

    public void i() {
        boolean d10 = com.cv.lufick.common.helper.c.d().f().d("recent_item_key", true);
        boolean d11 = com.cv.lufick.common.helper.c.d().f().d("favourite_item_key", true);
        this.f50038b.clear();
        this.f50038b.add(new v(com.cv.lufick.common.model.f.f13847d));
        if (d10) {
            this.f50038b.add(new v(com.cv.lufick.common.model.f.f13849f));
        } else if (s6.a.f52285a == com.cv.lufick.common.model.f.f13849f) {
            j();
        }
        if (d11) {
            this.f50038b.add(new v(com.cv.lufick.common.model.f.f13848e));
        } else if (s6.a.f52285a == com.cv.lufick.common.model.f.f13848e) {
            j();
        }
        this.f50038b.add(new f().withSelectable(false).withEnabled(false));
        this.f50038b.addAll(n6.g.q());
        if (s6.a.f52285a != null) {
            int indexOf = this.f50038b.indexOf(new v(s6.a.f52285a));
            if (indexOf != -1) {
                v vVar = (v) this.f50038b.get(indexOf);
                s6.a.f52285a = vVar.f44302a;
                vVar.withSetSelected(true);
            }
        }
        this.f50038b.add(new TagsAddNewModel().withSelectable(false));
        this.f50038b.add(new w().withSelectable(false));
        this.f50039c = true;
    }

    @Override // bh.a
    public boolean isDraggable() {
        return false;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isSelectable() {
        return false;
    }

    /* compiled from: TagsHorizontalView.java */
    /* loaded from: classes.dex */
    public static class a extends b.f<h> {

        /* renamed from: b */
        RecyclerView f50040b;

        /* renamed from: c */
        ug.a f50041c;

        /* renamed from: d */
        boolean f50042d;

        /* compiled from: TagsHorizontalView.java */
        /* renamed from: p4.h$a$a */
        /* loaded from: classes.dex */
        public class C0660a implements xg.h, k {

            /* renamed from: a */
            final /* synthetic */ h f50043a;

            C0660a(h hVar) {
                a.this = r1;
                this.f50043a = hVar;
            }

            @Override // xg.k
            public boolean f(View view, sg.c cVar, l lVar, int i10) {
                return false;
            }

            @Override // xg.h
            public boolean k(View view, sg.c cVar, l lVar, int i10) {
                if (lVar instanceof w) {
                    a.this.f(view.getContext(), this.f50043a);
                    return true;
                } else if (lVar instanceof TagsAddNewModel) {
                    a.this.h(view);
                    return false;
                } else if (lVar instanceof v) {
                    v vVar = (v) lVar;
                    if (vVar.f44302a.f13850a == 1) {
                        g8.e();
                    }
                    if (vVar.f44302a != s6.a.f52285a) {
                        a0.a(a.this.f50040b, i10);
                        this.f50043a.f50037a.e(vVar.f44302a);
                        return false;
                    }
                    return false;
                } else {
                    return false;
                }
            }
        }

        public a(View view) {
            super(view);
            this.f50040b = (RecyclerView) view.findViewById(R.id.tags_horizontal_Recycle_view);
            this.f50041c = new ug.a();
            this.f50040b.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 0, false));
            this.f50040b.setAdapter(this.f50041c);
            this.f50041c.z0(true);
            this.f50041c.p0(false);
            this.f50041c.y0(true);
            this.f50041c.m0(false);
            this.f50042d = true;
        }

        public /* synthetic */ boolean g(View view, sg.c cVar, l lVar, int i10) {
            h(view);
            return false;
        }

        public void h(View view) {
            Activity l10 = e0.l(view);
            if (l10 instanceof AppMainActivity) {
                AppMainActivity appMainActivity = (AppMainActivity) l10;
                appMainActivity.startActivity(new Intent(appMainActivity, TagActivity.class));
            }
        }

        private void i(List<com.mikepenz.fastadapter.items.a> list) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                try {
                    if (list.get(i10).isSelected()) {
                        if (i10 > 2) {
                            this.f50040b.t1(i10);
                            return;
                        }
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
        }

        private void j(Context context) {
            new MaterialDialog.e(context).k(R.string.tag_disable_info).L(R.string.f11025ok).P();
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void bindView(h hVar, List<Object> list) {
            if (hVar.f50039c || this.f50042d) {
                this.f50041c.E0();
                this.f50041c.C0(hVar.f50038b);
                i(hVar.f50038b);
                hVar.f50039c = false;
                this.f50042d = false;
            }
            this.f50041c.q0(new C0660a(hVar));
            this.f50041c.r0(new g(this));
        }

        public void f(Context context, h hVar) {
            com.cv.lufick.common.helper.c.d().f().k("tag_item_key", false);
            hVar.f50037a.e(com.cv.lufick.common.model.f.f13847d);
            j(context);
        }

        @Override // sg.b.f
        /* renamed from: k */
        public void unbindView(h hVar) {
        }
    }
}
