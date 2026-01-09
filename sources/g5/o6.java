package g5;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.model.LastPathModal;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: LastSelectSavePath.java */
/* loaded from: classes2.dex */
public class o6 {

    /* compiled from: LastSelectSavePath.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void b(com.cv.lufick.common.model.b0 b0Var);
    }

    public static ArrayList<LastPathModal> c() {
        ArrayList<LastPathModal> arrayList = new ArrayList<>();
        Iterator<String> it2 = j8.i().iterator();
        while (it2.hasNext()) {
            arrayList.add(new LastPathModal(Uri.parse(it2.next())));
        }
        return arrayList;
    }

    public static androidx.appcompat.app.c d(Activity activity, View view) {
        return new bb.b(activity).u(com.cv.lufick.common.helper.q3.e(R.string.last_selected_path)).i(com.cv.lufick.common.helper.q3.e(R.string.select_path_from_list_to_save_your_document)).v(view).d(true).w();
    }

    public static /* synthetic */ void e(androidx.appcompat.app.c cVar, a aVar, View view) {
        if (cVar != null) {
            cVar.dismiss();
        }
        if (aVar != null) {
            aVar.a();
        }
    }

    public static /* synthetic */ boolean f(androidx.appcompat.app.c cVar, a aVar, View view, sg.c cVar2, com.mikepenz.fastadapter.items.a aVar2, int i10) {
        if (cVar != null) {
            cVar.dismiss();
        }
        if (aVar2 instanceof LastPathModal) {
            Uri uri = ((LastPathModal) aVar2).pathStr;
            com.cv.lufick.common.model.b0 b0Var = new com.cv.lufick.common.model.b0();
            b0Var.f13790a = uri;
            if (aVar != null) {
                aVar.b(b0Var);
                return true;
            }
            return true;
        }
        return true;
    }

    public static void g(Activity activity, a aVar) {
        View inflate = activity.getLayoutInflater().inflate(R.layout.inflate_recyclerview_layout, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.path_selected_recycler_view);
        MaterialButton materialButton = (MaterialButton) inflate.findViewById(R.id.internal_storage_btn);
        tg.a aVar2 = new tg.a();
        sg.b l02 = sg.b.l0(aVar2);
        aVar2.r(c());
        recyclerView.setAdapter(l02);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        if (j8.m()) {
            materialButton.setText(com.cv.lufick.common.helper.q3.e(R.string.my_documents));
        } else {
            materialButton.setText(com.cv.lufick.common.helper.q3.e(R.string.choose_new_location));
        }
        androidx.appcompat.app.c d10 = d(activity, inflate);
        materialButton.setOnClickListener(new m6(d10, aVar));
        l02.q0(new n6(d10, aVar));
    }
}
