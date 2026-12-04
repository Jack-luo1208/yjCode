package defpackage;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sm implements Runnable {
    public final /* synthetic */ int h;
    public final int i;
    public final Object j;

    public /* synthetic */ sm(int i, int i2, Object obj) {
        this.h = i2;
        this.j = obj;
        this.i = i;
    }

    public sm(List list, int i, Throwable th) {
        this.h = 1;
        bq1.g("initCallbacks cannot be null", list);
        this.j = new ArrayList(list);
        this.i = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        int i2 = this.i;
        Object obj = this.j;
        switch (i) {
            case 0:
                zk2 zk2Var = (zk2) ((uz1) obj).i;
                if (zk2Var != null) {
                    zk2Var.z(i2);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i3 = 0;
                if (i2 == 1) {
                    while (i3 < size) {
                        ((yb0) arrayList.get(i3)).b();
                        i3++;
                    }
                    break;
                } else {
                    while (i3 < size) {
                        ((yb0) arrayList.get(i3)).a();
                        i3++;
                    }
                    break;
                }
            case 2:
                RecyclerView recyclerView = ((ok1) obj).l0;
                if (!recyclerView.C) {
                    ve2 ve2Var = recyclerView.s;
                    if (ve2Var != null) {
                        ve2Var.y0(recyclerView, i2);
                        break;
                    } else {
                        Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                        break;
                    }
                }
                break;
            default:
                ((zq1) obj).k(i2);
                break;
        }
    }
}
