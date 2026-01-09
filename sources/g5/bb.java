package g5;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.HelpAndFaqActivity;
import com.cv.docscanner.model.HelpVideoDialogModel;
import com.cv.docscanner.model.YoutubeVideoModel;
import com.cv.lufick.helpvideolibrary.PlayerViewActivity;
import com.ironsource.b9;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: YouTubeHelpVideoHelper.java */
/* loaded from: classes2.dex */
public class bb {
    public static void g(Activity activity, String str, ImageView imageView, View view, IconicsImageView iconicsImageView) {
        if (view == null) {
            return;
        }
        try {
            ArrayList<YoutubeVideoModel> h10 = h(str);
            if (h10.size() > 0) {
                view.setVisibility(0);
                if (h10.size() == 1) {
                    String str2 = h10.get(0).videoId;
                    if (com.cv.lufick.common.helper.w4.L(str2.trim(), "")) {
                        view.setVisibility(8);
                        return;
                    }
                    if (imageView != null && iconicsImageView != null) {
                        r(imageView, str2);
                        iconicsImageView.setOnClickListener(new wa(activity, str2));
                        return;
                    }
                    view.setOnClickListener(new va(activity, str2));
                    return;
                }
                view.setOnClickListener(new xa(activity, h10));
                return;
            }
            view.setVisibility(8);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static ArrayList<YoutubeVideoModel> h(String str) {
        String l10 = com.google.firebase.remoteconfig.a.j().l("DS_APP_CONFIGS");
        ArrayList<YoutubeVideoModel> arrayList = new ArrayList<>();
        try {
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (TextUtils.isEmpty(l10)) {
            return arrayList;
        }
        JSONObject jSONObject = new JSONObject(l10).getJSONObject("help_video_links");
        if (jSONObject.has(str)) {
            JSONArray jSONArray = jSONObject.getJSONArray(str);
            if (jSONArray.length() != 0) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                    String string = jSONObject2.getString("video_id");
                    String string2 = jSONObject2.getString(b9.h.D0);
                    if (!com.cv.lufick.common.helper.w4.L(string, "") && !com.cv.lufick.common.helper.w4.L(string2, "")) {
                        arrayList.add(new YoutubeVideoModel(string, string2));
                    }
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void l(Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        Intent intent = new Intent(activity, HelpAndFaqActivity.class);
        intent.putExtra("OPEN_TAB_INDEX_INTENT_KEY", 2);
        activity.startActivity(intent);
    }

    public static /* synthetic */ boolean n(MaterialDialog materialDialog, Activity activity, View view, sg.c cVar, HelpVideoDialogModel helpVideoDialogModel, int i10) {
        materialDialog.dismiss();
        e8.b.a(activity, helpVideoDialogModel.youtubeVideoModel.videoId);
        return true;
    }

    public static void o(Activity activity, ArrayList<YoutubeVideoModel> arrayList) {
        View inflate = View.inflate(activity, R.layout.inflate_recycler_view_layout, null);
        ArrayList arrayList2 = new ArrayList();
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        ug.a aVar = new ug.a();
        recyclerView.setAdapter(aVar);
        Iterator<YoutubeVideoModel> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new HelpVideoDialogModel(it2.next()));
        }
        aVar.C0(arrayList2);
        aVar.q0(new ab(new MaterialDialog.e(activity).T(com.cv.lufick.common.helper.q3.e(R.string.help_videos)).o(inflate, false).M(com.cv.lufick.common.helper.q3.e(R.string.more_videos)).K(new ya(activity)).E(R.string.cancel).I(new za()).P(), activity));
    }

    public static void p(Activity activity, String str) {
        try {
            o(activity, h(str));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void q(Activity activity, String str) {
        Intent intent = new Intent(activity, PlayerViewActivity.class);
        intent.putExtra("VIDEO_ID_KEY", str);
        activity.startActivity(intent);
    }

    public static void r(ImageView imageView, String str) {
        com.bumptech.glide.h u10 = com.bumptech.glide.b.u(imageView.getContext());
        u10.u("http://img.youtube.com/vi/" + str + "/0.jpg").I0(imageView);
    }
}
