package p4;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.common.SearchManager;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.p4;
import com.cv.lufick.common.helper.q3;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import h6.l;
import java.util.List;
import sg.b;
/* compiled from: SearchHistoryRecycleview.java */
/* loaded from: classes.dex */
public class e extends com.mikepenz.fastadapter.items.a<e, a> implements p4 {

    /* renamed from: c */
    SearchManager f50026c;

    /* renamed from: a */
    private boolean f50024a = false;

    /* renamed from: b */
    private ug.a f50025b = new ug.a();

    /* renamed from: d */
    int f50027d = 0;

    public e(SearchManager searchManager) {
        this.f50026c = searchManager;
        j();
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.search_history_recycleview;
    }

    @Override // sg.l
    public int getType() {
        return R.id.history_search_card_view;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: i */
    public a getViewHolder(View view) {
        return new a(view);
    }

    public void j() {
        this.f50025b.E0();
        this.f50025b.P0(CVDatabaseHandler.c2().i2());
        this.f50025b.T();
        this.f50024a = true;
    }

    public void l(int i10) {
        this.f50027d = i10;
        this.f50025b.T();
    }

    /* compiled from: SearchHistoryRecycleview.java */
    /* loaded from: classes.dex */
    public static class a extends b.f<e> {

        /* renamed from: b */
        RecyclerView f50028b;

        /* renamed from: c */
        CardView f50029c;

        /* renamed from: d */
        IconicsImageView f50030d;

        /* renamed from: e */
        TextView f50031e;

        /* compiled from: SearchHistoryRecycleview.java */
        /* renamed from: p4.e$a$a */
        /* loaded from: classes.dex */
        public class C0659a extends xg.a<com.mikepenz.fastadapter.items.a> {

            /* renamed from: a */
            final /* synthetic */ e f50032a;

            C0659a(e eVar) {
                a.this = r1;
                this.f50032a = eVar;
            }

            @Override // xg.a, xg.c
            public View a(RecyclerView.e0 e0Var) {
                if (e0Var instanceof l.a) {
                    return ((l.a) e0Var).f44275b;
                }
                return null;
            }

            @Override // xg.a
            /* renamed from: d */
            public void c(View view, int i10, sg.b<com.mikepenz.fastadapter.items.a> bVar, com.mikepenz.fastadapter.items.a aVar) {
                if (aVar instanceof l) {
                    this.f50032a.f50026c.p(((l) aVar).f44274a);
                }
            }
        }

        /* compiled from: SearchHistoryRecycleview.java */
        /* loaded from: classes.dex */
        public class b extends xg.e<com.mikepenz.fastadapter.items.a> {

            /* renamed from: a */
            final /* synthetic */ e f50034a;

            b(e eVar) {
                a.this = r1;
                this.f50034a = eVar;
            }

            @Override // xg.e, xg.c
            public View a(RecyclerView.e0 e0Var) {
                if (e0Var instanceof l.a) {
                    return ((l.a) e0Var).f44275b;
                }
                return null;
            }

            @Override // xg.e
            /* renamed from: d */
            public boolean c(View view, int i10, sg.b<com.mikepenz.fastadapter.items.a> bVar, com.mikepenz.fastadapter.items.a aVar) {
                if (aVar instanceof l) {
                    a.this.h(e0.l(view), i10, (l) aVar, this.f50034a.f50025b);
                    return false;
                }
                return false;
            }
        }

        public a(View view) {
            super(view);
            this.f50028b = (RecyclerView) view.findViewById(R.id.search_history_recycleview);
            this.f50031e = (TextView) view.findViewById(R.id.search_count_txt);
            this.f50029c = (CardView) view.findViewById(R.id.history_search_card_view);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.information_iconic_img);
            this.f50030d = iconicsImageView;
            iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon2.cmd_information));
            this.f50028b.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 0, false));
        }

        public /* synthetic */ void i(View view) {
            m(e0.l(view));
        }

        public static /* synthetic */ void j(l lVar, ug.a aVar, int i10, DialogInterface dialogInterface, int i11) {
            CVDatabaseHandler.c2().B0(lVar.f44274a);
            aVar.M0(i10);
        }

        @Override // sg.b.f
        /* renamed from: g */
        public void bindView(e eVar, List<Object> list) {
            if (eVar.f50027d > 0) {
                this.f50031e.setVisibility(0);
                TextView textView = this.f50031e;
                textView.setText(q3.e(R.string.results_count) + eVar.f50027d);
            } else {
                this.f50031e.setVisibility(8);
            }
            if (eVar.f50024a) {
                this.f50028b.setAdapter(eVar.f50025b);
                eVar.f50024a = false;
            }
            eVar.f50025b.n0(new C0659a(eVar));
            eVar.f50025b.n0(new b(eVar));
            this.f50030d.setOnClickListener(new p4.a(this));
        }

        void h(Activity activity, int i10, l lVar, ug.a aVar) {
            if (activity == null) {
                return;
            }
            bb.b bVar = new bb.b(activity);
            bVar.t(R.string.confirmation);
            bVar.d(false);
            bVar.i(q3.e(R.string.delete_confirm) + " ( " + lVar.f44274a + " )");
            bVar.p(R.string.delete, new p4.b(lVar, aVar, i10));
            bVar.k(R.string.cancel, new c());
            bVar.w();
        }

        void m(Activity activity) {
            if (activity == null) {
                return;
            }
            bb.b bVar = new bb.b(activity);
            bVar.d(false);
            bVar.i(q3.e(R.string.long_press_on_search));
            bVar.p(R.string.f11025ok, new d());
            bVar.w();
        }

        @Override // sg.b.f
        /* renamed from: n */
        public void unbindView(e eVar) {
        }
    }
}
