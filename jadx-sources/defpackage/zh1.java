package defpackage;

import com.facebook.react.devsupport.LogBoxModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class zh1 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ LogBoxModule i;

    public /* synthetic */ zh1(LogBoxModule logBoxModule, int i) {
        this.h = i;
        this.i = logBoxModule;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        LogBoxModule logBoxModule = this.i;
        switch (i) {
            case 0:
                LogBoxModule.hide$lambda$1(logBoxModule);
                break;
            case 1:
                LogBoxModule.invalidate$lambda$2(logBoxModule);
                break;
            default:
                LogBoxModule.show$lambda$0(logBoxModule);
                break;
        }
    }
}
