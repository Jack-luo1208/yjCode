package defpackage;

import android.R;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class b9 extends du implements d8 {
    public z8 k;
    public final a9 l;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [a9] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b9(android.view.ContextThemeWrapper r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 2130968998(0x7f0401a6, float:1.7546665E38)
            if (r6 != 0) goto L15
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L16
        L15:
            r2 = r6
        L16:
            r4.<init>(r5, r2)
            a9 r2 = new a9
            r2.<init>()
            r4.l = r2
            l8 r4 = r4.e()
            if (r6 != 0) goto L34
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L34:
            r5 = r4
            z8 r5 = (defpackage.z8) r5
            r5.a0 = r6
            r4.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b9.<init>(android.view.ContextThemeWrapper, int):void");
    }

    @Override // defpackage.du, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        z8 z8Var = (z8) e();
        z8Var.w();
        ((ViewGroup) z8Var.H.findViewById(R.id.content)).addView(view, layoutParams);
        z8Var.t.a(z8Var.s.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        e().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return wa2.p(this.l, getWindow().getDecorView(), this, keyEvent);
    }

    public final l8 e() {
        if (this.k == null) {
            k8 k8Var = l8.h;
            this.k = new z8(getContext(), getWindow(), this, this);
        }
        return this.k;
    }

    public final boolean f(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        z8 z8Var = (z8) e();
        z8Var.w();
        return z8Var.s.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        e().b();
    }

    @Override // defpackage.du, android.app.Dialog
    public void onCreate(Bundle bundle) {
        e().a();
        super.onCreate(bundle);
        e().d();
    }

    @Override // defpackage.du, android.app.Dialog
    public final void onStop() {
        super.onStop();
        z8 z8Var = (z8) e();
        z8Var.B();
        pa3 pa3Var = z8Var.u;
        if (pa3Var != null) {
            pa3Var.s0(false);
        }
    }

    @Override // defpackage.du, android.app.Dialog
    public void setContentView(int i) {
        d();
        e().i(i);
    }

    @Override // defpackage.du, android.app.Dialog
    public void setContentView(View view) {
        d();
        e().j(view);
    }

    @Override // defpackage.du, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        e().k(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        e().m(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().m(charSequence);
    }
}
