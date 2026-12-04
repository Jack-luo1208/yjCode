package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vc3 {
    public final p71 a;
    public final r63 b;
    public final p63 c;
    public final String d;
    public final LinkedHashMap e;
    public y63 f;
    public y63 g;
    public tm h;
    public final LinkedHashMap i;
    public final LinkedHashMap j;

    public vc3(p71 p71Var, r63 r63Var, p63 p63Var) {
        p71Var.getClass();
        this.a = p71Var;
        this.b = r63Var;
        this.c = p63Var;
        String l = p71Var.l();
        this.d = l == null ? pa3.F(p71Var).getSimpleName() : l;
        this.e = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }

    public final void a(String... strArr) {
        this.h = new tm(0, strArr);
    }

    public final ed3 b() {
        LinkedHashMap linkedHashMap = this.j;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(uj1.j0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            bz2 bz2Var = ((cd) entry.getValue()).c;
            if (bz2Var == null) {
                ya.i("Required value was null.");
                return null;
            }
            linkedHashMap2.put(key, bz2Var);
        }
        LinkedHashMap p0 = tj1.p0(this.i, linkedHashMap2);
        Iterator it = p0.entrySet().iterator();
        while (it.hasNext()) {
            jf jfVar = (jf) ((Map.Entry) it.next()).getValue();
            jfVar.getClass();
            jfVar.g = r32.h;
            jfVar.d = this.b;
            jfVar.c = true;
        }
        return new ed3(new wk0(6, this), pa3.F(this.a), this.e, this.d, this.f, this.h, this.g, us.G0(p0.values()));
    }

    public final LinkedHashMap c() {
        return this.e;
    }

    public final View d(Context context, xa xaVar, Throwable th) {
        StringBuilder sb = new StringBuilder("Couldn't create view of type ");
        p71 p71Var = this.a;
        sb.append(p71Var);
        Log.e("ExpoModulesCore", sb.toString(), th);
        di1 di1Var = (di1) xaVar.n.getValue();
        if (di1Var != null) {
            di1Var.a(bi1.Error, String.valueOf(th.getMessage()), th);
        }
        if (ViewGroup.class.isAssignableFrom(pa3.F(p71Var))) {
            context.getClass();
            return new yd0(context);
        }
        context.getClass();
        return new je0(context);
    }

    public final void e(y63 y63Var) {
        this.f = y63Var;
    }

    public final void f(y63 y63Var) {
        this.g = y63Var;
    }
}
