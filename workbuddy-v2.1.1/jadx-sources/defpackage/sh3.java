package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class sh3 {
    public static final wh3 b;
    public final wh3 a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 36 ? new ih3() : i >= 35 ? new hh3() : i >= 34 ? new gh3() : i >= 31 ? new fh3() : i >= 30 ? new eh3() : i >= 29 ? new dh3() : new bh3()).b().a.a().a.b().a.c();
    }

    public sh3(wh3 wh3Var) {
        this.a = wh3Var;
    }

    public wh3 a() {
        return this.a;
    }

    public wh3 b() {
        return this.a;
    }

    public wh3 c() {
        return this.a;
    }

    public void d(View view) {
    }

    public List<Rect> e(int i) {
        return Collections.EMPTY_LIST;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh3)) {
            return false;
        }
        sh3 sh3Var = (sh3) obj;
        return r() == sh3Var.r() && q() == sh3Var.q() && Objects.equals(l(), sh3Var.l()) && Objects.equals(j(), sh3Var.j()) && Objects.equals(g(), sh3Var.g());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public l80 g() {
        return null;
    }

    public m01 h(int i) {
        return m01.e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(r()), Boolean.valueOf(q()), l(), j(), g());
    }

    public m01 i() {
        return l();
    }

    public m01 j() {
        return m01.e;
    }

    public m01 k() {
        return l();
    }

    public m01 l() {
        return m01.e;
    }

    public m01 m() {
        return l();
    }

    public void n(View view) {
    }

    public void o() {
    }

    public wh3 p(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean q() {
        return false;
    }

    public boolean r() {
        return false;
    }

    public boolean s(int i) {
        return true;
    }

    public void t(n80 n80Var) {
    }

    public void u(m01[] m01VarArr) {
    }

    public void v(wh3 wh3Var) {
    }

    public void w(m01 m01Var) {
    }

    public void x(int i) {
    }

    public void y(Rect[][] rectArr) {
    }

    public void z(Rect[][] rectArr) {
    }
}
