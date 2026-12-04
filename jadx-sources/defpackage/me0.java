package defpackage;

import android.os.SystemClock;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class me0 {
    public int a;
    public int b;
    public long c;
    public le0 d;

    public me0(int i, int i2) {
        j(i, i2);
    }

    public boolean a() {
        return !(this instanceof hi);
    }

    public void b(RCTModernEventEmitter rCTModernEventEmitter) {
        rCTModernEventEmitter.getClass();
        rCTModernEventEmitter.receiveEvent(this.b, i(), h());
    }

    public void c(RCTModernEventEmitter rCTModernEventEmitter) {
        rCTModernEventEmitter.getClass();
        int i = this.a;
        if (i != -1) {
            rCTModernEventEmitter.receiveEvent(i, this.b, i(), a(), e(), h(), g());
        } else {
            b(rCTModernEventEmitter);
        }
    }

    public boolean d() {
        return this instanceof io0;
    }

    public short e() {
        return (short) 0;
    }

    public ke0 f() {
        if (this.d == null) {
            this.d = new le0(this);
        }
        return this.d;
    }

    public int g() {
        return 2;
    }

    public WritableMap h() {
        return null;
    }

    public abstract String i();

    public final void j(int i, int i2) {
        long uptimeMillis = SystemClock.uptimeMillis();
        this.a = i;
        this.b = i2;
        this.c = uptimeMillis;
    }

    public void k() {
    }
}
