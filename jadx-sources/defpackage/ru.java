package defpackage;

import androidx.activity.b;
import com.swmansion.rnscreens.ScreenStackFragment;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ru {
    public boolean a = true;
    public boolean b;
    public Object c;
    public Object d;

    public su a() {
        return new su(this.a, this.b, (String[]) this.c, (String[]) this.d);
    }

    public void b(pp... ppVarArr) {
        if (!this.a) {
            ya.i("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(ppVarArr.length);
        for (pp ppVar : ppVarArr) {
            arrayList.add(ppVar.a);
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            ya.v("null cannot be cast to non-null type kotlin.Array<T>");
        } else {
            String[] strArr = (String[]) array;
            c((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    public void c(String... strArr) {
        if (!this.a) {
            ya.i("no cipher suites for cleartext connections");
            return;
        }
        if (strArr.length == 0) {
            ya.i("At least one cipher suite is required");
            return;
        }
        Object clone = strArr.clone();
        if (clone != null) {
            this.c = (String[]) clone;
        } else {
            ya.v("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        }
    }

    public void d() {
        b a;
        ScreenStackFragment screenStackFragment = (ScreenStackFragment) this.c;
        if (this.a || !this.b) {
            return;
        }
        x7 l = screenStackFragment.l();
        if (l != null && (a = l.a()) != null) {
            a.a(screenStackFragment, (ez) this.d);
        }
        this.a = true;
    }

    public void e(p33... p33VarArr) {
        if (!this.a) {
            ya.i("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(p33VarArr.length);
        for (p33 p33Var : p33VarArr) {
            arrayList.add(p33Var.h);
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            ya.v("null cannot be cast to non-null type kotlin.Array<T>");
        } else {
            String[] strArr = (String[]) array;
            f((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    public void f(String... strArr) {
        if (!this.a) {
            ya.i("no TLS versions for cleartext connections");
            return;
        }
        if (strArr.length == 0) {
            ya.i("At least one TLS version is required");
            return;
        }
        Object clone = strArr.clone();
        if (clone != null) {
            this.d = (String[]) clone;
        } else {
            ya.v("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        }
    }
}
