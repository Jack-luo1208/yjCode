package defpackage;

import ai.workbuddy.mobile.MainActivity;
import android.content.Intent;
import android.net.Uri;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class eg1 implements p62 {
    @Override // defpackage.p62
    public final void a(MainActivity mainActivity) {
        Intent intent;
        Uri data = (mainActivity == null || (intent = mainActivity.getIntent()) == null) ? null : intent.getData();
        if (data == null) {
            return;
        }
        bg0.d = data;
        Iterator it = bg0.e.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(data);
        }
    }

    @Override // defpackage.p62
    public final boolean onNewIntent(Intent intent) {
        Uri data = intent != null ? intent.getData() : null;
        if (data == null) {
            return true;
        }
        bg0.d = data;
        Iterator it = bg0.e.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(data);
        }
        return true;
    }
}
