package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import com.facebook.react.modules.toast.ToastModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class db implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ db(ToastModule toastModule, String str, int i) {
        this.h = 2;
        this.j = toastModule;
        this.k = str;
        this.i = i;
    }

    public /* synthetic */ db(Object obj, int i, Object obj2, int i2) {
        this.h = i2;
        this.j = obj;
        this.i = i;
        this.k = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        int i2 = this.i;
        Object obj = this.k;
        Object obj2 = this.j;
        switch (i) {
            case 0:
                ((ib) obj2).c(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            case 1:
                ((o60) obj2).b.i(i2, obj);
                break;
            default:
                ToastModule.show$lambda$0((ToastModule) obj2, (String) obj, i2);
                break;
        }
    }
}
