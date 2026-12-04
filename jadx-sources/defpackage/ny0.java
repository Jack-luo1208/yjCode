package defpackage;

import com.facebook.react.bridge.Promise;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ny0 extends of {
    public final /* synthetic */ int a;
    public final /* synthetic */ Promise b;

    public /* synthetic */ ny0(Promise promise, int i) {
        this.a = i;
        this.b = promise;
    }

    @Override // defpackage.of
    public final void e(sz szVar) {
        int i = this.a;
        Promise promise = this.b;
        switch (i) {
            case 0:
                promise.reject("E_GET_SIZE_FAILURE", ((v) szVar).d());
                break;
            default:
                promise.reject("E_GET_SIZE_FAILURE", ((v) szVar).d());
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0095, code lost:
    
        if (r5 == null) goto L34;
     */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x004a: MOVE (r0 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:42:0x004a */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f A[Catch: all -> 0x0085, Exception -> 0x0087, TryCatch #2 {all -> 0x0085, blocks: (B:11:0x0025, B:13:0x002e, B:15:0x0037, B:17:0x003f, B:22:0x004f, B:24:0x005c, B:28:0x006c, B:33:0x0089, B:34:0x0062, B:35:0x0055, B:38:0x0092), top: B:8:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[Catch: all -> 0x0085, Exception -> 0x0087, TryCatch #2 {all -> 0x0085, blocks: (B:11:0x0025, B:13:0x002e, B:15:0x0037, B:17:0x003f, B:22:0x004f, B:24:0x005c, B:28:0x006c, B:33:0x0089, B:34:0x0062, B:35:0x0055, B:38:0x0092), top: B:8:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062 A[Catch: all -> 0x0085, Exception -> 0x0087, TryCatch #2 {all -> 0x0085, blocks: (B:11:0x0025, B:13:0x002e, B:15:0x0037, B:17:0x003f, B:22:0x004f, B:24:0x005c, B:28:0x006c, B:33:0x0089, B:34:0x0062, B:35:0x0055, B:38:0x0092), top: B:8:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0055 A[Catch: all -> 0x0085, Exception -> 0x0087, TryCatch #2 {all -> 0x0085, blocks: (B:11:0x0025, B:13:0x002e, B:15:0x0037, B:17:0x003f, B:22:0x004f, B:24:0x005c, B:28:0x006c, B:33:0x0089, B:34:0x0062, B:35:0x0055, B:38:0x0092), top: B:8:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009a  */
    @Override // defpackage.of
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(defpackage.v r9) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny0.f(v):void");
    }
}
