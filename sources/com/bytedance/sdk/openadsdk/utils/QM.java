package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.Pair;
import com.ironsource.cc;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class QM {
    private static final Map<String, Pair<? extends Drawable, Integer>> Ry = new HashMap();
    private static Integer tU = null;

    public static Drawable Ry(Context context, String str) {
        return Ry(context, str, true);
    }

    public static Drawable Ry(Context context, String str, boolean z10) {
        Pair<? extends Drawable, Integer> pair;
        tU = Integer.valueOf(com.bytedance.sdk.openadsdk.core.FtF.LbE().il());
        "drawable name is: ".concat(String.valueOf(str));
        Map<String, Pair<? extends Drawable, Integer>> map = Ry;
        map.size();
        if (map.containsKey(str) && (pair = map.get(str)) != null) {
            Drawable drawable = (Drawable) pair.first;
            map.put(str, new Pair<>(drawable, Integer.valueOf(((Integer) pair.second).intValue() + 1)));
            return drawable;
        }
        Ry();
        return Ry(str, context, z10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static Drawable Ry(String str, Context context, boolean z10) {
        char c10;
        RotateDrawable rotateDrawable;
        Drawable drawable;
        str.hashCode();
        switch (str.hashCode()) {
            case -2137782317:
                if (str.equals("tt_leftbackicon_selector_for_dark")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case -2023672829:
                if (str.equals("tt_dislike_dialog_bg")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case -2010340681:
                if (str.equals("tt_leftbackbutton_titlebar_photo_preview")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case -1888785259:
                if (str.equals("tt_seek_progress")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case -1883903877:
                if (str.equals("tt_dislike_middle_seletor")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case -1881901373:
                if (str.equals("tt_ad_cover_btn_begin_bg")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case -1818605128:
                if (str.equals("tt_leftbackicon_selector")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            case -1724866088:
                if (str.equals("tt_seek_thumb_normal")) {
                    c10 = 7;
                    break;
                }
                c10 = 65535;
                break;
            case -1698792361:
                if (str.equals("tt_stop_movebar_textpage")) {
                    c10 = '\b';
                    break;
                }
                c10 = 65535;
                break;
            case -1500492368:
                if (str.equals("tt_backup_btn_1")) {
                    c10 = '\t';
                    break;
                }
                c10 = 65535;
                break;
            case -1308443384:
                if (str.equals("tt_ad_report_info_bg")) {
                    c10 = '\n';
                    break;
                }
                c10 = 65535;
                break;
            case -1222892514:
                if (str.equals("tt_playable_btn_bk")) {
                    c10 = 11;
                    break;
                }
                c10 = 65535;
                break;
            case -1163545839:
                if (str.equals("tt_dislike_bottom_seletor")) {
                    c10 = '\f';
                    break;
                }
                c10 = 65535;
                break;
            case -1150582740:
                if (str.equals("tt_seek_thumb_fullscreen")) {
                    c10 = '\r';
                    break;
                }
                c10 = 65535;
                break;
            case -1147412691:
                if (str.equals("tt_custom_dialog_bg")) {
                    c10 = 14;
                    break;
                }
                c10 = 65535;
                break;
            case -1107858393:
                if (str.equals("tt_ad_loading_three_mid")) {
                    c10 = 15;
                    break;
                }
                c10 = 65535;
                break;
            case -876774215:
                if (str.equals("tt_close_move_detail")) {
                    c10 = 16;
                    break;
                }
                c10 = 65535;
                break;
            case -875200849:
                if (str.equals("tt_mute_btn_bg")) {
                    c10 = 17;
                    break;
                }
                c10 = 65535;
                break;
            case -847552402:
                if (str.equals("tt_seek_thumb")) {
                    c10 = 18;
                    break;
                }
                c10 = 65535;
                break;
            case -561153052:
                if (str.equals("tt_reward_countdown_bg")) {
                    c10 = 19;
                    break;
                }
                c10 = 65535;
                break;
            case -508263579:
                if (str.equals("tt_play_movebar_textpage")) {
                    c10 = 20;
                    break;
                }
                c10 = 65535;
                break;
            case -473198695:
                if (str.equals("tt_refreshing_video_textpage")) {
                    c10 = 21;
                    break;
                }
                c10 = 65535;
                break;
            case -404284879:
                if (str.equals("tt_playable_progress_style")) {
                    c10 = 22;
                    break;
                }
                c10 = 65535;
                break;
            case -292612462:
                if (str.equals("tt_seek_thumb_fullscreen_selector")) {
                    c10 = 23;
                    break;
                }
                c10 = 65535;
                break;
            case -226695937:
                if (str.equals("tt_ad_landing_loading_three_mid")) {
                    c10 = 24;
                    break;
                }
                c10 = 65535;
                break;
            case -154809169:
                if (str.equals("tt_pangle_ad_mute_btn_bg")) {
                    c10 = 25;
                    break;
                }
                c10 = 65535;
                break;
            case -97103333:
                if (str.equals("tt_video_black_desc_gradient")) {
                    c10 = 26;
                    break;
                }
                c10 = 65535;
                break;
            case 16094728:
                if (str.equals("tt_ad_loading_three_left")) {
                    c10 = 27;
                    break;
                }
                c10 = 65535;
                break;
            case 27541452:
                if (str.equals("tt_mute_wrapper")) {
                    c10 = 28;
                    break;
                }
                c10 = 65535;
                break;
            case 57270120:
                if (str.equals("tt_dislike_top_bg")) {
                    c10 = 29;
                    break;
                }
                c10 = 65535;
                break;
            case 106179457:
                if (str.equals("tt_comment_tv")) {
                    c10 = 30;
                    break;
                }
                c10 = 65535;
                break;
            case 242455215:
                if (str.equals("tt_reward_full_new_bar_bg")) {
                    c10 = 31;
                    break;
                }
                c10 = 65535;
                break;
            case 247520514:
                if (str.equals("tt_reward_full_video_backup_btn_bg")) {
                    c10 = ' ';
                    break;
                }
                c10 = 65535;
                break;
            case 310787585:
                if (str.equals("tt_full_reward_loading_progress_style")) {
                    c10 = '!';
                    break;
                }
                c10 = 65535;
                break;
            case 314734139:
                if (str.equals("tt_detail_video_btn_bg")) {
                    c10 = '\"';
                    break;
                }
                c10 = 65535;
                break;
            case 410262782:
                if (str.equals("tt_pangle_banner_btn_bg")) {
                    c10 = '#';
                    break;
                }
                c10 = 65535;
                break;
            case 484030064:
                if (str.equals("tt_seek_thumb_fullscreen_press")) {
                    c10 = '$';
                    break;
                }
                c10 = 65535;
                break;
            case 494589792:
                if (str.equals("tt_browser_download_selector")) {
                    c10 = '%';
                    break;
                }
                c10 = 65535;
                break;
            case 504597563:
                if (str.equals("tt_ad_loading_three_right")) {
                    c10 = '&';
                    break;
                }
                c10 = 65535;
                break;
            case 507305701:
                if (str.equals("tt_pangle_btn_bg")) {
                    c10 = '\'';
                    break;
                }
                c10 = 65535;
                break;
            case 708409173:
                if (str.equals("tt_privacy_progress_style")) {
                    c10 = '(';
                    break;
                }
                c10 = 65535;
                break;
            case 991946046:
                if (str.equals("tt_privacy_btn_bg")) {
                    c10 = ')';
                    break;
                }
                c10 = 65535;
                break;
            case 1054661938:
                if (str.equals("tt_seek_thumb_press")) {
                    c10 = '*';
                    break;
                }
                c10 = 65535;
                break;
            case 1094767909:
                if (str.equals("tt_unmute_wrapper")) {
                    c10 = '+';
                    break;
                }
                c10 = 65535;
                break;
            case 1115144587:
                if (str.equals("tt_titlebar_close_seletor_for_dark")) {
                    c10 = ',';
                    break;
                }
                c10 = 65535;
                break;
            case 1193160467:
                if (str.equals("tt_ad_landing_loading_three_right")) {
                    c10 = '-';
                    break;
                }
                c10 = 65535;
                break;
            case 1234814491:
                if (str.equals("tt_landingpage_loading_text_rect")) {
                    c10 = '.';
                    break;
                }
                c10 = 65535;
                break;
            case 1241312517:
                if (str.equals("tt_shadow_btn_back_withoutnight")) {
                    c10 = '/';
                    break;
                }
                c10 = 65535;
                break;
            case 1360033453:
                if (str.equals("tt_circle_solid_mian")) {
                    c10 = '0';
                    break;
                }
                c10 = 65535;
                break;
            case 1391934389:
                if (str.equals("tt_browser_progress_style")) {
                    c10 = '1';
                    break;
                }
                c10 = 65535;
                break;
            case 1459143575:
                if (str.equals("tt_download_corner_bg")) {
                    c10 = '2';
                    break;
                }
                c10 = 65535;
                break;
            case 1473061455:
                if (str.equals("tt_ad_report_info_button_bg")) {
                    c10 = '3';
                    break;
                }
                c10 = 65535;
                break;
            case 1562327088:
                if (str.equals("tt_ad_landing_loading_three_left")) {
                    c10 = '4';
                    break;
                }
                c10 = 65535;
                break;
            case 1635801742:
                if (str.equals("tt_pangle_ad_close_btn_bg")) {
                    c10 = '5';
                    break;
                }
                c10 = 65535;
                break;
            case 1733712735:
                if (str.equals("tt_lefterbackicon_titlebar_press_wrapper")) {
                    c10 = '6';
                    break;
                }
                c10 = 65535;
                break;
            case 1859118378:
                if (str.equals("tt_reward_video_download_btn_bg")) {
                    c10 = '7';
                    break;
                }
                c10 = 65535;
                break;
            case 1908435428:
                if (str.equals("tt_ad_loading_rect")) {
                    c10 = '8';
                    break;
                }
                c10 = 65535;
                break;
            case 1967077738:
                if (str.equals("tt_shadow_btn_back")) {
                    c10 = '9';
                    break;
                }
                c10 = 65535;
                break;
            case 1986221289:
                if (str.equals("tt_dislike_top_seletor")) {
                    c10 = ':';
                    break;
                }
                c10 = 65535;
                break;
            case 1987199879:
                if (str.equals("tt_video_loading_progress_bar")) {
                    c10 = ';';
                    break;
                }
                c10 = 65535;
                break;
            case 1995246663:
                if (str.equals("tt_ad_skip_btn_bg2")) {
                    c10 = '<';
                    break;
                }
                c10 = 65535;
                break;
            case 2051103617:
                if (str.equals("tt_privacy_webview_bg")) {
                    c10 = cc.T;
                    break;
                }
                c10 = 65535;
                break;
            case 2091139328:
                if (str.equals("tt_titlebar_close_seletor")) {
                    c10 = '>';
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        switch (c10) {
            case 0:
                drawable = Ry(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_lefterbackicon_titlebar_press_for_dark"), com.bytedance.sdk.component.utils.vv.zJ(context, "tt_lefterbackicon_titlebar_for_dark"));
                break;
            case 1:
                drawable = Ry(0, -1, new int[]{uV.zJ(context, 8.0f)}, null, null, null);
                break;
            case 2:
                drawable = Ry(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_white_lefterbackicon_titlebar_press"), com.bytedance.sdk.component.utils.vv.zJ(context, "tt_white_lefterbackicon_titlebar"));
                break;
            case 3:
                rotateDrawable = new LayerDrawable(new Drawable[]{Ry(0, Integer.valueOf(Color.parseColor("#A5FFFFFF")), new int[]{uV.zJ(context, 1.5f)}, new int[]{-1, uV.zJ(context, 1.0f)}, null, null), new ClipDrawable(Ry(0, -1, new int[]{uV.zJ(context, 1.5f)}, new int[]{-1, uV.zJ(context, 1.0f)}, null, null), 8388611, 1), new ClipDrawable(Ry(0, Integer.valueOf(Color.parseColor("#fff85959")), new int[]{uV.zJ(context, 1.5f)}, new int[]{-1, uV.zJ(context, 1.0f)}, null, null), 8388611, 1)});
                drawable = rotateDrawable;
                break;
            case 4:
                drawable = Ry(Ry(0, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_fde6e6e6")), null, null, null, null), Ry(0, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_fdffffff")), null, null, null, null));
                break;
            case 5:
                drawable = Ry(Ry(0, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_2a90d7")), new int[]{uV.zJ(context, 6.0f)}, null, Integer.valueOf(uV.zJ(context, 1.0f)), Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "@color/tt_7f2a90d7"))), Ry(0, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_2a90d7")), new int[]{uV.zJ(context, 6.0f)}, null, Integer.valueOf(uV.zJ(context, 1.0f)), Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "@color/tt_2a90d7"))));
                break;
            case 6:
                drawable = com.bytedance.sdk.component.utils.vv.zJ(context, "tt_lefterbackicon_titlebar");
                break;
            case 7:
                drawable = Ry(1, -1, null, new int[]{uV.zJ(context, 15.0f), uV.zJ(context, 15.0f)}, Integer.valueOf(uV.zJ(context, 1.0f)), 0);
                break;
            case '\b':
                drawable = Ry(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_new_pause_video_press"), com.bytedance.sdk.component.utils.vv.zJ(context, "tt_new_pause_video"));
                break;
            case '\t':
                drawable = Ry(Ry(0, Integer.valueOf(Color.parseColor("#33f32830")), new int[]{uV.zJ(context, 4.0f)}, null, null, null), Ry(0, Integer.valueOf(Color.parseColor("#f32830")), new int[]{uV.zJ(context, 4.0f)}, null, null, null));
                break;
            case '\n':
                drawable = Ry(0, -1, new int[]{uV.zJ(context, 12.0f), uV.zJ(context, 12.0f), 0, 0}, null, null, null);
                break;
            case 11:
                drawable = Ry(0, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_00000000")), new int[]{uV.zJ(context, 30.0f)}, null, Integer.valueOf(uV.zJ(context, 1.0f)), -1);
                break;
            case '\f':
                drawable = Ry(Ry(0, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_fde6e6e6")), new int[]{0, 0, uV.zJ(context, 5.0f), uV.zJ(context, 5.0f)}, null, null, null), Ry(0, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_fdffffff")), new int[]{0, 0, uV.zJ(context, 5.0f), uV.zJ(context, 5.0f)}, null, null, null));
                break;
            case '\r':
                drawable = Ry(1, -1, null, new int[]{uV.zJ(context, 18.0f), uV.zJ(context, 18.0f)}, null, null);
                break;
            case 14:
                drawable = Ry(0, -1, new int[]{uV.zJ(context, 6.0f)}, null, Integer.valueOf(uV.zJ(context, 0.8f)), -1);
                break;
            case 15:
                drawable = Ry(0, null, null, null, Integer.valueOf(uV.zJ(context, 1.5f)), -1);
                break;
            case 16:
                drawable = Ry(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_close_move_details_pressed"), com.bytedance.sdk.component.utils.vv.zJ(context, "tt_close_move_details_normal"));
                break;
            case 17:
                drawable = Ry(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{uV.zJ(context, 28.0f), uV.zJ(context, 28.0f)}, null, null);
                break;
            case 18:
                drawable = Ry(Ry(1, -1, null, new int[]{uV.zJ(context, 22.0f), uV.zJ(context, 22.0f)}, Integer.valueOf(uV.zJ(context, 1.0f)), 0), Ry(1, -1, null, new int[]{uV.zJ(context, 15.0f), uV.zJ(context, 15.0f)}, Integer.valueOf(uV.zJ(context, 1.0f)), 0));
                break;
            case 19:
                drawable = Ry(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{uV.zJ(context, 28.0f), uV.zJ(context, 28.0f)}, null, null);
                break;
            case 20:
                drawable = Ry(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_new_play_video"), com.bytedance.sdk.component.utils.vv.zJ(context, "tt_new_play_video"));
                break;
            case 21:
                drawable = Ry(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_refreshing_video_textpage_pressed"), com.bytedance.sdk.component.utils.vv.zJ(context, "tt_refreshing_video_textpage_normal"));
                break;
            case 22:
                rotateDrawable = new LayerDrawable(new Drawable[]{Ry(0, Integer.valueOf(Color.parseColor("#4DFC625C")), new int[]{uV.zJ(context, 3.0f)}, null, null, null), new ClipDrawable(Ry(0, Integer.valueOf(Color.parseColor("#FC625C")), new int[]{uV.zJ(context, 3.0f)}, null, null, null), 8388611, 1)});
                drawable = rotateDrawable;
                break;
            case 23:
                drawable = Ry(Ry(1, -1, null, new int[]{uV.zJ(context, 18.0f), uV.zJ(context, 18.0f)}, Integer.valueOf(uV.zJ(context, 1.0f)), 0), Ry(1, -1, null, new int[]{uV.zJ(context, 18.0f), uV.zJ(context, 18.0f)}, Integer.valueOf(uV.zJ(context, 1.0f)), 0));
                break;
            case 24:
                drawable = Ry(0, null, null, null, Integer.valueOf(uV.zJ(context, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
                break;
            case 25:
                drawable = Ry(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{uV.zJ(context, 28.0f), uV.zJ(context, 28.0f)}, null, null);
                break;
            case 26:
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setGradientType(0);
                gradientDrawable.setColors(new int[]{com.bytedance.sdk.component.utils.vv.ISU(context, "tt_ff1a1a1a"), com.bytedance.sdk.component.utils.vv.ISU(context, "tt_00000000")});
                gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                rotateDrawable = gradientDrawable;
                drawable = rotateDrawable;
                break;
            case 27:
                drawable = Ry(0, null, new int[]{uV.zJ(context, 6.0f), 0, 0, uV.zJ(context, 6.0f)}, null, Integer.valueOf(uV.zJ(context, 1.5f)), -1);
                break;
            case 28:
                Drawable zJ = com.bytedance.sdk.component.utils.vv.zJ(context, "tt_mute");
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[0], zJ);
                stateListDrawable.setAutoMirrored(true);
                rotateDrawable = stateListDrawable;
                drawable = rotateDrawable;
                break;
            case 29:
                drawable = Ry(0, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_fdffffff")), new int[]{uV.zJ(context, 5.0f), uV.zJ(context, 5.0f), 0, 0}, null, null, null);
                break;
            case 30:
                drawable = Ry(0, -1, new int[]{uV.zJ(context, 4.0f)}, null, Integer.valueOf(uV.zJ(context, 1.0f)), Integer.valueOf(Color.parseColor("#0F161823")));
                break;
            case 31:
                drawable = Ry(0, Integer.valueOf(Color.parseColor("#ccffffff")), new int[]{uV.zJ(context, 18.0f)}, null, null, null);
                break;
            case ' ':
                drawable = Ry(0, Integer.valueOf(Color.parseColor("#ff0088ff")), new int[]{uV.zJ(context, 6.0f)}, null, null, null);
                break;
            case '!':
                GradientDrawable Ry2 = Ry(0, Integer.valueOf(Color.parseColor("#EAEAEA")), new int[]{uV.zJ(context, 50.0f)}, null, null, null);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(uV.zJ(context, 15.0f));
                gradientDrawable2.setColors(new int[]{Color.parseColor("#1A73E8"), Color.parseColor("#569FFF")});
                gradientDrawable2.setGradientType(0);
                gradientDrawable2.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                drawable = new LayerDrawable(new Drawable[]{Ry2, new ScaleDrawable(gradientDrawable2, 8388611, 1.0f, -1.0f)});
                break;
            case '\"':
                drawable = Ry(0, Integer.valueOf(Color.parseColor("#26000000")), new int[]{uV.zJ(context, 4.0f)}, null, null, null);
                break;
            case '#':
                drawable = Ry(0, Integer.valueOf(Color.parseColor("#ff2f87f8")), new int[]{uV.zJ(context, 2.0f)}, new int[]{uV.zJ(context, 98.0f), uV.zJ(context, 25.0f)}, null, null);
                break;
            case '$':
                drawable = Ry(1, -1, null, new int[]{uV.zJ(context, 18.0f), uV.zJ(context, 18.0f)}, Integer.valueOf(uV.zJ(context, 1.0f)), 0);
                break;
            case '%':
                drawable = Ry(Ry(0, Integer.valueOf(Color.parseColor("#2582c3")), null, null, null, null), Ry(0, Integer.valueOf(Color.parseColor("#2a90d7")), null, null, null, null));
                break;
            case '&':
                drawable = Ry(0, null, new int[]{0, uV.zJ(context, 6.0f), uV.zJ(context, 6.0f), 0}, null, Integer.valueOf(uV.zJ(context, 1.5f)), -1);
                break;
            case '\'':
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setShape(0);
                gradientDrawable3.setSize(uV.zJ(context, 280.0f), uV.zJ(context, 38.0f));
                gradientDrawable3.setCornerRadius(uV.zJ(context, 19.0f));
                gradientDrawable3.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                gradientDrawable3.setColors(new int[]{Color.parseColor("#fff02d42"), Color.parseColor("#fffc4b3c")});
                gradientDrawable3.setGradientType(0);
                gradientDrawable3.setUseLevel(true);
                rotateDrawable = gradientDrawable3;
                drawable = rotateDrawable;
                break;
            case '(':
                drawable = new LayerDrawable(new Drawable[]{Ry(0, Integer.valueOf(Color.parseColor("#33007AFF")), null, null, null, null), new ClipDrawable(Ry(0, Integer.valueOf(Color.parseColor("#007AFF")), null, null, null, null), 8388611, 1)});
                break;
            case ')':
                GradientDrawable gradientDrawable4 = new GradientDrawable();
                gradientDrawable4.setShape(0);
                gradientDrawable4.setSize(uV.zJ(context, 258.0f), uV.zJ(context, 43.0f));
                gradientDrawable4.setCornerRadius(uV.zJ(context, 22.0f));
                gradientDrawable4.setColors(new int[]{Color.parseColor("#73CBFC"), Color.parseColor("#3F9CF7")});
                gradientDrawable4.setGradientType(0);
                rotateDrawable = gradientDrawable4;
                drawable = rotateDrawable;
                break;
            case '*':
                drawable = Ry(1, -1, null, new int[]{uV.zJ(context, 22.0f), uV.zJ(context, 22.0f)}, Integer.valueOf(uV.zJ(context, 1.0f)), 0);
                break;
            case '+':
                Drawable zJ2 = com.bytedance.sdk.component.utils.vv.zJ(context, "tt_unmute");
                StateListDrawable stateListDrawable2 = new StateListDrawable();
                stateListDrawable2.addState(new int[0], zJ2);
                stateListDrawable2.setAutoMirrored(true);
                rotateDrawable = stateListDrawable2;
                drawable = rotateDrawable;
                break;
            case ',':
                drawable = Ry(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_titlebar_close_press_for_dark"), com.bytedance.sdk.component.utils.vv.zJ(context, "tt_titlebar_close_for_dark"));
                break;
            case '-':
                drawable = Ry(0, null, new int[]{0, uV.zJ(context, 6.0f), uV.zJ(context, 6.0f), 0}, null, Integer.valueOf(uV.zJ(context, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
                break;
            case '.':
                drawable = Ry(0, Integer.valueOf(Color.parseColor("#141A73E8")), new int[]{uV.zJ(context, 5.0f)}, null, null, null);
                break;
            case '/':
                Drawable zJ3 = com.bytedance.sdk.component.utils.vv.zJ(context, "tt_shadow_lefterback_titlebar_press_withoutnight");
                StateListDrawable Ry3 = Ry(zJ3, com.bytedance.sdk.component.utils.vv.zJ(context, "tt_shadow_lefterback_titlebar_withoutnight"));
                Ry3.addState(new int[]{-16842910}, zJ3);
                drawable = Ry3;
                break;
            case '0':
                drawable = Ry(1, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_e0e0e0")), null, null, null, null);
                break;
            case '1':
                drawable = new LayerDrawable(new Drawable[]{Ry(0, -1, new int[]{0}, null, null, null), new ClipDrawable(Ry(0, Integer.valueOf(Color.parseColor("#1A73E8")), new int[]{0}, null, null, null), 3, 1)});
                break;
            case '2':
                drawable = Ry(0, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_4a90e2")), new int[]{uV.zJ(context, 4.0f)}, null, null, null);
                break;
            case '3':
                drawable = Ry(Ry(0, Integer.valueOf(Color.parseColor("#0D000000")), new int[]{uV.zJ(context, 2.0f)}, null, Integer.valueOf(uV.zJ(context, 1.0f)), Integer.valueOf(Color.parseColor("#1F000000"))), Ry(0, -1, new int[]{uV.zJ(context, 2.0f)}, null, Integer.valueOf(uV.zJ(context, 1.0f)), Integer.valueOf(Color.parseColor("#1618231F"))));
                break;
            case '4':
                drawable = Ry(0, null, new int[]{uV.zJ(context, 6.0f), 0, 0, uV.zJ(context, 6.0f)}, null, Integer.valueOf(uV.zJ(context, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
                break;
            case '5':
                drawable = Ry(1, Integer.valueOf(Color.parseColor("#30333333")), null, new int[]{uV.zJ(context, 28.0f), uV.zJ(context, 28.0f)}, null, null);
                break;
            case '6':
                Drawable zJ4 = com.bytedance.sdk.component.utils.vv.zJ(context, "tt_lefterbackicon_titlebar_press");
                StateListDrawable stateListDrawable3 = new StateListDrawable();
                stateListDrawable3.addState(new int[0], zJ4);
                stateListDrawable3.setAutoMirrored(true);
                rotateDrawable = stateListDrawable3;
                drawable = rotateDrawable;
                break;
            case '7':
                drawable = Ry(0, Integer.valueOf(Color.parseColor("#ff007aff")), new int[]{uV.zJ(context, 18.0f)}, null, null, null);
                break;
            case '8':
                drawable = Ry(0, Integer.valueOf(Color.parseColor("#33FFFFFF")), new int[]{uV.zJ(context, 15.0f)}, null, null, null);
                break;
            case '9':
                Drawable zJ5 = com.bytedance.sdk.component.utils.vv.zJ(context, "tt_shadow_lefterback_titlebar_press");
                StateListDrawable Ry4 = Ry(zJ5, com.bytedance.sdk.component.utils.vv.zJ(context, "tt_shadow_lefterback_titlebar"));
                Ry4.addState(new int[]{-16842910}, zJ5);
                drawable = Ry4;
                break;
            case ':':
                drawable = Ry(Ry(0, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_fde6e6e6")), new int[]{uV.zJ(context, 5.0f), uV.zJ(context, 5.0f), 0, 0}, null, null, null), Ry(0, Integer.valueOf(com.bytedance.sdk.component.utils.vv.ISU(context, "tt_fdffffff")), new int[]{uV.zJ(context, 5.0f), uV.zJ(context, 5.0f), 0, 0}, null, null, null));
                break;
            case ';':
                RotateDrawable rotateDrawable2 = new RotateDrawable();
                rotateDrawable2.setDrawable(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_normalscreen_loading"));
                rotateDrawable2.setFromDegrees(0.0f);
                rotateDrawable2.setToDegrees(360.0f);
                rotateDrawable2.setPivotX(0.5f);
                rotateDrawable2.setPivotY(0.5f);
                rotateDrawable = rotateDrawable2;
                drawable = rotateDrawable;
                break;
            case '<':
                drawable = Ry(0, Integer.valueOf(Color.parseColor("#66161823")), new int[]{uV.zJ(context, 14.0f)}, null, null, null);
                break;
            case '=':
                drawable = Ry(0, -1, new int[]{uV.zJ(context, 14.5f)}, null, null, null);
                break;
            case '>':
                drawable = com.bytedance.sdk.component.utils.vv.zJ(context, "tt_titlebar_close_drawable");
                break;
            default:
                drawable = null;
                break;
        }
        if (z10) {
            Ry.put(str, new Pair<>(drawable, 1));
        }
        return drawable;
    }

    private static void Ry() {
        Map<String, Pair<? extends Drawable, Integer>> map = Ry;
        if (map.size() < tU.intValue()) {
            return;
        }
        String str = null;
        int i10 = Integer.MAX_VALUE;
        for (Map.Entry<String, Pair<? extends Drawable, Integer>> entry : map.entrySet()) {
            if (((Integer) entry.getValue().second).intValue() < i10) {
                str = entry.getKey();
                i10 = ((Integer) entry.getValue().second).intValue();
                if (i10 == 1) {
                    break;
                }
            }
        }
        Ry.remove(str);
    }

    private static GradientDrawable Ry(int i10, Integer num, int[] iArr, int[] iArr2, Integer num2, Integer num3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(i10);
        if (num != null) {
            gradientDrawable.setColor(num.intValue());
        }
        int length = iArr != null ? iArr.length : 0;
        if (length == 1) {
            gradientDrawable.setCornerRadius(iArr[0]);
        } else if (length == 4) {
            int i11 = iArr[0];
            int i12 = iArr[1];
            int i13 = iArr[2];
            int i14 = iArr[3];
            gradientDrawable.setCornerRadii(new float[]{i11, i11, i12, i12, i13, i13, i14, i14});
        }
        if (iArr2 != null && iArr2.length == 2) {
            gradientDrawable.setSize(iArr2[0], iArr2[1]);
        }
        if (num2 != null && num3 != null) {
            gradientDrawable.setStroke(num2.intValue(), num3.intValue());
        }
        return gradientDrawable;
    }

    private static StateListDrawable Ry(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (drawable != null) {
            stateListDrawable.addState(new int[]{16842919}, drawable);
        }
        if (drawable2 != null) {
            stateListDrawable.addState(new int[0], drawable2);
        }
        return stateListDrawable;
    }

    public static Drawable Ry(Context context, int i10) {
        return Ry(context, Color.parseColor("#1A73E8"), i10);
    }

    public static Drawable Ry(Context context, int i10, int i11) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i10);
        gradientDrawable.setCornerRadius(uV.zJ(context, i11));
        return gradientDrawable;
    }
}
