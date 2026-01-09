package com.cv.docscanner.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.f0;
import androidx.viewpager2.widget.ViewPager2;
import at.grabner.circleprogress.CircleProgressView;
import com.bumptech.glide.load.engine.i;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.docscanner.SignatureActivity;
import com.cv.docscanner.intents.SavePathDialogFragment;
import com.cv.docscanner.model.BannerImageAdapter;
import com.cv.docscanner.model.OtherAppsInfoModel;
import com.cv.docscanner.model.SfmSeBanner;
import com.cv.docscanner.model.SuccessBannerEnum;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.docscanner.protection.activity.ProtectionManagerActivity;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.cloudsystem.sync.r0;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.q;
import com.cv.lufick.common.model.y;
import com.cv.lufick.pdfpreviewcompress.helper.s;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.community_material_typeface_library.CustomCDSFont;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import g5.b7;
import g5.da;
import g5.r5;
import h5.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ThreadLocalRandom;
import r4.e7;
import r4.f7;
import r4.g7;
import r4.h7;
import r4.i7;
import r4.j7;
import r4.k7;
import r4.l7;
/* loaded from: classes.dex */
public class SuccessActivity extends com.cv.lufick.common.activity.b implements e {
    da A;

    /* renamed from: a */
    TextView f11417a;

    /* renamed from: b */
    TextView f11418b;

    /* renamed from: c */
    TextView f11419c;

    /* renamed from: d */
    TextView f11420d;

    /* renamed from: e */
    TextView f11421e;

    /* renamed from: f */
    TextView f11422f;

    /* renamed from: g */
    TextView f11423g;

    /* renamed from: h */
    TextView f11424h;

    /* renamed from: i */
    TextView f11425i;

    /* renamed from: j */
    Button f11426j;

    /* renamed from: k */
    ImageView f11427k;

    /* renamed from: l */
    ImageView f11428l;

    /* renamed from: m */
    View f11429m;

    /* renamed from: n */
    View f11430n;

    /* renamed from: o */
    CircleProgressView f11431o;

    /* renamed from: p */
    public ViewPager2 f11432p;

    /* renamed from: q */
    ViewPager2 f11433q;

    /* renamed from: r */
    MaterialCardView f11434r;

    /* renamed from: s */
    SuccessInfoModel f11435s;

    /* renamed from: t */
    Timer f11436t;

    /* renamed from: v */
    public ug.a<com.mikepenz.fastadapter.items.a> f11438v;

    /* renamed from: w */
    ug.a<BannerImageAdapter> f11439w;

    /* renamed from: x */
    ArrayList<com.mikepenz.fastadapter.items.a> f11440x;

    /* renamed from: u */
    int f11437u = 0;

    /* renamed from: y */
    boolean f11441y = true;

    /* renamed from: z */
    boolean f11442z = true;

    /* loaded from: classes.dex */
    public class b extends TimerTask {

        /* renamed from: a */
        final /* synthetic */ Handler f11444a;

        /* renamed from: b */
        final /* synthetic */ Runnable f11445b;

