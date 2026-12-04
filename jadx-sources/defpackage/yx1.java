package defpackage;

import android.view.MotionEvent;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import java.util.List;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yx1 extends me0 {
    public static final my1 l = new my1(6);
    public MotionEvent e;
    public String f;
    public List h;
    public xx1 i;
    public List j;
    public short g = -1;
    public final Lazy k = n20.N(xe1.j, new c7(20, this));

    @Override // defpackage.me0
    public final void b(RCTModernEventEmitter rCTModernEventEmitter) {
        rCTModernEventEmitter.getClass();
        if (this.e == null) {
            ReactSoftExceptionLogger.logSoftException("yx1", new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"));
            return;
        }
        if (this.h == null) {
            this.h = l();
        }
        List<WritableMap> list = this.h;
        if (list == null) {
            return;
        }
        boolean z = list.size() > 1;
        for (WritableMap writableMap : list) {
            if (z) {
                writableMap = writableMap.copy();
            }
            int i = this.b;
            String str = this.f;
            if (str == null) {
                a21.Z("_eventName");
                throw null;
            }
            rCTModernEventEmitter.receiveEvent(i, str, writableMap);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
    
        if (r9.equals("topPointerOut") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b3, code lost:
    
        r5 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0076, code lost:
    
        if (r9.equals("topPointerCancel") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009d, code lost:
    
        r5 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007f, code lost:
    
        if (r9.equals("topPointerUp") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
    
        if (r9.equals("topPointerOver") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0091, code lost:
    
        if (r9.equals("topPointerMove") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009a, code lost:
    
        if (r9.equals("topPointerDown") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
    
        if (r9.equals("topPointerLeave") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00af, code lost:
    
        if (r9.equals("topPointerEnter") == false) goto L58;
     */
    @Override // defpackage.me0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(com.facebook.react.uimanager.events.RCTModernEventEmitter r17) {
        /*
            r16 = this;
            r0 = r16
            r17.getClass()
            android.view.MotionEvent r1 = r0.e
            if (r1 != 0) goto L16
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"
            r0.<init>(r1)
            java.lang.String r1 = "yx1"
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException(r1, r0)
            return
        L16:
            java.util.List r1 = r0.h
            if (r1 != 0) goto L20
            java.util.List r1 = r0.l()
            r0.h = r1
        L20:
            java.util.List r1 = r0.h
            if (r1 != 0) goto L26
            goto Lc6
        L26:
            if (r1 == 0) goto Lc7
            int r2 = r1.size()
            r3 = 0
            r4 = 1
            if (r2 <= r4) goto L32
            r2 = r4
            goto L33
        L32:
            r2 = r3
        L33:
            java.util.Iterator r1 = r1.iterator()
        L37:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto Lc6
            java.lang.Object r5 = r1.next()
            com.facebook.react.bridge.WritableMap r5 = (com.facebook.react.bridge.WritableMap) r5
            if (r2 == 0) goto L49
            com.facebook.react.bridge.WritableMap r5 = r5.copy()
        L49:
            r12 = r5
            int r7 = r0.a
            int r8 = r0.b
            java.lang.String r9 = r0.f
            r5 = 0
            java.lang.String r6 = "_eventName"
            if (r9 == 0) goto Lc2
            short r11 = r0.g
            r10 = -1
            if (r11 == r10) goto L5c
            r10 = r4
            goto L5d
        L5c:
            r10 = r3
        L5d:
            if (r9 == 0) goto Lbe
            int r5 = r9.hashCode()
            switch(r5) {
                case -1786514288: goto La9;
                case -1780335505: goto La0;
                case -1304584214: goto L94;
                case -1304316135: goto L8b;
                case -1304250340: goto L82;
                case -1065042973: goto L79;
                case 383186882: goto L70;
                case 1343400710: goto L67;
                default: goto L66;
            }
        L66:
            goto Lb1
        L67:
            java.lang.String r5 = "topPointerOut"
            boolean r5 = r9.equals(r5)
            if (r5 != 0) goto Lb3
            goto Lb1
        L70:
            java.lang.String r5 = "topPointerCancel"
            boolean r5 = r9.equals(r5)
            if (r5 != 0) goto L9d
            goto Lb1
        L79:
            java.lang.String r5 = "topPointerUp"
            boolean r5 = r9.equals(r5)
            if (r5 != 0) goto L9d
            goto Lb1
        L82:
            java.lang.String r5 = "topPointerOver"
            boolean r5 = r9.equals(r5)
            if (r5 != 0) goto Lb3
            goto Lb1
        L8b:
            java.lang.String r5 = "topPointerMove"
            boolean r5 = r9.equals(r5)
            if (r5 != 0) goto Lb3
            goto Lb1
        L94:
            java.lang.String r5 = "topPointerDown"
            boolean r5 = r9.equals(r5)
            if (r5 != 0) goto L9d
            goto Lb1
        L9d:
            r5 = 3
        L9e:
            r13 = r5
            goto Lb5
        La0:
            java.lang.String r5 = "topPointerLeave"
            boolean r5 = r9.equals(r5)
            if (r5 != 0) goto Lb3
            goto Lb1
        La9:
            java.lang.String r5 = "topPointerEnter"
            boolean r5 = r9.equals(r5)
            if (r5 != 0) goto Lb3
        Lb1:
            r5 = 2
            goto L9e
        Lb3:
            r5 = 4
            goto L9e
        Lb5:
            long r14 = r0.c
            r6 = r17
            r6.receiveEvent(r7, r8, r9, r10, r11, r12, r13, r14)
            goto L37
        Lbe:
            defpackage.a21.Z(r6)
            throw r5
        Lc2:
            defpackage.a21.Z(r6)
            throw r5
        Lc6:
            return
        Lc7:
            java.lang.String r0 = "Required value was null."
            defpackage.w82.r(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.c(com.facebook.react.uimanager.events.RCTModernEventEmitter):void");
    }

    @Override // defpackage.me0
    public final short e() {
        return this.g;
    }

    @Override // defpackage.me0
    public final ke0 f() {
        return (ke0) this.k.getValue();
    }

    @Override // defpackage.me0
    public final String i() {
        String str = this.f;
        if (str != null) {
            return str;
        }
        a21.Z("_eventName");
        throw null;
    }

    @Override // defpackage.me0
    public final void k() {
        this.i = null;
        this.h = null;
        MotionEvent motionEvent = this.e;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.e = null;
        try {
            l.a(this);
        } catch (IllegalStateException e) {
            ReactSoftExceptionLogger.logSoftException("yx1", e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0091, code lost:
    
        return defpackage.zk2.w(m(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r3.equals("topPointerCancel") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r0 = new java.util.ArrayList();
        r3 = r5.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        if (r3 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0058, code lost:
    
        r1 = r3.getPointerCount();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
    
        if (r2 >= r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
    
        r0.add(m(r2));
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        defpackage.w82.r("Required value was null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        if (r3.equals("topClick") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003a, code lost:
    
        if (r3.equals("topPointerUp") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0043, code lost:
    
        if (r3.equals("topPointerOver") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004c, code lost:
    
        if (r3.equals("topPointerMove") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        if (r3.equals("topPointerDown") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007d, code lost:
    
        if (r3.equals("topPointerLeave") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        if (r3.equals("topPointerEnter") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r3.equals("topPointerOut") == false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List l() {
        /*
            r5 = this;
            android.view.MotionEvent r0 = r5.e
            r1 = 0
            java.lang.String r2 = "Required value was null."
            if (r0 == 0) goto L98
            int r0 = r0.getActionIndex()
            java.lang.String r3 = r5.f
            if (r3 == 0) goto L92
            int r4 = r3.hashCode()
            switch(r4) {
                case -1786514288: goto L80;
                case -1780335505: goto L77;
                case -1304584214: goto L6e;
                case -1304316135: goto L46;
                case -1304250340: goto L3d;
                case -1065042973: goto L34;
                case -992108237: goto L2b;
                case 383186882: goto L22;
                case 1343400710: goto L18;
                default: goto L16;
            }
        L16:
            goto L88
        L18:
            java.lang.String r2 = "topPointerOut"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L22:
            java.lang.String r0 = "topPointerCancel"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
            goto L88
        L2b:
            java.lang.String r2 = "topClick"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L34:
            java.lang.String r2 = "topPointerUp"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L3d:
            java.lang.String r2 = "topPointerOver"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L46:
            java.lang.String r0 = "topPointerMove"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
            goto L88
        L4f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.view.MotionEvent r3 = r5.e
            if (r3 == 0) goto L6a
            int r1 = r3.getPointerCount()
            r2 = 0
        L5d:
            if (r2 >= r1) goto L69
            com.facebook.react.bridge.WritableMap r3 = r5.m(r2)
            r0.add(r3)
            int r2 = r2 + 1
            goto L5d
        L69:
            return r0
        L6a:
            defpackage.w82.r(r2)
            return r1
        L6e:
            java.lang.String r2 = "topPointerDown"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L77:
            java.lang.String r2 = "topPointerLeave"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L80:
            java.lang.String r2 = "topPointerEnter"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
        L88:
            return r1
        L89:
            com.facebook.react.bridge.WritableMap r5 = r5.m(r0)
            java.util.List r5 = defpackage.zk2.w(r5)
            return r5
        L92:
            java.lang.String r5 = "_eventName"
            defpackage.a21.Z(r5)
            throw r1
        L98:
            defpackage.w82.r(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.l():java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0182, code lost:
    
        if (r7 != 16) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.react.bridge.WritableMap m(int r25) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.m(int):com.facebook.react.bridge.WritableMap");
    }
}
