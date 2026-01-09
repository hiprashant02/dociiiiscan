package com.cv.docscanner.model;

import android.graphics.Color;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import at.grabner.circleprogress.CircleProgressView;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.UploadFormatEnum;
import com.cv.lufick.common.enums.UploadStatusEnum;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.i;
import com.cv.lufick.common.model.q;
import com.cv.lufick.common.model.t;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.community_material_typeface_library.CustomCDSFont;
import java.io.File;
import java.util.Date;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
import sg.b;
/* loaded from: classes2.dex */
public class ManualUploadHistoryViewModal extends com.mikepenz.fastadapter.items.a<ManualUploadHistoryViewModal, ViewHolder> {
    List<i> cloudStorageList;
    q folderDataModel;
    public t manualCloudUpload;

    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<ManualUploadHistoryViewModal> {
        CircleProgressView circleProgressView;
        ImageView cloudLogo;
        TextView fileNameTxt;
        TextView fileUploadDateTxt;
        TextView uploadCloud;
        TextView uploadFormatTxt;
        TextView uploadStatusTxt;

        public ViewHolder(View view) {
            super(view);
            this.cloudLogo = (ImageView) view.findViewById(R.id.cloud_img);
            this.fileNameTxt = (TextView) view.findViewById(R.id.file_name);
            this.fileUploadDateTxt = (TextView) view.findViewById(R.id.upload_date);
            this.circleProgressView = (CircleProgressView) view.findViewById(R.id.progress_view);
            this.uploadFormatTxt = (TextView) view.findViewById(R.id.upload_format);
            this.uploadStatusTxt = (TextView) view.findViewById(R.id.upload_status_text);
            this.uploadCloud = (TextView) view.findViewById(R.id.upload_cloud);
            k3.g(this.circleProgressView);
        }

        private dh.c getIcon(hh.a aVar) {
            return new dh.c(com.cv.lufick.common.helper.c.d()).v(aVar).k(com.lufick.globalappsmodule.theme.b.f()).u(this.cloudLogo).J(2.0f, 1.0f, 1.0f, Color.argb(110, 0, 0, 0)).D(10).L(62);
        }

        private dh.c getIconByExtension(String str) {
            hh.a aVar;
            int rgb;
            if (w4.J(str, ".jpg")) {
                aVar = CommunityMaterial.Icon2.cmd_file_image;
                rgb = com.lufick.globalappsmodule.theme.b.f();
            } else if (w4.J(str, ".pdf")) {
                aVar = CustomCDSFont.Icon.cds_document_file_pdf1;
                rgb = q3.b(R.color.red_500);
            } else if (w4.J(str, ".zip")) {
                aVar = CommunityMaterial.Icon3.cmd_zip_box;
                rgb = com.lufick.globalappsmodule.theme.b.f();
            } else {
                if (w4.J(str, DocumentSubTypeEnum.DOCX.extension)) {
                    aVar = CustomCDSFont.Icon.cds_document_file_docx1;
                } else if (w4.J(str, DocumentSubTypeEnum.PPTX.extension)) {
                    aVar = CustomCDSFont.Icon.cds_document_file_ppt1;
                    rgb = Color.rgb((int) LoaderCallbackInterface.INIT_FAILED, 165, 0);
                } else if (!w4.J(str, DocumentSubTypeEnum.XLSX.extension) && !w4.J(str, DocumentSubTypeEnum.XLS.extension)) {
                    if (w4.J(str, DocumentSubTypeEnum.DOC.extension)) {
                        aVar = CustomCDSFont.Icon.cds_document_file_doc1;
                    } else if (w4.J(str, DocumentSubTypeEnum.PPT.extension)) {
                        aVar = CustomCDSFont.Icon.cds_document_file_ppt1;
                        rgb = Color.rgb((int) LoaderCallbackInterface.INIT_FAILED, 165, 0);
                    } else if (w4.J(str, DocumentSubTypeEnum.TXT.extension)) {
                        aVar = CustomCDSFont.Icon.cds_document_file_txt1;
                    } else if (w4.J(str, DocumentSubTypeEnum.ODT.extension)) {
                        aVar = CustomCDSFont.Icon.cds_document_file_odt1;
                        rgb = Color.parseColor("#800080");
                    } else {
                        aVar = CommunityMaterial.Icon2.cmd_file_alert;
                        rgb = com.lufick.globalappsmodule.theme.b.f();
                    }
                } else {
                    aVar = CustomCDSFont.Icon.cds_document_file_xlsx1;
                    rgb = Color.rgb(0, 100, 0);
                }
                rgb = -16776961;
            }
            return getIcon(aVar).k(rgb);
        }

        private void setCloudUploadIcon(dh.c cVar) {
            this.cloudLogo.setImageDrawable(cVar);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(ManualUploadHistoryViewModal manualUploadHistoryViewModal, List list) {
            bindView2(manualUploadHistoryViewModal, (List<Object>) list);
        }

        public String getDateAndTime(String str) {
            try {
                return DateFormat.getMediumDateFormat(com.cv.lufick.common.helper.c.d()).format(new Date(Long.parseLong(str)));
            } catch (Exception e10) {
                o6.a.h(e10);
                return "";
            }
        }

        @Override // sg.b.f
        public void unbindView(ManualUploadHistoryViewModal manualUploadHistoryViewModal) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(ManualUploadHistoryViewModal manualUploadHistoryViewModal, List<Object> list) {
            String e10;
            q qVar = manualUploadHistoryViewModal.folderDataModel;
            String str = manualUploadHistoryViewModal.manualCloudUpload.f13986d;
            if (qVar != null) {
                e10 = qVar.D();
            } else {
                e10 = q3.e(R.string.doc_not_found);
            }
            if (!TextUtils.isEmpty(str)) {
                e10 = new File(str).getName();
            }
            if (!TextUtils.isEmpty(e10)) {
                this.fileNameTxt.setText(e10);
            }
            this.fileUploadDateTxt.setText(getDateAndTime(manualUploadHistoryViewModal.manualCloudUpload.f13988f));
            for (i iVar : manualUploadHistoryViewModal.cloudStorageList) {
                if (TextUtils.equals(iVar.e(), manualUploadHistoryViewModal.manualCloudUpload.f13985c)) {
                    this.uploadCloud.setText(iVar.j().getDisplayName());
                }
            }
            if (manualUploadHistoryViewModal.manualCloudUpload.f13989g == UploadStatusEnum.RUNNING) {
                this.circleProgressView.setVisibility(0);
                this.circleProgressView.F();
            } else {
                this.circleProgressView.setVisibility(8);
            }
            UploadFormatEnum uploadFormatEnum = manualUploadHistoryViewModal.manualCloudUpload.f13987e;
            UploadFormatEnum uploadFormatEnum2 = UploadFormatEnum.JPG;
            if (uploadFormatEnum == uploadFormatEnum2) {
                setCloudUploadIcon(getIcon(CommunityMaterial.Icon2.cmd_file_image));
            } else if (uploadFormatEnum == UploadFormatEnum.PDF) {
                setCloudUploadIcon(getIcon(CustomCDSFont.Icon.cds_document_file_pdf1).k(q3.b(R.color.red_500)));
            } else {
                setCloudUploadIcon(getIconByExtension(e10));
            }
            UploadFormatEnum uploadFormatEnum3 = manualUploadHistoryViewModal.manualCloudUpload.f13987e;
            if (uploadFormatEnum3 != uploadFormatEnum2 && uploadFormatEnum3 != UploadFormatEnum.PDF) {
                this.uploadFormatTxt.setVisibility(8);
            } else {
                this.uploadFormatTxt.setVisibility(0);
                this.uploadFormatTxt.setText(manualUploadHistoryViewModal.manualCloudUpload.f13987e.getDisplayName());
            }
            this.uploadStatusTxt.setText(manualUploadHistoryViewModal.manualCloudUpload.f13989g.getDisplayName());
        }
    }

    public ManualUploadHistoryViewModal(t tVar, List<i> list) {
        this.manualCloudUpload = tVar;
        this.cloudStorageList = list;
        this.folderDataModel = CVDatabaseHandler.c2().S1(tVar.f13984b);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_cloud_history_view_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
