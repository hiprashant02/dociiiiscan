package zendesk.core;

import aj.f;
import java.util.List;
import java.util.Map;
/* loaded from: classes5.dex */
public interface UserProvider {
    void addTags(List<String> list, f<List<String>> fVar);

    void deleteTags(List<String> list, f<List<String>> fVar);

    void getUser(f<User> fVar);

    void getUserFields(f<List<UserField>> fVar);

    void setUserFields(Map<String, String> map, f<Map<String, String>> fVar);
}
