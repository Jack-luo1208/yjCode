package defpackage;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class m23 {
    public static final yz a = new yz(3);
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    public static final void a(Spannable spannable, float f, float f2, kj3 kj3Var, float f3, int i, boolean z, int i2, int i3, Layout.Alignment alignment, int i4, TextPaint textPaint) {
        int i5;
        int i6;
        Spannable spannable2 = spannable;
        TextPaint textPaint2 = textPaint;
        alignment.getClass();
        textPaint2.getClass();
        BoringLayout.Metrics k = k(spannable2, textPaint2);
        int c0 = (int) (Float.isNaN(f3) ? jo0.c0(4.0f) : f3);
        int i7 = 0;
        Class<w52> cls = w52.class;
        e0 F = wa2.F((w52[]) spannable2.getSpans(0, spannable2.length(), cls));
        int i8 = c0;
        while (F.hasNext()) {
            i8 = Math.max(i8, ((w52) F.next()).getSize());
        }
        int i9 = i8;
        int i10 = c0;
        while (true) {
            int i11 = ((i10 + i8) + 1) / 2;
            float f4 = i11 / i9;
            textPaint2.setTextSize(Math.max((int) (textPaint2.getTextSize() * f4), c0));
            e0 F2 = wa2.F((w52[]) spannable2.getSpans(i7, spannable2.length(), cls));
            while (F2.hasNext()) {
                w52 w52Var = (w52) F2.next();
                spannable2.setSpan(new w52(Math.max((int) (w52Var.getSize() * f4), c0)), spannable2.getSpanStart(w52Var), spannable2.getSpanEnd(w52Var), spannable2.getSpanFlags(w52Var));
                spannable2.removeSpan(w52Var);
            }
            if (k != null) {
                k = k(spannable2, textPaint2);
            }
            int i12 = i8;
            int i13 = i10;
            Class<w52> cls2 = cls;
            Layout e = e(spannable2, k, f, kj3.i, z, i2, i3, alignment, i4, null, -1, textPaint2);
            if (i13 == i12) {
                return;
            }
            if (spannable.length() == 1) {
                i5 = 0;
                if (e.getLineWidth(0) > f) {
                    i6 = 1;
                    int i14 = (kj3Var != kj3.h || ((float) e.getHeight()) <= f2) ? i5 : 1;
                    int i15 = (i != -1 || i == 0 || e.getLineCount() <= i) ? i5 : 1;
                    if (i11 > c0 || (i15 == 0 && i14 == 0 && i6 == 0)) {
                        i13 = i11;
                        i8 = i12;
                    } else {
                        i8 = i12 - i13 == 1 ? i13 : i11;
                    }
                    cls = cls2;
                    textPaint2 = textPaint;
                    i9 = i11;
                    i10 = i13;
                    i7 = i5;
                    spannable2 = spannable;
                }
            } else {
                i5 = 0;
            }
            i6 = i5;
            if (kj3Var != kj3.h) {
            }
            if (i != -1) {
            }
            if (i11 > c0) {
            }
            i13 = i11;
            i8 = i12;
            cls = cls2;
            textPaint2 = textPaint;
            i9 = i11;
            i10 = i13;
            i7 = i5;
            spannable2 = spannable;
        }
    }

    public static float b(Layout layout, float f, kj3 kj3Var, int i) {
        if (kj3Var != kj3.i) {
            float lineBottom = layout.getLineBottom(i - 1);
            if (kj3Var != kj3.j || lineBottom <= f) {
                return lineBottom;
            }
        }
        return f;
    }

    public static int c(Layout layout, int i) {
        return (i == -1 || i == 0) ? layout.getLineCount() : Math.min(i, layout.getLineCount());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.kv d(android.text.Spannable r18, android.text.TextPaint r19, defpackage.mj1 r20, defpackage.mj1 r21, float r22, defpackage.kj3 r23, float r24, defpackage.kj3 r25) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m23.d(android.text.Spannable, android.text.TextPaint, mj1, mj1, float, kj3, float, kj3):kv");
    }

    public static Layout e(Spannable spannable, BoringLayout.Metrics metrics, float f, kj3 kj3Var, boolean z, int i, int i2, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, TextPaint textPaint) {
        if (metrics != null && (kj3Var == kj3.h || metrics.width <= ((float) Math.floor(f)))) {
            BoringLayout make = BoringLayout.make(spannable, textPaint, kj3Var == kj3.i ? (int) Math.ceil(f) : metrics.width, alignment, 1.0f, 0.0f, metrics, z);
            make.getClass();
            return make;
        }
        int ceil = (int) Math.ceil(Layout.getDesiredWidth(spannable, textPaint));
        int ordinal = kj3Var.ordinal();
        if (ordinal == 1) {
            ceil = (int) Math.ceil(f);
        } else if (ordinal == 2) {
            ceil = Math.min(ceil, (int) Math.floor(f));
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, ceil).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z).setBreakStrategy(i).setHyphenationFrequency(i2);
        hyphenationFrequency.getClass();
        if (i4 != -1 && i4 != 0) {
            hyphenationFrequency.setEllipsize(truncateAt).setMaxLines(i4);
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            hyphenationFrequency.setJustificationMode(i3);
        }
        if (i5 >= 28) {
            hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
        }
        StaticLayout build = hyphenationFrequency.build();
        build.getClass();
        return build;
    }

    public static Layout f(AssetManager assetManager, int i, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, kj3 kj3Var, float f2, kj3 kj3Var2, vc2 vc2Var, d23 d23Var) {
        TextPaint textPaint;
        Spannable h = h(assetManager, i, readableMapBuffer, vc2Var, d23Var);
        if (readableMapBuffer.a(3)) {
            textPaint = ((mc2[]) h.getSpans(0, 0, mc2.class))[0].h;
        } else {
            v13 t = bq1.t(readableMapBuffer.e(4));
            Object obj = a.get();
            if (obj == null) {
                w82.r("Required value was null.");
                return null;
            }
            TextPaint textPaint2 = (TextPaint) obj;
            textPaint2.setTypeface(null);
            textPaint2.setTextSize(12.0f);
            textPaint2.setFakeBoldText(false);
            textPaint2.setTextSkewX(0.0f);
            q(textPaint2, t, assetManager, i);
            textPaint = textPaint2;
        }
        return (Layout) d(h, textPaint, readableMapBuffer, readableMapBuffer2, f, kj3Var, f2, kj3Var2).c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x0340, code lost:
    
        if (r0 == r7) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x036c, code lost:
    
        if (r14.b == false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x036e, code lost:
    
        r0 = r14.x;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0370, code lost:
    
        if (r0 == null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0372, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.w72(r0.intValue())));
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0385, code lost:
    
        if (r14.e == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0387, code lost:
    
        r0 = r14.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0389, code lost:
    
        if (r0 == null) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x038b, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.r62(r0.intValue())));
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03a2, code lost:
    
        if (java.lang.Float.isNaN(r14.f) != false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03a4, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.fa2(r14.f)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x03bb, code lost:
    
        if (java.lang.Float.isNaN(r14.a()) != false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x03bd, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.cz(r14.a())));
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x03ce, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.w52(r14.g)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x03e0, code lost:
    
        if (r14.s != (-1)) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03e4, code lost:
    
        if (r14.t != (-1)) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x03e8, code lost:
    
        if (r14.w != null) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x03ec, code lost:
    
        if (r14.u == null) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03ef, code lost:
    
        r25 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x041d, code lost:
    
        if (r14.l == false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x041f, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.wc2(r14.n, r14.o)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0432, code lost:
    
        if (r14.m == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0434, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.tb2(r14.n, r14.o)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0449, code lost:
    
        if (r14.z != 0.0f) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x044f, code lost:
    
        if (r14.A != 0.0f) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0455, code lost:
    
        if (r14.B != 0.0f) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x047b, code lost:
    
        if (java.lang.Float.isNaN(r14.a) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x047d, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.dz(r14.a)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0490, code lost:
    
        if (r3.enablePreparedTextLayout() == false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0492, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.x72(r9)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x049f, code lost:
    
        if (r45 == null) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x04a1, code lost:
    
        r45[r9] = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x04a4, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.dc2(r15)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x045e, code lost:
    
        if (android.graphics.Color.alpha(r14.C) == 0) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0460, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.tq2(r14.z, r14.A, r14.B, r14.C)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x03f2, code lost:
    
        r25 = r1;
        r3.add(new defpackage.kq2(r12, r13, new defpackage.gz(r14.s, r14.t, r14.v, r14.w, r14.u, r41, r42)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x034d, code lost:
    
        if (r3.enablePreparedTextLayout() == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x034f, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.l92(r9)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x035d, code lost:
    
        r3.add(new defpackage.kq2(r12, r13, new defpackage.w62(r15)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0347, code lost:
    
        if (r14.p == r1) goto L146;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04dd A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v81, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r44v0, types: [vc2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.text.Spannable g(android.content.res.AssetManager r41, int r42, defpackage.mj1 r43, defpackage.vc2 r44, int[] r45, defpackage.d23 r46) {
        /*
            Method dump skipped, instructions count: 1383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m23.g(android.content.res.AssetManager, int, mj1, vc2, int[], d23):android.text.Spannable");
    }

    public static Spannable h(AssetManager assetManager, int i, mj1 mj1Var, vc2 vc2Var, d23 d23Var) {
        mj1Var.getClass();
        if (!mj1Var.a(3)) {
            return g(assetManager, i, mj1Var.e(2), vc2Var, null, d23Var);
        }
        Object obj = b.get(Integer.valueOf(mj1Var.getInt(3)));
        if (obj != null) {
            return (Spannable) obj;
        }
        w82.r("Required value was null.");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.text.Layout.Alignment i(defpackage.mj1 r3, android.text.Spannable r4, java.lang.String r5) {
        /*
            boolean r3 = l(r3)
            android.text.TextDirectionHeuristic r0 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            int r1 = r4.length()
            r2 = 0
            boolean r4 = r0.isRtl(r4, r2, r1)
            if (r3 == r4) goto L12
            r2 = 1
        L12:
            if (r2 == 0) goto L17
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L19
        L17:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_NORMAL
        L19:
            if (r5 != 0) goto L1c
            goto L52
        L1c:
            int r4 = r5.hashCode()
            r0 = -1364013995(0xffffffffaeb2cc55, float:-8.1307995E-11)
            if (r4 == r0) goto L4a
            r0 = 100571(0x188db, float:1.4093E-40)
            if (r4 == r0) goto L39
            r0 = 108511772(0x677c21c, float:4.6598146E-35)
            if (r4 == r0) goto L30
            goto L52
        L30:
            java.lang.String r4 = "right"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L42
            goto L52
        L39:
            java.lang.String r4 = "end"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L42
            goto L52
        L42:
            if (r2 == 0) goto L47
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_NORMAL
            return r3
        L47:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            return r3
        L4a:
            java.lang.String r4 = "center"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L53
        L52:
            return r3
        L53:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_CENTER
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m23.i(mj1, android.text.Spannable, java.lang.String):android.text.Layout$Alignment");
    }

    public static String j(mj1 mj1Var) {
        if (!mj1Var.a(2)) {
            return null;
        }
        mj1 e = mj1Var.e(2);
        if (e.getJ() == 0) {
            return null;
        }
        mj1 e2 = e.e(0).e(5);
        if (e2.a(12)) {
            return e2.getString(12);
        }
        return null;
    }

    public static BoringLayout.Metrics k(Spannable spannable, TextPaint textPaint) {
        BoringLayout.Metrics isBoring;
        if (Build.VERSION.SDK_INT < 33) {
            isBoring = BoringLayout.isBoring(spannable, textPaint);
        } else {
            TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            isBoring = BoringLayout.isBoring(spannable, textPaint, TextDirectionHeuristics.FIRSTSTRONG_LTR, true, null);
        }
        if (isBoring == null || isBoring.width < 0) {
            return null;
        }
        return isBoring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        if (r3.equals("ltr") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (r3.equals("undefined") != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean l(defpackage.mj1 r3) {
        /*
            r3.getClass()
            r0 = 2
            boolean r1 = r3.a(r0)
            r2 = 0
            if (r1 != 0) goto Lc
            goto L6b
        Lc:
            mj1 r3 = r3.e(r0)
            int r0 = r3.getJ()
            if (r0 != 0) goto L17
            goto L6b
        L17:
            mj1 r3 = r3.e(r2)
            r0 = 5
            mj1 r3 = r3.e(r0)
            r0 = 23
            boolean r1 = r3.a(r0)
            if (r1 != 0) goto L29
            goto L6b
        L29:
            java.lang.String r3 = r3.getString(r0)
            if (r3 == 0) goto L6b
            int r0 = r3.hashCode()
            r1 = -1038130864(0xffffffffc21f6150, float:-39.84503)
            if (r0 == r1) goto L57
            r1 = 107498(0x1a3ea, float:1.50637E-40)
            if (r0 == r1) goto L4e
            r1 = 113258(0x1ba6a, float:1.58708E-40)
            if (r0 == r1) goto L43
            goto L60
        L43:
            java.lang.String r0 = "rtl"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
            goto L60
        L4c:
            r3 = 1
            return r3
        L4e:
            java.lang.String r0 = "ltr"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L6b
            goto L60
        L57:
            java.lang.String r0 = "undefined"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L60
            goto L6b
        L60:
            java.lang.String r0 = "Invalid layoutDirection: "
            java.lang.String r3 = r0.concat(r3)
            java.lang.String r0 = "ReactNative"
            defpackage.wg0.t(r0, r3)
        L6b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m23.l(mj1):boolean");
    }

    public static JavaOnlyArray m(JSONArray jSONArray) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            obj.getClass();
            if (obj.equals(JSONObject.NULL)) {
                javaOnlyArray.pushNull();
            } else if (obj instanceof Boolean) {
                javaOnlyArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Number) {
                javaOnlyArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                javaOnlyArray.pushString((String) obj);
            } else if (obj instanceof JSONObject) {
                javaOnlyArray.pushMap(n((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                javaOnlyArray.pushArray(m((JSONArray) obj));
            } else {
                wg0.t("ReactNative", "Unsupported text effect prop type: ".concat(obj.getClass().getName()));
            }
        }
        return javaOnlyArray;
    }

    public static JavaOnlyMap n(JSONObject jSONObject) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            next.getClass();
            Object obj = jSONObject.get(next);
            obj.getClass();
            if (obj.equals(JSONObject.NULL)) {
                javaOnlyMap.putNull(next);
            } else if (obj instanceof Boolean) {
                javaOnlyMap.putBoolean(next, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Number) {
                javaOnlyMap.putDouble(next, ((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                javaOnlyMap.putString(next, (String) obj);
            } else if (obj instanceof JSONObject) {
                javaOnlyMap.putMap(next, n((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                javaOnlyMap.putArray(next, m((JSONArray) obj));
            } else {
                wg0.t("ReactNative", "Unsupported text effect prop type for key " + next + ": " + obj.getClass().getName());
            }
        }
        return javaOnlyMap;
    }

    public static JavaOnlyMap o(String str) {
        if (str == null) {
            return null;
        }
        try {
            return n(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r9 >= (r8.getEllipsisStart(r1) + r8.getLineStart(r1))) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int p(android.text.Layout r8, android.text.Spanned r9, int r10, int r11, float r12, defpackage.j23 r13) {
        /*
            int r0 = r9.length()
            java.lang.Class<e23> r1 = defpackage.e23.class
            int r0 = r9.nextSpanTransition(r11, r0, r1)
            java.lang.Object[] r11 = r9.getSpans(r11, r0, r1)
            e23[] r11 = (defpackage.e23[]) r11
            int r1 = r11.length
            r2 = 0
            if (r1 != 0) goto L17
            r13.a = r2
            return r0
        L17:
            int r1 = r11.length
            r3 = 1
            if (r1 != r3) goto L1d
            r1 = r3
            goto L1e
        L1d:
            r1 = r2
        L1e:
            defpackage.f73.g(r1)
            r11 = r11[r2]
            int r9 = r9.getSpanStart(r11)
            int r1 = r8.getLineForOffset(r9)
            int r4 = r8.getEllipsisCount(r1)
            if (r4 <= 0) goto L33
            r4 = r3
            goto L34
        L33:
            r4 = r2
        L34:
            if (r1 > r10) goto L6f
            if (r4 == 0) goto L44
            int r10 = r8.getLineStart(r1)
            int r4 = r8.getEllipsisStart(r1)
            int r4 = r4 + r10
            if (r9 < r4) goto L44
            goto L6f
        L44:
            int r10 = r11.h
            float r10 = (float) r10
            int r4 = r11.i
            float r4 = (float) r4
            boolean r5 = r8.isRtlCharAt(r9)
            int r6 = r8.getParagraphDirection(r1)
            r7 = -1
            if (r6 != r7) goto L56
            r2 = r3
        L56:
            if (r2 != r5) goto L5d
            float r9 = r8.getPrimaryHorizontal(r9)
            goto L61
        L5d:
            float r9 = r8.getSecondaryHorizontal(r9)
        L61:
            if (r5 == 0) goto L64
            float r9 = r9 - r10
        L64:
            int r8 = r8.getLineBaseline(r1)
            float r8 = (float) r8
            float r8 = r8 - r4
            r13.b = r8
            r13.c = r9
            goto L75
        L6f:
            r8 = 2143289344(0x7fc00000, float:NaN)
            r13.b = r8
            r13.c = r8
        L75:
            float r8 = r13.b
            float r8 = r8 + r12
            r13.b = r8
            r13.a = r3
            int r8 = r11.h
            float r8 = (float) r8
            r13.d = r8
            int r8 = r11.i
            float r8 = (float) r8
            r13.e = r8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m23.p(android.text.Layout, android.text.Spanned, int, int, float, j23):int");
    }

    public static void q(TextPaint textPaint, v13 v13Var, AssetManager assetManager, int i) {
        String fontVariationSettings;
        int i2 = v13Var.g;
        if (i2 != -1) {
            textPaint.setTextSize(i2);
        }
        int i3 = v13Var.s;
        if (i3 == -1 && v13Var.t == -1 && v13Var.w == null && v13Var.u == null) {
            Typeface b2 = m83.b(null, i);
            if (b2 != null) {
                textPaint.setTypeface(b2);
            }
        } else {
            Typeface c = m83.c(null, i3, v13Var.t, v13Var.u, assetManager);
            textPaint.setTypeface(m83.b(c, i));
            int i4 = v13Var.s;
            if (i4 != -1 && i4 != c.getStyle()) {
                int i5 = (~c.getStyle()) & v13Var.s;
                textPaint.setFakeBoldText((i5 & 1) != 0);
                textPaint.setTextSkewX((i5 & 2) != 0 ? -0.25f : 0.0f);
            }
        }
        String str = v13Var.w;
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        try {
            fontVariationSettings = textPaint.getFontVariationSettings();
            if (fontVariationSettings != null && str != null) {
                textPaint.setFontVariationSettings(null);
            }
            textPaint.setFontVariationSettings(str);
        } catch (IllegalArgumentException e) {
            textPaint.setFontVariationSettings(null);
            wg0.u("ReactNative", "Invalid fontVariationSettings: " + str, e);
        }
    }
}
