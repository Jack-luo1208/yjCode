package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.ReadableArray;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ldq1;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class dq1 extends qn1 {
    @Override // defpackage.qn1
    public final un1 a() {
        Object obj;
        Object obj2;
        Object cj2Var;
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(dq1.class + ".ModuleDefinition")));
        try {
            boolean z = false;
            boolean z2 = false;
            tn1 tn1Var = new tn1(this, false);
            tn1Var.l = "NativeModulesProxy";
            for (String str : eq1.a) {
                av avVar = new av(str);
                avVar.b = new d1(this, str, 18, z);
                tn1Var.i.put(str, avVar);
            }
            String str2 = "callMethod";
            p63 p63Var = tn1Var.a;
            Map map = h7.a;
            d7 d7Var = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
            Object obj3 = null;
            if (d7Var == null) {
                try {
                    obj = new r63(wu1.P(wv1.i), vj0.H);
                } catch (Throwable th) {
                    obj = new cj2(th);
                }
                boolean z3 = obj instanceof cj2;
                Object obj4 = obj;
                if (z3) {
                    obj4 = null;
                }
                r63 r63Var = (r63) obj4;
                if (r63Var == null) {
                    r63Var = bq1.Q(ah2.d(String.class));
                }
                d7Var = new d7(p63Var, r63Var);
            }
            Map map2 = h7.a;
            d7 d7Var2 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
            if (d7Var2 == null) {
                try {
                    obj2 = new r63(wu1.P(wv1.i), vj0.I);
                } catch (Throwable th2) {
                    obj2 = new cj2(th2);
                }
                boolean z4 = obj2 instanceof cj2;
                Object obj5 = obj2;
                if (z4) {
                    obj5 = null;
                }
                r63 r63Var2 = (r63) obj5;
                if (r63Var2 == null) {
                    r63Var2 = bq1.Q(ah2.d(String.class));
                }
                d7Var2 = new d7(p63Var, r63Var2);
            }
            Map map3 = h7.a;
            d7 d7Var3 = (d7) h7.a.get(new Pair(ah2.a.b(ReadableArray.class), Boolean.FALSE));
            if (d7Var3 == null) {
                try {
                    cj2Var = new r63(wu1.P(wv1.a(ReadableArray.class, false, null)), vj0.J);
                } catch (Throwable th3) {
                    cj2Var = new cj2(th3);
                }
                if (!(cj2Var instanceof cj2)) {
                    obj3 = cj2Var;
                }
                r63 r63Var3 = (r63) obj3;
                if (r63Var3 == null) {
                    r63Var3 = bq1.Q(ah2.d(ReadableArray.class));
                }
                d7Var3 = new d7(p63Var, r63Var3);
            }
            tn1Var.f.put("callMethod", new gd(str2, new d7[]{d7Var, d7Var2, d7Var3}, new vr(this, 3), z2 ? 1 : 0));
            return tn1Var.j();
        } finally {
            Trace.endSection();
        }
    }
}
