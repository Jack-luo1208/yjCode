package defpackage;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.worklets.Serializable;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ll extends ss1 {
    public final /* synthetic */ int a;

    public /* synthetic */ ll(int i) {
        this.a = i;
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        switch (this.a) {
            case 0:
                return new ExpectedType(qy.u);
            case 1:
                qi3.a();
                return new ExpectedType(qy.I);
            case 2:
                return new ExpectedType(qy.B, qy.l);
            default:
                return new ExpectedType(qy.D);
        }
    }

    @Override // defpackage.ss1, defpackage.n63
    public boolean c() {
        switch (this.a) {
            case 0:
                return false;
            case 1:
                return true;
            case 2:
                return false;
            default:
                return super.c();
        }
    }

    @Override // defpackage.ss1
    public final Object d(Object obj, xa xaVar, boolean z) {
        switch (this.a) {
            case 0:
                return (byte[]) obj;
            case 1:
                return (Serializable) obj;
            case 2:
                int asInt = obj instanceof Dynamic ? ((Dynamic) obj).asInt() : ((Integer) obj).intValue();
                dj1 dj1Var = xaVar.b;
                if (dj1Var == null) {
                    throw new bs(17);
                }
                i9 i9Var = dj1Var.f;
                LinkedHashMap linkedHashMap = (LinkedHashMap) i9Var.d;
                if (!linkedHashMap.containsKey(new ir2(asInt)) && asInt != 0 && asInt < i9Var.b) {
                    throw new tl2(14);
                }
                Pair pair = (Pair) linkedHashMap.get(new ir2(asInt));
                SharedObject sharedObject = pair != null ? (SharedObject) pair.h : null;
                if (sharedObject != null) {
                    return sharedObject;
                }
                throw new hi0(18);
            default:
                return Unit.INSTANCE;
        }
    }
}
