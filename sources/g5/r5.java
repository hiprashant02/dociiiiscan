package g5;

import android.app.Activity;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxUser;
import com.cv.docscanner.activity.FAQActivity;
import com.cv.docscanner.model.AdsBannerDataModel;
import com.cv.docscanner.model.BannerImageAdapter;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Source;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: FirebaseStoreHelper.java */
/* loaded from: classes2.dex */
public class r5 {

    /* renamed from: a */
    FirebaseFirestore f43403a = FirebaseFirestore.e();

    /* renamed from: b */
    Activity f43404b;

    /* compiled from: FirebaseStoreHelper.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(ArrayList<BannerImageAdapter> arrayList, int i10);
    }

    public r5(Activity activity) {
        this.f43404b = activity;
    }

    private int c(Task<DocumentSnapshot> task) {
        try {
            if (task.isSuccessful() && task.getResult().a()) {
                return new Long(((Long) task.getResult().d().get("adjust_height")).longValue()).intValue();
            }
            return 0;
        } catch (Exception e10) {
            o6.a.h(e10);
            return 0;
        }
    }

    private ArrayList<BannerImageAdapter> d(Task<DocumentSnapshot> task) {
        if (task.isSuccessful()) {
            DocumentSnapshot result = task.getResult();
            if (result.a() && g(result) && ((Boolean) result.d().get("is_enabled")).booleanValue()) {
                ArrayList<BannerImageAdapter> arrayList = new ArrayList<>();
                for (Map.Entry entry : ((Map) result.d().get("image_data")).entrySet()) {
                    AdsBannerDataModel adsBannerDataModel = new AdsBannerDataModel();
                    for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                        if (((String) entry2.getKey()).equals("image_path")) {
                            adsBannerDataModel.setImagePath((String) entry2.getValue());
                        }
                        if (((String) entry2.getKey()).equals("click_path")) {
                            adsBannerDataModel.setClickPath((String) entry2.getValue());
                        }
                        if (((String) entry2.getKey()).equals("event_name")) {
                            adsBannerDataModel.setEventName((String) entry2.getValue());
                        }
                    }
                    if (adsBannerDataModel.getImagePath() != null && adsBannerDataModel.getClickPath() != null) {
                        arrayList.add(new BannerImageAdapter(adsBannerDataModel));
                    }
                }
                if (arrayList.size() > 0) {
                    return arrayList;
                }
            }
        }
        return null;
    }

    private void e(com.google.firebase.firestore.f fVar, int i10, OnCompleteListener<DocumentSnapshot> onCompleteListener) {
        Source source;
        if (TimeUnit.MILLISECONDS.toHours(System.currentTimeMillis() - com.cv.lufick.common.helper.c.d().f().h("LAST_FIREBASE_BANNER_SERVER_FETCH_TIME", 0L)) <= i10) {
            source = Source.CACHE;
        } else {
            source = Source.SERVER;
            com.cv.lufick.common.helper.c.d().f().n("LAST_FIREBASE_BANNER_SERVER_FETCH_TIME", System.currentTimeMillis());
        }
        fVar.g(source).addOnCompleteListener(new q5(onCompleteListener, source, fVar));
    }

    private boolean g(DocumentSnapshot documentSnapshot) {
        try {
            if (!((Boolean) documentSnapshot.d().get("is_india_only")).booleanValue()) {
                return true;
            }
            String country = this.f43404b.getResources().getConfiguration().getLocales().get(0).getCountry();
            if (!TextUtils.isEmpty(country) && !vf.c.c(country, "IN") && !vf.c.c(country, "IND") && !vf.c.c(country, ".in") && !vf.c.c(country, "INDIA")) {
                String networkCountryIso = ((TelephonyManager) this.f43404b.getSystemService(BoxUser.FIELD_PHONE)).getNetworkCountryIso();
                if (!TextUtils.isEmpty(networkCountryIso) && !vf.c.c(networkCountryIso, "IN") && !vf.c.c(networkCountryIso, "IND") && !vf.c.c(networkCountryIso, ".in")) {
                    if (!vf.c.c(networkCountryIso, "INDIA")) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            o6.a.h(th2);
            return true;
        }
    }

    public static /* synthetic */ void h(OnCompleteListener onCompleteListener, Source source, com.google.firebase.firestore.f fVar, Task task) {
        if (task.isSuccessful()) {
            if (((DocumentSnapshot) task.getResult()).a()) {
                onCompleteListener.onComplete(task);
                return;
            }
            Source source2 = Source.SERVER;
            if (source != source2) {
                fVar.g(source2).addOnCompleteListener(onCompleteListener);
                com.cv.lufick.common.helper.c.d().f().n("LAST_FIREBASE_BANNER_SERVER_FETCH_TIME", System.currentTimeMillis());
                return;
            }
            onCompleteListener.onComplete(task);
            return;
        }
        Source source3 = Source.SERVER;
        if (source != source3) {
            fVar.g(source3).addOnCompleteListener(onCompleteListener);
        } else {
            onCompleteListener.onComplete(task);
        }
    }

    public /* synthetic */ void i(a aVar, Task task) {
        if (task != null) {
            try {
                if (task.getResult() != null) {
                    aVar.a(d(task), c(task));
                    return;
                }
            } catch (Throwable th2) {
                o6.a.h(o6.a.l(th2));
                aVar.a(null, 0);
                return;
            }
        }
        aVar.a(null, 0);
    }

    public void f(a aVar) {
        if (aVar == null) {
            return;
        }
        if (l5.c.b()) {
            aVar.a(null, 0);
        } else if (FAQActivity.X(this.f43404b)) {
            e(this.f43403a.a("ads_banner_collection").a("success_screen_banner"), 6, new p5(this, aVar));
        } else {
            aVar.a(null, 0);
        }
    }
}
