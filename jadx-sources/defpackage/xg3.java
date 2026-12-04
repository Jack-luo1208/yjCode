package defpackage;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xg3 extends WindowInsetsAnimation$Callback {
    public final tg3 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public xg3(tg3 tg3Var) {
        super(tg3Var.getDispatchMode());
        this.d = new HashMap();
        this.a = tg3Var;
    }

    public final ah3 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        ah3 ah3Var = (ah3) hashMap.get(windowInsetsAnimation);
        if (ah3Var != null) {
            return ah3Var;
        }
        ah3 ah3Var2 = new ah3(0, null, 0L);
        ah3Var2.a = new yg3(windowInsetsAnimation);
        hashMap.put(windowInsetsAnimation, ah3Var2);
        return ah3Var2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.onEnd(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.onPrepare(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        float fraction;
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation l = r1.l(list.get(size));
            ah3 a = a(l);
            fraction = l.getFraction();
            a.a.d(fraction);
            this.c.add(a);
        }
        return this.a.onProgress(wh3.g(null, windowInsets), this.b).f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        sg3 onStart = this.a.onStart(a(windowInsetsAnimation), new sg3(bounds));
        onStart.getClass();
        r1.p();
        return r1.j(onStart.a.d(), onStart.b.d());
    }
}
