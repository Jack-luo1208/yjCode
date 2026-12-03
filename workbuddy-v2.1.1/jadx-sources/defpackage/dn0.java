package defpackage;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import com.facebook.react.bridge.ReactApplicationContext;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dn0 implements fn0 {
    public final String a;
    public final ReactApplicationContext b;

    public dn0(ReactApplicationContext reactApplicationContext, String str) {
        this.a = str;
        this.b = reactApplicationContext;
    }

    @Override // defpackage.fn0
    public final Typeface a() {
        Typeface createFromAsset = Typeface.createFromAsset(this.b.getAssets(), this.a);
        createFromAsset.getClass();
        return createFromAsset;
    }

    @Override // defpackage.fn0
    public final Font.Builder b() {
        sa2.A();
        return n90.g(this.b.getAssets(), this.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (defpackage.hn0.a(r1) != null) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004a A[Catch: all -> 0x0052, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:3:0x000c, B:5:0x0017, B:7:0x0020, B:10:0x0022, B:15:0x003f, B:25:0x004a), top: B:2:0x000c }] */
    @Override // defpackage.fn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.nio.ByteBuffer c() {
        /*
            r5 = this;
            com.facebook.react.bridge.ReactApplicationContext r0 = r5.b
            android.content.res.AssetManager r0 = r0.getAssets()
            java.lang.String r5 = r5.a
            java.io.InputStream r5 = r0.open(r5)
            r5.getClass()     // Catch: java.lang.Throwable -> L52
            r0 = 4092(0xffc, float:5.734E-42)
            byte[] r1 = new byte[r0]     // Catch: java.lang.Throwable -> L52
            r2 = 0
            r3 = r2
        L15:
            if (r3 >= r0) goto L22
            int r4 = 4092 - r3
            int r4 = r5.read(r1, r3, r4)     // Catch: java.lang.Throwable -> L52
            if (r4 >= 0) goto L20
            goto L22
        L20:
            int r3 = r3 + r4
            goto L15
        L22:
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r1, r2, r3)     // Catch: java.lang.Throwable -> L52
            r0.getClass()     // Catch: java.lang.Throwable -> L52
            int[] r1 = defpackage.hn0.a     // Catch: java.lang.Throwable -> L52
            java.nio.ByteBuffer r1 = r0.duplicate()     // Catch: java.lang.Throwable -> L52
            java.nio.ByteOrder r3 = java.nio.ByteOrder.BIG_ENDIAN     // Catch: java.lang.Throwable -> L52
            java.nio.ByteBuffer r1 = r1.order(r3)     // Catch: java.lang.Throwable -> L52
            int r3 = r1.limit()     // Catch: java.lang.Throwable -> L52
            r4 = 12
            if (r3 >= r4) goto L3e
            goto L46
        L3e:
            r3 = 1
            java.lang.Integer r1 = defpackage.hn0.a(r1)     // Catch: java.lang.IndexOutOfBoundsException -> L45 java.lang.Throwable -> L52
            if (r1 == 0) goto L46
        L45:
            r2 = r3
        L46:
            if (r2 != 0) goto L4a
            r0 = 0
            goto L4e
        L4a:
            java.nio.ByteBuffer r0 = defpackage.n20.d0(r0, r5)     // Catch: java.lang.Throwable -> L52
        L4e:
            r5.close()
            return r0
        L52:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L54
        L54:
            r1 = move-exception
            defpackage.wu1.h(r5, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn0.c():java.nio.ByteBuffer");
    }
}
