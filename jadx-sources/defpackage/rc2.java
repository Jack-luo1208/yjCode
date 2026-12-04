package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rc2 {
    public final ArrayList a;

    /* JADX WARN: Code restructure failed: missing block: B:6:0x002d, code lost:
    
        if (r2 == r9.length()) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public rc2(android.text.Spanned r9) {
        /*
            r8 = this;
            r8.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r9.length()
            java.lang.Class<android.text.style.ClickableSpan> r2 = android.text.style.ClickableSpan.class
            r3 = 0
            java.lang.Object[] r1 = r9.getSpans(r3, r1, r2)
            android.text.style.ClickableSpan[] r1 = (android.text.style.ClickableSpan[]) r1
            r1.getClass()
            int r2 = r1.length
            r4 = 1
            if (r2 == r4) goto L1d
            goto L30
        L1d:
            r2 = r1[r3]
            int r5 = r9.getSpanStart(r2)
            int r2 = r9.getSpanEnd(r2)
            if (r5 != 0) goto L30
            int r5 = r9.length()
            if (r2 != r5) goto L30
            goto L79
        L30:
            int r2 = r1.length
            if (r2 <= r4) goto L3e
            v11 r2 = new v11
            r2.<init>(r4, r9)
            int r5 = r1.length
            if (r5 <= r4) goto L3e
            java.util.Arrays.sort(r1, r2)
        L3e:
            int r2 = r1.length
        L3f:
            if (r3 >= r2) goto L79
            r4 = r1[r3]
            int r5 = r9.getSpanStart(r4)
            int r4 = r9.getSpanEnd(r4)
            if (r5 == r4) goto L76
            if (r5 < 0) goto L76
            if (r4 < 0) goto L76
            int r6 = r9.length()
            if (r5 > r6) goto L76
            int r6 = r9.length()
            if (r4 <= r6) goto L5e
            goto L76
        L5e:
            qc2 r6 = new qc2
            r6.<init>()
            java.lang.CharSequence r7 = r9.subSequence(r5, r4)
            java.lang.String r7 = r7.toString()
            r6.a = r7
            r6.b = r5
            r6.c = r4
            r6.d = r3
            r0.add(r6)
        L76:
            int r3 = r3 + 1
            goto L3f
        L79:
            r8.a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc2.<init>(android.text.Spanned):void");
    }

    public final qc2 a(int i) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            qc2 qc2Var = (qc2) it.next();
            if (qc2Var.d == i) {
                return qc2Var;
            }
        }
        return null;
    }
}