        b(Handler handler, Runnable runnable) {
            SuccessActivity.this = r1;
            this.f11444a = handler;
            this.f11445b = runnable;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f11444a.post(this.f11445b);
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class c {

        /* renamed from: a */
        static final /* synthetic */ int[] f11447a;

        static {
            int[] iArr = new int[SuccessBannerEnum.values().length];
            f11447a = iArr;
            try {
                iArr[SuccessBannerEnum.SIGNATURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11447a[SuccessBannerEnum.ADVANCE_COMPRESSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11447a[SuccessBannerEnum.PDF_TOOLS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11447a[SuccessBannerEnum.OCR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11447a[SuccessBannerEnum.DOCUMENT_PROTECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11447a[SuccessBannerEnum.SFM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11447a[SuccessBannerEnum.SNAP_EDITOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static dh.c U(String str) {
        hh.a aVar;
        int parseColor;
        if (w4.J(str, ".pdf")) {
            aVar = CustomCDSFont.Icon.cds_document_file_pdf1;
            parseColor = Color.parseColor("#F40F02");
        } else if (w4.J(str, ".zip")) {
            aVar = CommunityMaterial.Icon3.cmd_zip_box;
            parseColor = com.lufick.globalappsmodule.theme.b.f();
        } else if (w4.J(str, DocumentSubTypeEnum.DOCX.extension)) {
            aVar = CustomCDSFont.Icon.cds_document_file_docx1;
            parseColor = Color.parseColor("#417CFF");
        } else if (w4.J(str, DocumentSubTypeEnum.PPTX.extension)) {
            aVar = CustomCDSFont.Icon.cds_document_file_ppt1;
            parseColor = Color.parseColor("#FA8207");
        } else if (!w4.J(str, DocumentSubTypeEnum.XLSX.extension) && !w4.J(str, DocumentSubTypeEnum.XLS.extension)) {
            if (w4.J(str, DocumentSubTypeEnum.DOC.extension)) {
                aVar = CustomCDSFont.Icon.cds_document_file_doc1;
                parseColor = Color.parseColor("#417CFF");
            } else if (w4.J(str, DocumentSubTypeEnum.PPT.extension)) {
                aVar = CustomCDSFont.Icon.cds_document_file_ppt1;
                parseColor = Color.parseColor("#FA8207");
            } else if (w4.J(str, DocumentSubTypeEnum.TXT.extension)) {
                aVar = CustomCDSFont.Icon.cds_document_file_txt1;
                parseColor = Color.parseColor("#12C4A4");
            } else if (w4.J(str, DocumentSubTypeEnum.ODT.extension)) {
                aVar = CustomCDSFont.Icon.cds_document_file_odt1;
                parseColor = Color.parseColor("#800080");
            } else {
                return null;
            }
        } else {
            aVar = CustomCDSFont.Icon.cds_document_file_xlsx1;
            parseColor = Color.parseColor("#1D6F42");
        }
        return new dh.c(com.cv.lufick.common.helper.c.d()).v(aVar).k(parseColor);
    }

    private void V(com.mikepenz.fastadapter.items.a aVar) {
        if (aVar instanceof s4.a) {
            int i10 = c.f11447a[((s4.a) aVar).f52203b.successBannerEnum.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 == 5) {
                                finish();
                                startActivity(new Intent(this, ProtectionManagerActivity.class));
                                return;
                            }
                            return;
                        }
                        finish();
                        startActivity(new Intent(this, OCRSetting.class));
                        return;
                    }
                    finish();
                    com.cv.lufick.common.model.a aVar2 = new com.cv.lufick.common.model.a();
                    aVar2.g(PDFOperation.PDF_TOOLKIT);
                    Intent intent = new Intent(this, AdvancePDFActivity.class);
                    intent.putExtra("PDF_TOOL_LIST_DATA", aVar2);
                    startActivity(intent);
                    return;
                }
                SavePathDialogFragment savePathDialogFragment = new SavePathDialogFragment();
                f0 q10 = getSupportFragmentManager().q();
                Bundle bundle = new Bundle();
                bundle.putBoolean("OPEN_FOR_IMPORT", false);
                bundle.putString("ENABLE_DOCS", SavePathDialogFragment.EnableDocs.ONLY_IMAGE_ENABLE.name());
                savePathDialogFragment.setArguments(bundle);
                savePathDialogFragment.show(q10, "ExternalIntentPdfToImage");
                return;
            }
            finish();
            startActivity(new Intent(this, SignatureActivity.class));
        } else if (aVar instanceof SfmSeBanner) {
            int i11 = c.f11447a[((SfmSeBanner) aVar).otherAppsInfoModel.successBannerEnum.ordinal()];
            if (i11 != 6) {
                if (i11 == 7) {
                    i5.c.f(this, "selfie.photo.editor");
                    return;
                }
                return;
            }
            i5.c.f(this, "com.cvinfo.filemanager");
        }
    }

    private void W() {
        this.f11440x = new ArrayList<>();
        this.f11435s = (SuccessInfoModel) getIntent().getParcelableExtra("success_msg_key");
        this.f11426j = (Button) findViewById(R.id.new_done_bt);
        this.f11428l = (ImageView) findViewById(R.id.icon_success);
        this.f11418b = (TextView) findViewById(R.id.file_name);
        this.f11419c = (TextView) findViewById(R.id.date);
        this.f11420d = (TextView) findViewById(R.id.path);
        this.f11424h = (TextView) findViewById(R.id.info_app);
        this.f11421e = (TextView) findViewById(R.id.page_count);
        this.f11423g = (TextView) findViewById(R.id.count_text);
        this.f11432p = (ViewPager2) findViewById(R.id.view_pager2);
        this.f11433q = (ViewPager2) findViewById(R.id.ads_banner_view_pager);
        this.f11434r = (MaterialCardView) findViewById(R.id.ads_banner_card_view);
        this.f11417a = (TextView) findViewById(R.id.success_title_tv);
        this.f11427k = (ImageView) findViewById(R.id.success_thumbnail);
        this.f11422f = (TextView) findViewById(R.id.document_size);
        this.f11425i = (TextView) findViewById(R.id.extra_msg);
        this.f11429m = findViewById(R.id.content_sv);
        this.f11431o = (CircleProgressView) findViewById(R.id.progress_view_ring);
        this.f11430n = findViewById(R.id.cloud_sync_not_login_warning);
    }

    public /* synthetic */ boolean X(View view, sg.c cVar, BannerImageAdapter bannerImageAdapter, int i10) {
        try {
            this.f11442z = false;
            w4.j1(bannerImageAdapter.adsBannerDataModel.getEventName());
            String clickPath = bannerImageAdapter.adsBannerDataModel.getClickPath();
            if (r6.b.f51802u) {
                clickPath = "https://play.google.com/store/apps/details?id=com.cv.docscanner";
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(clickPath));
            startActivity(intent);
            return false;
        } catch (Exception e10) {
            o6.a.h(e10);
            return true;
        }
    }

    public /* synthetic */ void Y(ArrayList arrayList, int i10) {
        if (arrayList != null && arrayList.size() > 0) {
            if (i10 != 0) {
                int min = Math.min(Math.max(i10, -300), 300);
                ViewGroup.LayoutParams layoutParams = this.f11433q.getLayoutParams();
                layoutParams.height = q3.d(R.dimen.success_screen_local_banner_height) + min;
                this.f11433q.setLayoutParams(layoutParams);
            }
            this.f11434r.setVisibility(0);
            this.f11439w.C0(arrayList);
            try {
                if (arrayList.size() > 1) {
                    k0();
                    this.f11433q.setCurrentItem(ThreadLocalRandom.current().nextInt(0, arrayList.size()));
                }
            } catch (Exception unused) {
            }
            l0();
            return;
        }
        this.f11434r.setVisibility(8);
        l0();
    }

    public /* synthetic */ void Z(boolean z10) {
        f0();
    }

    public /* synthetic */ boolean a0(View view, sg.c cVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
        this.f11441y = false;
        V(aVar);
        return false;
    }

    public /* synthetic */ boolean b0(View view, MotionEvent motionEvent, sg.c cVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
        this.f11441y = false;
        return false;
    }

    public /* synthetic */ void c0(View view) {
        finish();
    }

    public /* synthetic */ void d0(View view) {
        b7.P(this, true);
        finish();
    }

    public /* synthetic */ void e0() {
        try {
            ViewPager2 viewPager2 = this.f11432p;
            int i10 = 0;
            if (viewPager2 != null && viewPager2.getAdapter() != null && this.f11441y) {
                int currentItem = this.f11432p.getCurrentItem() + 1;
                if (currentItem == this.f11432p.getAdapter().getItemCount()) {
                    currentItem = 0;
                }
                this.f11432p.j(currentItem, true);
            }
            ViewPager2 viewPager22 = this.f11433q;
            if (viewPager22 != null && viewPager22.getAdapter() != null && this.f11442z) {
                int currentItem2 = this.f11433q.getCurrentItem() + 1;
                if (currentItem2 != this.f11433q.getAdapter().getItemCount()) {
                    i10 = currentItem2;
                }
                this.f11433q.j(i10, true);
            }
        } catch (Exception unused) {
        }
    }

    private void g0() {
        ug.a<com.mikepenz.fastadapter.items.a> aVar = new ug.a<>();
        this.f11438v = aVar;
        this.f11432p.setAdapter(aVar);
        ((DotsIndicator) findViewById(R.id.dots_indicator)).g(this.f11432p);
        OtherAppsInfoModel otherAppsInfoModel = new OtherAppsInfoModel();
        otherAppsInfoModel.setFeatureTitle(q3.e(R.string.signature));
        otherAppsInfoModel.setFeatureImagePath("signature_image.webp");
        otherAppsInfoModel.successBannerEnum = SuccessBannerEnum.SIGNATURE;
        otherAppsInfoModel.setBackgroundImagePath(R.drawable.do_premium_banner_bg);
        otherAppsInfoModel.setFeature_description(q3.e(R.string.scan_signature_from_an_image_document) + "\n" + q3.e(R.string.create_signature_from_text) + "\n" + q3.e(R.string.draw_signature_by_your_hand) + "\n" + q3.e(R.string.sign_your_documents_on_the_go));
        this.f11440x.add(new s4.a(this, otherAppsInfoModel));
        OtherAppsInfoModel otherAppsInfoModel2 = new OtherAppsInfoModel();
        otherAppsInfoModel2.setFeatureTitle(q3.e(R.string.advance_compression));
        otherAppsInfoModel2.setFeatureImagePath("Advance_Compression.webp");
        otherAppsInfoModel2.successBannerEnum = SuccessBannerEnum.ADVANCE_COMPRESSION;
        otherAppsInfoModel2.setBackgroundImagePath(R.drawable.app_info_banner_bg_14);
        otherAppsInfoModel2.setFeature_description(q3.e(R.string.Compress_documents_with_maximal_quality) + "\n" + q3.e(R.string.adjust_file_size_as_per_you_need) + "\n" + q3.e(R.string.compress_large_files_within_seconds) + "\n" + q3.e(R.string.easily_share_or_save_compressed_files));
        this.f11440x.add(new s4.a(this, otherAppsInfoModel2));
        OtherAppsInfoModel otherAppsInfoModel3 = new OtherAppsInfoModel();
        otherAppsInfoModel3.setFeatureTitle(q3.e(R.string.pdf_tools));
        otherAppsInfoModel3.setFeatureImagePath("PDF_Tools.webp");
        otherAppsInfoModel3.successBannerEnum = SuccessBannerEnum.PDF_TOOLS;
        otherAppsInfoModel3.setBackgroundImagePath(R.drawable.app_info_banner_bg10);
        otherAppsInfoModel3.setFeature_description(q3.e(R.string.add_remove_password_from_document) + "\n" + q3.e(R.string.merge_multiple_pdfs_into_single_pdf) + "\n" + q3.e(R.string.reorder_pdf_pages_by_drag_and_drop) + "\n" + q3.e(R.string.split_pdf_from_specific_page));
        this.f11440x.add(new s4.a(this, otherAppsInfoModel3));
        OtherAppsInfoModel otherAppsInfoModel4 = new OtherAppsInfoModel();
        otherAppsInfoModel4.setFeatureTitle("Document Protection");
        otherAppsInfoModel4.setFeatureImagePath("Document_Protection.webp");
        otherAppsInfoModel4.successBannerEnum = SuccessBannerEnum.DOCUMENT_PROTECTION;
        otherAppsInfoModel4.setBackgroundImagePath(R.drawable.app_info_banner_bg);
        otherAppsInfoModel4.setFeature_description(q3.e(R.string.add_fingerprint_verification_on_documents) + "\n" + q3.e(R.string.encrypt_your_PDF_with_password) + "\n" + q3.e(R.string.enable_disable_or_reset_document_password) + "\n" + q3.e(R.string.prevent_unauthorised_file_access));
        this.f11440x.add(new s4.a(this, otherAppsInfoModel4));
        OtherAppsInfoModel otherAppsInfoModel5 = new OtherAppsInfoModel();
        otherAppsInfoModel5.setFeatureTitle(q3.e(R.string.ocr_text));
        otherAppsInfoModel5.setFeatureImagePath("OCR_Text.webp");
        otherAppsInfoModel5.successBannerEnum = SuccessBannerEnum.OCR;
        otherAppsInfoModel5.setBackgroundImagePath(R.drawable.app_info_banner_bg4);
        otherAppsInfoModel5.setFeature_description(q3.e(R.string.extract_text_from_images) + "\n" + q3.e(R.string.very_high_ocr_accuracy) + "\n" + q3.e(R.string.copy_and_share_extracted_text) + "\n" + q3.e(R.string.well_support_of_languages) + "\n" + q3.e(R.string.automatic_color_correction));
        this.f11440x.add(new s4.a(this, otherAppsInfoModel5));
        OtherAppsInfoModel otherAppsInfoModel6 = new OtherAppsInfoModel();
        otherAppsInfoModel6.setAppIcon(R.drawable.sfm_icon);
        otherAppsInfoModel6.setFeatureTitle(q3.e(R.string.smart_file_manager));
        otherAppsInfoModel6.setBackgroundImagePath(R.drawable.app_info_banner_bg_15);
        otherAppsInfoModel6.setFeatureImagePath_top("compress-file.webp");
        otherAppsInfoModel6.successBannerEnum = SuccessBannerEnum.SFM;
        otherAppsInfoModel6.setFeatureImagePath_bottom("data_protect.webp");
        otherAppsInfoModel6.setFeatureImagePath_right("uploading.webp");
        otherAppsInfoModel6.setFeatureImagePath_left("new_cloud_sync.webp");
        otherAppsInfoModel6.setFeature_description(q3.e(R.string.smart_document_management) + "\n" + q3.e(R.string.file_compression_to_reduce_memory_usage) + "\n" + q3.e(R.string.cloud_sync_feature_to_backup_files) + "\n" + q3.e(R.string.privacy_protection_using_safeBox));
        this.f11440x.add(new SfmSeBanner(this, otherAppsInfoModel6));
        OtherAppsInfoModel otherAppsInfoModel7 = new OtherAppsInfoModel();
        otherAppsInfoModel7.setAppIcon(R.drawable.snap_editor_icon);
        otherAppsInfoModel7.setFeatureTitle(q3.e(R.string.snap_image_editor));
        otherAppsInfoModel7.setFeatureImagePath_top("smart_beauty_tools.webp");
        otherAppsInfoModel7.successBannerEnum = SuccessBannerEnum.SNAP_EDITOR;
        otherAppsInfoModel7.setFeatureImagePath_bottom("image_editing_tools.webp");
        otherAppsInfoModel7.setFeatureImagePath_right("create_collage1.webp");
        otherAppsInfoModel7.setFeatureImagePath_left("smart_selfie_editor.webp");
        otherAppsInfoModel7.setBackgroundImagePath(R.drawable.app_info_banner_bg11);
        otherAppsInfoModel7.setFeature_description(q3.e(R.string.smart_beauty_tools_to_retouch_your_photos) + "\n" + q3.e(R.string.create_collage_with_numerous_layouts) + "\n" + q3.e(R.string.smart_selfie_editor_for_instant_editing) + "\n" + q3.e(R.string.advance_and_precise_editing_tools));
        this.f11440x.add(new SfmSeBanner(this, otherAppsInfoModel7));
        this.f11438v.C0(this.f11440x);
    }

    private void h0(String str, ImageView imageView) {
        dh.c U = U(str);
        imageView.setVisibility(0);
        if (U != null) {
            U.D(8).L(40);
        }
        if (!w4.J(str, ".pdf") && !w4.J(str, ".jpg")) {
            if (U != null) {
                imageView.setImageDrawable(U);
            }
        } else if (new File(str).exists()) {
            com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).u(str).g(i.f9683d).e0(U).I0(imageView);
        }
    }

    private void i0() {
        this.f11432p.g(new a());
        this.f11438v.q0(new i7(this));
        this.f11438v.u0(new j7(this));
        this.f11426j.setOnClickListener(new k7(this));
        try {
            View findViewById = findViewById(R.id.click_to_cloud_login);
            if (findViewById != null) {
                findViewById.setOnClickListener(new l7(this));
            }
            this.f11430n.setVisibility(8);
            if (!r0.E() && CVDatabaseHandler.c2().J1() >= 5) {
                this.f11430n.setVisibility(0);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void j0() {
        hh.a aVar;
        try {
            this.f11428l.setImageResource(R.drawable.done_icon_design);
            String fileName = this.f11435s.getFileName();
            int filesCount = this.f11435s.getFilesCount();
            this.f11417a.setText(this.f11435s.getHeaderTitle());
            TextView textView = this.f11423g;
            textView.setText(q3.e(R.string.files_count) + " : " + String.valueOf(filesCount));
            this.f11418b.setText(fileName);
            TextView textView2 = this.f11419c;
            textView2.setText("Date : " + w4.N(w4.T(), false));
            TextView textView3 = this.f11422f;
            textView3.setText(q3.e(R.string.file_size) + " : " + Formatter.formatFileSize(this, this.f11435s.getTotalSize()));
            if (!TextUtils.isEmpty(this.f11435s.getExtraMsg())) {
                this.f11425i.setVisibility(0);
                this.f11425i.setText(this.f11435s.getExtraMsg());
            } else {
                this.f11425i.setVisibility(8);
            }
            if (this.f11435s.getFilesLocationUrl() != null) {
                this.f11420d.setVisibility(0);
                String path = new File(this.f11435s.getFilesLocationUrl()).getPath();
                TextView textView4 = this.f11420d;
                textView4.setText("Path : " + s.t(path));
            } else {
                this.f11420d.setVisibility(8);
            }
            if (this.f11435s.getThumbFile() != null) {
                h0(this.f11435s.getThumbFile(), this.f11427k);
                return;
            }
            if (this.f11435s.getThumbType() == SuccessInfoModel.THUMB_TYPE.EMAIL) {
                aVar = CommunityMaterial.Icon3.cmd_mail;
            } else if (this.f11435s.getThumbType() == SuccessInfoModel.THUMB_TYPE.EXPORT) {
                aVar = CommunityMaterial.Icon2.cmd_file_export;
            } else if (this.f11435s.getThumbType() == SuccessInfoModel.THUMB_TYPE.IMPORT) {
                aVar = CommunityMaterial.Icon2.cmd_file_import;
            } else if (this.f11435s.getThumbType() == SuccessInfoModel.THUMB_TYPE.EXPORT_PDF) {
                aVar = CommunityMaterial.Icon2.cmd_file_pdf;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                this.f11427k.setVisibility(0);
                this.f11427k.setImageDrawable(new dh.c(com.cv.lufick.common.helper.c.d()).v(aVar).k(com.lufick.globalappsmodule.theme.b.f()).D(4).L(50));
                return;
            }
            this.f11427k.setVisibility(8);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void k0() {
        try {
            m0();
            Handler handler = new Handler();
            e7 e7Var = new e7(this);
            Timer timer = new Timer();
            this.f11436t = timer;
            timer.schedule(new b(handler, e7Var), 1500L, 6000L);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void l0() {
        this.f11429m.setVisibility(0);
        this.f11431o.setVisibility(8);
        this.f11431o.G();
    }

    public void f0() {
        try {
            if (!com.google.firebase.remoteconfig.a.j().i("SUCCESS_SCREEN_IMAGE_CUSTOM_BANNER")) {
                this.f11434r.setVisibility(8);
                l0();
                return;
            }
            ug.a<BannerImageAdapter> aVar = new ug.a<>();
            this.f11439w = aVar;
            this.f11433q.setAdapter(aVar);
            this.f11439w.q0(new g7(this));
            ((DotsIndicator) findViewById(R.id.ads_dots_indicator)).g(this.f11433q);
            new r5(this).f(new h7(this));
        } catch (Exception e10) {
            o6.a.h(e10);
            this.f11434r.setVisibility(8);
            l0();
        }
    }

    public void m0() {
        Timer timer = this.f11436t;
        if (timer != null) {
            timer.cancel();
            this.f11436t = null;
        }
    }

    @Override // h5.e
    public void onCancel() {
        finish();
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.A.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_success);
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(androidx.core.content.b.getColor(this, R.color.success_green));
        W();
        j0();
        g0();
        i0();
        k0();
        this.f11429m.setVisibility(8);
        this.f11431o.setVisibility(0);
        k3.g(this.f11431o);
        this.f11431o.F();
        initGlobal(r6.b.f51798q, new f7(this));
        da daVar = new da(this);
        this.A = daVar;
        daVar.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
        m0();
        this.A.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        k0();
        this.A.d();
    }

    @Override // h5.e
    public void r(q qVar, boolean z10, boolean z11, boolean z12) {
        if (qVar != null) {
            finish();
            com.cv.lufick.pdfpreviewcompress.helper.b.a(new y(this).i(CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(qVar.A(), Boolean.FALSE))).l(PDFOperation.COMPRESS));
        }
    }

    /* loaded from: classes.dex */
    public class a extends ViewPager2.i {
        a() {
            SuccessActivity.this = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrollStateChanged(int i10) {
            super.onPageScrollStateChanged(i10);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrolled(int i10, float f10, int i11) {
            super.onPageScrolled(i10, f10, i11);
            if (i10 == 5) {
                SuccessActivity.this.f11424h.setText(R.string.do_more_with_sfm);
            } else if (i10 == 6) {
                SuccessActivity.this.f11424h.setText(R.string.do_more_with_snap_editor);
            } else {
                SuccessActivity.this.f11424h.setText(R.string.do_more_with_doc_scanner);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i10) {
        }
    }

    @Override // h5.e
    public void B(long j10, boolean z10, boolean z11, boolean z12) {
    }
}
