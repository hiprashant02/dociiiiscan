package com.cv.docscanner.views;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.docscanner.activity.NewBatchEditorActivity;
import com.cv.docscanner.activity.SettingsNativeActivity;
import com.cv.docscanner.newocr.OcrActivity;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.app_enums.TRANSFER_TYPE;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.helper.l1;
import com.cv.lufick.common.helper.m1;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.y0;
import com.cv.lufick.pdfeditor.WEditorActivity;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputEditText;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.community_material_typeface_library.CustomCDSFont;
import g5.e2;
import g5.e7;
import g5.p6;
import g5.r0;
import j6.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
/* compiled from: ImageActivityUIHelper.java */
/* loaded from: classes2.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    ImageActivity f12584a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageActivityUIHelper.java */
    /* loaded from: classes2.dex */
    public class a extends RecyclerView.t {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i10) {
            super.a(recyclerView, i10);
            int p10 = m.this.p();
            Chip chip = m.this.f12584a.B;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(p10 + 1);
            sb2.append("/");
            sb2.append(m.this.f12584a.f11183j.I0().size() - 1);
            chip.setText(sb2.toString());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            super.b(recyclerView, i10, i11);
        }
    }

    public m(ImageActivity imageActivity) {
        this.f12584a = imageActivity;
    }

    private void D(com.cv.lufick.common.model.q qVar) {
        CVDatabaseHandler.c2().R0(qVar.A(), "last_modified_desc");
        to.c.d().p(new y0());
    }

    private void i(j6.j jVar) {
        LinkedList linkedList = new LinkedList();
        BSMenu bSMenu = BSMenu.EDIT;
        l6.c cVar = new l6.c(bSMenu, bSMenu.title(), m6.e.l(CommunityMaterial.Icon.cmd_clipboard_edit_outline));
        BSMenu bSMenu2 = BSMenu.MANUAL_EDIT;
        linkedList.add(new l6.g(new l6.c(bSMenu2, bSMenu2.title(), q3.e(R.string.manual_edit_subtitle), m6.e.l(CommunityMaterial.Icon3.cmd_square_edit_outline), true)));
        BSMenu bSMenu3 = BSMenu.DOCUMENT_EDITING;
        linkedList.add(new l6.g(new l6.c(bSMenu3, bSMenu3.title(), q3.e(R.string.batch_edit_subtitle), m6.e.l(CommunityMaterial.Icon3.cmd_pencil_box_multiple), true)));
        linkedList.add(new l6.g(new l6.c(BSMenu.ADVANCED_EDIT, r0.g0(), q3.e(R.string.advance_edit_subtitle), m6.e.l(CommunityMaterial.Icon2.cmd_file_document_edit), true)));
        jVar.q(cVar, linkedList);
    }

    private void j(j6.j jVar) {
        LinkedList linkedList = new LinkedList();
        BSMenu bSMenu = BSMenu.IMPORT;
        l6.c cVar = new l6.c(bSMenu, bSMenu.title(), m6.e.l(CommunityMaterial.Icon2.cmd_import));
        linkedList.add(new l6.g(new l6.c(BSMenu.IMPORT_PDF, r0.C1(q3.e(R.string.pdf), q3.e(R.string.pdf_side_text)), m6.e.l(CustomCDSFont.Icon.cds_picture_as_pdf), true)));
        BSMenu bSMenu2 = BSMenu.IMPORT_FROM_GALLERY;
        linkedList.add(new l6.g(new l6.c(bSMenu2, bSMenu2.title(), m6.e.l(CommunityMaterial.Icon2.cmd_folder_image), true)));
        BSMenu bSMenu3 = BSMenu.ID_PHOTO;
        linkedList.add(new l6.g(new l6.c(bSMenu3, bSMenu3.title(), m6.e.l(CommunityMaterial.Icon.cmd_badge_account_horizontal_outline), true)));
        BSMenu bSMenu4 = BSMenu.PHOTO_ID_CARD;
        linkedList.add(new l6.g(new l6.c(bSMenu4, bSMenu4.title(), m6.e.l(CommunityMaterial.Icon.cmd_card_text_outline), true)));
        jVar.q(cVar, linkedList);
    }

    private void k(j6.j jVar) {
        LinkedList linkedList = new LinkedList();
        BSMenu bSMenu = BSMenu.MORE;
        l6.c cVar = new l6.c(bSMenu, bSMenu.title(), m6.e.l(CommunityMaterial.Icon.cmd_dots_vertical_circle));
        BSMenu bSMenu2 = BSMenu.COLLAGE;
        linkedList.add(new l6.g(new l6.c(bSMenu2, bSMenu2.title(), m6.e.l(CommunityMaterial.Icon.cmd_collage), true)));
        BSMenu bSMenu3 = BSMenu.RENAME;
        linkedList.add(new l6.g(new l6.c(bSMenu3, bSMenu3.title(), m6.e.l(CommunityMaterial.Icon3.cmd_rename_box), true)));
        BSMenu bSMenu4 = BSMenu.BATCH_RENAME_PAGES;
        linkedList.add(new l6.g(new l6.c(bSMenu4, bSMenu4.title(), m6.e.l(CommunityMaterial.Icon3.cmd_page_next), true)));
        BSMenu bSMenu5 = BSMenu.OCR_TEXT;
        linkedList.add(new l6.g(new l6.c(bSMenu5, bSMenu5.title(), m6.e.l(CommunityMaterial.Icon2.cmd_format_text), true)));
        jVar.q(cVar, linkedList);
    }

    private void l(j6.j jVar) {
        LinkedList linkedList = new LinkedList();
        BSMenu bSMenu = BSMenu.MOVE;
        l6.c cVar = new l6.c(bSMenu, bSMenu.title(), m6.e.l(CommunityMaterial.Icon.cmd_arrow_all));
        BSMenu bSMenu2 = BSMenu.MOVE_DOCUMENT;
        linkedList.add(new l6.g(new l6.c(bSMenu2, bSMenu2.title(), m6.e.l(CommunityMaterial.Icon.cmd_cursor_move), true)));
        BSMenu bSMenu3 = BSMenu.BATCH_MOVE_PAGES;
        linkedList.add(new l6.g(new l6.c(bSMenu3, bSMenu3.title(), m6.e.l(CommunityMaterial.Icon3.cmd_page_next), true)));
        jVar.q(cVar, linkedList);
    }

    private void m(j6.j jVar) {
        LinkedList linkedList = new LinkedList();
        BSMenu bSMenu = BSMenu.SORT_BY;
        String title = bSMenu.title();
        CommunityMaterial.Icon3 icon3 = CommunityMaterial.Icon3.cmd_sort;
        l6.c cVar = new l6.c(bSMenu, title, m6.e.l(icon3));
        BSMenu bSMenu2 = BSMenu.DATE_CREATED_ASC_DATE;
        linkedList.add(new l6.g(new l6.c(bSMenu2, bSMenu2.title(), m6.e.l(CommunityMaterial.Icon3.cmd_sort_ascending), true)));
        BSMenu bSMenu3 = BSMenu.MANUAL_ORDERING;
        linkedList.add(new l6.g(new l6.c(bSMenu3, bSMenu3.title(), m6.e.l(icon3), true)));
        jVar.q(cVar, linkedList);
    }

    private void n(j6.j jVar) {
        LinkedList linkedList = new LinkedList();
        BSMenu bSMenu = BSMenu.VIEW_MODE;
        l6.c cVar = new l6.c(bSMenu, bSMenu.title(), m6.e.l(CustomCDSFont.Icon.cds_eye));
        BSMenu bSMenu2 = BSMenu.LIST;
        linkedList.add(new l6.g(new l6.c(bSMenu2, bSMenu2.title(), m6.e.l(CommunityMaterial.Icon3.cmd_view_list), true)));
        BSMenu bSMenu3 = BSMenu.FULL_PAGE;
        linkedList.add(new l6.g(new l6.c(bSMenu3, bSMenu3.title(), m6.e.l(CommunityMaterial.Icon3.cmd_overscan), true)));
        BSMenu bSMenu4 = BSMenu.GRID_2X2;
        linkedList.add(new l6.g(new l6.c(bSMenu4, bSMenu4.title(), m6.e.l(CommunityMaterial.Icon3.cmd_view_grid), true)));
        BSMenu bSMenu5 = BSMenu.GRID_3X3;
        String title = bSMenu5.title();
        CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_grid;
        linkedList.add(new l6.g(new l6.c(bSMenu5, title, m6.e.l(icon2), true)));
        BSMenu bSMenu6 = BSMenu.GRID_4X4;
        linkedList.add(new l6.g(new l6.c(bSMenu6, bSMenu6.title(), m6.e.l(icon2), true)));
        jVar.q(cVar, linkedList);
    }

    private Intent q(ArrayList<com.cv.lufick.common.model.p> arrayList, long j10) {
        Intent intent = new Intent(this.f12584a, WEditorActivity.class);
        ArrayList arrayList2 = new ArrayList();
        String i10 = x3.i(com.cv.lufick.common.helper.c.d());
        File P = com.cv.lufick.common.model.p.P(i10);
        File f10 = com.cv.lufick.common.model.p.f(i10);
        Iterator<com.cv.lufick.common.model.p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            File R = it2.next().R(P, f10);
            if (R.exists()) {
                arrayList2.add(R.getPath());
            }
        }
        if (!arrayList2.isEmpty()) {
            intent.putExtra("PATH_LIST", arrayList2);
            intent.putExtra("FOLDER_ID", j10);
        }
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        to.c.d().p(new com.cv.lufick.common.misc.r0());
        this.f12584a.E0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        this.f12584a.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u() {
        to.c.d().p(new y0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(View view) {
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(com.cv.lufick.common.model.q qVar, l6.c cVar) {
        r(cVar.f48275a, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(com.cv.lufick.common.model.q qVar) {
        r(BSMenu.RENAME, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(TextInputEditText textInputEditText, int i10, MaterialDialog materialDialog, DialogAction dialogAction) {
        int i11;
        String obj = textInputEditText.getText().toString();
        if (!obj.isEmpty()) {
            try {
                i11 = Integer.parseInt(obj.trim());
            } catch (Exception e10) {
                o6.a.h(e10);
                i11 = -1;
            }
            if (i11 <= i10 && i11 >= 1 && !obj.startsWith("0")) {
                this.f12584a.f11174a.t1(i11 - 1);
                Chip chip = this.f12584a.B;
                chip.setText(i11 + "/" + (this.f12584a.f11183j.I0().size() - 1));
                materialDialog.dismiss();
                return;
            }
            Toast.makeText(this.f12584a, q3.e(R.string.page_number_not_found), 0).show();
            textInputEditText.setError(q3.e(R.string.page_number_is_invalid));
            return;
        }
        Toast.makeText(this.f12584a, q3.e(R.string.please_enter_page_number), 0).show();
        textInputEditText.setError(q3.e(R.string.field_not_be_empty));
    }

    public void A(boolean z10) {
        this.f12584a.F0();
        ViewLayout i10 = h6.a.i(com.cv.lufick.common.helper.c.d(), "IMAGE_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        if (this.f12584a.f11183j.I0().size() > 3 && i10 == ViewLayout.FULL_PAGE && !z10) {
            this.f12584a.B.setVisibility(0);
        } else {
            this.f12584a.B.setVisibility(8);
        }
    }

    public void B() {
        Chip chip = this.f12584a.B;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("1/");
        sb2.append(this.f12584a.f11183j.I0().size() - 1);
        chip.setText(sb2.toString());
        this.f12584a.f11174a.l(new a());
        this.f12584a.B.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.this.v(view);
            }
        });
    }

    public void C(final com.cv.lufick.common.model.q qVar) {
        j6.j jVar = new j6.j(this.f12584a, qVar.D());
        jVar.f47003a = true;
        jVar.j(BSMenu.PDF_JPEG, m6.e.i(CustomCDSFont.Icon.cds_document_file_pdf1, R.color.red_500).D(12), false);
        jVar.j(BSMenu.SHARE, m6.e.i(CommunityMaterial.Icon3.cmd_share_variant, R.color.orange_500), false);
        jVar.j(BSMenu.SEND_TO_ME, m6.e.i(CommunityMaterial.Icon.cmd_email, R.color.blue_500), false);
        jVar.j(BSMenu.COMPRESS, m6.e.i(CommunityMaterial.Icon.cmd_arrow_collapse, R.color.green_500), false);
        jVar.j(BSMenu.SAVE_TO_GALLERY, m6.e.i(CommunityMaterial.Icon.cmd_content_save, R.color.amber_500).D(12), false);
        jVar.j(BSMenu.DELETE, m6.e.i(CommunityMaterial.Icon.cmd_delete, R.color.red_500), false);
        jVar.n(new l6.d(0));
        j(jVar);
        i(jVar);
        jVar.n(new l6.d(56));
        jVar.j(BSMenu.COPY, m6.e.l(CommunityMaterial.Icon.cmd_content_copy), true);
        l(jVar);
        jVar.j(BSMenu.SAVE_TO_CLOUD, m6.e.l(CommunityMaterial.Icon.cmd_cloud_upload_outline).D(0), true);
        jVar.n(new l6.d(56));
        m(jVar);
        n(jVar);
        k(jVar);
        jVar.E(new j.d() { // from class: com.cv.docscanner.views.i
            @Override // j6.j.d
            public final void a(l6.c cVar) {
                m.this.w(qVar, cVar);
            }
        });
        jVar.F(new j.e() { // from class: com.cv.docscanner.views.j
            @Override // j6.j.e
            public final void a() {
                m.this.x(qVar);
            }
        });
        jVar.H(h6.k.h(qVar), m6.e.k(CommunityMaterial.Icon2.cmd_file_document_multiple_outline));
        jVar.K(q3.e(R.string.calculating));
        jVar.s().show();
        m6.e.h(qVar, jVar.f47019q);
    }

    public void E() {
        try {
            View inflate = this.f12584a.getLayoutInflater().inflate(R.layout.inflate_jump_to_layout, (ViewGroup) null);
            final TextInputEditText textInputEditText = (TextInputEditText) inflate.findViewById(R.id.page_number_input);
            final int size = this.f12584a.f11183j.I0().size() - 1;
            ((TextView) inflate.findViewById(R.id.total_page_txt)).setText(q3.e(R.string.total_page_number) + TokenAuthenticationScheme.SCHEME_DELIMITER + size);
            new MaterialDialog.e(this.f12584a).o(inflate, true).T(q3.e(R.string.jump_to)).c(false).M(q3.e(R.string.jump)).E(R.string.cancel).K(new MaterialDialog.k() { // from class: com.cv.docscanner.views.k
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    m.this.y(textInputEditText, size, materialDialog, dialogAction);
                }
            }).I(new MaterialDialog.k() { // from class: com.cv.docscanner.views.l
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    materialDialog.dismiss();
                }
            }).P();
        } catch (NumberFormatException unused) {
            Toast.makeText(this.f12584a, q3.e(R.string.please_enter_valid_page_number), 0).show();
        } catch (Exception e10) {
            Toast.makeText(this.f12584a, o6.a.h(e10), 0).show();
        }
    }

    public FileTypeEnum o() {
        try {
            String stringExtra = this.f12584a.getIntent().getStringExtra("IMPORT_SHARE_TYPE");
            if (!TextUtils.isEmpty(stringExtra)) {
                return FileTypeEnum.valueOf(stringExtra);
            }
        } catch (Exception unused) {
        }
        if (com.cv.lufick.common.helper.e0.w(this.f12584a, "IMPORT_IMAGE_TOOLTIP", false)) {
            return FileTypeEnum.IMAGE;
        }
        return null;
    }

    public int p() {
        RecyclerView.o layoutManager = this.f12584a.f11174a.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            return (linearLayoutManager.i2() + linearLayoutManager.l2()) / 2;
        } else if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            return (gridLayoutManager.i2() + gridLayoutManager.l2()) / 2;
        } else {
            return 0;
        }
    }

    public void r(BSMenu bSMenu, com.cv.lufick.common.model.q qVar) {
        if (bSMenu == BSMenu.PDF_JPEG) {
            com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f12584a).j(com.cv.lufick.common.helper.e0.z(qVar)).m(o()));
        } else if (bSMenu == BSMenu.IMPORT_PDF) {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("application/pdf");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            this.f12584a.startActivityForResult(intent, 77);
        } else if (bSMenu == BSMenu.COMPRESS) {
            com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f12584a).i(com.cv.lufick.common.model.q.f(this.f12584a, qVar)).l(PDFOperation.COMPRESS));
        } else if (bSMenu == BSMenu.SHARE) {
            com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f12584a).i(com.cv.lufick.common.model.q.f(this.f12584a, qVar)).l(PDFOperation.SHARE).g(true).m(o()));
        } else if (bSMenu == BSMenu.IMPORT_FROM_GALLERY) {
            i5.c.a(this.f12584a);
        } else if (bSMenu == BSMenu.ID_PHOTO) {
            i5.c.c(this.f12584a);
        } else if (bSMenu == BSMenu.PDF_SETTINGS) {
            this.f12584a.startActivity(new Intent(this.f12584a, SettingsNativeActivity.class));
        } else if (bSMenu == BSMenu.SAVE_TO_GALLERY) {
            this.f12584a.C0();
        } else if (bSMenu == BSMenu.COLLAGE) {
            ImageActivity.K0(this.f12584a.f11183j.I0(), qVar.A(), this.f12584a);
        } else if (bSMenu == BSMenu.SEND_TO_ME) {
            ArrayList<com.cv.lufick.common.model.p> h02 = ImageActivity.h0(this.f12584a.f11183j.I0());
            ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList = new ArrayList<>();
            arrayList.add(h02);
            ImageActivity imageActivity = this.f12584a;
            imageActivity.f11189p.B1(imageActivity, arrayList, qVar.D());
        } else if (bSMenu == BSMenu.RENAME) {
            l1.y(qVar, this.f12584a, q3.e(R.string.rename), true, new m1() { // from class: com.cv.docscanner.views.e
                @Override // com.cv.lufick.common.helper.m1
                public final void a() {
                    m.this.s();
                }
            });
        } else if (bSMenu == BSMenu.OCR_TEXT) {
            ArrayList<com.cv.lufick.common.model.p> h03 = ImageActivity.h0(this.f12584a.f11183j.I0());
            w4.v("Click image ocr text menu and fileSize is : " + h03.size());
            OcrActivity.g0(this.f12584a, h03);
        } else if (bSMenu == BSMenu.DELETE) {
            ArrayList<com.cv.lufick.common.model.q> arrayList2 = new ArrayList<>();
            arrayList2.add(qVar);
            ImageActivity imageActivity2 = this.f12584a;
            imageActivity2.f11189p.b0(imageActivity2, arrayList2, new com.cv.lufick.common.misc.l() { // from class: com.cv.docscanner.views.f
                @Override // com.cv.lufick.common.misc.l
                public final void a() {
                    m.this.t();
                }
            }, null);
        } else if (bSMenu == BSMenu.MOVE_DOCUMENT) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(qVar);
            e7.i(this.f12584a, arrayList3, TRANSFER_TYPE.MOVE);
        } else if (bSMenu == BSMenu.COPY) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(qVar);
            e7.i(this.f12584a, arrayList4, TRANSFER_TYPE.COPY);
        } else if (bSMenu != BSMenu.EDIT && bSMenu != BSMenu.ADVANCED_EDIT) {
            if (bSMenu == BSMenu.DOCUMENT_EDITING) {
                ArrayList<com.cv.lufick.common.model.p> s12 = CVDatabaseHandler.c2().s1(qVar.A());
                Intent intent2 = new Intent(this.f12584a, NewBatchEditorActivity.class);
                intent2.putExtra("BATCH_MODE_FILE_LIST_IDS", com.cv.lufick.common.model.p.o(s12));
                intent2.putExtra("BATCH_MODE_AUTO_CROP", false);
                this.f12584a.startActivity(intent2);
            } else if (bSMenu == BSMenu.MANUAL_EDIT) {
                ArrayList<com.cv.lufick.common.model.p> s13 = CVDatabaseHandler.c2().s1(qVar.A());
                com.cv.lufick.common.model.o oVar = new com.cv.lufick.common.model.o();
                oVar.f(com.cv.lufick.common.model.p.o(s13));
                oVar.f13917i = true;
                p6.c(this.f12584a, oVar);
            } else if (bSMenu == BSMenu.SAVE_TO_CLOUD) {
                r0.A1(this.f12584a, new long[]{qVar.A()});
            } else if (bSMenu == BSMenu.BATCH_RENAME_PAGES) {
                l1.A(CVDatabaseHandler.c2().s1(qVar.A()), q3.e(R.string.batch_rename_pages), this.f12584a, new m1() { // from class: com.cv.docscanner.views.g
                    @Override // com.cv.lufick.common.helper.m1
                    public final void a() {
                        m.u();
                    }
                });
            } else if (bSMenu == BSMenu.BATCH_MOVE_PAGES) {
                this.f12584a.f11197x.q();
            } else if (bSMenu == BSMenu.DATE_CREATED_ASC_DATE) {
                CVDatabaseHandler.c2().R0(qVar.A(), "create_date_asc");
                to.c.d().p(new y0());
            } else if (bSMenu == BSMenu.LAST_MODIFIED_DESCENDING_DATE) {
                D(qVar);
            } else if (bSMenu == BSMenu.MANUAL_ORDERING) {
                this.f12584a.G0();
            } else if (bSMenu == BSMenu.GRID_2X2) {
                com.cv.lufick.common.helper.e0.b(ViewLayout.GRID_VIEW, "IMAGE_ACTIVITY_VIEW_LAYOUT_KEY_V2");
                A(false);
            } else if (bSMenu == BSMenu.GRID_3X3) {
                com.cv.lufick.common.helper.e0.b(ViewLayout.GRID_VIEW_3X3, "IMAGE_ACTIVITY_VIEW_LAYOUT_KEY_V2");
                A(false);
            } else if (bSMenu == BSMenu.GRID_4X4) {
                com.cv.lufick.common.helper.e0.b(ViewLayout.GRID_VIEW_4X4, "IMAGE_ACTIVITY_VIEW_LAYOUT_KEY_V2");
                A(false);
            } else if (bSMenu == BSMenu.FULL_PAGE) {
                com.cv.lufick.common.helper.e0.b(ViewLayout.FULL_PAGE, "IMAGE_ACTIVITY_VIEW_LAYOUT_KEY_V2");
                A(false);
            } else if (bSMenu == BSMenu.LIST) {
                com.cv.lufick.common.helper.e0.b(ViewLayout.LIST_VIEW_COMPACT, "IMAGE_ACTIVITY_VIEW_LAYOUT_KEY_V2");
                A(false);
            } else if (bSMenu == BSMenu.PHOTO_ID_CARD) {
                e2.y0(this.f12584a);
            }
        } else {
            this.f12584a.startActivity(q(CVDatabaseHandler.c2().s1(qVar.A()), qVar.A()));
        }
    }
}
