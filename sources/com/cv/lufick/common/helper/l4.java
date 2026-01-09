package com.cv.lufick.common.helper;

import android.app.Activity;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.CameraSettingEnum;
import com.cv.lufick.common.enums.CameraCropOptionItems;
import com.cv.lufick.common.enums.PDFPageOrientationEnum;
import com.cv.lufick.common.helper.PageLayoutManager;
import com.cv.lufick.common.misc.ExportModeEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
/* compiled from: SettingUtilHelper.java */
/* loaded from: classes2.dex */
public class l4 {

    /* renamed from: a  reason: collision with root package name */
    public static String f13517a = "CAMERAX_VOLUME_BUTTONS_CAPTURE";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        e(activity);
    }

    public static void e(Activity activity) {
        u4 G0 = w4.G0();
        vf.a.c().h(com.lufick.globalappsmodule.theme.a.LAST_SELECTED_THEME_TEMPLATE, "AppDefaultTheme");
        G0.k("favourite_item_key", q3.a(R.bool.favourite_document_visibility_dv).booleanValue());
        G0.k("tool_shortcut_key", q3.a(R.bool.tool_shortcut_visibility_dv).booleanValue());
        G0.k("recent_item_key", q3.a(R.bool.quick_access_visibility_dv).booleanValue());
        G0.k("tag_item_key", q3.a(R.bool.tab_visibility_dv).booleanValue());
        G0.k("pdf_margin", q3.a(R.bool.pdf_margin_visibility_dv).booleanValue());
        G0.o("pdf_page_size", b3.a());
        G0.o("LAST_SELECTED_PDF_ORIENTATION", PDFPageOrientationEnum.PORTRAIT.name());
        G0.k("ENABLE_PDF_SEARCH_TEXT_KEY", q3.a(R.bool.search_pdf_visibility_dv).booleanValue());
        h0.f13407b = q3.a(R.bool.search_pdf_visibility_dv).booleanValue();
        G0.k("pdf_global_watermark_key", q3.a(R.bool.pdf_watermark_visibility_dv).booleanValue());
        G0.k("pdf_global_header_footer_key", q3.a(R.bool.pdf_header_footer_visibility_dv).booleanValue());
        G0.k("CURRENT_TIME", q3.a(R.bool.current_time_visibility_dv).booleanValue());
        G0.k("CURRENT_PDF_TIME", q3.a(R.bool.current_time_visibility_dv).booleanValue());
        G0.o("POSTFIX_FOLDER_NAME", "");
        G0.o("POSTFIX_PDF_FOLDER_NAME", "");
        G0.k("INIT_KEY", true);
        if (n6.g.q().size() == 0) {
            c.d().f().k("DEFAULT_TAGS", true);
        }
        com.cv.docscanner.common.e.j();
        String str = w4.f13628d;
        ExportModeEnum exportModeEnum = ExportModeEnum.HIGH_Q;
        G0.o(str, exportModeEnum.name());
        G0.o(z7.f.f55827a, ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER.name());
        G0.k("AUTO_ADD_GALLERY_SAVE", q3.a(R.bool.auto_save_to_gallery_visibility_dv).booleanValue());
        G0.o("CURRENT_OCR_LANGUAGE", "English");
        G0.k("fast_ocr_key", q3.a(R.bool.auto_ocr_recognize_text_visibility_dv).booleanValue());
        G0.o("SELECTED_LANGUAGE_KEY", "");
        p2.g(c.d(), G0);
        G0.o("SEND_TO_ME_V2", "");
        G0.l("RECENT_NUMBER", 50);
        G0.k("SYSTEM_DEFAULT_GALLERY", q3.a(R.bool.system_gallery_visibility_dv).booleanValue());
        G0.k(CameraSettingEnum.HOMESCREEN.name(), q3.a(R.bool.camera_as_home_screen_visibility_dv).booleanValue());
        G0.k("CAMERA_OPTION_KEY", q3.a(R.bool.system_camera_visibility_dv).booleanValue());
        G0.k(f13517a, q3.a(R.bool.volume_button_capture_visibility_dv).booleanValue());
        G0.k("trash_delete", q3.a(R.bool.trash_auto_delete_in_30_days_dv).booleanValue());
        G0.k("BREADCRUMB_IS_ENABLE_KEY", q3.a(R.bool.show_breadcrumb_visibility_dv).booleanValue());
        G0.l("PDF_SKEY_mLeft", (int) z2.f13685a);
        G0.l("PDF_SKEY_mRight", (int) z2.f13686b);
        G0.l("PDF_SKEY_mTop", (int) z2.f13687c);
        G0.l("PDF_SKEY_mBottom", (int) z2.f13688d);
        G0.k("PDF_SKEY_isPagingEnabled", z2.C);
        G0.k("PDF_SKEY_pageNumberSOFP", z2.G);
        G0.l("PDF_SKEY_pageStartNumber", z2.J);
        G0.o("PDF_SKEY_pageNumberTitle", z2.f13701q);
        G0.l("PDF_SKEY_pdfPageNumberTextSize", z2.B);
        G0.o("PDF_SKEY_pageNumberFontFamily", z2.f13708x.name());
        G0.o("PDF_SKEY_pageNumberLocation", PageLayoutManager.PositionType.HEADER.name());
        sj.a aVar = sj.a.f52497l;
        G0.l("PDF_SKEY_pageNumberColor", aVar.hashCode());
        G0.k("PDF_SKEY_isHeaderTitleEnabled", z2.D);
        G0.k("PDF_SKEY_headerTitleSOFP", z2.H);
        G0.o("PDF_SKEY_hTitle", z2.f13689e);
        G0.l("PDF_SKEY_hTitleSize", z2.f13690f);
        PageLayoutManager.PositionType positionType = PageLayoutManager.PositionType.ALIGN_LEFT;
        G0.o("PDF_SKEY_hTitleAlignment", positionType.name());
        G0.l("PDF_SKEY_hTitleColor", aVar.hashCode());
        G0.o("PDF_SKEY_hSubtitle", z2.f13692h);
        G0.l("PDF_SKEY_hSubTitleSize", z2.f13693i);
        G0.o("PDF_SKEY_hSubTitleAlignment", positionType.name());
        G0.o("PDF_SKEY_hFontFamily", z2.f13709y.name());
        G0.l("PDF_SKEY_marginBTWBodyAndHF", z2.A);
        G0.l("PDF_SKEY_hSubTitleColor", aVar.hashCode());
        G0.k("PDF_SKEY_headerOverlapOnDocument", z2.K);
        G0.k("PDF_SKEY_isFooterTitleEnabled", z2.F);
        G0.k("PDF_SKEY_footerTitleSOFP", z2.I);
        G0.o("PDF_SKEY_fTitle", z2.f13695k);
        G0.l("PDF_SKEY_fTitleSize", z2.f13696l);
        G0.o("PDF_SKEY_fTitleAlignment", positionType.name());
        G0.l("PDF_SKEY_fTitleColor", aVar.hashCode());
        G0.o("PDF_SKEY_fSubtitle", z2.f13698n);
        G0.l("PDF_SKEY_fSubTitleSize", z2.f13699o);
        G0.o("PDF_SKEY_fSubTitleAlignment", positionType.name());
        G0.l("PDF_SKEY_fSubTitleColor", aVar.hashCode());
        G0.o("PDF_SKEY_fFontFamily", z2.f13710z.name());
        G0.k("PDF_SKEY_footerOverlapOnDocument", z2.L);
        G0.k(com.cv.docscanner.cameraX.l0.f11649c, false);
        G0.o(com.cv.docscanner.common.e.f11996a, CameraCropOptionItems.DISPLAY_DIALOG.name());
        G0.o(w4.f13628d, exportModeEnum.name());
        G0.l("AUTO_CAPTURE_TIMER_KEY", 2);
        G0.k(CameraSettingEnum.SPIRIT_LEVEL.name(), false);
        G0.k("AUTO_CAPTURE_PREF_KEY", q3.a(R.bool.camera_auto_capture_dv).booleanValue());
        G0.o("CURRENT_OCR_MODE", "");
        to.c.d().p(new com.cv.lufick.common.misc.s());
        com.lufick.globalappsmodule.theme.c.b(activity);
    }

    public static void f(final Activity activity) {
        new MaterialDialog.e(activity).T(q3.e(R.string.information)).m(q3.e(R.string.are_you_sure_want_to_reset_all_setting)).f(true).M(q3.e(R.string.f11025ok)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.j4
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                l4.c(activity, materialDialog, dialogAction);
            }
        }).F(q3.e(R.string.close)).I(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.k4
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                materialDialog.dismiss();
            }
        }).P();
    }
}
