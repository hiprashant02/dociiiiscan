package com.cv.lufick.common.helper;

import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.p;
import com.cv.lufick.common.helper.v2;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: BucketColorHelper.java */
/* loaded from: classes2.dex */
public class p {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BucketColorHelper.java */
    /* loaded from: classes2.dex */
    public class a implements xg.h<com.cv.lufick.common.model.g> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.cv.lufick.common.model.e f13555a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AppMainActivity f13556b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ sg.b f13557c;

        a(com.cv.lufick.common.model.e eVar, AppMainActivity appMainActivity, sg.b bVar) {
            this.f13555a = eVar;
            this.f13556b = appMainActivity;
            this.f13557c = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(com.cv.lufick.common.model.g gVar, sg.b bVar, int i10, int i11) {
            gVar.g(i11);
            bVar.U(i10);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x001c -> B:16:0x001f). Please submit an issue!!! */
        @Override // xg.h
        /* renamed from: c */
        public boolean k(View view, sg.c<com.cv.lufick.common.model.g> cVar, final com.cv.lufick.common.model.g gVar, final int i10) {
            int i11;
            if (gVar.f13858b) {
                try {
                    if (this.f13555a.h() != null) {
                        i11 = Integer.parseInt(this.f13555a.h());
                    } else {
                        i11 = com.lufick.globalappsmodule.theme.b.d();
                    }
                } catch (Exception unused) {
                    i11 = -16776961;
                }
                try {
                    androidx.fragment.app.w supportFragmentManager = this.f13556b.getSupportFragmentManager();
                    final sg.b bVar = this.f13557c;
                    v2.b(i11, supportFragmentManager, new v2.b() { // from class: com.cv.lufick.common.helper.o
                        @Override // com.cv.lufick.common.helper.v2.b
                        public final void a(int i12) {
                            p.a.b(com.cv.lufick.common.model.g.this, bVar, i10, i12);
                        }
                    });
                    return true;
                } catch (Exception e10) {
                    o6.a.h(e10);
                    return true;
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(sg.b bVar, com.cv.lufick.common.model.e eVar, b0 b0Var, AppMainActivity appMainActivity, DialogInterface dialogInterface, int i10) {
        yg.a aVar = (yg.a) bVar.A(yg.a.class);
        if (aVar != null && aVar.v().size() > 0) {
            com.cv.lufick.common.model.g gVar = (com.cv.lufick.common.model.g) new ArrayList(aVar.v()).get(0);
            if (!gVar.f13858b) {
                eVar.A(Integer.toString(gVar.f13857a));
            } else {
                eVar.A(Integer.toString(gVar.f13857a));
            }
            CVDatabaseHandler.c2().c(eVar);
            b0Var.a();
            return;
        }
        Toast.makeText(appMainActivity, (int) R.string.pls_select_color, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(com.cv.lufick.common.model.e eVar, b0 b0Var, DialogInterface dialogInterface, int i10) {
        eVar.A(null);
        CVDatabaseHandler.c2().c(eVar);
        b0Var.a();
    }

    public static void g(final AppMainActivity appMainActivity, final com.cv.lufick.common.model.e eVar, final b0 b0Var) {
        int f10;
        View inflate = LayoutInflater.from(appMainActivity).inflate(R.layout.set_bucket_color_dialog, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.color_list_recyclerview);
        tg.a aVar = new tg.a();
        final sg.b l02 = sg.b.l0(aVar);
        l02.z0(true);
        l02.y0(true);
        l02.m0(false);
        l02.p0(false);
        Iterator<Integer> it2 = z.q().iterator();
        while (it2.hasNext()) {
            aVar.d(new com.cv.lufick.common.model.g(it2.next().intValue(), false));
        }
        aVar.d(new com.cv.lufick.common.model.g(com.lufick.globalappsmodule.theme.b.f30219c, true));
        boolean z10 = false;
        for (Item item : aVar.l()) {
            if (w4.K(String.valueOf(item.f13857a), eVar.h())) {
                item.withSetSelected(true);
                z10 = true;
            }
        }
        if (!z10 && (f10 = aVar.f() - 1) >= 0) {
            try {
                com.cv.lufick.common.model.g gVar = (com.cv.lufick.common.model.g) aVar.m(f10);
                gVar.g(Integer.parseInt(eVar.h()));
                gVar.withSetSelected(true);
            } catch (Exception unused) {
            }
        }
        l02.q0(new a(eVar, appMainActivity, l02));
        recyclerView.setLayoutManager(new GridLayoutManager(appMainActivity, 4));
        recyclerView.setAdapter(l02);
        bb.b k10 = new bb.b(appMainActivity).v(inflate).t(R.string.select_color).d(false).p(R.string.apply, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.common.helper.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                p.d(sg.b.this, eVar, b0Var, appMainActivity, dialogInterface, i10);
            }
        }).k(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.common.helper.m
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        });
        if (!TextUtils.isEmpty(eVar.h())) {
            k10.m(R.string.remove, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.common.helper.n
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    p.f(com.cv.lufick.common.model.e.this, b0Var, dialogInterface, i10);
                }
            });
        }
        k10.w();
    }
}
