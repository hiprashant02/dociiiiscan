package com.cv.docscanner.collage;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.model.p;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.util.ArrayList;
import java.util.Set;
import sg.l;
import sg.o;
/* loaded from: classes2.dex */
public class DocImages extends com.cv.lufick.common.activity.b {

    /* renamed from: i  reason: collision with root package name */
    public static String f11850i = "DOCIMAGES";

    /* renamed from: a  reason: collision with root package name */
    RecyclerView f11851a;

    /* renamed from: c  reason: collision with root package name */
    Toolbar f11853c;

    /* renamed from: d  reason: collision with root package name */
    TextView f11854d;

    /* renamed from: e  reason: collision with root package name */
    TextView f11855e;

    /* renamed from: f  reason: collision with root package name */
    ug.a<w4.c> f11856f;

    /* renamed from: g  reason: collision with root package name */
    yg.a<w4.c> f11857g;

    /* renamed from: b  reason: collision with root package name */
    boolean f11852b = false;

    /* renamed from: h  reason: collision with root package name */
    int f11858h = 0;

    private void Q() {
        this.f11851a.setLayoutManager(new GridLayoutManager(this, h6.a.c(this)));
        this.f11851a.setItemAnimator(new androidx.recyclerview.widget.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean S(View view, sg.c cVar, w4.c cVar2, int i10) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(w4.c cVar, boolean z10) {
        U(cVar);
    }

    private void U(w4.c cVar) {
        try {
            yg.a<w4.c> aVar = (yg.a) this.f11856f.A(yg.a.class);
            this.f11857g = aVar;
            if (aVar != null && cVar != null) {
                if (aVar.v().size() <= this.f11858h) {
                    TextView textView = this.f11854d;
                    textView.setText(this.f11857g.v().size() + TokenAuthenticationScheme.SCHEME_DELIMITER + getResources().getString(R.string.selected_count));
                } else {
                    cVar.withSetSelected(false);
                    Toast.makeText(this, getResources().getString(R.string.max_selection_image_message, Integer.valueOf(this.f11858h)), 0).show();
                }
            } else {
                Toast.makeText(this, q3.e(R.string.something_went_wrong), 0).show();
                finish();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        Intent intent = new Intent();
        yg.a<w4.c> aVar = (yg.a) this.f11856f.A(yg.a.class);
        this.f11857g = aVar;
        Set<w4.c> v10 = aVar.v();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (w4.c cVar : v10) {
            arrayList.add(cVar.f());
        }
        intent.putParcelableArrayListExtra(f11850i, arrayList);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(View view) {
        finish();
    }

    ArrayList<w4.c> R() {
        ArrayList<w4.c> arrayList = new ArrayList<>();
        try {
            ArrayList<p> u12 = CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(-1L, Boolean.FALSE));
            String i10 = x3.i(com.cv.lufick.common.helper.c.d());
            File P = p.P(i10);
            File f10 = p.f(i10);
            for (int i11 = 0; i11 < u12.size(); i11++) {
                if (u12.get(i11).R(P, f10).exists()) {
                    w4.c cVar = new w4.c();
                    cVar.i(u12.get(i11));
                    arrayList.add(cVar);
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return arrayList;
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_doc_images);
        this.f11851a = (RecyclerView) findViewById(R.id.doc_images_recycler);
        this.f11853c = (Toolbar) findViewById(R.id.doc_image_toolbar);
        this.f11854d = (TextView) findViewById(R.id.toolbar_main_heading);
        this.f11855e = (TextView) findViewById(R.id.select_done);
        setSupportActionBar(this.f11853c);
        getSupportActionBar().s(true);
        this.f11858h = 9 - getIntent().getIntExtra("Current_image_size", 0);
        ug.a<w4.c> aVar = new ug.a<>();
        this.f11856f = aVar;
        this.f11851a.setAdapter(aVar);
        Q();
        this.f11856f.C0(R());
        TextView textView = this.f11854d;
        textView.setText(" 0 " + q3.e(R.string.selected_count));
        this.f11855e.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.collage.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DocImages.this.lambda$onCreate$0(view);
            }
        });
        this.f11853c.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.collage.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DocImages.this.lambda$onCreate$1(view);
            }
        });
        this.f11856f.z0(true);
        this.f11856f.p0(true);
        this.f11856f.y0(true);
        this.f11856f.q0(new xg.h() { // from class: com.cv.docscanner.collage.e
            @Override // xg.h
            public final boolean k(View view, sg.c cVar, l lVar, int i10) {
                boolean S;
                S = DocImages.S(view, cVar, (w4.c) lVar, i10);
                return S;
            }
        });
        this.f11856f.A0(new o() { // from class: com.cv.docscanner.collage.f
            @Override // sg.o
            public final void a(l lVar, boolean z10) {
                DocImages.this.T((w4.c) lVar, z10);
            }
        });
    }
}
