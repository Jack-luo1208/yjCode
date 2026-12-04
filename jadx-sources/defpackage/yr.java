package defpackage;

import android.content.ClipboardManager;
import android.util.Log;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yr implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ zr i;

    public /* synthetic */ yr(zr zrVar, int i) {
        this.h = i;
        this.i = zrVar;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        Unit unit = null;
        zr zrVar = this.i;
        switch (i) {
            case 0:
                sr srVar = zrVar.d;
                if (srVar != null) {
                    srVar.a = false;
                    return Unit.INSTANCE;
                }
                a21.Z("clipboardEventEmitter");
                throw null;
            case 1:
                sr srVar2 = zrVar.d;
                if (srVar2 != null) {
                    srVar2.a = true;
                    return Unit.INSTANCE;
                }
                a21.Z("clipboardEventEmitter");
                throw null;
            case 2:
                sr srVar3 = new sr(zrVar);
                zrVar.d = srVar3;
                ClipboardManager clipboardManager = srVar3.d;
                if (clipboardManager != null) {
                    clipboardManager.addPrimaryClipChangedListener(srVar3.c);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    Log.e(as.a, "'CLIPBOARD_SERVICE' unavailable. Events won't be received");
                }
                return Unit.INSTANCE;
            default:
                sr srVar4 = zrVar.d;
                if (srVar4 == null) {
                    a21.Z("clipboardEventEmitter");
                    throw null;
                }
                ClipboardManager clipboardManager2 = srVar4.d;
                if (clipboardManager2 != null) {
                    clipboardManager2.removePrimaryClipChangedListener(srVar4.c);
                }
                return Unit.INSTANCE;
        }
    }
}
