package com.cv.docscanner.cameraview;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.CameraViewPagerEnum;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.cameraX.k0;
import com.cv.docscanner.cameraX.l0;
import com.cv.docscanner.cameraX.m;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.i0;
import com.cv.lufick.common.helper.m0;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.q0;
import com.cv.lufick.common.model.o;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.y;
import g5.p6;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import sg.b;
import to.l;
import v4.c;
import v4.d;
import v4.e;
/* loaded from: classes2.dex */
public class CameraViewPagerActivity extends com.lufick.globalappsmodule.theme.a {

    /* renamed from: a */
    public ViewPager f11804a;

    /* renamed from: c */
    public e f11806c;

    /* renamed from: d */
    public RecyclerView f11807d;

    /* renamed from: e */
    b f11808e;

    /* renamed from: f */
    tg.a f11809f;

    /* renamed from: h */
    ProgressBar f11811h;

    /* renamed from: i */
    Activity f11812i;

    /* renamed from: j */
    k0 f11813j;

    /* renamed from: n */
    m2.e<Object> f11817n;

    /* renamed from: b */
    public List<Uri> f11805b = new ArrayList();

    /* renamed from: g */
    ArrayList<p> f11810g = new ArrayList<>();

    /* renamed from: k */
    ArrayList<Long> f11814k = new ArrayList<>();

    /* renamed from: l */
    long f11815l = 0;

    /* renamed from: m */
    CaptureTypeMenuEnum f11816m = CaptureTypeMenuEnum.DOCUMENT;

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f11818a;

