package com.cv.docscanner.cameraX;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.Toast;
import androidx.camera.core.CameraControl;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.TrashQueryEnum;
import com.cv.lufick.common.helper.l4;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.DocColorState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.google.android.material.button.MaterialButton;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: CameraXHelper.java */
/* loaded from: classes2.dex */
public class k0 {

    /* renamed from: a  reason: collision with root package name */
    Activity f11633a;

    /* renamed from: b  reason: collision with root package name */
    MediaPlayer f11634b = null;

    /* renamed from: c  reason: collision with root package name */
    MediaPlayer f11635c = null;

    /* renamed from: d  reason: collision with root package name */
    long f11636d = 0;

    /* compiled from: CameraXHelper.java */
    /* loaded from: classes2.dex */
    class a implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Switch f11637a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ NewCameraXActivity f11638b;

        a(Switch r22, NewCameraXActivity newCameraXActivity) {
            this.f11637a = r22;
            this.f11638b = newCameraXActivity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            w4.G0().k(l0.f11649c, this.f11637a.isChecked());
            int f10 = this.f11638b.B.f(this.f11638b.B.e());
            if (k0.k() && this.f11638b.y0() && (f10 == 90 || f10 == -90)) {
                this.f11638b.O.setVisibility(0);
            } else {
                this.f11638b.O.setVisibility(8);
            }
        }
    }

    public k0(Activity activity) {
        this.f11633a = activity;
    }

    public static void C(Long l10) {
        if (l10 == null) {
            return;
        }
        try {
            com.cv.lufick.common.model.p P1 = CVDatabaseHandler.c2().P1(l10.longValue(), false, TrashQueryEnum.ALL_SKIP_TRASH_FILTER);
            if (P1 != null) {
                P1.d0("");
                P1.e0(0.0f);
                CVDatabaseHandler.c2().l3(P1);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static boolean D() {
        return com.cv.lufick.common.helper.c.d().f().d(CameraSettingEnum.HOMESCREEN.name(), q3.a(R.bool.camera_as_home_screen_visibility_dv).booleanValue());
    }

    public static void F() {
        to.c.d().p(new com.cv.lufick.common.misc.r0());
        to.c.d().p(new com.cv.lufick.common.misc.n0());
        to.c.d().p(new com.cv.lufick.common.misc.y0());
        to.c.d().p(new com.cv.lufick.common.misc.l0());
    }

    public static void f(Bitmap bitmap, FileOutputStream fileOutputStream, ColorOptionEnum colorOptionEnum) {
        Bitmap bitmap2;
        try {
            bitmap2 = h(bitmap, colorOptionEnum);
            try {
                com.cv.lufick.common.helper.i0.d(bitmap2, com.facebook.spectrum.a.c(fileOutputStream));
                com.cv.lufick.common.helper.e0.T(bitmap2);
                com.cv.lufick.common.helper.e0.T(bitmap);
            } catch (Throwable th2) {
                th = th2;
                com.cv.lufick.common.helper.e0.T(bitmap2);
                com.cv.lufick.common.helper.e0.T(bitmap);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bitmap2 = null;
        }
    }

    public static void g(Bitmap bitmap, FileOutputStream fileOutputStream, ColorOptionEnum colorOptionEnum, int i10) {
        Bitmap g10 = z7.a.g(bitmap, z7.a.d(bitmap, i10), bitmap.getWidth(), bitmap.getHeight());
        com.cv.lufick.common.helper.e0.T(bitmap);
        f(g10, fileOutputStream, colorOptionEnum);
    }

    public static Bitmap h(Bitmap bitmap, ColorOptionEnum colorOptionEnum) {
        DocColorState docColorState = new DocColorState();
        docColorState.setCurrentMode(colorOptionEnum);
        docColorState.setIntensity(colorOptionEnum.getDefaultIntensity());
        docColorState.setIntensity2(colorOptionEnum.getDefaultIntensity2());
        docColorState.setIntensity3(colorOptionEnum.getDefaultIntensity3());
        docColorState.glslIntensity1 = colorOptionEnum.getGlslIntensity1();
        docColorState.glslIntensity2 = colorOptionEnum.getGlslIntensity2();
        docColorState.glslIntensity3 = colorOptionEnum.getGlslIntensity3();
        return z7.f.a(bitmap, docColorState, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(6:25|(4:26|27|28|29)|(13:(5:34|35|36|(1:38)(1:(1:45))|39)|52|53|(7:55|(1:57)|58|35|36|(0)(0)|39)|59|60|(1:64)|66|58|35|36|(0)(0)|39)|49|50|51) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01f0, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01f1, code lost:
        r7 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0177 A[Catch: all -> 0x01ea, TryCatch #6 {all -> 0x01ea, blocks: (B:37:0x0171, B:39:0x0177, B:41:0x01a7, B:43:0x01ab, B:45:0x01af), top: B:96:0x0171 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void j(java.io.File r17, int r18) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.docscanner.cameraX.k0.j(java.io.File, int):void");
    }

    public static boolean k() {
        return com.cv.lufick.common.helper.c.d().f().d(l0.f11649c, false);
    }

    public static boolean m() {
        return com.cv.lufick.common.helper.c.d().f().d("CAMERA_OPTION_KEY", q3.a(R.bool.system_camera_visibility_dv).booleanValue());
    }

    public static boolean n() {
        return com.cv.lufick.common.helper.c.d().f().d(CameraSettingEnum.CAPTURESOUND.name(), q3.a(R.bool.camera_sound_visibility_dv).booleanValue());
    }

    public static CaptureTypeMenuEnum o(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return CaptureTypeMenuEnum.valueOf(str);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return CaptureTypeMenuEnum.DOCUMENT;
    }

    public static AutoCropAndFilterEnum p() {
        try {
            return AutoCropAndFilterEnum.valueOf(w4.G0().j("AUTO_CROP_AND_FILTER", AutoCropAndFilterEnum.AUTO_CROP_WITH_FILTER.name()));
        } catch (Exception e10) {
            o6.a.h(e10);
            return AutoCropAndFilterEnum.AUTO_CROP_WITH_FILTER;
        }
    }

    public static ColorOptionEnum q(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return ColorOptionEnum.valueOf(str);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return z7.f.b(str);
    }

    public static boolean r(l lVar) {
        return com.cv.lufick.common.helper.c.d().f().d(lVar.f11642b.name(), false);
    }

    public static boolean t() {
        return com.cv.lufick.common.helper.c.d().f().d(l4.f13517a, q3.a(R.bool.volume_button_capture_visibility_dv).booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object u() {
        if (com.cv.lufick.common.helper.c.d().f().d("DEFAULT_CAMERA_SETTING_OPTION", true)) {
            com.cv.lufick.common.helper.c.d().f().k("DEFAULT_CAMERA_SETTING_OPTION", false);
            com.cv.lufick.common.helper.c.d().f().k(CameraSettingEnum.CAPTURESOUND.name(), true);
            com.cv.lufick.common.helper.c.d().f().k(CameraSettingEnum.FOCUSSOUND.name(), true);
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w(NewCameraXActivity newCameraXActivity) {
        if (newCameraXActivity.p0() != null) {
            newCameraXActivity.p0().n0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean x(sg.b bVar, androidx.camera.core.d1 d1Var, CameraControl cameraControl, sg.b bVar2, View view, sg.c cVar, k kVar, int i10) {
        if (kVar.isSelected()) {
            com.cv.lufick.common.helper.c.d().f().o(l0.f11647a, kVar.f11628b.name());
        }
        bVar.notifyDataSetChanged();
        E(d1Var, cameraControl);
        bVar2.notifyDataSetChanged();
        ei.d.j();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y(sg.b bVar, View view) {
        bVar.notifyDataSetChanged();
        ei.d.j();
    }

    public void A() {
        if (n()) {
            try {
                AudioManager audioManager = (AudioManager) com.cv.lufick.common.helper.c.d().getSystemService("audio");
                if (audioManager.getRingerMode() == 2 && audioManager.getStreamVolume(5) != 0) {
                    if (this.f11634b == null) {
                        if (Build.VERSION.SDK_INT <= 28) {
                            this.f11634b = MediaPlayer.create(com.cv.lufick.common.helper.c.d(), Uri.parse("file:///system/media/audio/ui/camera_click.ogg"));
                        } else {
                            this.f11634b = MediaPlayer.create(com.cv.lufick.common.helper.c.d(), Uri.parse("file:///system/product/media/audio/ui/camera_click.ogg"));
                        }
                    }
                    MediaPlayer mediaPlayer = this.f11634b;
                    if (mediaPlayer != null) {
                        mediaPlayer.start();
                    }
                }
            } catch (Exception e10) {
                String h10 = o6.a.h(e10);
                w4.v("NewCameraXActivity playCaptureSound method = " + h10);
                Toast.makeText(com.cv.lufick.common.helper.c.d(), h10, 0).show();
                try {
                    MediaPlayer mediaPlayer2 = this.f11634b;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.release();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public void B() {
        if (l().booleanValue()) {
            try {
                AudioManager audioManager = (AudioManager) com.cv.lufick.common.helper.c.d().getSystemService("audio");
                if (audioManager.getRingerMode() == 2 && audioManager.getStreamVolume(5) != 0) {
                    if (this.f11635c == null) {
                        if (Build.VERSION.SDK_INT <= 28) {
                            this.f11635c = MediaPlayer.create(com.cv.lufick.common.helper.c.d(), Uri.parse("file:///system/media/audio/ui/camera_focus.ogg"));
                        } else {
                            this.f11635c = MediaPlayer.create(com.cv.lufick.common.helper.c.d(), Uri.parse("file:///system/product/media/audio/ui/camera_focus.ogg"));
                        }
                    }
                    MediaPlayer mediaPlayer = this.f11635c;
                    if (mediaPlayer != null) {
                        mediaPlayer.start();
                    }
                }
            } catch (Exception e10) {
                String h10 = o6.a.h(e10);
                w4.v("NewCameraXActivity playFocusSound method = " + h10);
                Toast.makeText(com.cv.lufick.common.helper.c.d(), h10, 0).show();
                try {
                    MediaPlayer mediaPlayer2 = this.f11635c;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.release();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public void E(androidx.camera.core.d1 d1Var, CameraControl cameraControl) {
        try {
            u4 f10 = com.cv.lufick.common.helper.c.d().f();
            String str = l0.f11647a;
            CameraFlashModeEnum cameraFlashModeEnum = CameraFlashModeEnum.AUTO;
            CameraFlashModeEnum valueOf = CameraFlashModeEnum.valueOf(f10.j(str, cameraFlashModeEnum.name()));
            if (valueOf == CameraFlashModeEnum.ON) {
                cameraControl.f(false);
                d1Var.C0(1);
            } else if (valueOf == CameraFlashModeEnum.OFF) {
                cameraControl.f(false);
                d1Var.C0(2);
            } else if (valueOf == cameraFlashModeEnum) {
                cameraControl.f(false);
                d1Var.C0(0);
            } else if (valueOf == CameraFlashModeEnum.FLASHLIGHT) {
                cameraControl.f(true);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void G(final NewCameraXActivity newCameraXActivity, final CameraControl cameraControl, final androidx.camera.core.d1 d1Var, final sg.b bVar) {
        if (cameraControl != null && d1Var != null) {
            ei.d e10 = ei.d.e(newCameraXActivity, R.layout.camerax_flash_custom_layout);
            e10.n(new ei.f() { // from class: com.cv.docscanner.cameraX.g0
                @Override // ei.f
                public final void a() {
                    k0.w(NewCameraXActivity.this);
                }
            });
            e10.f(true).o(q3.e(R.string.camera_setting));
            e10.m(false);
            e10.h(false);
            e10.l(R.color.black_transparent_75);
            e10.p();
            View i10 = e10.i();
            if (i10 == null) {
                Toast.makeText(newCameraXActivity, (int) R.string.some_error_occurred, 1).show();
                return;
            }
            RecyclerView recyclerView = (RecyclerView) i10.findViewById(R.id.camera_flash_recycle_view);
            MaterialButton materialButton = (MaterialButton) i10.findViewById(R.id.flashlight_close_btn);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new k(CommunityMaterial.Icon2.cmd_flash, CameraFlashModeEnum.ON));
            arrayList.add(new k(CommunityMaterial.Icon2.cmd_flash_off, CameraFlashModeEnum.OFF));
            arrayList.add(new k(CommunityMaterial.Icon2.cmd_flash_auto, CameraFlashModeEnum.AUTO));
            arrayList.add(new k(CommunityMaterial.Icon2.cmd_flashlight, CameraFlashModeEnum.FLASHLIGHT));
            tg.a aVar = new tg.a();
            final sg.b l02 = sg.b.l0(aVar);
            recyclerView.setAdapter(l02);
            recyclerView.setLayoutManager(new GridLayoutManager(newCameraXActivity, 4));
            aVar.r(arrayList);
            l02.y0(true);
            l02.z0(true);
            l02.p0(false);
            l02.m0(true);
            l02.q0(new xg.h() { // from class: com.cv.docscanner.cameraX.h0
                @Override // xg.h
                public final boolean k(View view, sg.c cVar, sg.l lVar, int i11) {
                    boolean x10;
                    x10 = k0.this.x(l02, d1Var, cameraControl, bVar, view, cVar, (k) lVar, i11);
                    return x10;
                }
            });
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    k0.y(sg.b.this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H() {
        try {
            MediaPlayer mediaPlayer = this.f11634b;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer2 = this.f11635c;
            if (mediaPlayer2 != null) {
                mediaPlayer2.stop();
            }
        } catch (Exception e10) {
            Log.e(getClass().getSimpleName(), "Error:", e10);
        }
    }

    public File I(Bitmap bitmap, File file) {
        FileOutputStream fileOutputStream;
        bg.b bVar = new bg.b();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            com.cv.lufick.common.helper.i0.d(bitmap, com.facebook.spectrum.a.c(fileOutputStream));
            fileOutputStream.flush();
            w4.q(fileOutputStream);
        } catch (Exception e11) {
            e = e11;
            fileOutputStream2 = fileOutputStream;
            o6.a.h(e);
            w4.q(fileOutputStream2);
            bVar.a("Camera scan bitmap save and compress time");
            return file;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            w4.q(fileOutputStream2);
            throw th;
        }
        bVar.a("Camera scan bitmap save and compress time");
        return file;
    }

    public boolean i(Activity activity) {
        try {
            if (!activity.getPackageManager().hasSystemFeature("android.hardware.camera.flash")) {
                return false;
            }
            return true;
        } catch (Exception e10) {
            String h10 = o6.a.h(e10);
            w4.v("NewCameraXActivity cameraXHelper class checkDeviceFlashLight error = " + h10);
            return false;
        }
    }

    public Boolean l() {
        return Boolean.valueOf(com.cv.lufick.common.helper.c.d().f().d(CameraSettingEnum.FOCUSSOUND.name(), true));
    }

    public void s() {
        try {
            m2.e.d(new Callable() { // from class: com.cv.docscanner.cameraX.f0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Object u10;
                    u10 = k0.u();
                    return u10;
                }
            });
        } catch (Exception e10) {
            String h10 = o6.a.h(e10);
            w4.v("insertCameraSoundDefaultValue camera-x sound error = " + h10);
        }
    }

    public void z(NewCameraXActivity newCameraXActivity) {
        View inflate = LayoutInflater.from(com.cv.lufick.common.helper.c.d()).inflate(R.layout.inflate_camera_image_rotate_dialog, (ViewGroup) null);
        Switch r12 = (Switch) inflate.findViewById(R.id.default_rotation_switch);
        r12.setTextColor(com.lufick.globalappsmodule.theme.b.f30221e);
        r12.setChecked(k());
        new bb.b(newCameraXActivity).u(q3.e(R.string.camera_image_rotate)).v(inflate).d(true).q(q3.e(R.string.f11025ok), new a(r12, newCameraXActivity)).L(q3.e(R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.cv.docscanner.cameraX.j0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        }).w();
    }

    public void J(Activity activity) {
    }
}
