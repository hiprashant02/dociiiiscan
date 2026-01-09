package p4;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.SignatureActivity;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.activity.SettingsNativeActivity;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.docscanner.model.ToolsShortcutEnum;
import com.cv.docscanner.model.ToolsShortcutModel;
import com.cv.docscanner.trash.TrashActivity;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.p4;
import com.cv.lufick.pdfeditor.WEditorActivity;
import com.google.android.material.tabs.TabLayout;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.b7;
import java.util.ArrayList;
import java.util.List;
import sg.b;
/* compiled from: ToolsTabView.java */
/* loaded from: classes.dex */
public class i extends com.mikepenz.fastadapter.items.a<i, b> implements p4 {

    /* renamed from: a */
    public AppMainActivity f50045a;

    /* compiled from: ToolsTabView.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f50046a;

        static {
            int[] iArr = new int[ToolsShortcutEnum.values().length];
            f50046a = iArr;
            try {
                iArr[ToolsShortcutEnum.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50046a[ToolsShortcutEnum.PDF_TOOLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50046a[ToolsShortcutEnum.IMPORT_ID_PHOTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50046a[ToolsShortcutEnum.SIGNATURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50046a[ToolsShortcutEnum.IMAGE_TO_TEXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50046a[ToolsShortcutEnum.QR_SCANNER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50046a[ToolsShortcutEnum.SETTING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f50046a[ToolsShortcutEnum.PDF_EDIT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f50046a[ToolsShortcutEnum.TRASH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public i(AppMainActivity appMainActivity) {
        this.f50045a = appMainActivity;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public b getViewHolder(View view) {
        return new b(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.tools_tab_view;
    }

    @Override // sg.l
    public int getType() {
        return R.id.tools_tab_view;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isSelectable() {
        return false;
    }

    /* compiled from: ToolsTabView.java */
    /* loaded from: classes.dex */
    public static class b extends b.f<i> {

        /* renamed from: b */
        TabLayout f50047b;

        /* renamed from: c */
        boolean f50048c;

        b(View view) {
            super(view);
            this.f50048c = false;
            this.f50047b = (TabLayout) view.findViewById(R.id.tools_tab_layout);
        }

        private void d(i iVar) {
            if (!this.f50048c) {
                this.f50047b.h(new a(iVar));
                this.f50048c = true;
            }
        }

        private void e(i iVar) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new ToolsShortcutModel(ToolsShortcutEnum.HOME));
            arrayList.add(new ToolsShortcutModel(ToolsShortcutEnum.PDF_EDIT));
            arrayList.add(new ToolsShortcutModel(ToolsShortcutEnum.PDF_TOOLS));
            arrayList.add(new ToolsShortcutModel(ToolsShortcutEnum.IMPORT_ID_PHOTO));
            arrayList.add(new ToolsShortcutModel(ToolsShortcutEnum.SIGNATURE));
            arrayList.add(new ToolsShortcutModel(ToolsShortcutEnum.IMAGE_TO_TEXT));
            arrayList.add(new ToolsShortcutModel(ToolsShortcutEnum.QR_SCANNER));
            arrayList.add(new ToolsShortcutModel(ToolsShortcutEnum.TRASH));
            arrayList.add(new ToolsShortcutModel(ToolsShortcutEnum.SETTING));
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.homescreen_tools_item, (ViewGroup) null);
                ToolsShortcutModel toolsShortcutModel = (ToolsShortcutModel) arrayList.get(i10);
                TextView textView = (TextView) linearLayout.findViewById(R.id.tool_text);
                textView.setText(toolsShortcutModel.toolsShortcutEnum.getName());
                IconicsImageView iconicsImageView = (IconicsImageView) linearLayout.findViewById(R.id.tool_icon);
                if (i10 == 0) {
                    iconicsImageView.setIcon(k2.p(toolsShortcutModel.toolsShortcutEnum.getIcon()).m(com.lufick.globalappsmodule.theme.b.e(R.attr.colorSecondary, iconicsImageView.getContext())));
                    textView.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                } else {
                    iconicsImageView.setIcon(k2.p(toolsShortcutModel.toolsShortcutEnum.getIcon()));
                }
                this.f50047b.i(this.f50047b.E().o(linearLayout));
            }
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(i iVar, List<Object> list) {
            try {
                this.f50047b.H();
                e(iVar);
                d(iVar);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        @Override // sg.b.f
        /* renamed from: f */
        public void unbindView(i iVar) {
            this.f50047b.H();
        }

        /* compiled from: ToolsTabView.java */
        /* loaded from: classes.dex */
        public class a implements TabLayout.d {

            /* renamed from: a */
            final /* synthetic */ i f50049a;

            a(i iVar) {
                b.this = r1;
                this.f50049a = iVar;
            }

            public /* synthetic */ void b() {
                TabLayout tabLayout = b.this.f50047b;
                if (tabLayout != null && tabLayout.B(0) != null) {
                    b.this.f50047b.B(0).l();
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public void onTabSelected(TabLayout.g gVar) {
                ToolsShortcutEnum fromName;
                TextView textView = (TextView) gVar.e().findViewById(R.id.tool_text);
                if (textView != null && (fromName = ToolsShortcutEnum.fromName(textView.getText().toString())) != null) {
                    switch (a.f50046a[fromName.ordinal()]) {
                        case 1:
                            return;
                        case 2:
                            b7.G(this.f50049a.f50045a);
                            break;
                        case 3:
                            this.f50049a.f50045a.f11093t.r1();
                            break;
                        case 4:
                            this.f50049a.f50045a.startActivity(new Intent(this.f50049a.f50045a, SignatureActivity.class));
                            break;
                        case 5:
                            Intent intent = new Intent(this.f50049a.f50045a, com.cv.lufick.common.helper.c.f13339p);
                            intent.putExtra("CAPTURE_TYPE_ENUM_VALUE", CaptureTypeMenuEnum.OCR.name());
                            this.f50049a.f50045a.startActivity(intent);
                            break;
                        case 6:
                            b7.H(this.f50049a.f50045a);
                            break;
                        case 7:
                            this.f50049a.f50045a.startActivity(new Intent(this.f50049a.f50045a, SettingsNativeActivity.class));
                            break;
                        case 8:
                            this.f50049a.f50045a.startActivity(new Intent(this.f50049a.f50045a, WEditorActivity.class));
                            break;
                        case 9:
                            this.f50049a.f50045a.startActivity(new Intent(this.f50049a.f50045a, TrashActivity.class));
                            break;
                    }
                    if (gVar.g() != 0) {
                        try {
                            if (b.this.f50047b.B(0) != null) {
                                new Handler(Looper.getMainLooper()).postDelayed(new j(this), 1000L);
                            }
                        } catch (Exception e10) {
                            o6.a.h(e10);
                        }
                    }
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public void onTabReselected(TabLayout.g gVar) {
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public void onTabUnselected(TabLayout.g gVar) {
            }
        }
    }
}
