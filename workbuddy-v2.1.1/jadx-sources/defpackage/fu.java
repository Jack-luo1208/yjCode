package defpackage;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fu extends LayerDrawable {
    public final Context h;
    public final Drawable i;
    public final List j;
    public final se k;
    public final te l;
    public final mi m;
    public final Drawable n;
    public final List o;
    public final ev1 p;
    public tw2 q;
    public oi r;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public fu(android.content.Context r3, android.graphics.drawable.Drawable r4, java.util.List r5, defpackage.se r6, defpackage.te r7, defpackage.mi r8, android.graphics.drawable.Drawable r9, java.util.List r10, defpackage.ev1 r11, defpackage.tw2 r12, defpackage.oi r13) {
        /*
            r2 = this;
            r3.getClass()
            r5.getClass()
            r10.getClass()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r4 == 0) goto L13
            r0.add(r4)
        L13:
            vj1 r1 = new vj1
            r1.<init>(r5)
            r0.addAll(r1)
            if (r6 == 0) goto L20
            r0.add(r6)
        L20:
            if (r7 == 0) goto L25
            r0.add(r7)
        L25:
            if (r8 == 0) goto L2a
            r0.add(r8)
        L2a:
            if (r9 == 0) goto L2f
            r0.add(r9)
        L2f:
            vj1 r1 = new vj1
            r1.<init>(r10)
            r0.addAll(r1)
            if (r11 == 0) goto L3c
            r0.add(r11)
        L3c:
            r1 = 0
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            android.graphics.drawable.Drawable[] r0 = (android.graphics.drawable.Drawable[]) r0
            r2.<init>(r0)
            r2.h = r3
            r2.i = r4
            r2.j = r5
            r2.k = r6
            r2.l = r7
            r2.m = r8
            r2.n = r9
            r2.o = r10
            r2.p = r11
            r2.q = r12
            r2.r = r13
            r3 = 1
            r2.setPaddingMode(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu.<init>(android.content.Context, android.graphics.drawable.Drawable, java.util.List, se, te, mi, android.graphics.drawable.Drawable, java.util.List, ev1, tw2, oi):void");
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.getClass();
        oi oiVar = this.r;
        if (oiVar == null || !oiVar.b()) {
            outline.setRect(getBounds());
            return;
        }
        Path path = new Path();
        oi oiVar2 = this.r;
        Context context = this.h;
        hu c = oiVar2 != null ? oiVar2.c(getLayoutDirection(), context, getBounds().width(), getBounds().height()) : null;
        tw2 tw2Var = this.q;
        RectF I = tw2Var != null ? tw2Var.I(context, getLayoutDirection()) : null;
        if (c != null) {
            rx rxVar = c.c;
            rx rxVar2 = c.d;
            rx rxVar3 = c.b;
            rx rxVar4 = c.a;
            path.addRoundRect(new RectF(getBounds()), new float[]{jo0.c0(rxVar4.a + (I != null ? I.left : 0.0f)), jo0.c0(rxVar4.b + (I != null ? I.top : 0.0f)), jo0.c0(rxVar3.a + (I != null ? I.right : 0.0f)), jo0.c0(rxVar3.b + (I != null ? I.top : 0.0f)), jo0.c0(rxVar2.a + (I != null ? I.right : 0.0f)), jo0.c0(rxVar2.b + (I != null ? I.bottom : 0.0f)), jo0.c0(rxVar.a + (I != null ? I.left : 0.0f)), jo0.c0(rxVar.b + (I != null ? I.bottom : 0.0f))}, Path.Direction.CW);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(path);
        } else {
            outline.setConvexPath(path);
        }
    }
}
