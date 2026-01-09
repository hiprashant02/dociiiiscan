package g5;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Point;
import android.net.Uri;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.docscanner.activity.ManualSaveToCloudActivity;
import com.cv.docscanner.activity.NewBatchEditorActivity;
import com.cv.docscanner.activity.SettingsNativeActivity;
import com.cv.docscanner.favorite.FavoriteActivity;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.docscanner.model.TagBottomSheetModel;
import com.cv.docscanner.newocr.OcrActivity;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.app_enums.TRANSFER_TYPE;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.misc.SORTBY;
import com.cv.lufick.common.model.EDITING_MODE;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.cv.lufick.pdfeditor.WEditorActivity;
import com.google.android.material.button.MaterialButton;
import com.google.api.client.util.IOUtils;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.community_material_typeface_library.CustomCDSFont;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: AppMainActivityHelper.java */
/* loaded from: classes2.dex */
public class r0 {

    /* renamed from: a */
    Activity f43366a;

    /* compiled from: AppMainActivityHelper.java */
    /* loaded from: classes2.dex */
    public class a implements com.cv.lufick.common.helper.z0 {

        /* renamed from: a */
        final /* synthetic */ com.cv.lufick.common.model.p f43367a;

        /* renamed from: b */
        final /* synthetic */ int f43368b;

        a(com.cv.lufick.common.model.p pVar, int i10) {
            r0.this = r1;
            this.f43367a = pVar;
            this.f43368b = i10;
        }

        @Override // com.cv.lufick.common.helper.z0
        public void a(String str, String str2) {
            this.f43367a.v0(str);
            r0.O1(this.f43367a);
            r0.this.v1(this.f43368b, true);
        }
    }

    /* compiled from: AppMainActivityHelper.java */
    /* loaded from: classes2.dex */
    public class b implements m2.d<Object, Object> {

        /* renamed from: a */
        final /* synthetic */ MaterialDialog f43370a;

        /* renamed from: b */
        final /* synthetic */ Activity f43371b;

        /* renamed from: c */
        final /* synthetic */ ArrayList f43372c;

        b(MaterialDialog materialDialog, Activity activity, ArrayList arrayList) {
            r0.this = r1;
            this.f43370a = materialDialog;
            this.f43371b = activity;
            this.f43372c = arrayList;
        }

        @Override // m2.d
        public Object a(m2.e<Object> eVar) {
            com.cv.lufick.common.helper.w4.k(this.f43370a);
            if (!eVar.m()) {
                r0.x1(this.f43371b, true);
                Toast.makeText(com.cv.lufick.common.helper.c.d(), com.cv.lufick.common.helper.q3.e(R.string.moved_to_trash), 1).show();
            } else {
                Toast.makeText(com.cv.lufick.common.helper.c.d(), o6.a.h(eVar.i()), 0).show();
            }
            com.cv.lufick.common.helper.a1.b(this.f43372c);
            return null;
        }
    }

    /* compiled from: AppMainActivityHelper.java */
    /* loaded from: classes2.dex */
    public class c implements Callable<Object> {

        /* renamed from: a */
        final /* synthetic */ ArrayList f43374a;

        c(ArrayList arrayList) {
            r0.this = r1;
            this.f43374a = arrayList;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            r0.this.n1(this.f43374a);
            return null;
        }
    }

    /* compiled from: AppMainActivityHelper.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class d {

        /* renamed from: a */
        static final /* synthetic */ int[] f43376a;

