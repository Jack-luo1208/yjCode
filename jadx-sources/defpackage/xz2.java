package defpackage;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xz2 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ yz2 i;

    public /* synthetic */ xz2(yz2 yz2Var, int i) {
        this.h = i;
        this.i = yz2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x009e, code lost:
    
        if (r4 == 2) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c2, code lost:
    
        r4 = -16777216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bf, code lost:
    
        if (r4 == 32) goto L29;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.h
            yz2 r3 = r3.i
            switch(r0) {
                case 0: goto L5d;
                default: goto L7;
            }
        L7:
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r4.getClass()
            xa r3 = r3.b()
            android.app.Activity r3 = r3.d()
            android.view.Window r3 = r3.getWindow()
            android.view.View r3 = r3.getDecorView()
            android.graphics.drawable.Drawable r3 = r3.getBackground()
            boolean r4 = r3 instanceof android.graphics.drawable.ColorDrawable
            if (r4 == 0) goto L5b
            android.graphics.drawable.ColorDrawable r3 = (android.graphics.drawable.ColorDrawable) r3
            android.graphics.drawable.Drawable r3 = r3.mutate()
            r3.getClass()
            android.graphics.drawable.ColorDrawable r3 = (android.graphics.drawable.ColorDrawable) r3
            int r3 = r3.getColor()
            int r4 = android.graphics.Color.red(r3)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r0 = android.graphics.Color.green(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r3 = android.graphics.Color.blue(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r0, r3}
            r4 = 3
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            java.lang.String r4 = "#%02x%02x%02x"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            goto L5c
        L5b:
            r3 = 0
        L5c:
            return r3
        L5d:
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r4.getClass()
            r0 = 0
            r4 = r4[r0]
            java.lang.Integer r4 = (java.lang.Integer) r4
            java.lang.String r0 = "expoRootBackgroundColor"
            if (r4 == 0) goto L7f
            int r1 = r4.intValue()
            android.content.SharedPreferences r2 = defpackage.yz2.d(r3)
            android.content.SharedPreferences$Editor r2 = r2.edit()
            android.content.SharedPreferences$Editor r0 = r2.putInt(r0, r1)
            r0.apply()
            goto L8e
        L7f:
            android.content.SharedPreferences r1 = defpackage.yz2.d(r3)
            android.content.SharedPreferences$Editor r1 = r1.edit()
            android.content.SharedPreferences$Editor r0 = r1.remove(r0)
            r0.apply()
        L8e:
            if (r4 == 0) goto L95
            int r4 = r4.intValue()
            goto Lc6
        L95:
            int r4 = defpackage.l8.i
            r0 = -1
            if (r4 == r0) goto La1
            r1 = 1
            if (r4 == r1) goto Lc5
            r1 = 2
            if (r4 == r1) goto Lc2
            goto Lc5
        La1:
            xa r4 = r3.b()
            dj1 r4 = r4.b
            com.facebook.react.bridge.ReactApplicationContext r4 = r4.f()
            r1 = 16
            if (r4 == 0) goto Lcc
            android.content.res.Resources r4 = r4.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            int r4 = r4.uiMode
            r4 = r4 & 48
            if (r4 == r1) goto Lc5
            r1 = 32
            if (r4 == r1) goto Lc2
            goto Lc5
        Lc2:
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            goto Lc6
        Lc5:
            r4 = r0
        Lc6:
            defpackage.yz2.e(r3, r4)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        Lcc:
            bs r3 = new bs
            r3.<init>(r1)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz2.invoke(java.lang.Object):java.lang.Object");
    }
}
