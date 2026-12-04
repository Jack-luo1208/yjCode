package defpackage;

import android.os.Trace;
import expo.modules.interfaces.constants.ConstantsInterface;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcv;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-constants_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class cv extends qn1 {
    @Override // defpackage.qn1
    public final un1 a() {
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(cv.class + ".ModuleDefinition")));
        try {
            tn1 tn1Var = new tn1(this, false);
            tn1Var.l = "ExponentConstants";
            Object obj = ((LinkedHashMap) b().j.j).get(ConstantsInterface.class);
            if (!(obj instanceof ConstantsInterface)) {
                obj = null;
            }
            ConstantsInterface constantsInterface = (ConstantsInterface) obj;
            if (constantsInterface != null) {
                for (Map.Entry entry : constantsInterface.getConstants().entrySet()) {
                    String str = (String) entry.getKey();
                    av avVar = new av(str);
                    avVar.b = new y0(6, entry);
                    tn1Var.i.put(str, avVar);
                }
            }
            tn1Var.f.put("getWebViewUserAgentAsync", new gd("getWebViewUserAgentAsync", new d7[0], new y63(9), 1));
            return tn1Var.j();
        } finally {
            Trace.endSection();
        }
    }
}
