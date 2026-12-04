package defpackage;

import android.net.Uri;
import android.os.Trace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lbg0;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-linking_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class bg0 extends qn1 {
    public static Uri d;
    public static final LinkedHashSet e = new LinkedHashSet();
    public j c;

    @Override // defpackage.qn1
    public final un1 a() {
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(bg0.class + ".ModuleDefinition")));
        try {
            int i = 0;
            tn1 tn1Var = new tn1(this, false);
            LinkedHashMap linkedHashMap = tn1Var.d;
            ArrayList arrayList = tn1Var.j;
            tn1Var.l = "ExpoLinking";
            tn1Var.b("onURLReceived");
            d7[] d7VarArr = new d7[0];
            LinkedHashMap linkedHashMap2 = hj2.a;
            fj2 fj2Var = (fj2) linkedHashMap2.get(Object.class);
            if (fj2Var == null) {
                a31 u = m83.u(Object.class);
                if (u == null) {
                    u = m83.z(Object.class, null);
                }
                fj2 fj2Var2 = new fj2(u);
                linkedHashMap2.put(Object.class, fj2Var2);
                fj2Var = fj2Var2;
            }
            int i2 = 1;
            linkedHashMap.put("getLinkingURL", new pz2("getLinkingURL", d7VarArr, fj2Var, new wf0(i2)));
            d7[] d7VarArr2 = new d7[0];
            fj2 fj2Var3 = (fj2) linkedHashMap2.get(Object.class);
            if (fj2Var3 == null) {
                a31 u2 = m83.u(Object.class);
                if (u2 == null) {
                    u2 = m83.z(Object.class, null);
                }
                fj2 fj2Var4 = new fj2(u2);
                linkedHashMap2.put(Object.class, fj2Var4);
                fj2Var3 = fj2Var4;
            }
            linkedHashMap.put("clearInitialURL", new pz2("clearInitialURL", d7VarArr2, fj2Var3, new wf0(2)));
            int i3 = 18;
            arrayList.add(new cf0(bf0.i, new ks1(i3), new ag0(this, i)));
            arrayList.add(new cf0(bf0.j, new ks1(i3), new ag0(this, i2)));
            return tn1Var.j();
        } finally {
            Trace.endSection();
        }
    }
}
