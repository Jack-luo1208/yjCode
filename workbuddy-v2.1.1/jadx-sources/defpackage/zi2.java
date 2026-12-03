package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zi2 {
    public final ArrayList a;
    public boolean b;

    public zi2(int i) {
        switch (i) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public void a(Function1 function1) {
        if (this.b) {
            w82.r("[RNScreens] Recursive emission on TabsNavigationStateObserverRegistry");
            return;
        }
        this.b = true;
        try {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                function1.invoke((i03) it.next());
            }
        } finally {
            this.b = false;
        }
    }

    public ByteBuffer b(boolean z) {
        ArrayList arrayList = this.a;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((byte[]) it.next()).length;
        }
        ByteBuffer allocateDirect = z ? ByteBuffer.allocateDirect(i) : ByteBuffer.allocate(i);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            allocateDirect.put((byte[]) it2.next());
        }
        arrayList.clear();
        this.b = true;
        allocateDirect.getClass();
        return allocateDirect;
    }
}
