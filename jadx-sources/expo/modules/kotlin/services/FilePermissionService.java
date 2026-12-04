package expo.modules.kotlin.services;

import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.a21;
import defpackage.gy2;
import defpackage.vs;
import defpackage.yh0;
import java.io.File;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Iterator;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lexpo/modules/kotlin/services/FilePermissionService;", "Lexpo/modules/kotlin/services/Service;", "<init>", "()V", "yh0", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class FilePermissionService implements Service {
    public static EnumSet a(ReactApplicationContext reactApplicationContext, String str) {
        EnumSet noneOf;
        Object obj;
        yh0 yh0Var = yh0.i;
        yh0 yh0Var2 = yh0.h;
        try {
            String canonicalPath = new File(str).getCanonicalPath();
            Iterator it = vs.P(reactApplicationContext.getFilesDir().getCanonicalPath(), reactApplicationContext.getCacheDir().getCanonicalPath()).iterator();
            while (true) {
                noneOf = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                String str2 = (String) obj;
                canonicalPath.getClass();
                if (gy2.D0(canonicalPath, str2 + "/", false) || a21.h(str2, canonicalPath)) {
                    break;
                }
            }
            if (((String) obj) != null) {
                noneOf = EnumSet.of(yh0Var2, yh0Var);
            }
        } catch (IOException unused) {
            noneOf = EnumSet.noneOf(yh0.class);
        }
        if (noneOf == null) {
            File file = new File(str);
            noneOf = EnumSet.noneOf(yh0.class);
            if (file.canRead()) {
                noneOf.add(yh0Var2);
            }
            if (file.canWrite()) {
                noneOf.add(yh0Var);
            }
            noneOf.getClass();
        }
        return noneOf;
    }
}
