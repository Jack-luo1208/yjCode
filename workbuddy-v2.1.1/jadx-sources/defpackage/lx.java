package defpackage;

import android.app.Activity;
import android.net.Uri;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.WorkletRuntimeInstaller;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lx implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ nx i;

    public /* synthetic */ lx(nx nxVar, int i) {
        this.h = i;
        this.i = nxVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        e72 reactDelegate;
        int i = this.h;
        LinkedHashMap linkedHashMap = null;
        nx nxVar = this.i;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Activity d = nxVar.b().d();
                c62 c62Var = d instanceof c62 ? (c62) d : null;
                if (c62Var != null && (reactDelegate = c62Var.F.getReactDelegate()) != null) {
                    reactDelegate.d();
                }
                return Unit.INSTANCE;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj2 = objArr2[0];
                String str = (String) objArr2[1];
                xn1 h = nxVar.b().i.h((String) obj2);
                if (h == null) {
                    return null;
                }
                Map map = h.c.c;
                if (str == null) {
                    str = "DEFAULT_MODULE_VIEW";
                }
                ed3 ed3Var = (ed3) map.get(str);
                if (ed3Var == null) {
                    return null;
                }
                Set keySet = ed3Var.c.keySet();
                int j0 = uj1.j0(ws.T(keySet));
                if (j0 < 16) {
                    j0 = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(j0);
                for (Object obj3 : keySet) {
                    linkedHashMap2.put(obj3, Boolean.TRUE);
                }
                tm tmVar = ed3Var.f;
                if (tmVar != null) {
                    String[] strArr = tmVar.a;
                    int j02 = uj1.j0(strArr.length);
                    linkedHashMap = new LinkedHashMap(j02 >= 16 ? j02 : 16);
                    for (String str2 : strArr) {
                        linkedHashMap.put(a21.R(str2), uj1.k0(new Pair("registrationName", str2)));
                    }
                }
                return tj1.n0(new Pair("validAttributes", linkedHashMap2), new Pair("directEventTypes", linkedHashMap));
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                JavaScriptObject javaScriptObject = (JavaScriptObject) objArr3[0];
                if (!qi3.a()) {
                    w82.r("Couldn't install Expo Modules on the worklets UI runtime because the worklets integration isn't available. Make sure `react-native-worklets` is installed and rebuild the app.");
                    return null;
                }
                long resolveUIRuntimePointer = WorkletRuntimeInstaller.resolveUIRuntimePointer(javaScriptObject);
                if (resolveUIRuntimePointer != 0) {
                    wa2.Z(new kx(nxVar, resolveUIRuntimePointer, null));
                    return Unit.INSTANCE;
                }
                w82.r("Couldn't resolve the worklets UI runtime from the provided holder. Make sure `react-native-worklets` is installed and rebuild the app.");
                return null;
            case 3:
                ((Object[]) obj).getClass();
                ReactApplicationContext f = nxVar.b().b.f();
                if (f == null) {
                    throw new bs(10);
                }
                return Uri.fromFile(f.getCacheDir()) + "/";
            default:
                ((Object[]) obj).getClass();
                ReactApplicationContext f2 = nxVar.b().b.f();
                if (f2 == null) {
                    throw new bs(10);
                }
                return Uri.fromFile(f2.getFilesDir()) + "/";
        }
    }
}