        static {
            int[] iArr = new int[BSMenu.values().length];
            f43376a = iArr;
            try {
                iArr[BSMenu.DELETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43376a[BSMenu.COMPRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43376a[BSMenu.SHARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43376a[BSMenu.PDF_JPEG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f43376a[BSMenu.RENAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f43376a[BSMenu.SAVE_TO_GALLERY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f43376a[BSMenu.MOVE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f43376a[BSMenu.COPY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f43376a[BSMenu.SEND_TO_ME.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f43376a[BSMenu.FAVOURITE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f43376a[BSMenu.COLLAGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f43376a[BSMenu.OCR_TEXT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f43376a[BSMenu.DOCUMENT_EDITING.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f43376a[BSMenu.MANUAL_EDIT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f43376a[BSMenu.ADD_TAG.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f43376a[BSMenu.LOCK_MENU.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f43376a[BSMenu.ADD_TO_HOME_SCREEN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f43376a[BSMenu.SAVE_TO_CLOUD.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f43376a[BSMenu.TIME_DATE_SETTING.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f43376a[BSMenu.EDIT.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f43376a[BSMenu.EDIT_PDF.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f43376a[BSMenu.ADVANCED_EDIT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f43376a[BSMenu.DUPLICATE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f43376a[BSMenu.DETAILS.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
        }
    }

    /* compiled from: AppMainActivityHelper.java */
    /* loaded from: classes2.dex */
    public interface e {
        void a(ArrayList<com.cv.lufick.common.model.q> arrayList, ArrayList<File> arrayList2, ArrayList<File> arrayList3, boolean z10);
    }

    /* compiled from: AppMainActivityHelper.java */
    /* loaded from: classes2.dex */
    public interface f {
        void a(ArrayList<File> arrayList);
    }

    public r0(androidx.appcompat.app.d dVar) {
        this.f43366a = dVar;
    }

    public static /* synthetic */ Object A0(com.cv.lufick.common.misc.l lVar, m2.e eVar) {
        to.c.d().p(new com.cv.lufick.common.misc.u());
        if (lVar != null) {
            lVar.a();
            return null;
        }
        return null;
    }

    public static void A1(Activity activity, long[] jArr) {
        Intent intent = new Intent(activity, ManualSaveToCloudActivity.class);
        intent.putExtra("CLOUD_UPLOAD_FOLDER_DATA_MODAL_Ids", jArr);
        activity.startActivity(intent);
    }

    public /* synthetic */ void B0(t0 t0Var, CheckBox checkBox, ArrayList arrayList, com.cv.lufick.common.misc.l lVar, Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
        androidx.appcompat.view.b bVar;
        if (t0Var != null && (bVar = t0Var.f43457a) != null) {
            bVar.c();
        }
        com.cv.lufick.common.helper.w4.G0().k(AppMainActivity.N, checkBox.isChecked());
        materialDialog.dismiss();
        if (checkBox.isChecked()) {
            m1(arrayList).g(new r(lVar), m2.e.f48664k);
        } else {
            Z(arrayList, activity).g(new s(lVar), m2.e.f48664k);
        }
    }

    public static SpannableString C1(String str, String str2) {
        try {
            SpannableString spannableString = new SpannableString(str + TokenAuthenticationScheme.SCHEME_DELIMITER + str2);
            spannableString.setSpan(new RelativeSizeSpan(0.85714287f), str.length(), str.length() + str2.length(), 33);
            return spannableString;
        } catch (Exception unused) {
            return new SpannableString(com.cv.lufick.common.helper.q3.e(R.string.pdf));
        }
    }

    public /* synthetic */ void D0(com.cv.lufick.common.model.q qVar, int i10) {
        CVDatabaseHandler.c2().b3(qVar.A());
        v1(i10, true);
        if (v3.D(this.f43366a, String.valueOf(qVar.A()))) {
            v3.G(this.f43366a, qVar.D(), qVar.A());
        }
        if (com.cv.lufick.common.helper.c.d().f().d("recent_item_key", com.cv.lufick.common.helper.q3.a(R.bool.quick_access_visibility_dv).booleanValue())) {
            to.c.d().p(new com.cv.lufick.common.misc.r0());
        }
    }

    public static /* synthetic */ ArrayList E0(ArrayList arrayList, com.cv.lufick.common.helper.k3 k3Var) {
        ArrayList arrayList2 = new ArrayList();
        try {
            String i10 = com.cv.lufick.common.helper.x3.i(com.cv.lufick.common.helper.c.d());
            File P = com.cv.lufick.common.model.p.P(i10);
            File f10 = com.cv.lufick.common.model.p.f(i10);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList arrayList3 = (ArrayList) it2.next();
                ArrayList arrayList4 = new ArrayList();
                if (!arrayList3.isEmpty()) {
                    String D = CVDatabaseHandler.c2().S1(((com.cv.lufick.common.model.p) arrayList3.get(0)).z()).D();
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        File R = ((com.cv.lufick.common.model.p) it3.next()).R(P, f10);
                        if (R.exists()) {
                            arrayList4.add(R);
                        }
                    }
                    com.cv.lufick.common.helper.y2 y2Var = new com.cv.lufick.common.helper.y2(com.cv.lufick.common.helper.h0.h(), arrayList4, D);
                    k3Var.a(arrayList4.size());
                    y2Var.f13666e = k3Var;
                    arrayList2.add(new File(com.cv.lufick.common.helper.h0.d(y2Var)));
                }
            }
            return arrayList2;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public static /* synthetic */ Object F0(com.cv.lufick.common.helper.k3 k3Var, f fVar, Activity activity, m2.e eVar) {
        k3Var.e();
        if (!eVar.m()) {
            fVar.a((ArrayList) eVar.j());
        } else {
            Toast.makeText(activity, o6.a.h(eVar.i()), 1).show();
            fVar.a(null);
        }
        return null;
    }

    public /* synthetic */ void G0(BSMenu bSMenu, com.cv.lufick.common.model.q qVar, int i10, boolean z10) {
        W(bSMenu, qVar, i10);
        if (z10) {
            v1(i10, true);
        }
    }

    public /* synthetic */ void H0(BSMenu bSMenu, com.cv.lufick.common.model.q qVar, int i10, boolean z10) {
        W(bSMenu, qVar, i10);
    }

    private void H1(com.cv.lufick.common.model.p pVar, int i10) {
        com.cv.lufick.common.helper.w1.l(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.rename), pVar, new a(pVar, i10));
    }

    public /* synthetic */ void I0(BSMenu bSMenu, com.cv.lufick.common.model.p pVar, int i10, String str, com.cv.lufick.common.model.q qVar, boolean z10) {
        q0(this.f43366a, bSMenu, pVar, i10, str, qVar);
        if (z10) {
            v1(i10, true);
        }
    }

    public /* synthetic */ void J0(BSMenu bSMenu, com.cv.lufick.common.model.p pVar, int i10, String str, com.cv.lufick.common.model.q qVar, boolean z10) {
        q0(this.f43366a, bSMenu, pVar, i10, str, qVar);
    }

    public /* synthetic */ void K0(com.cv.lufick.common.model.q qVar, int i10) {
        CVDatabaseHandler.c2().b3(qVar.A());
        v1(i10, false);
        x1(this.f43366a, true);
    }

    public static /* synthetic */ Object L0(long j10) {
        CVDatabaseHandler.c2().F2(j10);
        return null;
    }

    private void L1(Activity activity, com.cv.lufick.common.model.p pVar) {
        View inflate = LayoutInflater.from(activity).inflate(R.layout.custom_image_property_layout, (ViewGroup) null);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.property_image);
        TextView textView = (TextView) inflate.findViewById(R.id.image_title);
        TextView textView2 = (TextView) inflate.findViewById(R.id.image_path);
        TextView textView3 = (TextView) inflate.findViewById(R.id.created_date);
        TextView textView4 = (TextView) inflate.findViewById(R.id.size);
        TextView textView5 = (TextView) inflate.findViewById(R.id.file_type);
        TextView textView6 = (TextView) inflate.findViewById(R.id.resolution);
        try {
            com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).s(pVar.Q()).m0(com.cv.lufick.common.helper.w4.B0(pVar.Q())).c().V0(0.1f).I0(imageView);
            textView.setText(pVar.K());
            textView2.setText(" : " + pVar.Q());
            textView3.setText(" : " + pVar.j());
            textView4.setText(" : " + Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), pVar.Q().length()));
            textView5.setText(" : " + i0(pVar.Q().getPath()));
            Point e10 = com.cv.lufick.common.helper.r1.e(pVar.Q().getPath());
            if (e10 != null) {
                textView6.setText(" : " + e10.x + " x " + e10.y);
            }
        } catch (Exception e11) {
            Toast.makeText(activity, o6.a.h(e11), 0).show();
        }
        new MaterialDialog.e(activity).T(com.cv.lufick.common.helper.q3.e(R.string.details)).o(inflate, true).L(R.string.f11025ok).c(false).K(new f0()).P();
    }

    public /* synthetic */ Object M0(MaterialDialog materialDialog, m2.e eVar) {
        com.cv.lufick.common.helper.w4.k(materialDialog);
        if (!eVar.m()) {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), com.cv.lufick.common.helper.q3.e(R.string.moved_to_trash), 1).show();
        } else {
            o6.a.h(eVar.i());
        }
        x1(this.f43366a, true);
        return null;
    }

    public static void M1(Context context, com.cv.lufick.common.misc.a aVar) {
        j6.j jVar = new j6.j(context, "");
        jVar.f47003a = true;
        jVar.f47014l = true;
        jVar.n(new TagBottomSheetModel(jVar, aVar));
        jVar.r();
        jVar.s().show();
    }

    public /* synthetic */ Object N0(ArrayList arrayList, ArrayList arrayList2) {
        n1(arrayList);
        k1(arrayList2);
        return null;
    }

    public static void N1(Activity activity, int i10) {
        Intent intent = new Intent(activity, NewGalleryActivity.class);
        intent.putExtra("MAX_IMAGE_SELECTION", i10);
        activity.startActivityForResult(intent, 201);
    }

    public /* synthetic */ Object O0(MaterialDialog materialDialog, m2.e eVar) {
        com.cv.lufick.common.helper.w4.k(materialDialog);
        if (!eVar.m()) {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), com.cv.lufick.common.helper.q3.e(R.string.moved_to_trash), 1).show();
        } else {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), o6.a.h(eVar.i()), 0).show();
        }
        x1(this.f43366a, true);
        return null;
    }

    public static void O1(com.cv.lufick.common.model.p pVar) {
        CVDatabaseHandler.c2().W2(pVar);
        CVDatabaseHandler.c2().R2(pVar.B());
        CVDatabaseHandler.c2().b3(pVar.z());
    }

    private void P(j6.j jVar) {
        LinkedList linkedList = new LinkedList();
        BSMenu bSMenu = BSMenu.EDIT;
        l6.c cVar = new l6.c(bSMenu, bSMenu.title(), m6.e.l(CommunityMaterial.Icon.cmd_clipboard_edit_outline));
        BSMenu bSMenu2 = BSMenu.MANUAL_EDIT;
        linkedList.add(new l6.g(new l6.c(bSMenu2, bSMenu2.title(), com.cv.lufick.common.helper.q3.e(R.string.manual_edit_subtitle), m6.e.l(CommunityMaterial.Icon3.cmd_square_edit_outline), true)));
        BSMenu bSMenu3 = BSMenu.DOCUMENT_EDITING;
        linkedList.add(new l6.g(new l6.c(bSMenu3, bSMenu3.title(), com.cv.lufick.common.helper.q3.e(R.string.batch_edit_subtitle), m6.e.l(CommunityMaterial.Icon3.cmd_pencil_box_multiple), true)));
        linkedList.add(new l6.g(new l6.c(BSMenu.ADVANCED_EDIT, g0(), com.cv.lufick.common.helper.q3.e(R.string.advance_edit_subtitle), m6.e.l(CommunityMaterial.Icon2.cmd_file_document_edit), true)));
        jVar.q(cVar, linkedList);
    }

    public /* synthetic */ Object P0(ArrayList arrayList) {
        k1(arrayList);
        return null;
    }

    private void Q(j6.j jVar, String str, CommunityMaterial.Icon2 icon2) {
        LinkedList linkedList = new LinkedList();
        BSMenu bSMenu = BSMenu.MORE;
        l6.c cVar = new l6.c(bSMenu, bSMenu.title(), m6.e.l(CommunityMaterial.Icon.cmd_dots_vertical_circle));
        linkedList.add(new l6.g(new l6.c(BSMenu.FAVOURITE, str, m6.e.l(icon2), true)));
        BSMenu bSMenu2 = BSMenu.OCR_TEXT;
        linkedList.add(new l6.g(new l6.c(bSMenu2, bSMenu2.title(), m6.e.l(CommunityMaterial.Icon2.cmd_format_text), true)));
        BSMenu bSMenu3 = BSMenu.DUPLICATE;
        linkedList.add(new l6.g(new l6.c(bSMenu3, bSMenu3.title(), m6.e.l(CommunityMaterial.Icon.cmd_content_duplicate), true)));
        BSMenu bSMenu4 = BSMenu.RENAME;
        linkedList.add(new l6.g(new l6.c(bSMenu4, bSMenu4.title(), m6.e.l(CommunityMaterial.Icon3.cmd_rename_box), true)));
        BSMenu bSMenu5 = BSMenu.TIME_DATE_SETTING;
        linkedList.add(new l6.g(new l6.c(bSMenu5, bSMenu5.title(), m6.e.l(CommunityMaterial.Icon.cmd_calendar), true)));
        jVar.q(cVar, linkedList);
    }

    public /* synthetic */ Object Q0(MaterialDialog materialDialog, m2.e eVar) {
        com.cv.lufick.common.helper.w4.k(materialDialog);
        if (!eVar.m()) {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), com.cv.lufick.common.helper.q3.e(R.string.moved_to_trash), 1).show();
        } else {
            o6.a.h(eVar.i());
        }
        x1(this.f43366a, true);
        return null;
    }

    private void R(j6.j jVar, String str, CommunityMaterial.Icon2 icon2) {
        LinkedList linkedList = new LinkedList();
        BSMenu bSMenu = BSMenu.MORE;
        l6.c cVar = new l6.c(bSMenu, bSMenu.title(), m6.e.l(CommunityMaterial.Icon.cmd_dots_vertical_circle));
        linkedList.add(new l6.g(new l6.c(BSMenu.FAVOURITE, str, m6.e.l(icon2), true)));
        BSMenu bSMenu2 = BSMenu.OCR_TEXT;
        linkedList.add(new l6.g(new l6.c(bSMenu2, bSMenu2.title(), m6.e.l(CommunityMaterial.Icon2.cmd_format_text), true)));
        BSMenu bSMenu3 = BSMenu.COPY;
        linkedList.add(new l6.g(new l6.c(bSMenu3, bSMenu3.title(), m6.e.l(CommunityMaterial.Icon.cmd_content_copy), true)));
        BSMenu bSMenu4 = BSMenu.RENAME;
        linkedList.add(new l6.g(new l6.c(bSMenu4, bSMenu4.title(), m6.e.l(CommunityMaterial.Icon3.cmd_rename_box), true)));
        BSMenu bSMenu5 = BSMenu.ADD_TAG;
        linkedList.add(new l6.g(new l6.c(bSMenu5, bSMenu5.title(), m6.e.l(CommunityMaterial.Icon3.cmd_tag_plus), true)));
        BSMenu bSMenu6 = BSMenu.ADD_TO_HOME_SCREEN;
        linkedList.add(new l6.g(new l6.c(bSMenu6, bSMenu6.title(), m6.e.l(CommunityMaterial.Icon2.cmd_home_export_outline), true)));
        BSMenu bSMenu7 = BSMenu.TIME_DATE_SETTING;
        linkedList.add(new l6.g(new l6.c(bSMenu7, bSMenu7.title(), m6.e.l(CommunityMaterial.Icon.cmd_calendar), true)));
        jVar.q(cVar, linkedList);
    }

    public static /* synthetic */ void R0(ArrayList arrayList, Activity activity, PDFOperation pDFOperation, boolean z10) {
        com.cv.lufick.common.helper.m3.n(arrayList);
        com.cv.lufick.pdfpreviewcompress.helper.b.b(activity, arrayList, pDFOperation);
    }

    public static SpannableString S(String str) {
        SpannableString spannableString = new SpannableString(str + " (Beta)");
        spannableString.setSpan(new ForegroundColorSpan(com.cv.lufick.common.helper.q3.b(R.color.blue_500)), spannableString.toString().indexOf("(Beta)"), spannableString.length(), 33);
        return spannableString;
    }

    public static /* synthetic */ Object S0(long j10) {
        com.cv.lufick.common.helper.m0.a(j10);
        return null;
    }

    public static SpannableString T(String str, String str2) {
        SpannableString spannableString = new SpannableString(str + TokenAuthenticationScheme.SCHEME_DELIMITER + str2);
        spannableString.setSpan(new ForegroundColorSpan(com.cv.lufick.common.helper.q3.b(R.color.blue_500)), spannableString.toString().indexOf(str2), spannableString.length(), 33);
        return spannableString;
    }

    public /* synthetic */ Object T0(MaterialDialog materialDialog, m2.e eVar) {
        com.cv.lufick.common.helper.w4.k(materialDialog);
        if (!eVar.m()) {
            to.c.d().p(new com.cv.lufick.common.misc.u());
            Toast.makeText(com.cv.lufick.common.helper.c.d(), com.cv.lufick.common.helper.q3.e(R.string.deleted_successfully), 1).show();
        } else {
            o6.a.h(eVar.i());
        }
        x1(this.f43366a, true);
        return null;
    }

    public static void U(Activity activity, ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList, String[] strArr, String str) {
        k0(activity, arrayList, new t(arrayList, activity, strArr));
    }

    public /* synthetic */ Object U0(ArrayList arrayList, ArrayList arrayList2) {
        com.cv.lufick.common.helper.m0.d(arrayList);
        com.cv.lufick.common.helper.m0.c(this.f43366a, arrayList2);
        return null;
    }

    private void V(com.cv.lufick.common.model.p pVar, int i10) {
        if (pVar.C() == 1) {
            CVDatabaseHandler.c2().Q2(Long.valueOf(pVar.B()), 0);
            pVar.k0(0);
            Toast.makeText(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.marked_as_unfavourite), 0).show();
        } else {
            CVDatabaseHandler.c2().Q2(Long.valueOf(pVar.B()), 1);
            pVar.k0(1);
            Toast.makeText(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.marked_as_favourite), 0).show();
        }
        Activity activity = this.f43366a;
        if (activity instanceof FavoriteActivity) {
            x1(activity, true);
            return;
        }
        if (activity instanceof AppMainActivity) {
            ((AppMainActivity) activity).m0();
        }
        v1(i10, true);
    }

    public /* synthetic */ Object V0(MaterialDialog materialDialog, m2.e eVar) {
        com.cv.lufick.common.helper.w4.k(materialDialog);
        if (!eVar.m()) {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), com.cv.lufick.common.helper.q3.e(R.string.deleted_successfully), 0).show();
        } else {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), o6.a.h(eVar.i()), 0).show();
        }
        x1(this.f43366a, true);
        return null;
    }

    private void W(BSMenu bSMenu, com.cv.lufick.common.model.q qVar, int i10) {
        switch (d.f43376a[bSMenu.ordinal()]) {
            case 1:
                b0(this.f43366a, com.cv.lufick.common.helper.e0.z(qVar), null, null);
                return;
            case 2:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                } else {
                    com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f43366a).j(com.cv.lufick.common.helper.e0.z(qVar)).l(PDFOperation.COMPRESS));
                    return;
                }
            case 3:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                } else {
                    com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f43366a).j(com.cv.lufick.common.helper.e0.z(qVar)).l(PDFOperation.SHARE).g(true));
                    return;
                }
            case 4:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                } else {
                    com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f43366a).j(com.cv.lufick.common.helper.e0.z(qVar)));
                    return;
                }
            case 5:
                f0(qVar, i10);
                return;
            case 6:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                } else {
                    z1(this.f43366a, qVar);
                    return;
                }
            case 7:
                e7.i(this.f43366a, com.cv.lufick.common.helper.e0.z(qVar), TRANSFER_TYPE.MOVE);
                return;
            case 8:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                } else {
                    e7.i(this.f43366a, com.cv.lufick.common.helper.e0.z(qVar), TRANSFER_TYPE.COPY);
                    return;
                }
            case 9:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                }
                ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList = new ArrayList<>();
                arrayList.add(com.cv.lufick.common.model.q.f(this.f43366a, qVar));
                B1(this.f43366a, arrayList, qVar.D());
                return;
            case 10:
                X(this.f43366a, qVar, i10);
                if (i10 == -1) {
                    x1(this.f43366a, true);
                    return;
                }
                return;
            case 11:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                } else {
                    c0(qVar);
                    return;
                }
            case 12:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                } else {
                    p1(qVar);
                    return;
                }
            case 13:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                } else {
                    d0(qVar);
                    return;
                }
            case 14:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                } else {
                    e0(qVar);
                    return;
                }
            case 15:
                M1(this.f43366a, qVar);
                return;
            case 16:
                i1(qVar, i10);
                return;
            case 17:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                } else if (!v3.D(this.f43366a, String.valueOf(qVar.A()))) {
                    v3.E(this.f43366a, qVar, null, qVar.D());
                    return;
                } else {
                    v3.F(this.f43366a);
                    return;
                }
            case 18:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                } else {
                    A1(this.f43366a, new long[]{qVar.A()});
                    return;
                }
            case 19:
                s1(this.f43366a);
                return;
            case 20:
            case 21:
            case 22:
                if (!r0(qVar)) {
                    com.cv.lufick.common.helper.w4.z1(this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.document_has_no_pages));
                    return;
                }
                Intent intent = new Intent(this.f43366a, WEditorActivity.class);
                ArrayList arrayList2 = new ArrayList();
                if (com.cv.lufick.common.helper.y0.h(qVar)) {
                    ArrayList<com.cv.lufick.common.model.p> s12 = CVDatabaseHandler.c2().s1(qVar.A());
                    String i11 = com.cv.lufick.common.helper.x3.i(com.cv.lufick.common.helper.c.d());
                    File P = com.cv.lufick.common.model.p.P(i11);
                    File f10 = com.cv.lufick.common.model.p.f(i11);
                    Iterator<com.cv.lufick.common.model.p> it2 = s12.iterator();
                    while (it2.hasNext()) {
                        File R = it2.next().R(P, f10);
                        if (R.exists()) {
                            arrayList2.add(R.getPath());
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    intent.putExtra("PATH_LIST", arrayList2);
                    intent.putExtra("FOLDER_ID", qVar.A());
                }
                this.f43366a.startActivity(intent);
                return;
            default:
                return;
        }
    }

    public static void X(Activity activity, com.cv.lufick.common.model.q qVar, int i10) {
        if (qVar.z() == 1) {
            CVDatabaseHandler.c2().P2(Long.valueOf(qVar.A()), 0);
            qVar.W(0);
            Toast.makeText(activity, com.cv.lufick.common.helper.q3.e(R.string.marked_as_unfavourite), 0).show();
        } else {
            CVDatabaseHandler.c2().P2(Long.valueOf(qVar.A()), 1);
            qVar.W(1);
            Toast.makeText(activity, com.cv.lufick.common.helper.q3.e(R.string.marked_as_favourite), 0).show();
        }
        ArrayList<com.cv.lufick.common.model.q> m12 = CVDatabaseHandler.c2().m1();
        if (m12.size() + CVDatabaseHandler.c2().N1() <= 1) {
            x1(activity, true);
        } else {
            to.c.d().p(new com.cv.lufick.common.misc.r0());
        }
    }

    public /* synthetic */ void X0(CheckBox checkBox, ArrayList arrayList, Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
        com.cv.lufick.common.helper.c.d().f().k(AppMainActivity.N, checkBox.isChecked());
        if (com.cv.lufick.common.helper.c.d().f().c(AppMainActivity.N)) {
            o1(arrayList, activity);
        } else {
            a0(arrayList, activity);
        }
    }

    public static /* synthetic */ void Z0(int[] iArr, MaterialButton materialButton, MaterialButton materialButton2, DialogInterface dialogInterface, int i10) {
        iArr[0] = i10;
        if (i10 == 3) {
            materialButton.setText(R.string.f11025ok);
            materialButton2.setVisibility(8);
            return;
        }
        materialButton.setText(com.cv.lufick.common.helper.q3.e(R.string.ascending));
        materialButton2.setVisibility(0);
    }

    public /* synthetic */ void a1(int[] iArr, androidx.appcompat.app.c cVar, View view) {
        com.cv.lufick.common.helper.u4 G0 = com.cv.lufick.common.helper.w4.G0();
        int i10 = iArr[0];
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        SORTBY sortby = SORTBY.ITEM_SEQUENCE;
                        G0.o("FOLDER_BUCKET_SORTING", sortby.name());
                        G0.o("FOLDER_SORTING", sortby.name());
                        Activity activity = this.f43366a;
                        if (activity instanceof AppMainActivity) {
                            ((AppMainActivity) activity).f11092s.e();
                        }
                    }
                } else {
                    SORTBY sortby2 = SORTBY.LAST_MODIFY_ASCENDING_DATE;
                    G0.o("FOLDER_BUCKET_SORTING", sortby2.name());
                    G0.o("FOLDER_SORTING", sortby2.name());
                    x1(this.f43366a, true);
                }
            } else {
                SORTBY sortby3 = SORTBY.ASCENDING_NAME;
                G0.o("FOLDER_BUCKET_SORTING", sortby3.name());
                G0.o("FOLDER_SORTING", sortby3.name());
                x1(this.f43366a, true);
            }
        } else {
            SORTBY sortby4 = SORTBY.ASCENDING_DATE;
            G0.o("FOLDER_BUCKET_SORTING", sortby4.name());
            G0.o("FOLDER_SORTING", sortby4.name());
            x1(this.f43366a, true);
        }
        cVar.dismiss();
    }

    public /* synthetic */ void b1(int[] iArr, androidx.appcompat.app.c cVar, View view) {
        com.cv.lufick.common.helper.u4 G0 = com.cv.lufick.common.helper.w4.G0();
        int i10 = iArr[0];
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    SORTBY sortby = SORTBY.LAST_MODIFY_DESCENDING_DATE;
                    G0.o("FOLDER_BUCKET_SORTING", sortby.name());
                    G0.o("FOLDER_SORTING", sortby.name());
                }
            } else {
                SORTBY sortby2 = SORTBY.DESCENDING_NAME;
                G0.o("FOLDER_BUCKET_SORTING", sortby2.name());
                G0.o("FOLDER_SORTING", sortby2.name());
            }
        } else {
            SORTBY sortby3 = SORTBY.DESCENDING_DATE;
            G0.o("FOLDER_BUCKET_SORTING", sortby3.name());
            G0.o("FOLDER_SORTING", sortby3.name());
        }
        cVar.dismiss();
        x1(this.f43366a, true);
    }

    private void c0(com.cv.lufick.common.model.q qVar) {
        ArrayList<com.cv.lufick.common.model.p> f10 = com.cv.lufick.common.model.q.f(null, qVar);
        com.cv.lufick.common.helper.w4.v("Click folder bottom collage menu size " + f10.size());
        if (f10.size() > 0) {
            ImageActivity.J0(this.f43366a, f10, qVar.A(), EDITING_MODE.DEFAULT_PHOTO_EDITING);
        }
    }

    public /* synthetic */ void c1(com.cv.lufick.common.model.q qVar, int i10, l6.c cVar) {
        o0(cVar.f48275a, qVar, i10);
    }

    private void d0(com.cv.lufick.common.model.q qVar) {
        ArrayList<com.cv.lufick.common.model.p> f10 = com.cv.lufick.common.model.q.f(this.f43366a, qVar);
        Intent intent = new Intent(this.f43366a, NewBatchEditorActivity.class);
        intent.putExtra("BATCH_MODE_FILE_LIST_IDS", com.cv.lufick.common.model.p.o(f10));
        intent.putExtra("BATCH_MODE_AUTO_CROP", false);
        this.f43366a.startActivity(intent);
    }

    public /* synthetic */ void d1(com.cv.lufick.common.model.q qVar, int i10) {
        o0(BSMenu.RENAME, qVar, i10);
    }

    private void e0(com.cv.lufick.common.model.q qVar) {
        ArrayList<com.cv.lufick.common.model.p> s12 = CVDatabaseHandler.c2().s1(qVar.A());
        com.cv.lufick.common.model.o oVar = new com.cv.lufick.common.model.o();
        oVar.f(com.cv.lufick.common.model.p.o(s12));
        oVar.f13917i = true;
        p6.c(this.f43366a, oVar);
    }

    public /* synthetic */ void e1(DialogInterface dialogInterface, int i10) {
        com.cv.lufick.common.helper.u4 H0 = com.cv.lufick.common.helper.w4.H0(this.f43366a);
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    H0.o("FOLDER_GROUPING", " strftime ('%Y', create_date) ");
                }
            } else {
                H0.o("FOLDER_GROUPING", " strftime ('%Y-%m', create_date) ");
            }
        } else {
            H0.o("FOLDER_GROUPING", " strftime ('%Y-%m-%d', create_date) ");
        }
        x1(this.f43366a, true);
        dialogInterface.dismiss();
    }

    public /* synthetic */ void f1(com.cv.lufick.common.model.p pVar, int i10, String str, com.cv.lufick.common.model.q qVar, l6.c cVar) {
        p0(cVar.f48275a, pVar, i10, str, qVar);
    }

    public static SpannableString g0() {
        return S(com.cv.lufick.common.helper.q3.e(R.string.advanced_edit));
    }

    public /* synthetic */ void g1(com.cv.lufick.common.model.p pVar, int i10, String str, com.cv.lufick.common.model.q qVar) {
        p0(BSMenu.RENAME, pVar, i10, str, qVar);
    }

    private static String i0(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    public static com.cv.lufick.common.model.e j0(sg.l lVar) {
        if (lVar instanceof com.cv.lufick.common.model.q) {
            com.cv.lufick.common.model.q qVar = (com.cv.lufick.common.model.q) lVar;
            if (qVar.g() == 0) {
                return null;
            }
            return CVDatabaseHandler.c2().F1(qVar.g());
        } else if (!(lVar instanceof com.cv.lufick.common.model.e)) {
            return null;
        } else {
            com.cv.lufick.common.model.e eVar = (com.cv.lufick.common.model.e) lVar;
            if (eVar.o() == 0) {
                return null;
            }
            return CVDatabaseHandler.c2().F1(eVar.o());
        }
    }

    public static void k0(Activity activity, ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList, f fVar) {
        if (arrayList.isEmpty()) {
            fVar.a(null);
            return;
        }
        com.cv.lufick.common.helper.k3 j10 = new com.cv.lufick.common.helper.k3(activity).j();
        m2.e.d(new x(arrayList, j10)).g(new z(j10, fVar, activity), m2.e.f48664k);
    }

    public static HashSet<Uri> l0(Intent intent) {
        Uri data = intent.getData();
        ClipData clipData = intent.getClipData();
        HashSet<Uri> hashSet = new HashSet<>();
        if (data == null && clipData == null) {
            return hashSet;
        }
        if (data != null && com.cv.lufick.common.helper.w4.Z0(data)) {
            hashSet.add(data);
        }
        if (clipData != null) {
            for (int i10 = 0; i10 < clipData.getItemCount(); i10++) {
                Uri uri = clipData.getItemAt(i10).getUri();
                if (com.cv.lufick.common.helper.w4.Z0(uri)) {
                    hashSet.add(uri);
                }
            }
        }
        com.cv.lufick.common.helper.e0.K(hashSet);
        return hashSet;
    }

    public static Parcelable m0(RecyclerView recyclerView) {
        if (recyclerView != null && recyclerView.getLayoutManager() != null) {
            try {
                return recyclerView.getLayoutManager().l1();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
        return null;
    }

    public static ArrayList<Uri> n0(Intent intent) {
        Uri data = intent.getData();
        ClipData clipData = intent.getClipData();
        ArrayList<Uri> arrayList = new ArrayList<>();
        if (data == null && clipData == null) {
            return arrayList;
        }
        if (data != null) {
            arrayList.add(data);
        }
        if (clipData != null) {
            for (int i10 = 0; i10 < clipData.getItemCount(); i10++) {
                Uri uri = clipData.getItemAt(i10).getUri();
                if (uri != null) {
                    arrayList.add(uri);
                }
            }
        }
        return arrayList;
    }

    private void o0(BSMenu bSMenu, com.cv.lufick.common.model.q qVar, int i10) {
        if (com.cv.lufick.common.helper.m3.i(qVar)) {
            n5.p.E(this.f43366a, qVar, new u(this, bSMenu, qVar, i10));
            return;
        }
        com.cv.lufick.common.model.e b10 = com.cv.lufick.common.helper.m3.b(j0(qVar));
        if (b10 != null) {
            n5.p.E(this.f43366a, b10, new v(this, bSMenu, qVar, i10));
        } else {
            W(bSMenu, qVar, i10);
        }
    }

    private void p0(BSMenu bSMenu, com.cv.lufick.common.model.p pVar, int i10, String str, com.cv.lufick.common.model.q qVar) {
        if (com.cv.lufick.common.helper.m3.i(qVar)) {
            n5.p.E(this.f43366a, qVar, new p(this, bSMenu, pVar, i10, str, qVar));
            return;
        }
        com.cv.lufick.common.model.e b10 = com.cv.lufick.common.helper.m3.b(j0(qVar));
        if (b10 != null) {
            n5.p.E(this.f43366a, b10, new q(this, bSMenu, pVar, i10, str, qVar));
        } else {
            q0(this.f43366a, bSMenu, pVar, i10, str, qVar);
        }
    }

    private void p1(com.cv.lufick.common.model.q qVar) {
        ArrayList<com.cv.lufick.common.model.p> f10 = com.cv.lufick.common.model.q.f(this.f43366a, qVar);
        com.cv.lufick.common.helper.w4.v("Click folder bottom ocr text menu and fileSize is : " + f10.size());
        OcrActivity.g0(this.f43366a, f10);
    }

    private void q0(Activity activity, BSMenu bSMenu, com.cv.lufick.common.model.p pVar, int i10, String str, com.cv.lufick.common.model.q qVar) {
        String str2;
        ArrayList<com.cv.lufick.common.model.p> arrayList = new ArrayList<>();
        arrayList.add(pVar);
        int i11 = d.f43376a[bSMenu.ordinal()];
        switch (i11) {
            case 1:
                F1(activity, arrayList);
                return;
            case 2:
                com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(activity).h(pVar).l(PDFOperation.COMPRESS).n(true));
                return;
            case 3:
                com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(activity).h(pVar).l(PDFOperation.SHARE).n(true));
                return;
            case 4:
                com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(activity).h(pVar).n(true));
                return;
            case 5:
                H1(pVar, i10);
                return;
            case 6:
                if (qVar != null) {
                    str2 = qVar.D();
                } else {
                    str2 = null;
                }
                com.cv.lufick.common.helper.w3.o(com.cv.lufick.common.helper.e0.y(pVar), str2, activity);
                return;
            case 7:
                if (qVar != null) {
                    e7.h(activity, arrayList, qVar, TRANSFER_TYPE.MOVE);
                    return;
                }
                return;
            case 8:
                if (qVar != null) {
                    e7.h(activity, arrayList, qVar, TRANSFER_TYPE.COPY);
                    return;
                }
                return;
            case 9:
                ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList2 = new ArrayList<>();
                arrayList2.add(arrayList);
                B1(activity, arrayList2, str);
                return;
            case 10:
                V(pVar, i10);
                return;
            case 11:
                com.cv.lufick.common.helper.w4.v("Click image bottom collage menu size " + arrayList.size() + " and folderId " + pVar.z());
                ImageActivity.J0(activity, arrayList, pVar.z(), EDITING_MODE.DEFAULT_PHOTO_EDITING);
                return;
            case 12:
                OcrActivity.g0(activity, arrayList);
                return;
            default:
                switch (i11) {
                    case 19:
                        s1(activity);
                        return;
                    case 20:
                    case 21:
                    case 22:
                        Intent intent = new Intent(activity, WEditorActivity.class);
                        ArrayList arrayList3 = new ArrayList();
                        File Q = pVar.Q();
                        if (Q.exists()) {
                            arrayList3.add(Q.getPath());
                        }
                        if (!arrayList3.isEmpty()) {
                            intent.putExtra("PATH_LIST", arrayList3);
                            intent.putExtra("FOLDER_ID", pVar.z());
                        }
                        activity.startActivity(intent);
                        return;
                    case 23:
                        if (qVar != null) {
                            g5.o(activity, qVar, arrayList, TRANSFER_TYPE.DUPLICATE);
                            return;
                        }
                        return;
                    case 24:
                        L1(activity, pVar);
                        return;
                    default:
                        return;
                }
        }
    }

    public static void q1(Activity activity, ArrayList<com.cv.lufick.common.model.q> arrayList, PDFOperation pDFOperation) {
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<com.cv.lufick.common.model.q> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                com.cv.lufick.common.model.q next = it2.next();
                if (com.cv.lufick.common.helper.y0.h(next)) {
                    arrayList2.add(next);
                }
            }
            if (arrayList2.isEmpty()) {
                Toast.makeText(activity, com.cv.lufick.common.helper.q3.e(R.string.empty_folder), 0).show();
                return;
            } else if (com.cv.lufick.common.helper.m3.k(arrayList2)) {
                n5.p.E(activity, null, new l0(arrayList2, activity, pDFOperation));
                return;
            } else {
                com.cv.lufick.pdfpreviewcompress.helper.b.b(activity, arrayList2, pDFOperation);
                return;
            }
        }
        Toast.makeText(activity, com.cv.lufick.common.helper.q3.e(R.string.empty_folder), 0).show();
    }

    public static boolean r0(com.cv.lufick.common.model.q qVar) {
        try {
            ArrayList<com.cv.lufick.common.model.p> u12 = CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(qVar.A(), Boolean.FALSE));
            String i10 = com.cv.lufick.common.helper.x3.i(com.cv.lufick.common.helper.c.d());
            File P = com.cv.lufick.common.model.p.P(i10);
            File f10 = com.cv.lufick.common.model.p.f(i10);
            for (com.cv.lufick.common.model.p pVar : u12) {
                if (pVar.R(P, f10).exists()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            o6.a.h(e10);
            return true;
        }
    }

    public static void s1(Activity activity) {
        SettingsNativeActivity.a.r1(activity);
    }

    public static /* synthetic */ void t0(ArrayList arrayList, Activity activity, String[] strArr, ArrayList arrayList2) {
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            SuccessInfoModel successInfoModel = new SuccessInfoModel(com.cv.lufick.common.helper.q3.e(R.string.sent_successfully));
            if (!arrayList.isEmpty()) {
                successInfoModel.setThumbFile(((com.cv.lufick.common.model.p) ((ArrayList) arrayList.get(0)).get(0)).Q().getPath());
            }
            com.cv.lufick.common.helper.o4.h(activity, arrayList2, strArr, successInfoModel);
            return;
        }
        Toast.makeText(activity, "Unable to create PDF files", 0).show();
    }

    public /* synthetic */ void u0(AppMainActivity appMainActivity, String str, String str2) {
        s0(str, str2, appMainActivity.f11081h);
    }

    public static /* synthetic */ Object v0(Activity activity, List list) {
        com.cv.lufick.common.helper.m0.c(activity, list);
        return null;
    }

    public static /* synthetic */ Object w0(MaterialDialog materialDialog, Activity activity, m2.e eVar) {
        com.cv.lufick.common.helper.w4.k(materialDialog);
        if (!eVar.m()) {
            x1(activity, true);
            Toast.makeText(activity, com.cv.lufick.common.helper.q3.e(R.string.deleted_successfully), 0).show();
            return null;
        }
        Toast.makeText(com.cv.lufick.common.helper.c.d(), o6.a.h(eVar.i()), 0).show();
        return null;
    }

    public static void w1(Activity activity) {
        if (!(activity instanceof AppMainActivity) && (activity instanceof ImageActivity)) {
            to.c.d().p(new com.cv.lufick.common.misc.r0());
            to.c.d().p(new com.cv.lufick.common.misc.n0());
            to.c.d().p(new com.cv.lufick.common.misc.l0());
        }
    }

    public static /* synthetic */ Object x0(List list) {
        com.cv.lufick.common.helper.m0.d(list);
        return null;
    }

    public static void x1(Activity activity, boolean z10) {
        if (activity instanceof AppMainActivity) {
            ((AppMainActivity) activity).m0();
        } else if (activity instanceof ImageActivity) {
            ((ImageActivity) activity).B0();
        }
        if (z10) {
            w1(activity);
        }
    }

    public static /* synthetic */ Object y0(MaterialDialog materialDialog, Activity activity, List list, m2.e eVar) {
        com.cv.lufick.common.helper.w4.k(materialDialog);
        if (!eVar.m()) {
            x1(activity, true);
            to.c.d().p(new com.cv.lufick.common.misc.u());
            Toast.makeText(com.cv.lufick.common.helper.c.d(), com.cv.lufick.common.helper.q3.e(R.string.deleted_successfully), 1).show();
        } else {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), o6.a.h(eVar.i()), 0).show();
        }
        com.cv.lufick.common.helper.a1.b(list);
        return null;
    }

    public static void y1(RecyclerView recyclerView, Parcelable parcelable) {
        if (recyclerView != null && recyclerView.getLayoutManager() != null) {
            try {
                recyclerView.getLayoutManager().k1(parcelable);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public static /* synthetic */ Object z0(com.cv.lufick.common.misc.l lVar, m2.e eVar) {
        if (lVar != null) {
            lVar.a();
            return null;
        }
        return null;
    }

    public void B1(Activity activity, ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList, String str) {
        new com.cv.lufick.common.helper.i4().j(activity, new p0(activity, arrayList, str));
    }

    public void D1(com.cv.lufick.common.model.e eVar) {
        q1(this.f43366a, CVDatabaseHandler.c2().t1(new n6.c(eVar.i(), 0).a(false)), null);
    }

    public void E1(com.cv.lufick.common.model.e eVar) {
        ArrayList arrayList = new ArrayList();
        try {
            InputStream open = this.f43366a.getResources().getAssets().open("doc_demo.jpg");
            File R = com.cv.lufick.common.helper.w4.R(com.cv.lufick.common.helper.w4.I0());
            FileOutputStream fileOutputStream = new FileOutputStream(R);
            IOUtils.copy(open, fileOutputStream);
            open.close();
            fileOutputStream.close();
            arrayList.add(Uri.fromFile(R));
            com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
            cVar.f13792d = arrayList;
            cVar.h(eVar);
            cVar.i(null);
            cVar.f13793e = false;
            cVar.f13798j = true;
            cVar.f13799k = "Demo";
            p6.a(this.f43366a, cVar);
        } catch (Exception e10) {
            Toast.makeText(this.f43366a, o6.a.h(o6.a.l(e10)), 0).show();
        }
    }

    public void F1(Activity activity, ArrayList<com.cv.lufick.common.model.p> arrayList) {
        String e10;
        String sb2;
        String e11;
        boolean z10;
        try {
            View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_delete_folder_custom, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R.id.content_msg);
            TextView textView2 = (TextView) inflate.findViewById(R.id.note_tag);
            CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.checkbox_prompt);
            if (arrayList.size() == 1 && !TextUtils.isEmpty(arrayList.get(0).K())) {
                sb2 = com.cv.lufick.common.helper.q3.e(R.string.delete_confirm) + " \n\n" + arrayList.get(0).K();
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(com.cv.lufick.common.helper.q3.e(R.string.delete_confirm));
                sb3.append(" \n\n");
                sb3.append(arrayList.size());
                sb3.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                if (arrayList.size() > 1) {
                    e10 = com.cv.lufick.common.helper.q3.e(R.string.items);
                } else {
                    e10 = com.cv.lufick.common.helper.q3.e(R.string.item);
                }
                sb3.append(e10);
                sb2 = sb3.toString();
            }
            if (arrayList.size() > 1) {
                e11 = com.cv.lufick.common.helper.q3.e(R.string.multiple_doc_will_be_removed_all_server);
            } else {
                e11 = com.cv.lufick.common.helper.q3.e(R.string.single_doc_will_be_removed_all_server);
            }
            textView.setText(sb2);
            Iterator<com.cv.lufick.common.model.p> it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().X()) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                textView2.setVisibility(0);
                textView2.setText(e11);
            } else {
                textView2.setVisibility(8);
            }
            checkBox.setText(com.cv.lufick.common.helper.q3.e(R.string.move_to_trash));
            checkBox.setChecked(com.cv.lufick.common.helper.w4.G0().d(AppMainActivity.N, true));
            new MaterialDialog.e(activity).T(com.cv.lufick.common.helper.q3.e(R.string.confirmation)).o(inflate, true).f(false).M(com.cv.lufick.common.helper.q3.e(R.string.delete)).K(new n0(this, checkBox, arrayList, activity)).F(com.cv.lufick.common.helper.q3.e(R.string.cancel)).I(new o0()).P();
        } catch (Exception unused) {
            Toast.makeText(activity, com.cv.lufick.common.helper.q3.e(R.string.unable_to_process_request), 0).show();
        }
    }

    public void G1() {
        View inflate = this.f43366a.getLayoutInflater().inflate(R.layout.inflate_sort_by_dialog_button_layout, (ViewGroup) null);
        MaterialButton materialButton = (MaterialButton) inflate.findViewById(R.id.asc_btn);
        MaterialButton materialButton2 = (MaterialButton) inflate.findViewById(R.id.desc_btn);
        int Z = com.cv.lufick.common.helper.w4.Z(this.f43366a, "FOLDER_BUCKET_SORTING", false);
        int[] iArr = {Z};
        String[] strArr = {this.f43366a.getString(R.string.date_added), this.f43366a.getString(R.string.name), this.f43366a.getString(R.string.date_modified), this.f43366a.getString(R.string.manual_ordering)};
        if (Z == 3) {
            materialButton.setText(R.string.f11025ok);
            materialButton2.setVisibility(8);
        } else {
            materialButton.setText(com.cv.lufick.common.helper.q3.e(R.string.ascending));
            materialButton2.setVisibility(0);
        }
        materialButton2.setText(com.cv.lufick.common.helper.q3.e(R.string.descending));
        bb.b bVar = new bb.b(this.f43366a);
        bVar.t(R.string.sort_by);
        bVar.v(inflate);
        bVar.s(strArr, Z, new n(iArr, materialButton, materialButton2));
        androidx.appcompat.app.c a10 = bVar.a();
        a10.show();
        materialButton.setOnClickListener(new y(this, iArr, a10));
        materialButton2.setOnClickListener(new j0(this, iArr, a10));
    }

    public void I1(com.cv.lufick.common.model.q qVar, int i10) {
        String e10 = com.cv.lufick.common.helper.q3.e(R.string.favourite);
        CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_heart_outline;
        if (qVar.z() == 1) {
            icon2 = CommunityMaterial.Icon2.cmd_heart;
            e10 = com.cv.lufick.common.helper.q3.e(R.string.unfavourite);
        }
        j6.j jVar = new j6.j(this.f43366a, qVar.o());
        jVar.f47003a = true;
        jVar.j(BSMenu.PDF_JPEG, m6.e.i(CustomCDSFont.Icon.cds_document_file_pdf1, R.color.red_500), false);
        jVar.j(BSMenu.SHARE, m6.e.i(CommunityMaterial.Icon3.cmd_share_variant, R.color.orange_500), false);
        jVar.j(BSMenu.SEND_TO_ME, m6.e.i(CommunityMaterial.Icon.cmd_email, R.color.blue_500), false);
        jVar.j(BSMenu.COMPRESS, m6.e.i(CommunityMaterial.Icon.cmd_arrow_collapse, R.color.green_500), false);
        jVar.l(BSMenu.LOCK_MENU, com.cv.lufick.common.helper.m3.e(qVar), m6.e.i(CommunityMaterial.Icon2.cmd_lock, R.color.amber_500), false);
        jVar.j(BSMenu.DELETE, m6.e.i(CommunityMaterial.Icon.cmd_delete, R.color.red_500), false);
        jVar.n(new l6.d(0));
        jVar.j(BSMenu.SAVE_TO_CLOUD, m6.e.l(CommunityMaterial.Icon.cmd_cloud_upload_outline), true);
        jVar.j(BSMenu.SAVE_TO_GALLERY, m6.e.l(CommunityMaterial.Icon.cmd_content_save), true);
        P(jVar);
        jVar.n(new l6.d(56));
        if (this.f43366a instanceof AppMainActivity) {
            jVar.j(BSMenu.MOVE, m6.e.l(CommunityMaterial.Icon.cmd_cursor_move), true);
        }
        jVar.j(BSMenu.COLLAGE, m6.e.l(CommunityMaterial.Icon.cmd_collage), true);
        jVar.n(new l6.d(56));
        R(jVar, e10, icon2);
        jVar.E(new g5.e(this, qVar, i10));
        jVar.F(new g5.f(this, qVar, i10));
        jVar.H(h6.k.h(qVar), m6.e.k(CommunityMaterial.Icon2.cmd_file_document_multiple_outline));
        jVar.K(com.cv.lufick.common.helper.q3.e(R.string.calculating));
        jVar.s().show();
        m6.e.h(qVar, jVar.f47019q);
    }

    public void J1() {
        int k02 = com.cv.lufick.common.helper.w4.k0(this.f43366a);
        String[] strArr = {this.f43366a.getString(R.string.group_by_data), this.f43366a.getString(R.string.group_by_month), this.f43366a.getString(R.string.group_by_year)};
        bb.b bVar = new bb.b(this.f43366a);
        bVar.t(R.string.group_by);
        bVar.s(strArr, k02, new m0(this));
        bVar.a().show();
    }

    public void K1(com.cv.lufick.common.model.q qVar, com.cv.lufick.common.model.p pVar, int i10) {
        String e10 = com.cv.lufick.common.helper.q3.e(R.string.favourite);
        CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_heart_outline;
        if (pVar.C() == 1) {
            icon2 = CommunityMaterial.Icon2.cmd_heart;
            e10 = com.cv.lufick.common.helper.q3.e(R.string.unfavourite);
        }
        String L = pVar.L(Integer.valueOf(i10 + 1));
        j6.j jVar = new j6.j(this.f43366a, L);
        jVar.f47003a = true;
        jVar.j(BSMenu.PDF_JPEG, m6.e.i(CustomCDSFont.Icon.cds_document_file_pdf1, R.color.red_500), false);
        jVar.j(BSMenu.SHARE, m6.e.i(CommunityMaterial.Icon3.cmd_share_variant, R.color.orange_500), false);
        jVar.j(BSMenu.SEND_TO_ME, m6.e.i(CommunityMaterial.Icon.cmd_email, R.color.blue_500), false);
        jVar.j(BSMenu.COMPRESS, m6.e.i(CommunityMaterial.Icon.cmd_arrow_collapse, R.color.green_500), false);
        jVar.j(BSMenu.SAVE_TO_GALLERY, m6.e.i(CommunityMaterial.Icon.cmd_content_save, R.color.amber_500), false);
        jVar.j(BSMenu.DELETE, m6.e.i(CommunityMaterial.Icon.cmd_delete, R.color.red_500), false);
        jVar.n(new l6.d(0));
        if (this.f43366a instanceof ImageActivity) {
            jVar.o(new l6.c(BSMenu.ADVANCED_EDIT, g0(), (String) null, m6.e.l(CommunityMaterial.Icon2.cmd_file_document_edit), false), true);
            jVar.j(BSMenu.MOVE, m6.e.l(CommunityMaterial.Icon.cmd_cursor_move), true);
        }
        jVar.j(BSMenu.COPY, m6.e.l(CommunityMaterial.Icon.cmd_content_copy), true);
        jVar.j(BSMenu.COLLAGE, m6.e.l(CommunityMaterial.Icon.cmd_collage), true);
        jVar.n(new l6.d(56));
        Q(jVar, e10, icon2);
        jVar.j(BSMenu.DETAILS, m6.e.l(CommunityMaterial.Icon2.cmd_information_variant), true);
        jVar.E(new q0(this, pVar, i10, L, qVar));
        jVar.F(new g5.d(this, pVar, i10, L, qVar));
        jVar.H(pVar.Q().getPath(), m6.e.k(CommunityMaterial.Icon2.cmd_file_image));
        jVar.K(m6.e.g(pVar));
        jVar.s().show();
    }

    public void Y(AppMainActivity appMainActivity) {
        new com.cv.lufick.common.helper.z(appMainActivity, appMainActivity.f11081h, new g5.c(this, appMainActivity)).F(com.cv.lufick.common.helper.q3.e(R.string.create_folder)).H();
    }

    public m2.e<Object> Z(List<com.cv.lufick.common.model.q> list, Activity activity) {
        return m2.e.d(new a0(activity, list)).g(new b0(com.cv.lufick.common.helper.w4.B1(activity), activity), m2.e.f48664k);
    }

    public void a0(List<com.cv.lufick.common.model.p> list, Activity activity) {
        m2.e.d(new m(list)).g(new o(com.cv.lufick.common.helper.w4.B1(activity), activity, list), m2.e.f48664k);
    }

    public void b0(Activity activity, ArrayList<com.cv.lufick.common.model.q> arrayList, com.cv.lufick.common.misc.l lVar, t0 t0Var) {
        boolean z10;
        String e10;
        View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_delete_folder_custom, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.note_tag);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.checkbox_prompt);
        ((TextView) inflate.findViewById(R.id.content_msg)).setText(com.cv.lufick.common.helper.q3.e(R.string.delete_confirm));
        try {
            Iterator<com.cv.lufick.common.model.q> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                com.cv.lufick.common.model.q next = it2.next();
                if (com.cv.lufick.common.helper.y0.f(next)) {
                    if (next.J()) {
                        z10 = true;
                        break;
                    }
                } else if (h6.k.f(new com.cv.lufick.common.db.a(next.A(), Boolean.FALSE)).f44233e >= 1) {
                    z10 = true;
                    break;
                }
            }
        } catch (Exception e11) {
            o6.a.h(e11);
        }
        z10 = false;
        if (arrayList.size() > 1) {
            e10 = com.cv.lufick.common.helper.q3.e(R.string.multiple_doc_will_be_removed_all_server);
        } else {
            e10 = com.cv.lufick.common.helper.q3.e(R.string.single_doc_will_be_removed_all_server);
        }
        if (z10) {
            textView.setText(e10);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        checkBox.setText(com.cv.lufick.common.helper.q3.e(R.string.move_to_trash));
        checkBox.setChecked(com.cv.lufick.common.helper.w4.G0().d(AppMainActivity.N, true));
        new MaterialDialog.e(activity).T(com.cv.lufick.common.helper.q3.e(R.string.confirmation)).o(inflate, true).f(false).M(com.cv.lufick.common.helper.q3.e(R.string.delete)).K(new i(this, t0Var, checkBox, arrayList, lVar, activity)).F(com.cv.lufick.common.helper.q3.e(R.string.cancel)).I(new j()).P();
    }

    public void f0(com.cv.lufick.common.model.q qVar, int i10) {
        com.cv.lufick.common.helper.l1.y(qVar, this.f43366a, com.cv.lufick.common.helper.q3.e(R.string.rename), true, new w(this, qVar, i10));
    }

    public ArrayList<com.cv.lufick.common.model.p> h0(List<com.cv.lufick.common.model.q> list) {
        ArrayList<com.cv.lufick.common.model.p> arrayList = new ArrayList<>();
        for (com.cv.lufick.common.model.q qVar : list) {
            arrayList.addAll(com.cv.lufick.common.model.q.f(this.f43366a, qVar));
        }
        if (arrayList.size() == 0) {
            Toast.makeText(this.f43366a, (int) R.string.select_document, 0).show();
        }
        return arrayList;
    }

    public void i1(com.cv.lufick.common.model.q qVar, int i10) {
        n5.p.D(this.f43366a, qVar, new c0(this, qVar, i10));
    }

    public void j1(long j10) {
        m2.e.d(new i0(j10)).g(new k0(this, com.cv.lufick.common.helper.w4.B1(this.f43366a)), m2.e.f48664k);
    }

    public void k1(List<com.cv.lufick.common.model.q> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            CVDatabaseHandler.c2().x2(list.get(i10));
        }
    }

    public void l1(ArrayList<com.cv.lufick.common.model.p> arrayList, ArrayList<com.cv.lufick.common.model.q> arrayList2) {
        m2.e.d(new g(this, arrayList, arrayList2)).g(new h(this, com.cv.lufick.common.helper.w4.B1(this.f43366a)), m2.e.f48664k);
    }

    public m2.e<Object> m1(ArrayList<com.cv.lufick.common.model.q> arrayList) {
        return m2.e.d(new d0(this, arrayList)).g(new e0(this, com.cv.lufick.common.helper.w4.B1(this.f43366a)), m2.e.f48664k);
    }

    public void n1(ArrayList<com.cv.lufick.common.model.p> arrayList) {
        long z10 = arrayList.get(0).z();
        Iterator<com.cv.lufick.common.model.p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            CVDatabaseHandler.c2().y2(it2.next());
        }
        if (z10 > 0) {
            CVDatabaseHandler.c2().b3(z10);
        }
    }

    public void o1(ArrayList<com.cv.lufick.common.model.p> arrayList, Activity activity) {
        m2.e.d(new c(arrayList)).g(new b(com.cv.lufick.common.helper.w4.B1(activity), activity, arrayList), m2.e.f48664k);
    }

    public void r1() {
        i5.c.c(this.f43366a);
    }

    public void s0(String str, String str2, long j10) {
        com.cv.lufick.common.model.e eVar = new com.cv.lufick.common.model.e();
        eVar.B(com.cv.lufick.common.helper.w4.L0());
        eVar.G(str);
        eVar.C(com.cv.lufick.common.helper.w4.T());
        eVar.A(str2);
        eVar.E(0);
        eVar.H(j10);
        CVDatabaseHandler.c2().b(eVar);
        s6.a.b(eVar);
        x1(this.f43366a, false);
        to.c.d().p(new com.cv.lufick.common.misc.d0(eVar.i()));
    }

    public void t1(long j10) {
        m2.e.d(new g0(j10)).g(new h0(this, com.cv.lufick.common.helper.w4.B1(this.f43366a)), m2.e.f48664k);
    }

    public void u1(ArrayList<com.cv.lufick.common.model.p> arrayList, ArrayList<com.cv.lufick.common.model.q> arrayList2) {
        m2.e.d(new k(this, arrayList, arrayList2)).g(new l(this, com.cv.lufick.common.helper.w4.B1(this.f43366a)), m2.e.f48664k);
    }

    public void v1(int i10, boolean z10) {
        if (i10 == -1) {
            return;
        }
        Activity activity = this.f43366a;
        if (activity instanceof AppMainActivity) {
            ((AppMainActivity) activity).f11077d.notifyItemChanged(i10);
        } else if (activity instanceof FavoriteActivity) {
            ((FavoriteActivity) activity).f12090c.notifyItemChanged(i10);
        } else if (activity instanceof ImageActivity) {
            ((ImageActivity) activity).f11183j.notifyItemChanged(i10);
        }
        if (z10) {
            w1(this.f43366a);
        }
    }

    public void z1(Activity activity, com.cv.lufick.common.model.q qVar) {
        com.cv.lufick.common.helper.w3.o(com.cv.lufick.common.model.q.f(activity, qVar), qVar.D(), activity);
    }
}
