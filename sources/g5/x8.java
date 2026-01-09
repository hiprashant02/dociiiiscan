package g5;

import android.app.Activity;
import android.content.Context;
import com.cv.docscanner.model.BannerModel;
import com.cv.lufick.common.enums.OurAppEnum;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import java.io.IOException;
import java.util.ArrayList;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: ServerBanner.java */
/* loaded from: classes2.dex */
public class x8 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServerBanner.java */
    /* loaded from: classes2.dex */
    public class a implements Callback {

        /* renamed from: a */
        final /* synthetic */ Activity f43609a;

        /* renamed from: b */
        final /* synthetic */ f2 f43610b;

        /* renamed from: c */
        final /* synthetic */ OurAppEnum f43611c;

        /* renamed from: d */
        final /* synthetic */ BannerModel f43612d;

        a(Activity activity, f2 f2Var, OurAppEnum ourAppEnum, BannerModel bannerModel) {
            this.f43609a = activity;
            this.f43610b = f2Var;
            this.f43611c = ourAppEnum;
            this.f43612d = bannerModel;
        }

        public static /* synthetic */ void c(f2 f2Var, Activity activity, OurAppEnum ourAppEnum) {
            f2Var.onDataFetchSuccessfull(x8.b(activity, ourAppEnum));
        }

        public static /* synthetic */ void d(Response response, BannerModel bannerModel, f2 f2Var, Activity activity, OurAppEnum ourAppEnum) {
            try {
                JSONObject jSONObject = new JSONObject(response.body().string());
                ArrayList<String> arrayList = new ArrayList<>();
                JSONObject jSONObject2 = jSONObject.getJSONObject("photoeditor_menu");
                bannerModel.setPackageName(jSONObject2.getString("package"));
                JSONArray jSONArray = jSONObject2.getJSONArray("images");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    arrayList.add(jSONArray.getJSONObject(i10).getString("path"));
                }
                bannerModel.setImagePathList(arrayList);
                if (arrayList.size() > 0) {
                    f2Var.onDataFetchSuccessfull(bannerModel);
                }
            } catch (Exception e10) {
                o6.a.h(e10);
                f2Var.onDataFetchSuccessfull(x8.b(activity, ourAppEnum));
            }
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            try {
                Activity activity = this.f43609a;
                activity.runOnUiThread(new v8(this.f43610b, activity, this.f43611c));
            } catch (Exception unused) {
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            try {
                Activity activity = this.f43609a;
                activity.runOnUiThread(new w8(response, this.f43612d, this.f43610b, activity, this.f43611c));
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: ServerBanner.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f43613a;

        static {
            int[] iArr = new int[OurAppEnum.values().length];
            f43613a = iArr;
            try {
                iArr[OurAppEnum.Snap_Image_Editor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43613a[OurAppEnum.DOC_SCANNER_IOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static void a(f2 f2Var, Activity activity, OurAppEnum ourAppEnum) {
        BannerModel bannerModel = new BannerModel();
        OkHttpClient okHttpClient = new OkHttpClient();
        new OkHttpClient.Builder().cache(d(activity)).build();
        okHttpClient.newCall(new Request.Builder().url(ourAppEnum.path).build()).enqueue(new a(activity, f2Var, ourAppEnum, bannerModel));
    }

    public static BannerModel b(Activity activity, OurAppEnum ourAppEnum) {
        String str;
        String str2;
        BannerModel bannerModel = new BannerModel();
        try {
            int i10 = b.f43613a[ourAppEnum.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    str = "com.cvinfo.filemanager";
                    str2 = "sfm_banner";
                } else {
                    str = "com.cv.docscanner";
                    str2 = "doc_scanner";
                }
            } else {
                str = "selfie.photo.editor";
                str2 = "banner";
            }
            bannerModel.setPackageName(str);
            String[] list = activity.getAssets().list(str2);
            if (list != null && list.length > 0) {
                ArrayList<String> arrayList = new ArrayList<>();
                for (String str3 : list) {
                    arrayList.add("file:///android_asset/" + str2 + "/" + str3);
                }
                bannerModel.setImagePathList(arrayList);
            }
        } catch (IOException e10) {
            o6.a.h(e10);
        }
        return bannerModel;
    }

    public static BannerModel c(Activity activity) {
        BannerModel bannerModel = new BannerModel();
        bannerModel.setPackageName("com.lufick.blasterblade");
        try {
            String[] list = activity.getAssets().list("game_banners");
            if (list != null && list.length > 0) {
                ArrayList<String> arrayList = new ArrayList<>();
                for (String str : list) {
                    arrayList.add("file:///android_asset/game_banners/" + str);
                }
                bannerModel.setImagePathList(arrayList);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return bannerModel;
    }

    public static Cache d(Context context) {
        return new Cache(context.getCacheDir(), (long) MediaHttpUploader.DEFAULT_CHUNK_SIZE);
    }
}
