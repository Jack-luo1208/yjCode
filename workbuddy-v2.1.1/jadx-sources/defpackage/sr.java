package defpackage;

import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.os.Build;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sr {
    public boolean a = true;
    public long b = -1;
    public final rr c;
    public final ClipboardManager d;

    /* JADX WARN: Type inference failed for: r0v2, types: [rr] */
    public sr(final zr zrVar) {
        Object cj2Var;
        this.c = new ClipboardManager.OnPrimaryClipChangedListener() { // from class: rr
            @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
            public final void onPrimaryClipChanged() {
                ClipDescription primaryClipDescription;
                long timestamp;
                long timestamp2;
                zr zrVar2 = zr.this;
                ReactApplicationContext f = zrVar2.b().b.f();
                if (f == null || !f.hasActiveReactInstance()) {
                    return;
                }
                sr srVar = this;
                ClipboardManager clipboardManager = srVar.d;
                if (!srVar.a) {
                    clipboardManager = null;
                }
                if (clipboardManager == null || (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) == null) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    long j = srVar.b;
                    timestamp = primaryClipDescription.getTimestamp();
                    if (j == timestamp) {
                        return;
                    }
                    timestamp2 = primaryClipDescription.getTimestamp();
                    srVar.b = timestamp2;
                }
                String str = as.a;
                ArrayList n0 = mc.n0(new hw[]{(primaryClipDescription.hasMimeType("text/plain") || primaryClipDescription.hasMimeType("text/html")) ? hw.PLAIN_TEXT : null, primaryClipDescription.hasMimeType("text/html") ? hw.HTML : null, primaryClipDescription.hasMimeType("image/*") ? hw.IMAGE : null});
                ArrayList arrayList = new ArrayList(ws.T(n0));
                Iterator it = n0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((hw) it.next()).h);
                }
                zrVar2.c("onClipboardChanged", m83.e(new Pair("contentTypes", arrayList)));
            }
        };
        try {
            cj2Var = zrVar.e();
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        this.d = (ClipboardManager) (cj2Var instanceof cj2 ? null : cj2Var);
    }
}
