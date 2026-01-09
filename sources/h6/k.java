package h6;

import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.helper.m3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.y0;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.community_material_typeface_library.CustomCDSFont;
import com.mikepenz.iconics.view.IconicsImageView;
import java.io.File;
import java.util.ArrayList;
/* compiled from: LayoutViewHelper.java */
/* loaded from: classes2.dex */
public class k {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LayoutViewHelper.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f44273a;

        static {
            int[] iArr = new int[DocumentSubTypeEnum.values().length];
            f44273a = iArr;
            try {
                iArr[DocumentSubTypeEnum.PDF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44273a[DocumentSubTypeEnum.TXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44273a[DocumentSubTypeEnum.DOC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44273a[DocumentSubTypeEnum.DOCX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44273a[DocumentSubTypeEnum.PPT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44273a[DocumentSubTypeEnum.PPTX.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44273a[DocumentSubTypeEnum.XLS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44273a[DocumentSubTypeEnum.XLSX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f44273a[DocumentSubTypeEnum.ODT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f44273a[DocumentSubTypeEnum.DEFAULT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static int b(com.cv.lufick.common.model.e eVar) {
        int i10;
        if (TextUtils.isEmpty(eVar.h())) {
            return com.lufick.globalappsmodule.theme.b.d();
        }
        try {
        } catch (Exception e10) {
            Log.e(k.class.getSimpleName(), "Error:", e10);
            i10 = 0;
        }
        if (eVar.h() != null && !eVar.h().equals("null") && !eVar.h().isEmpty()) {
            i10 = Integer.parseInt(eVar.h());
            if (i10 == 0) {
                return com.lufick.globalappsmodule.theme.b.d();
            }
            return i10;
        }
        return com.lufick.globalappsmodule.theme.b.d();
    }

    public static dh.c c(com.cv.lufick.common.model.q qVar, boolean z10) {
        hh.a aVar;
        int i10;
        ViewLayout i11 = h6.a.i(com.cv.lufick.common.helper.c.d(), "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        int f10 = com.lufick.globalappsmodule.theme.b.f();
        if (qVar.m() == DocumentCategoryEnum.SCANNED_DOCUMENT_CATEGORY) {
            aVar = CommunityMaterial.Icon2.cmd_file_document_outline;
        } else {
            if (qVar.n() != null && qVar.m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY) {
                switch (a.f44273a[qVar.n().ordinal()]) {
                    case 1:
                        aVar = CustomCDSFont.Icon.cds_document_file_pdf1;
                        f10 = Color.parseColor("#F40F02");
                        break;
                    case 2:
                        aVar = CustomCDSFont.Icon.cds_document_file_txt1;
                        f10 = Color.parseColor("#12C4A4");
                        break;
                    case 3:
                        aVar = CustomCDSFont.Icon.cds_document_file_doc1;
                        f10 = Color.parseColor("#417CFF");
                        break;
                    case 4:
                        aVar = CustomCDSFont.Icon.cds_document_file_docx1;
                        f10 = Color.parseColor("#417CFF");
                        break;
                    case 5:
                    case 6:
                        aVar = CustomCDSFont.Icon.cds_document_file_ppt1;
                        f10 = Color.parseColor("#FA8207");
                        break;
                    case 7:
                        aVar = CustomCDSFont.Icon.cds_document_file_xls1;
                        f10 = Color.parseColor("#1D6F42");
                        break;
                    case 8:
                        aVar = CustomCDSFont.Icon.cds_document_file_xlsx1;
                        f10 = Color.parseColor("#1D6F42");
                        break;
                    case 9:
                        aVar = CustomCDSFont.Icon.cds_document_file_odt1;
                        f10 = Color.parseColor("#800080");
                        break;
                    case 10:
                        aVar = CommunityMaterial.Icon2.cmd_file_document;
                        f10 = com.lufick.globalappsmodule.theme.b.f();
                        break;
                }
            }
            aVar = null;
        }
        if (aVar == null) {
            aVar = CommunityMaterial.Icon2.cmd_file_document;
        }
        if (i11 == ViewLayout.LIST_VIEW_COMPACT) {
            i10 = 10;
        } else if (i11 != ViewLayout.GRID_VIEW && i11 != ViewLayout.GRID_VIEW_COMPAT) {
            i10 = 8;
        } else {
            i10 = 12;
        }
        if (!z10) {
            i10 = 0;
        }
        return new dh.c(com.cv.lufick.common.helper.c.d()).v(aVar).k(f10).D(i10).L(34);
    }

    public static e d(com.cv.lufick.common.db.a aVar) {
        return e(aVar, true);
    }

    public static e e(com.cv.lufick.common.db.a aVar, boolean z10) {
        e eVar = new e();
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            aVar.f13254f = 1;
            ArrayList<com.cv.lufick.common.model.p> u12 = CVDatabaseHandler.c2().u1(aVar);
            if (u12.size() > 0) {
                String E = u12.get(0).E();
                for (int i10 = 0; i10 < u12.size(); i10++) {
                    if (i10 < 4) {
                        arrayList.add(u12.get(i10).Q().getPath());
                    }
                }
                eVar.d(arrayList);
                eVar.c(E);
                if (z10) {
                    CVDatabaseHandler.c2().V1(aVar, eVar);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return eVar;
    }

    public static e f(com.cv.lufick.common.db.a aVar) {
        e eVar = new e();
        try {
            CVDatabaseHandler.c2().V1(aVar, eVar);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return eVar;
    }

    public static CaptureTypeMenuEnum g(long j10) {
        try {
            com.cv.lufick.common.db.a aVar = new com.cv.lufick.common.db.a(j10, Boolean.FALSE);
            aVar.f13254f = 1;
            ArrayList<com.cv.lufick.common.model.p> u12 = CVDatabaseHandler.c2().u1(aVar);
            if (u12.size() > 0) {
                return CaptureTypeMenuEnum.valueOf(u12.get(0).E());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return CaptureTypeMenuEnum.DOCUMENT;
    }

    public static String h(com.cv.lufick.common.model.q qVar) {
        File h10;
        try {
            if (m3.i(qVar) && !m3.f(qVar.a())) {
                return null;
            }
            if (y0.g(qVar) && (h10 = qVar.h(com.cv.lufick.common.helper.c.d())) != null && h10.exists()) {
                return h10.getPath();
            }
            if (qVar.G() == null || qVar.G().isEmpty()) {
                return null;
            }
            return qVar.G().get(0);
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(RecyclerView recyclerView, int i10, androidx.recyclerview.widget.l lVar) {
        try {
            RecyclerView.e0 c02 = recyclerView.c0(i10);
            if (lVar != null && c02 != null) {
                lVar.B(c02);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private static void j(ImageView imageView, hh.a aVar) {
        imageView.setImageDrawable(new dh.c(com.cv.lufick.common.helper.c.d()).v(aVar).k(com.lufick.globalappsmodule.theme.b.f()).D(1).L(24));
        imageView.setVisibility(0);
    }

    public static void k(com.cv.lufick.common.model.q qVar, ImageView imageView, ImageView imageView2, ImageView imageView3, boolean z10) {
        if (imageView != null && qVar != null && imageView3 != null) {
            if (m3.i(qVar)) {
                if (m3.f(qVar.a())) {
                    CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_lock_open_outline;
                    imageView3.setVisibility(0);
                    imageView.setVisibility(8);
                    j(imageView2, icon2);
                    return;
                }
                CommunityMaterial.Icon2 icon22 = CommunityMaterial.Icon2.cmd_lock;
                imageView3.setVisibility(8);
                imageView2.setVisibility(8);
                j(imageView, icon22);
            } else if (z10) {
                Long a10 = m3.a(qVar.g());
                if (a10 != null) {
                    if (m3.f(a10.longValue())) {
                        CommunityMaterial.Icon2 icon23 = CommunityMaterial.Icon2.cmd_lock_open_outline;
                        imageView3.setVisibility(0);
                        imageView.setVisibility(8);
                        j(imageView2, icon23);
                        return;
                    }
                    CommunityMaterial.Icon2 icon24 = CommunityMaterial.Icon2.cmd_lock;
                    imageView3.setVisibility(8);
                    imageView2.setVisibility(8);
                    j(imageView, icon24);
                    return;
                }
                imageView3.setVisibility(0);
                imageView.setVisibility(8);
                imageView2.setVisibility(8);
            } else {
                imageView3.setVisibility(0);
                imageView.setVisibility(8);
                imageView2.setVisibility(8);
            }
        }
    }

    public static void l(com.cv.lufick.common.model.q qVar, IconicsImageView iconicsImageView) {
        if (qVar.f13964q) {
            iconicsImageView.setVisibility(8);
        } else {
            iconicsImageView.setVisibility(0);
        }
    }

    public static void m(com.cv.lufick.common.model.q qVar, ImageView imageView, int i10) {
        if (imageView == null) {
            return;
        }
        if (m3.i(qVar) && !m3.f(qVar.a())) {
            imageView.setImageDrawable(null);
        } else if (qVar.G() != null && qVar.G().size() > i10) {
            com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).u(qVar.G().get(i10)).g(com.bumptech.glide.load.engine.i.f9683d).m0(w4.C0(qVar.G().get(i10))).I0(imageView);
        } else if (qVar.m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY && y0.g(qVar)) {
            File h10 = qVar.h(com.cv.lufick.common.helper.c.d());
            if (h10 != null && h10.exists()) {
                com.bumptech.glide.b.u(imageView.getContext()).u(h10.getPath()).g(com.bumptech.glide.load.engine.i.f9683d).e0(c(qVar, true)).I0(imageView);
            } else {
                imageView.setImageDrawable(c(qVar, true));
            }
        } else {
            imageView.setImageDrawable(c(qVar, true));
        }
    }

    public static void n(RecyclerView recyclerView, androidx.recyclerview.widget.l lVar, int i10) {
        try {
            recyclerView.postDelayed(new j(recyclerView, i10, lVar), 200L);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
