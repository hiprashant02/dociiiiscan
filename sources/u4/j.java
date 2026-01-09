package u4;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.cameraX.l0;
import com.cv.docscanner.model.PostFinishData;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.TrashQueryEnum;
import com.cv.lufick.common.enums.CameraCropOptionItems;
import com.cv.lufick.common.helper.a1;
import com.cv.lufick.common.helper.m0;
import com.cv.lufick.common.helper.w4;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: CamCaptureMode.java */
/* loaded from: classes2.dex */
public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    NewCameraXActivity f53380a;

    /* renamed from: b  reason: collision with root package name */
    long f53381b;

    /* renamed from: c  reason: collision with root package name */
    com.cv.lufick.common.model.q f53382c;

    /* renamed from: f  reason: collision with root package name */
    Long f53385f;

    /* renamed from: d  reason: collision with root package name */
    public boolean f53383d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f53384e = false;

    /* renamed from: g  reason: collision with root package name */
    ArrayList<com.cv.lufick.common.model.p> f53386g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    public boolean f53387h = true;

    /* compiled from: CamCaptureMode.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public long f53388a;

        /* renamed from: b  reason: collision with root package name */
        public File f53389b;
    }

    public j(NewCameraXActivity newCameraXActivity) {
        this.f53380a = newCameraXActivity;
    }

    public void A(Long l10) {
        this.f53385f = l10;
    }

    public abstract boolean B();

    public abstract void C();

    public void D(t4.a aVar) {
        aVar.a();
    }

    public synchronized void E() {
        com.cv.lufick.common.model.q qVar;
        for (int i10 = 0; i10 < this.f53386g.size(); i10++) {
            try {
                com.cv.lufick.common.model.p pVar = this.f53386g.get(i10);
                File O = pVar.O();
                if (O.exists()) {
                    O.delete();
                }
                File M = pVar.M();
                if (M.exists()) {
                    M.delete();
                }
                if (pVar.B() != -1) {
                    CVDatabaseHandler.c2().c0(pVar);
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
        this.f53386g.clear();
        this.f53384e = false;
        if (this.f53383d && (qVar = this.f53382c) != null) {
            m0.f(qVar.A());
        }
    }

    public abstract void F();

    public void a(com.cv.lufick.common.model.p pVar) {
        if (pVar == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            if (i10 < this.f53386g.size()) {
                if (this.f53386g.get(i10).B() == pVar.B()) {
                    break;
                }
                i10++;
            } else {
                i10 = -1;
                break;
            }
        }
        if (i10 >= 0) {
            this.f53386g.set(i10, pVar);
        } else {
            this.f53386g.add(pVar);
        }
    }

    public synchronized void b(File file, com.cv.lufick.common.model.p pVar, CameraCropOptionItems cameraCropOptionItems) {
        Bitmap bitmap;
        FileOutputStream fileOutputStream = null;
        try {
            File O = pVar.O();
            bitmap = com.cv.lufick.common.helper.k.d(file.getPath(), com.cv.lufick.common.misc.i.b());
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(O);
                try {
                    if (cameraCropOptionItems == CameraCropOptionItems.BACKGROUND_FILTER_ONLY) {
                        com.cv.docscanner.cameraX.k0.f(bitmap, fileOutputStream2, this.f53380a.P);
                    } else {
                        com.cv.docscanner.cameraX.k0.g(bitmap, fileOutputStream2, this.f53380a.P, 0);
                    }
                    w4.q(fileOutputStream2);
                    com.cv.lufick.common.helper.e0.T(bitmap);
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    w4.q(fileOutputStream);
                    com.cv.lufick.common.helper.e0.T(bitmap);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            bitmap = null;
        }
    }

    public void c(boolean z10) {
        com.cv.docscanner.cameraX.k0.F();
        if (!z10) {
            a1.c(this.f53386g, this.f53380a);
        }
    }

    public int d() {
        return Integer.MAX_VALUE;
    }

    public ArrayList<com.cv.lufick.common.model.p> e() {
        return this.f53386g;
    }

    public File f() {
        ArrayList<com.cv.lufick.common.model.p> e10 = e();
        if (e10.size() == 0) {
            return null;
        }
        com.cv.lufick.common.model.p O1 = CVDatabaseHandler.c2().O1(e10.get(e10.size() - 1).B(), false);
        if (O1 != null) {
            return O1.Q();
        }
        return e10.get(e10.size() - 1).Q();
    }

    public com.cv.lufick.common.model.q g() {
        return this.f53382c;
    }

    public int h() {
        try {
            long B = e().get(e().size() - 1).B();
            Iterator<com.cv.lufick.common.model.p> it2 = CVDatabaseHandler.c2().s1(this.f53382c.A()).iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                if (it2.next().B() == B) {
                    return i10;
                }
                i10++;
            }
            return 0;
        } catch (Exception e10) {
            o6.a.h(e10);
            return 0;
        }
    }

    public a i() {
        a aVar;
        com.cv.lufick.common.model.p O1;
        if (this.f53382c == null) {
            u();
        }
        long A = this.f53382c.A();
        Long l10 = this.f53385f;
        if (l10 != null && l10.longValue() != 0 && (O1 = CVDatabaseHandler.c2().O1(this.f53385f.longValue(), false)) != null) {
            aVar = new a();
            aVar.f53388a = this.f53385f.longValue();
            aVar.f53389b = O1.M();
            try {
                if (O1.O().exists()) {
                    O1.O().delete();
                }
                if (O1.M().exists()) {
                    O1.M().delete();
                }
            } catch (Exception e10) {
                Log.e(getClass().getSimpleName(), "Error:", e10);
            }
        } else {
            aVar = null;
        }
        if (aVar == null) {
            a aVar2 = new a();
            long L0 = w4.L0();
            aVar2.f53388a = L0;
            aVar2.f53389b = com.cv.lufick.common.helper.e0.o(A, L0);
            this.f53385f = null;
            return aVar2;
        }
        return aVar;
    }

    public abstract boolean j();

    public boolean k() {
        return false;
    }

    public boolean l() {
        if (this.f53386g.size() > 0) {
            return true;
        }
        return false;
    }

    public synchronized com.cv.lufick.common.model.p n(File file, a aVar) {
        com.cv.lufick.common.model.p i10;
        if (this.f53382c == null) {
            u();
        }
        aVar.f53389b.getPath();
        long j10 = aVar.f53388a;
        Long l10 = this.f53385f;
        if (l10 != null && l10.longValue() != 0) {
            i10 = CVDatabaseHandler.c2().P1(j10, false, TrashQueryEnum.ALL_SKIP_TRASH_FILTER);
            if (i10 == null) {
                i10 = com.cv.lufick.common.helper.j.i(this.f53380a.f11484a.name(), this.f53382c.A(), j10, 1);
            }
            a(i10);
        }
        i10 = com.cv.lufick.common.helper.j.i(this.f53380a.f11484a.name(), this.f53382c.A(), j10, 1);
        a(i10);
        return i10;
    }

    public void u() {
        if (this.f53382c == null) {
            this.f53382c = com.cv.lufick.common.helper.j.h(0L, this.f53381b, 0, null);
            this.f53383d = true;
        }
    }

    public void v(ArrayList<Long> arrayList) {
        try {
            Iterator<com.cv.lufick.common.model.p> it2 = this.f53386g.iterator();
            while (it2.hasNext()) {
                if (arrayList.contains(Long.valueOf(it2.next().B()))) {
                    it2.remove();
                }
            }
        } catch (Exception e10) {
            String h10 = o6.a.h(e10);
            w4.v("CamCaptureMode removePreviewImageUsingID method error");
            Toast.makeText(this.f53380a, h10, 0).show();
        }
    }

    public void w(Bundle bundle) {
        try {
            ArrayList<String> stringArrayList = bundle.getStringArrayList(l0.f11650d);
            if (stringArrayList.size() > 0) {
                Iterator<String> it2 = stringArrayList.iterator();
                while (it2.hasNext()) {
                    com.cv.lufick.common.model.p O1 = CVDatabaseHandler.c2().O1(Long.parseLong(it2.next()), false);
                    if (O1 != null) {
                        this.f53386g.add(O1);
                    }
                }
            }
            long j10 = bundle.getLong(l0.f11651e, 0L);
            if (j10 > 0) {
                this.f53382c = CVDatabaseHandler.c2().S1(j10);
            }
            this.f53383d = bundle.getBoolean(l0.f11652f, false);
            this.f53381b = bundle.getLong(l0.f11653g, 0L);
            Long valueOf = Long.valueOf(bundle.getLong("RETAKE_IMAGE_ID", 0L));
            this.f53385f = valueOf;
            if (valueOf.longValue() == 0) {
                this.f53385f = null;
            }
            NewCameraXActivity newCameraXActivity = this.f53380a;
            newCameraXActivity.f11495l = this.f53381b;
            newCameraXActivity.f11494k = this.f53382c;
            newCameraXActivity.f11496m = this.f53385f;
        } catch (Exception e10) {
            String h10 = o6.a.h(e10);
            w4.v("CameraX CamCaptureMode getDataInSavedInstance =" + h10);
        }
    }

    public void x(PostFinishData postFinishData) {
        com.cv.docscanner.cameraX.k0.F();
        if (postFinishData.allowPostProcess) {
            a1.c(this.f53386g, this.f53380a);
        }
    }

    public void y(Bundle bundle) {
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<com.cv.lufick.common.model.p> it2 = this.f53386g.iterator();
            while (it2.hasNext()) {
                arrayList.add(String.valueOf(it2.next().B()));
            }
            bundle.putStringArrayList(l0.f11650d, arrayList);
            com.cv.lufick.common.model.q qVar = this.f53382c;
            if (qVar != null) {
                bundle.putLong(l0.f11651e, qVar.A());
            }
            bundle.putBoolean(l0.f11652f, this.f53383d);
            bundle.putLong(l0.f11653g, this.f53381b);
            Long l10 = this.f53385f;
            if (l10 != null) {
                bundle.putLong("RETAKE_IMAGE_ID", l10.longValue());
            }
        } catch (Exception e10) {
            String h10 = o6.a.h(e10);
            w4.v("CameraX CamCaptureMode saveInstanceState =" + h10);
        }
    }

    public void z(long j10, com.cv.lufick.common.model.q qVar, Long l10) {
        this.f53381b = j10;
        this.f53382c = qVar;
        this.f53385f = l10;
    }

    public void o() {
    }

    public void q() {
    }

    public void s() {
    }

    public void m(com.cv.lufick.common.model.p pVar) {
    }

    public void t(int i10) {
    }

    public void r(View view, MotionEvent motionEvent) {
    }
}
