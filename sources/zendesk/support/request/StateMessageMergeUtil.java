package zendesk.support.request;

import androidx.core.util.d;
import bj.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
/* loaded from: classes5.dex */
class StateMessageMergeUtil {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.StateMessageMergeUtil$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements Comparator<StateRequestAttachment> {
        final /* synthetic */ Map val$sourceList;

        AnonymousClass1(Map map) {
            this.val$sourceList = map;
        }

        @Override // java.util.Comparator
        public int compare(StateRequestAttachment stateRequestAttachment, StateRequestAttachment stateRequestAttachment2) {
            Integer num = (Integer) this.val$sourceList.get(Long.valueOf(stateRequestAttachment.getId()));
            Integer num2 = (Integer) this.val$sourceList.get(Long.valueOf(stateRequestAttachment2.getId()));
            if (num == null && num2 == null) {
                return 0;
            }
            if (num2 == null) {
                return 1;
            }
            if (num == null) {
                return -1;
            }
            return num.intValue() - num2.intValue();
        }
    }

    /* renamed from: zendesk.support.request.StateMessageMergeUtil$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 implements Comparator<StateRequestUser> {
        AnonymousClass2() {
        }

        @Override // java.util.Comparator
        public int compare(StateRequestUser stateRequestUser, StateRequestUser stateRequestUser2) {
            return (int) (stateRequestUser.getId() - stateRequestUser2.getId());
        }
    }

    private StateMessageMergeUtil() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<StateMessage> mergeMessages(List<StateMessage> list, List<StateMessage> list2) {
        d<List<StateMessage>, List<StateMessage>> mergeRemoteMessagesById = mergeRemoteMessagesById(list, list2);
        if (a.g(mergeRemoteMessagesById.f4786b)) {
            return mergeRemoteMessagesById.f4785a;
        }
        return mergeRemoteMessagesBySortOrder(mergeRemoteMessagesById.f4785a, mergeRemoteMessagesById.f4786b);
    }

    private static d<List<StateMessage>, List<StateMessage>> mergeRemoteMessagesById(List<StateMessage> list, List<StateMessage> list2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (StateMessage stateMessage : list2) {
            linkedHashMap.put(Long.valueOf(stateMessage.getId()), stateMessage);
        }
        ArrayList arrayList = new ArrayList();
        for (StateMessage stateMessage2 : list) {
            if (linkedHashMap.containsKey(Long.valueOf(stateMessage2.getId()))) {
                arrayList.add(synchronizeAttachmentOrder(stateMessage2, (StateMessage) linkedHashMap.remove(Long.valueOf(stateMessage2.getId()))));
            } else {
                arrayList.add(stateMessage2);
            }
        }
        return d.a(arrayList, new ArrayList(linkedHashMap.values()));
    }

    private static List<StateMessage> mergeRemoteMessagesBySortOrder(List<StateMessage> list, List<StateMessage> list2) {
        int size = list.size();
        int size2 = list2.size();
        ArrayList arrayList = new ArrayList(size + size2);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= size && i11 >= size2) {
                break;
            } else if (i10 >= size || i11 >= size2) {
                break;
            } else {
                StateMessage stateMessage = list.get(i10);
                StateMessage stateMessage2 = list2.get(i11);
                if (stateMessage.getId() == stateMessage2.getId()) {
                    arrayList.add(synchronizeAttachmentOrder(stateMessage, stateMessage2));
                    i10++;
                } else if (stateMessage.getDate().before(stateMessage2.getDate())) {
                    arrayList.add(stateMessage);
                    i10++;
                } else {
                    arrayList.add(stateMessage2);
                }
                i11++;
            }
        }
        if (i10 < size) {
            arrayList.addAll(list.subList(i10, size));
        } else {
            arrayList.addAll(list2.subList(i11, size2));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<StateRequestUser> mergeUsers(List<StateRequestUser> list, List<StateRequestUser> list2) {
        TreeSet treeSet = new TreeSet(new AnonymousClass2());
        treeSet.addAll(list2);
        treeSet.addAll(list);
        return new ArrayList(treeSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<StateMessage> removeMessageById(long j10, List<StateMessage> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (StateMessage stateMessage : list) {
            if (stateMessage.getId() != j10) {
                arrayList.add(stateMessage);
            }
        }
        return arrayList;
    }

    static StateMessage synchronizeAttachmentOrder(StateMessage stateMessage, StateMessage stateMessage2) {
        if (a.g(stateMessage2.getAttachments())) {
            return stateMessage2;
        }
        HashMap hashMap = new HashMap();
        int size = stateMessage.getAttachments().size();
        for (int i10 = 0; i10 < size; i10++) {
            hashMap.put(Long.valueOf(stateMessage.getAttachments().get(i10).getId()), Integer.valueOf(i10));
        }
        ArrayList arrayList = new ArrayList(stateMessage2.getAttachments());
        Collections.sort(arrayList, new AnonymousClass1(hashMap));
        return stateMessage2.withAttachments(arrayList);
    }
}
