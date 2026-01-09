package u4;

import android.content.DialogInterface;
import android.content.Intent;
import android.media.Image;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.camera.core.i1;
import androidx.camera.core.o0;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.cameraX.i2;
import com.cv.docscanner.cameraX.j2;
import com.cv.docscanner.cameraX.k2;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.google.android.gms.tasks.Task;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
/* compiled from: QRScannerMode.java */
/* loaded from: classes2.dex */
public class g0 extends j {

    /* renamed from: i */
    NewCameraXActivity f53363i;

    /* renamed from: j */
    RelativeLayout f53364j;

    /* renamed from: k */
    IconicsImageView f53365k;

    /* renamed from: l */
    String f53366l;

    /* renamed from: m */
    boolean f53367m;

    /* renamed from: n */
    td.a f53368n;

    public g0(NewCameraXActivity newCameraXActivity) {
        super(newCameraXActivity);
        this.f53367m = false;
        this.f53363i = newCameraXActivity;
        this.f53364j = (RelativeLayout) newCameraXActivity.findViewById(R.id.qr_scanner_layout);
        this.f53365k = (IconicsImageView) newCameraXActivity.findViewById(R.id.gallery_icon);
    }

    private void N(BSMenu bSMenu, String str, j6.j jVar, ud.a aVar) {
        String str2;
        if (bSMenu == BSMenu.COPY) {
            i2.x(this.f53363i, str);
        } else if (bSMenu == BSMenu.SHARE) {
            i2.G(this.f53363i, str);
        } else if (bSMenu == BSMenu.CLOSE) {
            jVar.r();
        } else if (bSMenu == BSMenu.EMAIL) {
            k2.x(this.f53363i, aVar.e());
        } else if (bSMenu == BSMenu.MAP) {
            k2.l(this.f53363i, aVar.g());
        } else if (bSMenu == BSMenu.CALL) {
            k2.c(this.f53363i, aVar);
        } else if (bSMenu == BSMenu.MESSAGE) {
            k2.d(this.f53363i, aVar);
        } else if (bSMenu == BSMenu.URL) {
            if (aVar.j() != null) {
                str2 = aVar.j().b();
            } else {
                str2 = "";
            }
            k2.w(this.f53363i, str2);
        } else if (bSMenu == BSMenu.CALENDER) {
            k2.v(this.f53363i, aVar.a());
        } else if (bSMenu == BSMenu.CONTACT) {
            k2.a(this.f53363i, aVar.b());
        }
    }

