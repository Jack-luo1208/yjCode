package expo.modules.interfaces.taskManager;

import android.content.Context;
import defpackage.eg0;
import defpackage.fg0;
import defpackage.hl1;
import defpackage.o13;
import defpackage.us;
import defpackage.ya;
import defpackage.yv1;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lexpo/modules/interfaces/taskManager/TaskServiceProviderHelper;", "", "Landroid/content/Context;", "context", "Lo13;", "getTaskServiceImpl", "(Landroid/content/Context;)Lo13;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TaskServiceProviderHelper {
    public final o13 getTaskServiceImpl(Context context) {
        context.getClass();
        try {
            eg0 eg0Var = fg0.Companion;
            Method method = fg0.class.getMethod("getPackageList", null);
            if (method != null) {
                Object invoke = method.invoke(null, null);
                List list = invoke instanceof List ? (List) invoke : null;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof yv1) {
                            arrayList.add(obj);
                        }
                    }
                    List C0 = us.C0(arrayList, new hl1(13));
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = C0.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                    if (us.k0(arrayList2) != null) {
                        ya.a();
                    }
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        return null;
    }
}
