package defpackage;

import android.content.DialogInterface;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.dialog.DialogModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v60 implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {
    public final Callback h;
    public boolean i;
    public final /* synthetic */ DialogModule j;

    public v60(DialogModule dialogModule, Callback callback) {
        this.j = dialogModule;
        this.h = callback;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ReactApplicationContext reactApplicationContext;
        dialogInterface.getClass();
        if (this.i) {
            return;
        }
        reactApplicationContext = this.j.getReactApplicationContext();
        if (reactApplicationContext.hasActiveReactInstance()) {
            this.h.invoke(DialogModule.ACTION_BUTTON_CLICKED, Integer.valueOf(i));
            this.i = true;
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ReactApplicationContext reactApplicationContext;
        if (this.i) {
            return;
        }
        reactApplicationContext = this.j.getReactApplicationContext();
        if (reactApplicationContext.hasActiveReactInstance()) {
            this.h.invoke(DialogModule.ACTION_DISMISSED);
            this.i = true;
        }
    }
}
