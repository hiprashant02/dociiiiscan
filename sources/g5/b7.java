package g5;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.SignatureActivity;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.activity.DonateActivity;
import com.cv.docscanner.activity.HelpAndFaqActivity;
import com.cv.docscanner.activity.OurOtherApp;
import com.cv.docscanner.activity.SettingsNativeActivity;
import com.cv.docscanner.activity.TagActivity;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.docscanner.proApp.InAppActivity;
import com.cv.docscanner.trash.TrashActivity;
import com.cv.docscanner.views.About;
import com.cv.docscanner.views.Help;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.cloudsystem.CloudSyncSetting;
import com.cv.lufick.cloudsystem.sync.CloudSyncWorker;
import com.cv.lufick.common.activity.InternalSettingsActivity;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.pdfeditor.WEditorActivity;
import com.cv.lufick.qrgenratorpro.main_activity.QRMainActivity;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Locale;
import jh.b;
/* compiled from: MaterialDrawer.java */
/* loaded from: classes2.dex */
public class b7 {

    /* renamed from: c */
    private static boolean f42916c = false;

    /* renamed from: a */
    public AppMainActivity f42917a;

    /* renamed from: b */
    public jh.b f42918b;

    public b7(AppMainActivity appMainActivity) {
        if (l(appMainActivity)) {
            this.f42917a = appMainActivity;
        }
        v();
    }

    public /* synthetic */ void A(View view) {
        P(this.f42917a, true);
    }

    public /* synthetic */ void B(View view) {
        P(this.f42917a, true);
    }

