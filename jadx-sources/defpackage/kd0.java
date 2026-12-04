package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class kd0 {
    public final TextInputLayout a;
    public final jd0 b;
    public final Context c;
    public final CheckableImageButton d;

    public kd0(jd0 jd0Var) {
        this.a = jd0Var.h;
        this.b = jd0Var;
        this.c = jd0Var.getContext();
        this.d = jd0Var.n;
    }

    public void a() {
    }

    public void b() {
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public AccessibilityManager.TouchExplorationStateChangeListener h() {
        return null;
    }

    public boolean i(int i) {
        return true;
    }

    public boolean j() {
        return this instanceof xa0;
    }

    public boolean k() {
        return false;
    }

    public void l(EditText editText) {
    }

    public void m(b2 b2Var) {
    }

    public void n(AccessibilityEvent accessibilityEvent) {
    }

    public void o(boolean z) {
    }

    public final void p() {
        this.b.f(false);
    }

    public void q() {
    }

    public void r() {
    }
}
