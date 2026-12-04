package defpackage;

import android.os.Trace;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xn1 {
    public final qn1 a;
    public final String b;
    public final un1 c;
    public boolean d;
    public final qz2 e = new qz2(new c7(18, this));

    public xn1(qn1 qn1Var, String str) {
        this.a = qn1Var;
        this.b = str;
        this.c = qn1Var.a();
    }

    public static final void a(xn1 xn1Var, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, xa xaVar, dj1 dj1Var) {
        xa xaVar2;
        dj1 dj1Var2;
        jSDecoratorsBridgingObject.registerProperty("__expo_module_name__", false, new ExpectedType[0], new ej(6, xn1Var.c()), false, new ExpectedType[0], null);
        un1 un1Var = xn1Var.c;
        ot1 ot1Var = un1Var.b;
        jSDecoratorsBridgingObject.c(ot1Var);
        String str = un1Var.a;
        jSDecoratorsBridgingObject.d(ot1Var, str, xaVar);
        jSDecoratorsBridgingObject.e(ot1Var, xaVar);
        Map map = un1Var.c;
        map.getClass();
        if (map.isEmpty()) {
            xaVar2 = xaVar;
            dj1Var2 = dj1Var;
        } else {
            Trace.beginSection(f00.p0("[ExpoModulesCore] Attaching view prototypes"));
            try {
                JSDecoratorsBridgingObject jSDecoratorsBridgingObject2 = new JSDecoratorsBridgingObject(dj1Var.e);
                for (Map.Entry entry : map.entrySet()) {
                    xa xaVar3 = xaVar;
                    dj1 dj1Var3 = dj1Var;
                    jSDecoratorsBridgingObject2.g((ed3) entry.getValue(), str, (String) entry.getKey(), xaVar3, dj1Var3);
                    xaVar = xaVar3;
                    dj1Var = dj1Var3;
                }
                xaVar2 = xaVar;
                dj1Var2 = dj1Var;
                jSDecoratorsBridgingObject.registerObject("ViewPrototypes", jSDecoratorsBridgingObject2);
            } finally {
            }
        }
        List list = un1Var.f;
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        Trace.beginSection(f00.p0("[ExpoModulesCore] Attaching classes"));
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSDecoratorsBridgingObject.a((fq) it.next(), xaVar2, dj1Var2);
            }
        } finally {
        }
    }

    public final void b(String str, Object[] objArr, i91 i91Var) {
        try {
            jf jfVar = (jf) this.c.g.get(str);
            if (jfVar == null) {
                throw new hi0(22);
            }
            if (jfVar instanceof gd) {
                ((gd) jfVar).g(objArr, i91Var, this.a.b());
                return;
            }
            throw new IllegalStateException("Cannot call a " + jfVar + " method in test context");
        } catch (Throwable th) {
            throw new tb(str, c(), !(th instanceof CodedException) ? new UnexpectedException(th) : th);
        }
    }

    public final String c() {
        String str = this.b;
        return str == null ? this.c.a : str;
    }

    public final void d(af0 af0Var) {
        te0 te0Var = (te0) this.c.d.get(af0Var);
        if (te0Var == null) {
            return;
        }
        hg hgVar = te0Var instanceof hg ? (hg) te0Var : null;
        if (hgVar != null) {
            hgVar.a.invoke();
        }
    }

    public final void e(af0 af0Var, Object obj, Object obj2) {
        te0 te0Var = (te0) this.c.d.get(af0Var);
        if (te0Var == null) {
            return;
        }
        ue0 ue0Var = te0Var instanceof ue0 ? (ue0) te0Var : null;
        if (ue0Var != null) {
            ue0Var.a.invoke(obj, obj2);
        }
    }
}
