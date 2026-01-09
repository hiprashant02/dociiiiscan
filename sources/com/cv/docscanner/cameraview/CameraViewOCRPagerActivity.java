package com.cv.docscanner.cameraview;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.CameraOCRViewPagerEnum;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.cameraX.i2;
import com.cv.docscanner.cameraX.k0;
import com.cv.docscanner.cameraX.l0;
import com.cv.docscanner.cameraX.m;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.misc.q0;
import com.cv.lufick.common.model.p;
import java.util.ArrayList;
import sg.b;
import sg.c;
import v4.f;
/* loaded from: classes2.dex */
public class CameraViewOCRPagerActivity extends com.lufick.globalappsmodule.theme.a {

    /* renamed from: a */
    public ViewPager f11792a;

    /* renamed from: b */
    public f f11793b;

    /* renamed from: c */
    public RecyclerView f11794c;

    /* renamed from: d */
    b f11795d;

    /* renamed from: e */
    tg.a f11796e;

    /* renamed from: f */
    ArrayList<p> f11797f;

    /* renamed from: g */
    ProgressBar f11798g;

    /* renamed from: h */
    Activity f11799h;

    /* renamed from: i */
    k0 f11800i;

    /* renamed from: j */
    TextView f11801j;

    /* renamed from: k */
    ArrayList<Long> f11802k = new ArrayList<>();

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f11803a;

        static {
            int[] iArr = new int[CameraOCRViewPagerEnum.values().length];
            f11803a = iArr;
            try {
                iArr[CameraOCRViewPagerEnum.BACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11803a[CameraOCRViewPagerEnum.SHARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11803a[CameraOCRViewPagerEnum.COPY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11803a[CameraOCRViewPagerEnum.SHAREALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11803a[CameraOCRViewPagerEnum.RETAKE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private p M() {
        try {
            return this.f11797f.get(this.f11792a.getCurrentItem());
        } catch (Exception unused) {
            return null;
        }
    }

    private ArrayList<m> N() {
        ArrayList<m> arrayList = new ArrayList<>();
        arrayList.add(new m(CameraOCRViewPagerEnum.BACK));
        arrayList.add(new m(CameraOCRViewPagerEnum.RETAKE));
        if (((f) this.f11792a.getAdapter()).f53879k) {
            arrayList.add(new m(CameraOCRViewPagerEnum.COPY));
            arrayList.add(new m(CameraOCRViewPagerEnum.SHARE));
            arrayList.add(new m(CameraOCRViewPagerEnum.SHAREALL));
        } else {
            arrayList.add(new m(CameraOCRViewPagerEnum.COPY).g(false));
            arrayList.add(new m(CameraOCRViewPagerEnum.SHARE).g(false));
            arrayList.add(new m(CameraOCRViewPagerEnum.SHAREALL).g(false));
        }
        return arrayList;
    }

    private void O(m mVar) {
        p M = M();
        if (M == null) {
            return;
        }
        String T0 = LocalDatabase.I0().T0(M.B(), "image_ocr_text");
        int i10 = a.f11803a[((CameraOCRViewPagerEnum) mVar.f11669a).ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            T(M.B());
                            return;
                        }
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < this.f11797f.size(); i11++) {
                        sb2.append(LocalDatabase.I0().T0(this.f11797f.get(i11).B(), "image_ocr_text"));
                    }
                    i2.G(this.f11799h, sb2.toString());
                    return;
                }
                i2.x(this.f11799h, T0);
                return;
            }
            i2.G(this.f11799h, T0);
            return;
        }
        finish();
    }

    private void P() {
        this.f11799h = this;
        k0 k0Var = new k0(this);
        this.f11800i = k0Var;
        k0Var.J(this.f11799h);
        this.f11797f = new ArrayList<>();
        this.f11792a = (ViewPager) findViewById(R.id.camera_views);
        this.f11801j = (TextView) findViewById(R.id.view_pager_ocr_text);
        this.f11794c = (RecyclerView) findViewById(R.id.option_list);
        this.f11798g = (ProgressBar) findViewById(R.id.progress_bar);
        this.f11793b = new f(this);
    }

    public /* synthetic */ boolean Q(View view, c cVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
        if (aVar instanceof m) {
            O((m) aVar);
            return true;
        }
        return true;
    }

    private void R() {
        tg.a aVar = new tg.a();
        this.f11796e = aVar;
        this.f11795d = b.l0(aVar);
        this.f11796e.r(N());
        this.f11794c.setAdapter(this.f11795d);
        this.f11794c.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 0, false));
        this.f11795d.p0(false);
        this.f11795d.z0(true);
        this.f11795d.m0(false);
        this.f11795d.q0(new v4.a(this));
    }

    private void U(int i10) {
        this.f11793b.b(this.f11797f);
        this.f11792a.setAdapter(this.f11793b);
        this.f11792a.setCurrentItem(i10);
        this.f11793b.notifyDataSetChanged();
    }

    public void S() {
        Intent intent = new Intent(this.f11799h, NewCameraXActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("DELETED_IMAGES_ID", this.f11802k);
        intent.putExtras(bundle);
        setResult(-1, intent);
        finish();
    }

    public void T(long j10) {
        Intent intent = new Intent();
        intent.putExtra("IMAGE_ID", j10);
        setResult(204, intent);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        S();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_camera_view_o_c_r_pager);
        P();
        e0.U(q0.class);
        long[] longArrayExtra = getIntent().getLongArrayExtra(l0.f11662p);
        if (longArrayExtra != null) {
            this.f11797f = new ArrayList<>();
            for (long j10 : longArrayExtra) {
                this.f11797f.add(CVDatabaseHandler.c2().O1(j10, false));
            }
        }
        ArrayList<p> arrayList = this.f11797f;
        if (arrayList != null && arrayList.size() != 0) {
            U(this.f11797f.size());
            R();
            return;
        }
        finish();
    }

    @Override // com.lufick.globalappsmodule.theme.a
    public void setThemeStyles() {
        super.setThemeStyles();
        setTheme(R.style.CameraXActivityAdditionalStyle);
    }
}