    public static void O(i1 i1Var) {
        if (i1Var != null) {
            try {
                i1Var.close();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public /* synthetic */ void Q(i1 i1Var) {
        if (this.f53368n != null && !this.f53367m) {
            Image V0 = i1Var.V0();
            if (V0 != null) {
                V0.getWidth();
                V0.getHeight();
                Y(xd.a.c(V0, 0), i1Var, false);
                return;
            }
            return;
        }
        O(i1Var);
    }

    public /* synthetic */ void R(View view) {
        Intent intent = new Intent(this.f53380a, NewGalleryActivity.class);
        intent.putExtra("MAX_IMAGE_SELECTION", 1);
        this.f53380a.startActivityForResult(intent, 5);
    }

    public /* synthetic */ void S(i1 i1Var, boolean z10, Task task) {
        try {
            if (task.isCanceled()) {
                return;
            }
            List<ud.a> list = (List) task.getResult();
            if (list.size() > 0) {
                Z(list, i1Var);
                return;
            }
            if (z10) {
                Toast.makeText(this.f53363i, (int) R.string.no_results_found, 0).show();
            }
            O(i1Var);
        } catch (Exception e10) {
            Toast.makeText(this.f53363i, o6.a.h(e10), 1).show();
        }
    }

    public /* synthetic */ void U(i1 i1Var, Exception exc) {
        O(i1Var);
        Toast.makeText(this.f53363i, o6.a.h(exc), 0).show();
    }

    public /* synthetic */ void V(i1 i1Var, j6.j jVar, ud.a aVar, l6.c cVar) {
        O(i1Var);
        this.f53367m = false;
        N(cVar.f48275a, this.f53366l, jVar, aVar);
    }

    public /* synthetic */ void W(i1 i1Var, DialogInterface dialogInterface) {
        O(i1Var);
        this.f53367m = false;
    }

    private void X() {
        this.f53365k.setOnClickListener(new f0(this));
    }

    @Override // u4.j
    public boolean B() {
        return false;
    }

    @Override // u4.j
    public void D(t4.a aVar) {
        try {
            this.f53368n = td.c.a();
            this.f53364j.setVisibility(0);
            this.f53380a.a1(CommunityMaterial.Icon3.cmd_qrcode_scan);
            this.f53380a.f11487d.setClickable(false);
            this.f53365k.setVisibility(0);
            this.f53363i.f11504u.f11765n.setVisibility(8);
            P();
            X();
            super.D(aVar);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // u4.j
    public void E() {
        super.E();
        this.f53364j.setVisibility(8);
        this.f53365k.setVisibility(8);
        this.f53363i.f11487d.setVisibility(0);
        this.f53380a.a1(CommunityMaterial.Icon.cmd_camera);
        this.f53380a.f11487d.setClickable(true);
        this.f53363i.f11504u.f11765n.setVisibility(0);
        try {
            o0 o0Var = this.f53363i.M;
            if (o0Var != null) {
                o0Var.e0();
            }
            td.a aVar = this.f53368n;
            if (aVar != null) {
                aVar.close();
                this.f53368n = null;
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void P() {
        try {
            o0 o0Var = this.f53363i.M;
            if (o0Var == null) {
                return;
            }
            try {
                o0Var.e0();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            NewCameraXActivity newCameraXActivity = this.f53363i;
            newCameraXActivity.M.r0(androidx.core.content.b.getMainExecutor(newCameraXActivity), new e0(this));
        } catch (Exception e11) {
            o6.a.h(e11);
        }
    }

    public void Y(xd.a aVar, i1 i1Var, boolean z10) {
        try {
            this.f53368n.a(aVar).addOnCompleteListener(new z(this, i1Var, z10)).addOnCanceledListener(new a0(i1Var)).addOnFailureListener(new b0(this, i1Var));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void Z(List<ud.a> list, i1 i1Var) {
        String k10 = k2.k(list);
        this.f53366l = k10;
        j2 j2Var = new j2(this.f53363i, k10);
        ud.a aVar = list.get(0);
        j6.j jVar = new j6.j(this.f53363i, q3.e(R.string.qr_reader));
        jVar.f47003a = true;
        jVar.n(j2Var);
        jVar.n(new l6.d(0, null));
        if (list.size() == 1) {
            int k11 = aVar.k();
            if (k11 != 1) {
                if (k11 != 2) {
                    if (k11 != 4) {
                        if (k11 != 6) {
                            if (k11 != 8) {
                                if (k11 != 10) {
                                    if (k11 == 11) {
                                        jVar.j(BSMenu.CALENDER, m6.e.i(CommunityMaterial.Icon.cmd_calendar, R.color.orange_500), false);
                                    }
                                } else {
                                    jVar.j(BSMenu.MAP, m6.e.i(CommunityMaterial.Icon2.cmd_google_maps, R.color.orange_500), false);
                                }
                            } else {
                                jVar.j(BSMenu.URL, m6.e.i(CommunityMaterial.Icon2.cmd_link, R.color.orange_500), false);
                            }
                        } else {
                            jVar.j(BSMenu.MESSAGE, m6.e.i(CommunityMaterial.Icon.cmd_android_messages, R.color.orange_500), false);
                        }
                    } else {
                        jVar.j(BSMenu.CALL, m6.e.i(CommunityMaterial.Icon3.cmd_phone, R.color.orange_500), false);
                    }
                } else {
                    jVar.j(BSMenu.EMAIL, m6.e.i(CommunityMaterial.Icon.cmd_email, R.color.orange_500), false);
                }
            } else {
                jVar.j(BSMenu.CONTACT, m6.e.i(CommunityMaterial.Icon.cmd_contacts, R.color.orange_500), false);
            }
        }
        jVar.j(BSMenu.COPY, m6.e.i(CommunityMaterial.Icon.cmd_content_copy, R.color.blue_500), false);
        jVar.j(BSMenu.SHARE, m6.e.i(CommunityMaterial.Icon3.cmd_share, R.color.green_500), false);
        jVar.j(BSMenu.CLOSE, m6.e.i(CommunityMaterial.Icon.cmd_close, R.color.red_500), false);
        jVar.H(null, m6.e.k(CommunityMaterial.Icon3.cmd_qrcode_scan).D(6));
        jVar.E(new c0(this, i1Var, jVar, aVar));
        jVar.K(null);
        j6.a s10 = jVar.s();
        s10.setOnCancelListener(new d0(this, i1Var));
        s10.show();
        this.f53367m = true;
    }

    @Override // u4.j
    public boolean j() {
        return false;
    }

    @Override // u4.j
    public void q() {
        P();
    }

    @Override // u4.j
    public void C() {
    }

    @Override // u4.j
    public void F() {
    }
}