    public /* synthetic */ void C() {
        try {
            jh.b bVar = this.f42918b;
            if (bVar != null) {
                bVar.e().C1(this.f42918b.c().size());
            }
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ boolean D(View view, sg.c cVar, s4.r rVar, int i10) {
        String str;
        try {
            int f10 = rVar.f();
            if (f10 != 25) {
                if (f10 != 27) {
                    if (f10 != 28) {
                        str = "https://www.youtube.com/watch?v=fUZriyxcnXg";
                    } else {
                        str = "https://twitter.com/Lufick3";
                    }
                } else {
                    com.cv.docscanner.views.guide.l.p(this.f42917a);
                    str = null;
                }
            } else {
                str = "https://www.instagram.com/doc_scanner/";
            }
            if (str != null) {
                this.f42917a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return false;
            }
            return false;
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    public /* synthetic */ void E(View view) {
        this.f42917a.startActivity(new Intent(this.f42917a, InAppActivity.class));
    }

    public /* synthetic */ void F(View view) {
        this.f42917a.startActivity(new Intent(this.f42917a, InAppActivity.class));
    }

    public static void G(Activity activity) {
        com.cv.lufick.common.model.a aVar = new com.cv.lufick.common.model.a();
        aVar.g(PDFOperation.PDF_TOOLKIT);
        Intent intent = new Intent(activity, AdvancePDFActivity.class);
        intent.putExtra("PDF_TOOL_LIST_DATA", aVar);
        activity.startActivity(intent);
    }

    public static void H(Activity activity) {
        Intent intent = new Intent(activity, com.cv.lufick.common.helper.c.f13339p);
        intent.putExtra("CAPTURE_TYPE_ENUM_VALUE", CaptureTypeMenuEnum.QR.name());
        activity.startActivity(intent);
    }

    private View K() {
        if (this.f42918b != null) {
            return null;
        }
        try {
            View inflate = this.f42917a.getLayoutInflater().inflate(R.layout.drawer_footer, (ViewGroup) null);
            RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.icon_recycler_view);
            tg.a aVar = new tg.a();
            sg.b l02 = sg.b.l0(aVar);
            l02.z0(true);
            recyclerView.setLayoutManager(new GridLayoutManager(this.f42917a, t().size()));
            recyclerView.setAdapter(l02);
            aVar.r(t());
            l02.q0(new z6(this));
            return inflate;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    private void N(jh.c cVar) {
        jh.b bVar;
        if (cVar != null && (bVar = this.f42918b) != null) {
            bVar.d().q(1);
            cVar.r(new a());
        }
    }

    public static void P(Activity activity, boolean z10) {
        Intent intent = new Intent(activity, CloudSyncSetting.class);
        if (z10) {
            intent.putExtra("START_SIGN_IN", true);
        }
        activity.startActivity(intent);
    }

    private View m(com.cv.lufick.common.model.i iVar) {
        View inflate = this.f42917a.getLayoutInflater().inflate(R.layout.primum_header_layout, (ViewGroup) null);
        inflate.findViewById(R.id.profile_icon_card).setOnClickListener(new t6(this));
        inflate.findViewById(R.id.profile_text_container).setOnClickListener(new u6(this));
        ImageView imageView = (ImageView) inflate.findViewById(R.id.user_profile_img);
        ((TextView) inflate.findViewById(R.id.total_space_consumed_txt)).setText(com.cv.lufick.common.helper.q3.e(R.string.cloud_space) + " : " + com.cv.lufick.cloudsystem.sync.r0.v());
        ((TextView) inflate.findViewById(R.id.last_sync_time)).setVisibility(8);
        ((TextView) inflate.findViewById(R.id.user_name_txt)).setText(iVar.i());
        ((TextView) inflate.findViewById(R.id.email_txt)).setText(iVar.a());
        ((TextView) inflate.findViewById(R.id.cloud_txt)).setText(iVar.getName());
        if (!TextUtils.isEmpty(iVar.f())) {
            com.bumptech.glide.b.u(imageView.getContext()).u(iVar.f()).d0(R.drawable.user_profile_portrait).m(R.drawable.user_profile_portrait).m0(com.cv.lufick.common.helper.w4.u0(iVar.f())).I0(imageView);
        } else {
            imageView.setImageResource(R.drawable.user_profile_portrait);
        }
        return inflate;
    }

    private com.cv.lufick.common.model.i n() {
        try {
            return CloudSyncWorker.a();
        } catch (Exception unused) {
            return null;
        }
    }

    private ArrayList<mh.a> o() {
        ArrayList<mh.a> arrayList = new ArrayList<>();
        arrayList.add(p().g(false));
        arrayList.add(new lh.f());
        arrayList.add(u().g(false));
        arrayList.add(new lh.f());
        arrayList.add(r().g(false));
        arrayList.add(new lh.f());
        arrayList.add(q().g(false));
        if (com.cv.lufick.common.helper.c.d().f().d("SHOW_INTERNAL_SETTINGS_IN_DRAWER_MENU", false)) {
            arrayList.add((mh.a) ((lh.h) ((lh.h) new lh.h().D(R.string.internal_settings)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon3.cmd_power, R.color.purple, R.color.white))).withIdentifier(34L));
        }
        return arrayList;
    }

    private View s() {
        View inflate = this.f42917a.getLayoutInflater().inflate(R.layout.sign_in_header_layout, (ViewGroup) null);
        inflate.findViewById(R.id.profile_icon_card).setOnClickListener(new v6(this));
        inflate.findViewById(R.id.profile_text_container).setOnClickListener(new w6(this));
        return inflate;
    }

    private ArrayList<s4.r> t() {
        ArrayList<s4.r> arrayList = new ArrayList<>();
        arrayList.add(new s4.r(com.cv.lufick.common.helper.k2.n(CommunityMaterial.Icon2.cmd_facebook).k(com.cv.lufick.common.helper.q3.b(R.color.white)).e(R.color.facebook_deep).L(44).F(22).f(com.cv.lufick.common.helper.q3.b(R.color.facebook)).D(8)).h(27));
        arrayList.add(new s4.r(com.cv.lufick.common.helper.k2.n(CommunityMaterial.Icon2.cmd_instagram).k(com.cv.lufick.common.helper.q3.b(R.color.white)).e(R.color.instagram).F(22).L(44).f(com.cv.lufick.common.helper.q3.b(R.color.instagram)).D(8)).h(25));
        arrayList.add(new s4.r(com.cv.lufick.common.helper.k2.n(CommunityMaterial.Icon3.cmd_youtube).k(com.cv.lufick.common.helper.q3.b(R.color.white)).e(R.color.about_youtube_color).L(44).F(22).f(com.cv.lufick.common.helper.q3.b(R.color.about_youtube_color)).D(8)).h(26));
        arrayList.add(new s4.r(com.cv.lufick.common.helper.k2.n(CommunityMaterial.Icon3.cmd_twitter).k(com.cv.lufick.common.helper.q3.b(R.color.white)).e(R.color.crop_line_color).L(44).F(22).f(com.cv.lufick.common.helper.q3.b(R.color.crop_line_color)).D(8)).h(28));
        return arrayList;
    }

    private void v() {
        if (f42916c) {
            return;
        }
        f42916c = true;
        try {
            FirebaseCrashlytics.getInstance().setCustomKey("PAID_USER", com.cv.lufick.common.helper.w4.W0(this.f42917a));
            FirebaseCrashlytics.getInstance().setCustomKey("LOCALE", Locale.getDefault().getLanguage());
            M();
            String j10 = com.cv.lufick.common.helper.w4.H0(this.f42917a).j("SELECTED_LANGUAGE_KEY", null);
            if (TextUtils.isEmpty(j10)) {
                FirebaseCrashlytics.getInstance().setCustomKey("CHANGED_LOCALE", j10);
            }
            long h10 = com.cv.lufick.common.helper.w4.H0(this.f42917a).h("FREQUENCY_COUNT", 0L) + 1;
            com.cv.lufick.common.helper.w4.H0(this.f42917a).n("FREQUENCY_COUNT", h10);
            FirebaseCrashlytics.getInstance().setCustomKey("FREQUENCY_COUNT", h10);
            String f10 = vf.c.f();
            if (!TextUtils.isEmpty(f10)) {
                FirebaseCrashlytics.getInstance().setUserId(f10);
            }
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ boolean w(View view, int i10, mh.a aVar) {
        int i11;
        int identifier = (int) aVar.getIdentifier();
        if (identifier != 1) {
            if (identifier != 2) {
                if (identifier != 4) {
                    if (identifier != 5) {
                        if (identifier != 29) {
                            if (identifier != 30) {
                                if (identifier != 34) {
                                    if (identifier != 37) {
                                        switch (identifier) {
                                            case 7:
                                            case 19:
                                                this.f42917a.startActivity(new Intent(this.f42917a, InAppActivity.class));
                                                break;
                                            case 8:
                                                this.f42917a.startActivity(new Intent(this.f42917a, QRMainActivity.class));
                                                break;
                                            case 9:
                                                com.cv.lufick.common.helper.w4.y1(this.f42917a);
                                                break;
                                            case 10:
                                                new i5.c().d(this.f42917a);
                                                break;
                                            case 11:
                                                this.f42917a.startActivity(new Intent(this.f42917a, About.class));
                                                break;
                                            case 12:
                                                this.f42917a.startActivity(new Intent(this.f42917a, CloudSyncSetting.class));
                                                break;
                                            case 13:
                                                this.f42917a.startActivity(new Intent(this.f42917a, TrashActivity.class));
                                                break;
                                            case 14:
                                                Help.P(this.f42917a);
                                                break;
                                            case 15:
                                                this.f42917a.startActivity(new Intent(this.f42917a, OurOtherApp.class));
                                                break;
                                            case 16:
                                                boolean d10 = com.cv.lufick.common.helper.c.d().f().d("tag_item_key", true);
                                                boolean d11 = com.cv.lufick.common.helper.c.d().f().d("favourite_item_key", true);
                                                if (d10 && d11) {
                                                    com.cv.lufick.common.model.f fVar = s6.a.f52285a;
                                                    com.cv.lufick.common.model.f fVar2 = com.cv.lufick.common.model.f.f13848e;
                                                    if (fVar != fVar2) {
                                                        this.f42917a.f11095v.e(fVar2);
                                                        to.c.d().p(new com.cv.lufick.common.misc.r0().a());
                                                        break;
                                                    }
                                                } else {
                                                    this.f42917a.startActivity(new Intent(this.f42917a, SettingsNativeActivity.class));
                                                    AppMainActivity appMainActivity = this.f42917a;
                                                    if (!d10) {
                                                        i11 = R.string.enable_tags;
                                                    } else {
                                                        i11 = R.string.enable_favrouite;
                                                    }
                                                    Toast.makeText(appMainActivity, i11, 0).show();
                                                    break;
                                                }
                                                break;
                                            case 17:
                                                Intent intent = new Intent(this.f42917a, InAppActivity.class);
                                                intent.putExtra("CURRENT_PAGE_POS", 1);
                                                this.f42917a.startActivity(intent);
                                                break;
                                            case 18:
                                                this.f42917a.startActivity(new Intent(this.f42917a, DonateActivity.class));
                                                break;
                                            case 20:
                                                this.f42917a.startActivity(new Intent(this.f42917a, TagActivity.class));
                                                break;
                                            default:
                                                switch (identifier) {
                                                    case 22:
                                                        J(aVar);
                                                        break;
                                                    case 23:
                                                        G(this.f42917a);
                                                        break;
                                                    case 24:
                                                        Help.O(this.f42917a);
                                                        break;
                                                }
                                        }
                                    } else {
                                        this.f42917a.startActivity(new Intent(this.f42917a, HelpAndFaqActivity.class));
                                    }
                                } else {
                                    this.f42917a.startActivity(new Intent(this.f42917a, InternalSettingsActivity.class));
                                }
                            } else {
                                this.f42917a.startActivity(new Intent(this.f42917a, WEditorActivity.class));
                            }
                        } else {
                            this.f42917a.startActivity(new Intent(this.f42917a, SignatureActivity.class));
                        }
                    } else {
                        this.f42917a.startActivity(new Intent(this.f42917a, SettingsNativeActivity.class));
                    }
                } else {
                    H(this.f42917a);
                }
            } else {
                new i5.c().e(this.f42917a);
            }
        } else {
            d5.d.A(this.f42917a);
        }
        return false;
    }

    public /* synthetic */ boolean x(View view) {
        this.f42917a.q0();
        return true;
    }

    public /* synthetic */ void y(View view) {
        P(this.f42917a, false);
    }

    public /* synthetic */ void z(View view) {
        P(this.f42917a, false);
    }

    public void I() {
        this.f42918b.k(o());
    }

    public void J(mh.a aVar) {
        try {
            if ((aVar instanceof lh.g) && aVar.isExpanded()) {
                new Handler().postDelayed(new a7(this), 50L);
            }
        } catch (Exception unused) {
        }
    }

    public void L(View view) {
        boolean V0 = com.cv.lufick.common.helper.w4.V0();
        View findViewById = view.findViewById(R.id.upgrade_to_layout);
        View findViewById2 = view.findViewById(R.id.upgraded_layout);
        if (findViewById != null && findViewById2 != null) {
            findViewById.setOnClickListener(new r6(this));
            findViewById2.setOnClickListener(new s6(this));
            if (V0) {
                findViewById2.setVisibility(0);
                findViewById.setVisibility(8);
                return;
            }
            findViewById2.setVisibility(8);
            findViewById.setVisibility(0);
        }
    }

    public void M() {
        try {
            FirebaseCrashlytics.getInstance().setCustomKey("RAM", com.cv.lufick.common.misc.i.h());
        } catch (Throwable unused) {
        }
    }

    public void O() {
        View s10;
        if (this.f42918b == null) {
            return;
        }
        try {
            z5.i.c();
            com.cv.lufick.common.model.i n10 = n();
            if (n10 != null) {
                s10 = m(n10);
            } else {
                s10 = s();
            }
            L(s10);
            this.f42918b.j(s10, true, false, kh.c.e(Sdk$SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void k(Bundle bundle, Toolbar toolbar) {
        if (this.f42918b != null) {
            return;
        }
        jh.c q10 = new jh.c().m(this.f42917a).u(false).t(bundle).n(o()).p(K()).q(new x6(this));
        q10.s(new y6(this));
        this.f42918b = q10.a();
        O();
        N(q10);
    }

    public boolean l(AppMainActivity appMainActivity) {
        if (!com.cv.lufick.common.helper.w4.s(q6.f.c(), com.cv.lufick.common.helper.c.d().getPackageName())) {
            appMainActivity.f11085l = null;
            return false;
        }
        return true;
    }

    public lh.g p() {
        return new lh.g().D(R.string.general).withIdentifier(38L).i((mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.favourite)).withIdentifier(16L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon2.cmd_heart_outline, R.color.teal_500, R.color.white))).g(false)).C(2), (mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.manage_tags)).withIdentifier(20L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon3.cmd_tag_outline, R.color.blue_500, R.color.white))).g(false)).C(2), (mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.trash)).withIdentifier(13L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon3.cmd_trash_can_outline, R.color.blue_grey_500, R.color.white))).g(false)).C(2), (mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.settings)).withIdentifier(5L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon.cmd_cog_outline, R.color.green_500, R.color.white))).g(false)).C(2));
    }

    public lh.g q() {
        return new lh.g().D(R.string.more).withIdentifier(22L).i((mh.a) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.connect_with_us)).withIdentifier(11L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon.cmd_account_group_outline, R.color.deep_purple_500, R.color.white))).C(2), (mh.a) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.rate_us)).withIdentifier(2L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon2.cmd_google_play, R.color.orange_500, R.color.white))).C(2), (mh.a) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.share_with_friends)).withIdentifier(9L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon3.cmd_share_variant_outline, R.color.teal_500, R.color.white))).C(2), (mh.a) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.privacy_policy)).withIdentifier(14L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon3.cmd_security, R.color.light_blue_500, R.color.white))).C(2));
    }

    public lh.g r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.help_and_fag)).withIdentifier(37L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon2.cmd_help, R.color.light_green_500, R.color.white))).g(false)).C(2));
        if (com.cv.lufick.common.helper.w4.V0()) {
            arrayList.add((mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.support_development)).withIdentifier(18L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon.cmd_cash_usd, R.color.deep_orange_500, R.color.white))).g(false)).C(2));
        }
        arrayList.add((mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.ios_app)).withIdentifier(24L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon.cmd_apple, R.color.blue_grey_500, R.color.white))).g(false)).C(2));
        arrayList.add((mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.discover_other_apps)).withIdentifier(15L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon3.cmd_view_grid_plus_outline, R.color.brown_500, R.color.white))).g(false)).C(2));
        arrayList.add((mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.contact_us)).H(R.string.report_bug)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon.cmd_email_outline, R.color.indigo_A700, R.color.white))).withIdentifier(1L)).g(false)).C(2));
        return new lh.g().D(R.string.other).withIdentifier(40L).h(arrayList);
    }

    public lh.g u() {
        return new lh.g().D(R.string.tools).withIdentifier(39L).i((mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.pdf_tools)).withIdentifier(23L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon3.cmd_tools, R.color.red_500, R.color.white))).g(false)).C(2), (mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.edit_create_pdf)).withIdentifier(30L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon3.cmd_pdf_box, R.color.pink_500, R.color.white))).g(false)).C(2), (mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.signature)).withIdentifier(29L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon3.cmd_signature_freehand, R.color.orange, R.color.white))).g(false)).C(2), (mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.qr_reader)).withIdentifier(4L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon3.cmd_qrcode_scan, R.color.purple_500, R.color.white))).g(false)).C(2), (mh.a) ((lh.h) ((lh.h) ((lh.h) ((lh.h) new lh.h().D(R.string.qr_generate)).withIdentifier(8L)).B(com.cv.lufick.common.helper.k2.f(CommunityMaterial.Icon3.cmd_qrcode_plus, R.color.pink_500, R.color.white))).g(false)).C(2));
    }

    public b7() {
    }

    /* compiled from: MaterialDrawer.java */
    /* loaded from: classes2.dex */
    public class a implements b.InterfaceC0599b {
        a() {
            b7.this = r1;
        }

        @Override // jh.b.InterfaceC0599b
        public void a(View view) {
            b7.this.f42918b.d().r(1, true);
        }

        @Override // jh.b.InterfaceC0599b
        public void b(View view) {
        }

        @Override // jh.b.InterfaceC0599b
        public void c(View view, float f10) {
        }
    }
}