        static {
            int[] iArr = new int[CameraViewPagerEnum.values().length];
            f11818a = iArr;
            try {
                iArr[CameraViewPagerEnum.BACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11818a[CameraViewPagerEnum.SAVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11818a[CameraViewPagerEnum.DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11818a[CameraViewPagerEnum.REEDIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11818a[CameraViewPagerEnum.RETAKE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11818a[CameraViewPagerEnum.ROTATE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11818a[CameraViewPagerEnum.SHARE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private p O() {
        try {
            int currentItem = this.f11804a.getCurrentItem();
            if (w4.S0(this.f11810g, currentItem)) {
                return this.f11810g.get(currentItem);
            }
            return null;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    private ArrayList<m> P() {
        ArrayList<m> arrayList = new ArrayList<>();
        arrayList.add(new m(CameraViewPagerEnum.BACK));
        if (w4.f13630f) {
            arrayList.add(new m(CameraViewPagerEnum.SAVE));
        }
        if (this.f11816m != CaptureTypeMenuEnum.BOOK) {
            arrayList.add(new m(CameraViewPagerEnum.RETAKE));
        }
        arrayList.add(new m(CameraViewPagerEnum.SHARE));
        arrayList.add(new m(CameraViewPagerEnum.DELETE));
        arrayList.add(new m(CameraViewPagerEnum.REEDIT));
        arrayList.add(new m(CameraViewPagerEnum.ROTATE));
        return arrayList;
    }

    private void Q(m mVar, p pVar) {
        if (pVar == null) {
            return;
        }
        switch (a.f11818a[((CameraViewPagerEnum) mVar.f11669a).ordinal()]) {
            case 1:
            case 2:
                Z();
                return;
            case 3:
                try {
                    this.f11814k.add(Long.valueOf(pVar.B()));
                    m0.e(pVar);
                    X(pVar.B());
                    if (this.f11810g.isEmpty()) {
                        a0();
                        return;
                    }
                    int currentItem = this.f11804a.getCurrentItem();
                    if (currentItem >= this.f11810g.size()) {
                        currentItem = this.f11810g.size() - 1;
                    }
                    c0(currentItem);
                    return;
                } catch (Exception e10) {
                    o6.a.h(e10);
                    return;
                }
            case 4:
                this.f11815l = pVar.B();
                W(pVar);
                return;
            case 5:
                b0(pVar.B());
                return;
            case 6:
                R(pVar);
                return;
            case 7:
                com.cv.lufick.pdfpreviewcompress.helper.b.a(new y(this.f11812i).i(this.f11810g));
                setResult(12309, null);
                finish();
                return;
            default:
                return;
        }
    }

    private void R(p pVar) {
        m2.e<Object> eVar = this.f11817n;
        if ((eVar != null && !eVar.l()) || pVar == null) {
            return;
        }
        this.f11811h.setVisibility(0);
        this.f11817n = m2.e.d(new c(pVar)).g(new d(this, pVar), m2.e.f48664k);
    }

    private void S() {
        this.f11812i = this;
        k0 k0Var = new k0(this);
        this.f11813j = k0Var;
        k0Var.J(this.f11812i);
        this.f11805b = new ArrayList();
        this.f11810g = new ArrayList<>();
        this.f11804a = (ViewPager) findViewById(R.id.camera_views);
        this.f11807d = (RecyclerView) findViewById(R.id.option_list);
        this.f11811h = (ProgressBar) findViewById(R.id.progress_bar);
        this.f11806c = new e(this);
    }

    public static /* synthetic */ Object T(p pVar) {
        try {
            i0.c(pVar.Q(), 90);
            return null;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object U(p pVar, m2.e eVar) {
        this.f11811h.setVisibility(8);
        if (!eVar.m()) {
            pVar.e0(pVar.m() + 90.0f);
            CVDatabaseHandler.c2().l3(pVar);
            this.f11806c.notifyDataSetChanged();
            return null;
        }
        o6.a.h(eVar.i());
        return null;
    }

    public /* synthetic */ boolean V(View view, sg.c cVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
        if (aVar instanceof m) {
            m mVar = (m) aVar;
            if (mVar.f11669a == CameraViewPagerEnum.BACK) {
                Z();
                return true;
            }
            p O = O();
            if (O != null) {
                Q(mVar, O);
            }
        }
        return true;
    }

    private void W(p pVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(pVar);
        o oVar = new o();
        oVar.f(p.o(arrayList));
        oVar.f13917i = true;
        p6.c(this.f11812i, oVar);
    }

    private void X(long j10) {
        for (int i10 = 0; i10 < this.f11810g.size(); i10++) {
            if (this.f11810g.get(i10).B() == j10) {
                this.f11810g.remove(i10);
                return;
            }
        }
    }

    private void Y() {
        tg.a aVar = new tg.a();
        this.f11809f = aVar;
        this.f11808e = b.l0(aVar);
        this.f11809f.r(P());
        this.f11807d.setAdapter(this.f11808e);
        this.f11807d.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 0, false));
        this.f11808e.p0(false);
        this.f11808e.z0(true);
        this.f11808e.m0(false);
        this.f11808e.q0(new v4.b(this));
    }

    private void c0(int i10) {
        File Q;
        List<Uri> list = this.f11805b;
        if (list != null) {
            list.clear();
        }
        for (int i11 = 0; i11 < this.f11810g.size(); i11++) {
            p pVar = this.f11810g.get(i11);
            if (pVar != null && (Q = pVar.Q()) != null) {
                this.f11805b.add(Uri.fromFile(Q));
            }
        }
        this.f11806c.a(this.f11805b);
        this.f11804a.setAdapter(this.f11806c);
        try {
            if (w4.S0(this.f11805b, i10)) {
                this.f11804a.setCurrentItem(i10);
            }
        } catch (Exception unused) {
        }
        this.f11806c.notifyDataSetChanged();
    }

    public void Z() {
        Intent intent = new Intent(this.f11812i, NewCameraXActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("DELETED_IMAGES_ID", this.f11814k);
        intent.putExtras(bundle);
        setResult(-1, intent);
        finish();
    }

    public void a0() {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putSerializable("DELETED_IMAGES_ID", this.f11814k);
        intent.putExtras(bundle);
        setResult(203, intent);
        finish();
    }

    public void b0(long j10) {
        Intent intent = new Intent();
        intent.putExtra("IMAGE_ID", j10);
        Bundle bundle = new Bundle();
        bundle.putSerializable("DELETED_IMAGES_ID", this.f11814k);
        intent.putExtras(bundle);
        setResult(204, intent);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Z();
    }

    @Override // com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.camera_view_pager);
        S();
        e0.U(q0.class);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        long[] longArrayExtra = intent.getLongArrayExtra(l0.f11662p);
        if (longArrayExtra != null) {
            this.f11810g = new ArrayList<>();
            for (long j10 : longArrayExtra) {
                p O1 = CVDatabaseHandler.c2().O1(j10, false);
                if (O1 != null) {
                    this.f11810g.add(O1);
                }
            }
        }
        if (intent.getExtras() != null) {
            this.f11816m = k0.o(intent.getExtras().getString("CURRENT_MODE_FOR_OTHER_ACTIVITY"));
        }
        ArrayList<p> arrayList = this.f11810g;
        if (arrayList == null || arrayList.size() == 0) {
            finish();
        }
        c0(this.f11810g.size() - 1);
        Y();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(q0 q0Var) {
        to.c.d().u(q0Var);
        try {
            int i10 = 0;
            if (this.f11815l != 0) {
                int i11 = 0;
                while (true) {
                    if (i11 >= this.f11810g.size()) {
                        break;
                    } else if (this.f11810g.get(i11).B() == this.f11815l) {
                        i10 = i11;
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            c0(i10);
            this.f11809f.clear();
            this.f11809f.r(P());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        to.c.d().r(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }

    @Override // com.lufick.globalappsmodule.theme.a
    public void setThemeStyles() {
        super.setThemeStyles();
        setTheme(R.style.CameraXActivityAdditionalStyle);
    }
}
