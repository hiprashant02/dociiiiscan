package u4;

import android.graphics.PointF;
import android.media.Image;
import android.os.CountDownTimer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.camera.core.i1;
import androidx.camera.core.o0;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.editor.docscannereditor.view.CameraPolygonView;
import com.cv.lufick.editor.docscannereditor.view.PolygonView;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* compiled from: AutoCaptureMode.java */
/* loaded from: classes2.dex */
public abstract class f extends j {

    /* renamed from: u */
    static ArrayList<Map<Integer, PointF>> f53345u = new ArrayList<>();

    /* renamed from: i */
    private CountDownTimer f53346i;

    /* renamed from: j */
    private boolean f53347j;

    /* renamed from: k */
    Map<Integer, PointF> f53348k;

    /* renamed from: l */
    boolean f53349l;

    /* renamed from: m */
    CameraPolygonView f53350m;

    /* renamed from: n */
    MaterialCardView f53351n;

    /* renamed from: o */
    View f53352o;

    /* renamed from: p */
    TextView f53353p;

    /* renamed from: q */
    TextView f53354q;

    /* renamed from: r */
    IconicsImageView f53355r;

    /* renamed from: s */
    boolean f53356s;

    /* renamed from: t */
    String f53357t;

    /* compiled from: AutoCaptureMode.java */
    /* loaded from: classes2.dex */
    public class a extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ int f53358a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j10, long j11, int i10) {
            super(j10, j11);
            f.this = r1;
            this.f53358a = i10;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            f.this.f53347j = false;
            if (!f.this.U() && f.this.T()) {
                f.this.g0(q3.e(R.string.captureing_dont_move));
                f.this.f53380a.i1();
                f.this.g0(q3.e(R.string.captureing_dont_move));
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            if (j10 > (this.f53358a * 1000) - 100) {
                return;
            }
            f fVar = f.this;
            if (fVar.f53348k != null) {
                fVar.f53347j = true;
                f fVar2 = f.this;
                if (fVar2.W(fVar2.f53348k)) {
                    f fVar3 = f.this;
                    fVar3.g0(q3.e(R.string.document_in_center) + ", " + q3.e(R.string.captureing));
                    return;
                }
                f.this.g0(q3.e(R.string.captureing_dont_move));
            }
        }
    }

    public f(NewCameraXActivity newCameraXActivity) {
        super(newCameraXActivity);
        this.f53347j = false;
        this.f53349l = false;
        this.f53356s = false;
        this.f53357t = "SHOW_HINT_FOR_AUTO_MANUAL_CAPTURE";
    }

    public static Map<Integer, PointF> O(ArrayList<Map<Integer, PointF>> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            arrayList2.add(arrayList.get(i10).get(0));
            arrayList3.add(arrayList.get(i10).get(1));
            arrayList4.add(arrayList.get(i10).get(2));
            arrayList5.add(arrayList.get(i10).get(3));
        }
        HashMap hashMap = new HashMap();
        hashMap.put(0, P(arrayList2));
        hashMap.put(1, P(arrayList3));
        hashMap.put(2, P(arrayList4));
        hashMap.put(3, P(arrayList5));
        return hashMap;
    }

    private static PointF P(ArrayList<PointF> arrayList) {
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            f10 += arrayList.get(i10).x;
            f11 += arrayList.get(i10).y;
        }
        return new PointF(f10 / arrayList.size(), f11 / arrayList.size());
    }

    public boolean U() {
        if (this.f53356s && this.f53349l && !ei.d.k()) {
            return false;
        }
        return true;
    }

    public /* synthetic */ void a0() {
        CameraPolygonView cameraPolygonView = this.f53350m;
        if (cameraPolygonView != null && cameraPolygonView.getVisibility() == 0) {
            this.f53350m.setVisibility(8);
        }
        MaterialCardView materialCardView = this.f53351n;
        if (materialCardView != null && materialCardView.getVisibility() == 0) {
            this.f53351n.setVisibility(8);
        }
    }

    public /* synthetic */ void b0(View view) {
        if (!this.f53384e) {
            return;
        }
        boolean T = T();
        com.cv.lufick.common.helper.c.d().f().k("AUTO_CAPTURE_PREF_KEY", !T);
        n0();
        if (!T) {
            this.f53354q.setText(q3.e(R.string.manual));
            Toast.makeText(this.f53380a, q3.e(R.string.auto_capture_on), 0).show();
            this.f53355r.setIcon(k2.d(CommunityMaterial.Icon3.cmd_swap_horizontal, 22, 0).k(q3.b(R.color.white)));
            i0();
            l0();
            return;
        }
        this.f53354q.setText(q3.e(R.string.auto));
        Toast.makeText(this.f53380a, q3.e(R.string.auto_capture_off), 0).show();
        this.f53351n.setVisibility(8);
        this.f53355r.setIcon(k2.d(CommunityMaterial.Icon3.cmd_swap_horizontal, 22, 0).k(q3.b(R.color.white)));
    }

    public static /* synthetic */ Map c0(i1 i1Var) {
        return z7.a.c(com.cv.lufick.common.helper.k.b(i1Var));
    }

    public /* synthetic */ Object d0(i1 i1Var, m2.e eVar) {
        g0.O(i1Var);
        if (!U() && T()) {
            if (!eVar.m() && eVar.j() != null) {
                eVar.j();
                f53345u.add((Map) eVar.j());
                if (f53345u.size() > 2) {
                    f53345u.remove(0);
                }
                Map<Integer, PointF> O = O(f53345u);
                if (Z((Map) eVar.j()) && Y((Map) eVar.j())) {
                    this.f53350m.setVisibility(0);
                } else {
                    this.f53350m.setVisibility(8);
                }
                if (T()) {
                    MaterialCardView materialCardView = this.f53351n;
                    if (materialCardView != null) {
                        materialCardView.setVisibility(0);
                    }
                    if (Z((Map) eVar.j()) && !V() && Y((Map) eVar.j())) {
                        m0();
                    } else {
                        n0();
                        if (V()) {
                            g0(q3.e(R.string.captureing_dont_move));
                        } else {
                            g0(q3.e(R.string.search_doc));
                        }
                    }
                } else {
                    MaterialCardView materialCardView2 = this.f53351n;
                    if (materialCardView2 != null) {
                        materialCardView2.setVisibility(8);
                    }
                }
                this.f53348k = O;
                this.f53350m.setPoints(O);
            } else {
                o6.a.h(eVar.i());
            }
        }
        return null;
    }

    public /* synthetic */ void e0(i1 i1Var) {
        try {
            if (!T()) {
                g0.O(i1Var);
                Q();
                f0();
            } else if (U()) {
                g0.O(i1Var);
                Q();
            } else {
                System.currentTimeMillis();
                Image V0 = i1Var.V0();
                if (V0 != null) {
                    V0.getWidth();
                    V0.getHeight();
                    h0(i1Var);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void h0(i1 i1Var) {
        m2.e.d(new c(i1Var)).g(new d(this, i1Var), m2.e.f48664k);
    }

    private void i0() {
        try {
            this.f53380a.getWindow().addFlags(128);
        } catch (Exception unused) {
        }
    }

    @Override // u4.j
    public void D(t4.a aVar) {
        this.f53350m = (CameraPolygonView) this.f53380a.findViewById(R.id.polygonView);
        this.f53351n = (MaterialCardView) this.f53380a.findViewById(R.id.text_container);
        TextView textView = (TextView) this.f53380a.findViewById(R.id.capture_msg_textview);
        this.f53353p = textView;
        textView.setVisibility(8);
        R();
        S();
        this.f53350m.f14882j = this.f53380a.f11486c;
        N(true);
        l0();
        aVar.a();
    }

    @Override // u4.j
    public void E() {
        super.E();
        MaterialCardView materialCardView = this.f53351n;
        if (materialCardView != null) {
            materialCardView.setVisibility(8);
        }
        View view = this.f53352o;
        if (view != null) {
            view.setVisibility(8);
        }
        CameraPolygonView cameraPolygonView = this.f53350m;
        if (cameraPolygonView != null) {
            cameraPolygonView.setVisibility(8);
        }
        f0();
    }

    public void N(boolean z10) {
        this.f53356s = z10;
        if (!z10) {
            n0();
        }
    }

    void Q() {
        this.f53380a.runOnUiThread(new e(this));
    }

    void R() {
        this.f53352o = this.f53380a.findViewById(R.id.crop_button_container);
        this.f53354q = (TextView) this.f53380a.findViewById(R.id.auto_crop_button_text);
        IconicsImageView iconicsImageView = (IconicsImageView) this.f53380a.findViewById(R.id.auto_crop);
        this.f53355r = iconicsImageView;
        iconicsImageView.setClickable(false);
        this.f53354q.setClickable(false);
        this.f53352o.setVisibility(0);
        if (T()) {
            this.f53354q.setText(q3.e(R.string.manual));
            this.f53355r.setIcon(k2.d(CommunityMaterial.Icon3.cmd_swap_horizontal, 22, 0).k(q3.b(R.color.white)));
            i0();
        } else {
            this.f53351n.setVisibility(8);
            this.f53355r.setIcon(k2.d(CommunityMaterial.Icon3.cmd_swap_horizontal, 22, 0).k(q3.b(R.color.white)));
            this.f53354q.setText(q3.e(R.string.auto));
        }
        this.f53352o.setOnClickListener(new b(this));
        this.f53354q.setVisibility(0);
    }

    public void S() {
        int f10 = com.cv.lufick.common.helper.c.d().f().f("AUTO_CAPTURE_TIMER_KEY", 2);
        this.f53346i = new a(f10 * 1000, 1000L, f10);
    }

    boolean T() {
        return com.cv.lufick.common.helper.c.d().f().d("AUTO_CAPTURE_PREF_KEY", q3.a(R.bool.camera_auto_capture_dv).booleanValue());
    }

    boolean V() {
        if (!this.f53380a.w0() && !this.f53380a.C) {
            return false;
        }
        return true;
    }

    boolean W(Map<Integer, PointF> map) {
        if (map == null) {
            return false;
        }
        PointF pointF = map.get(0);
        PointF pointF2 = map.get(1);
        PointF pointF3 = map.get(2);
        PointF pointF4 = map.get(3);
        if (pointF != null && pointF2 != null && pointF3 != null && pointF4 != null) {
            if (pointF.y == 0.0f && pointF2.y == 0.0f) {
                return true;
            }
            if (pointF2.x > 0.99d && pointF4.x > 0.99d) {
                return true;
            }
            if (pointF4.y > 0.99d && pointF3.y > 0.99d) {
                return true;
            }
            if (pointF3.x == 0.0f && pointF.x == 0.0f) {
                return true;
            }
        }
        return false;
    }

    boolean X(Map<Integer, PointF> map) {
        if (map == null) {
            return false;
        }
        PointF pointF = map.get(0);
        PointF pointF2 = map.get(1);
        PointF pointF3 = map.get(2);
        PointF pointF4 = map.get(3);
        if (pointF == null || pointF2 == null || pointF3 == null || pointF4 == null || pointF.y != 0.0f || pointF2.y != 0.0f || pointF2.x <= 0.99d || pointF4.x <= 0.99d || pointF4.y <= 0.99d || pointF3.y <= 0.99d || pointF3.x != 0.0f || pointF.x != 0.0f) {
            return false;
        }
        return true;
    }

    boolean Y(Map<Integer, PointF> map) {
        if (map == null || this.f53348k == null || !PolygonView.n(map) || !PolygonView.n(this.f53348k) || X(map)) {
            return false;
        }
        PointF pointF = map.get(0);
        PointF pointF2 = map.get(1);
        PointF pointF3 = map.get(2);
        PointF pointF4 = map.get(3);
        PointF pointF5 = this.f53348k.get(0);
        PointF pointF6 = this.f53348k.get(1);
        PointF pointF7 = this.f53348k.get(2);
        PointF pointF8 = this.f53348k.get(3);
        if (pointF != null && pointF2 != null && pointF3 != null && pointF4 != null && pointF5 != null && pointF6 != null && pointF7 != null && pointF8 != null) {
            float abs = Math.abs(pointF5.x - pointF.x);
            float abs2 = Math.abs(pointF5.y - pointF.y);
            float abs3 = Math.abs(pointF6.x - pointF2.x);
            float abs4 = Math.abs(pointF6.y - pointF2.y);
            float abs5 = Math.abs(pointF7.x - pointF3.x);
            float abs6 = Math.abs(pointF7.y - pointF3.y);
            float abs7 = Math.abs(pointF8.x - pointF4.x);
            float abs8 = Math.abs(pointF8.y - pointF4.y);
            if (abs < 0.15f && abs2 < 0.15f && abs3 < 0.15f && abs4 < 0.15f && abs5 < 0.15f && abs6 < 0.15f && abs7 < 0.15f && abs8 < 0.15f) {
                return true;
            }
        }
        return false;
    }

    boolean Z(Map<Integer, PointF> map) {
        PointF pointF = map.get(0);
        PointF pointF2 = map.get(1);
        PointF pointF3 = map.get(2);
        PointF pointF4 = map.get(3);
        if (pointF == null || pointF2 == null || pointF3 == null || pointF4 == null) {
            return false;
        }
        if (pointF.x > 1.0f && pointF.y > 1.0f && pointF2.x > 1.0f && pointF2.y > 1.0f && pointF3.x > 1.0f && pointF3.y > 1.0f && pointF4.x > 1.0f && pointF4.y > 1.0f) {
            return false;
        }
        return true;
    }

    void f0() {
        n0();
        try {
            this.f53349l = false;
            o0 o0Var = this.f53380a.M;
            if (o0Var != null) {
                o0Var.e0();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    void g0(String str) {
        TextView textView = this.f53353p;
        if (textView != null) {
            textView.setText(str);
            if (this.f53353p.getVisibility() == 8) {
                this.f53353p.setVisibility(0);
            }
        }
    }

    boolean j0() {
        return false;
    }

    public void k0() {
        com.cv.lufick.common.misc.r.l(this.f53352o, R.string.click_for_change_auto_or_manual_mode, this.f53357t, false, true);
    }

    public void l0() {
        if (this.f53380a.M == null || j0() || !T()) {
            return;
        }
        try {
            this.f53380a.M.e0();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        this.f53349l = true;
        NewCameraXActivity newCameraXActivity = this.f53380a;
        newCameraXActivity.M.r0(newCameraXActivity.f11506w, new u4.a(this));
    }

    void m0() {
        try {
            CountDownTimer countDownTimer = this.f53346i;
            if (countDownTimer != null && !this.f53347j) {
                countDownTimer.start();
                this.f53347j = true;
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void n0() {
        try {
            this.f53347j = false;
            CountDownTimer countDownTimer = this.f53346i;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // u4.j
    public void o() {
        f0();
        super.o();
    }

    @Override // u4.j
    public void q() {
        l0();
    }

    @Override // u4.j
    public void r(View view, MotionEvent motionEvent) {
        super.r(view, motionEvent);
        if (j0() && this.f53351n != null) {
            com.cv.lufick.common.helper.c.d().f().k("AUTO_CAPTURE_FIRST_TIME_INFO", false);
            this.f53351n.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = this.f53351n.getLayoutParams();
            layoutParams.height = q3.d(R.dimen.camera_msg_view_height);
            this.f53351n.setLayoutParams(layoutParams);
            this.f53351n.setRadius(q3.d(R.dimen.camera_msg_view_radius));
            l0();
        }
    }

    @Override // u4.j
    public void s() {
        l0();
        super.s();
    }
}
