package defpackage;

import android.content.DialogInterface;
import com.facebook.react.bridge.ReactContext;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class do0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ do0(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i = this.h;
        rz rzVar = (rz) this.i;
        switch (i) {
            case 0:
                ((c7) rzVar.k).invoke();
                break;
            default:
                ReactContext s = ((k60) rzVar.i).s();
                if (s != null) {
                    s.emitDeviceEvent("hardwareBackPress");
                    break;
                }
                break;
        }
    }
}
