package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.events.EventDispatcher;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lc2 implements TextWatcher {
    public final q72 h;
    public final EventDispatcher i;
    public final int j;
    public String k;

    public lc2(v23 v23Var, q72 q72Var) {
        v23Var.getClass();
        this.h = q72Var;
        this.i = a21.x(v23Var);
        this.j = a21.C(v23Var);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        editable.getClass();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        charSequence.getClass();
        this.k = charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        charSequence.getClass();
        q72 q72Var = this.h;
        if (q72Var.getDisableTextDiffing$ReactAndroid()) {
            return;
        }
        if (i3 == 0 && i2 == 0) {
            return;
        }
        String substring = charSequence.toString().substring(i, i + i3);
        String str = this.k;
        if (str == null) {
            w82.r("Required value was null.");
            return;
        }
        String substring2 = str.substring(i, i + i2);
        if (i3 == i2 && substring.equals(substring2)) {
            return;
        }
        mx2 stateWrapper = q72Var.getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            int i4 = q72Var.s + 1;
            q72Var.s = i4;
            writableNativeMap.putInt("mostRecentEventCount", i4);
            writableNativeMap.putInt("opaqueCacheId", q72Var.getId());
            stateWrapper.updateState(writableNativeMap);
        }
        EventDispatcher eventDispatcher = this.i;
        if (eventDispatcher != null) {
            int id = q72Var.getId();
            String obj = charSequence.toString();
            int i5 = q72Var.s + 1;
            q72Var.s = i5;
            eventDispatcher.a(new ec2(this.j, id, obj, i5, q72Var.getSelectionStart(), q72Var.getSelectionEnd()));
        }
    }
}
