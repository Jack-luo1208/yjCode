package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fa implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public fa(TextView textView, Typeface typeface, int i) {
        this.h = 0;
        this.j = textView;
        this.k = typeface;
        this.i = i;
    }

    public fa(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.h = 1;
        this.k = bottomSheetBehavior;
        this.j = view;
        this.i = i;
    }

    public /* synthetic */ fa(yt ytVar, int i, Object obj, int i2) {
        this.h = i2;
        this.k = ytVar;
        this.i = i;
        this.j = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        Object obj = this.j;
        int i2 = this.i;
        Object obj2 = this.k;
        switch (i) {
            case 0:
                ((TextView) obj).setTypeface((Typeface) obj2, i2);
                break;
            case 1:
                ((BottomSheetBehavior) obj2).S(i2, (View) obj, false);
                break;
            case 2:
                yt ytVar = (yt) obj2;
                Object obj3 = ((a2) obj).a;
                String str = (String) ytVar.a.get(Integer.valueOf(i2));
                if (str != null) {
                    m3 m3Var = (m3) ytVar.e.get(str);
                    if (m3Var == null) {
                        ytVar.g.remove(str);
                        ytVar.f.put(str, obj3);
                        break;
                    } else {
                        k3 k3Var = m3Var.a;
                        if (ytVar.d.remove(str)) {
                            k3Var.a(obj3);
                            break;
                        }
                    }
                }
                break;
            default:
                ((yt) obj2).a(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
        }
    }
}
