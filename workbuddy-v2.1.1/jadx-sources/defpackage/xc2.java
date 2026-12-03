package defpackage;

import android.widget.LinearLayout;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xc2 extends LinearLayout {
    public String h;

    public final void setName$ReactAndroid(String str) {
        str.getClass();
        if (str.equals(this.h)) {
            return;
        }
        this.h = str;
        if (str.length() == 0) {
            return;
        }
        ReactSoftExceptionLogger.logSoftException("ReactUnimplementedView", new ReactNoCrashSoftException(jv1.g("UnimplementedView: native component '", str, "' is not registered. Ensure the native library defines a ViewManager for this component.")));
    }
}
