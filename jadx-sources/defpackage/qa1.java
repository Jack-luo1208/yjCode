package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lqa1;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-keep-awake_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class qa1 extends qn1 {
    public final qz2 c = new qz2(new c7(15, this));

    @Override // defpackage.qn1
    public final un1 a() {
        Object cj2Var;
        tn1 tn1Var;
        Class cls;
        Class cls2;
        Class cls3;
        Class cls4;
        gd gdVar;
        ji jiVar;
        Object cj2Var2;
        String str;
        String str2;
        gd gdVar2;
        ji jiVar2;
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(qa1.class + ".ModuleDefinition")));
        try {
            tn1 tn1Var2 = new tn1(this, false);
            LinkedHashMap linkedHashMap = tn1Var2.f;
            tn1Var2.l = "ExpoKeepAwake";
            boolean equals = String.class.equals(h02.class);
            Class cls5 = Float.TYPE;
            Class cls6 = Double.TYPE;
            Class cls7 = Boolean.TYPE;
            Class cls8 = Integer.TYPE;
            if (equals) {
                gdVar = new gd("activate", new d7[0], new oa1(this, 0), 0);
                tn1Var = tn1Var2;
                cls = cls5;
                cls2 = cls6;
                cls4 = cls7;
                cls3 = cls8;
            } else {
                Map map = h7.a;
                d7 d7Var = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
                if (d7Var == null) {
                    try {
                        cj2Var = new r63(wu1.P(wv1.i), vj0.E);
                    } catch (Throwable th) {
                        cj2Var = new cj2(th);
                    }
                    if (cj2Var instanceof cj2) {
                        cj2Var = null;
                    }
                    r63 r63Var = (r63) cj2Var;
                    if (r63Var == null) {
                        r63Var = bq1.Q(ah2.d(String.class));
                    }
                    d7Var = new d7(null, r63Var);
                }
                d7[] d7VarArr = {d7Var};
                pa1 pa1Var = new pa1(this, 0);
                if (Unit.class.equals(cls8)) {
                    cls = cls5;
                    tn1Var = tn1Var2;
                    cls2 = cls6;
                    cls3 = cls8;
                    cls4 = cls7;
                    jiVar = new ji("activate", d7VarArr, pa1Var, false, 3);
                } else {
                    tn1Var = tn1Var2;
                    cls = cls5;
                    cls2 = cls6;
                    cls3 = cls8;
                    cls4 = cls7;
                    if (Unit.class.equals(cls4)) {
                        jiVar = new ji("activate", d7VarArr, pa1Var, false, 0);
                    } else if (Unit.class.equals(cls2)) {
                        jiVar = new ji("activate", d7VarArr, pa1Var, false, 1);
                    } else if (Unit.class.equals(cls)) {
                        jiVar = new ji("activate", d7VarArr, pa1Var, false, 2);
                    } else if (Unit.class.equals(String.class)) {
                        jiVar = new ji("activate", d7VarArr, pa1Var, false, 4);
                    } else {
                        gdVar = new gd("activate", d7VarArr, pa1Var, 1);
                    }
                }
                gdVar = jiVar;
            }
            linkedHashMap.put("activate", gdVar);
            if (String.class.equals(h02.class)) {
                gdVar2 = new gd("deactivate", new d7[0], new oa1(this, 1), 0);
                str2 = "deactivate";
            } else {
                Map map2 = h7.a;
                d7 d7Var2 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
                if (d7Var2 == null) {
                    try {
                        cj2Var2 = new r63(wu1.P(wv1.i), vj0.F);
                    } catch (Throwable th2) {
                        cj2Var2 = new cj2(th2);
                    }
                    if (cj2Var2 instanceof cj2) {
                        cj2Var2 = null;
                    }
                    r63 r63Var2 = (r63) cj2Var2;
                    if (r63Var2 == null) {
                        r63Var2 = bq1.Q(ah2.d(String.class));
                    }
                    d7Var2 = new d7(null, r63Var2);
                }
                d7[] d7VarArr2 = {d7Var2};
                pa1 pa1Var2 = new pa1(this, 1);
                if (Unit.class.equals(cls3)) {
                    str = "deactivate";
                    jiVar2 = new ji(str, d7VarArr2, pa1Var2, false, 3);
                } else {
                    str = "deactivate";
                    if (Unit.class.equals(cls4)) {
                        jiVar2 = new ji(str, d7VarArr2, pa1Var2, false, 0);
                    } else if (Unit.class.equals(cls2)) {
                        jiVar2 = new ji(str, d7VarArr2, pa1Var2, false, 1);
                    } else if (Unit.class.equals(cls)) {
                        jiVar2 = new ji(str, d7VarArr2, pa1Var2, false, 2);
                    } else if (Unit.class.equals(String.class)) {
                        str2 = str;
                        gdVar2 = new ji(str, d7VarArr2, pa1Var2, false, 4);
                    } else {
                        str2 = str;
                        gdVar2 = new gd(str2, d7VarArr2, pa1Var2, 1);
                    }
                }
                gdVar2 = jiVar2;
                str2 = str;
            }
            linkedHashMap.put(str2, gdVar2);
            d7[] d7VarArr3 = new d7[0];
            pa1 pa1Var3 = new pa1(this, 2);
            linkedHashMap.put("isActivated", Boolean.class.equals(cls3) ? new ji("isActivated", d7VarArr3, pa1Var3, false, 3) : Boolean.class.equals(cls4) ? new ji("isActivated", d7VarArr3, pa1Var3, false, 0) : Boolean.class.equals(cls2) ? new ji("isActivated", d7VarArr3, pa1Var3, false, 1) : Boolean.class.equals(cls) ? new ji("isActivated", d7VarArr3, pa1Var3, false, 2) : Boolean.class.equals(String.class) ? new ji("isActivated", d7VarArr3, pa1Var3, false, 4) : new gd("isActivated", d7VarArr3, pa1Var3, 1));
            return tn1Var.j();
        } finally {
            Trace.endSection();
        }
    }
}
