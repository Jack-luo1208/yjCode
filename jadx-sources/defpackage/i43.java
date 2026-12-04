package defpackage;

import android.os.Trace;
import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i43 extends me0 {
    public static final my1 j = new my1(3);
    public MotionEvent e;
    public k43 f;
    public short g;
    public float h;
    public float i;

    @Override // defpackage.me0
    public final boolean a() {
        k43 k43Var = this.f;
        f73.i(k43Var);
        int i = h43.a[k43Var.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return false;
        }
        if (i == 4) {
            return true;
        }
        throw new RuntimeException("Unknown touch event type: " + this.f);
    }

    @Override // defpackage.me0
    public final void c(RCTModernEventEmitter rCTModernEventEmitter) {
        WritableMap[] writableMapArr;
        WritableMap writableMap;
        WritableMap[] writableMapArr2;
        rCTModernEventEmitter.getClass();
        if (this.e == null) {
            ReactSoftExceptionLogger.logSoftException("i43", new IllegalStateException("Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"));
            return;
        }
        Trace.beginSection(f00.p0("TouchesHelper.sentTouchEventModern(" + i() + ")"));
        try {
            k43 k43Var = this.f;
            f73.i(k43Var);
            MotionEvent motionEvent = this.e;
            f73.i(motionEvent);
            WritableMap[] j2 = ij.j(this);
            int ordinal = k43Var.ordinal();
            int i = 0;
            WritableMap writableMap2 = null;
            if (ordinal != 0) {
                if (ordinal == 1) {
                    int actionIndex = motionEvent.getActionIndex();
                    WritableMap writableMap3 = j2[actionIndex];
                    j2[actionIndex] = null;
                    writableMapArr2 = new WritableMap[]{writableMap3};
                } else if (ordinal == 2) {
                    writableMapArr2 = new WritableMap[j2.length];
                    for (int i2 = 0; i2 < j2.length; i2++) {
                        WritableMap writableMap4 = j2[i2];
                        writableMapArr2[i2] = writableMap4 != null ? writableMap4.copy() : null;
                    }
                } else {
                    if (ordinal != 3) {
                        throw new qf();
                    }
                    writableMapArr = new WritableMap[0];
                }
                j2 = writableMapArr2;
                writableMapArr = j2;
            } else {
                WritableMap writableMap5 = j2[motionEvent.getActionIndex()];
                WritableMap[] writableMapArr3 = {writableMap5 != null ? writableMap5.copy() : null};
                writableMapArr = j2;
                j2 = writableMapArr3;
            }
            int i3 = 0;
            while (i3 < j2.length) {
                int i4 = i3 + 1;
                try {
                    WritableMap writableMap6 = j2[i3];
                    if (writableMap6 != null) {
                        WritableMap copy = writableMap6.copy();
                        WritableArray createArray = Arguments.createArray();
                        int length = j2.length;
                        for (int i5 = i; i5 < length; i5++) {
                            WritableMap writableMap7 = j2[i5];
                            if (writableMap7 != null) {
                                createArray.pushMap(writableMap7.copy());
                            }
                        }
                        WritableArray createArray2 = Arguments.createArray();
                        int length2 = writableMapArr.length;
                        for (int i6 = i; i6 < length2; i6++) {
                            WritableMap writableMap8 = writableMapArr[i6];
                            if (writableMap8 != null) {
                                createArray2.pushMap(writableMap8.copy());
                            }
                        }
                        copy.putArray("changedTouches", createArray);
                        copy.putArray("touches", createArray2);
                        writableMap = copy;
                    } else {
                        writableMap = writableMap2;
                    }
                    rCTModernEventEmitter.receiveEvent(this.a, this.b, i(), a(), 0, writableMap, g(), this.c);
                    i3 = i4;
                    i = 0;
                    writableMap2 = null;
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.me0
    public final short e() {
        return this.g;
    }

    @Override // defpackage.me0
    public final int g() {
        k43 k43Var = this.f;
        if (k43Var == null) {
            return 2;
        }
        int ordinal = k43Var.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                return 4;
            }
            if (ordinal != 3) {
                ka1.a();
                return 0;
            }
        }
        return 1;
    }

    @Override // defpackage.me0
    public final String i() {
        k43 k43Var = this.f;
        f73.i(k43Var);
        k43.i.getClass();
        return k43Var.h;
    }

    @Override // defpackage.me0
    public final void k() {
        MotionEvent motionEvent = this.e;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.e = null;
        try {
            j.a(this);
        } catch (IllegalStateException e) {
            ReactSoftExceptionLogger.logSoftException("i43", e);
        }
    }
}
