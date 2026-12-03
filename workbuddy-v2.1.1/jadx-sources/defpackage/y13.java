package defpackage;

import android.graphics.DashPathEffect;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y13 extends LinkedHashMap {
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y13(int i, float f, boolean z, int i2) {
        super(i, f, z);
        this.h = i2;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        switch (this.h) {
            case 0:
                if (obj instanceof Float) {
                    break;
                }
                break;
            default:
                if (obj instanceof Float) {
                    break;
                }
                break;
        }
        return super.containsKey((Float) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        switch (this.h) {
            case 0:
                if (obj instanceof DashPathEffect) {
                    break;
                }
                break;
            default:
                if (obj instanceof DashPathEffect) {
                    break;
                }
                break;
        }
        return super.containsValue((DashPathEffect) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        switch (this.h) {
            case 0:
                if (obj instanceof Float) {
                    break;
                }
                break;
            default:
                if (obj instanceof Float) {
                    break;
                }
                break;
        }
        return (DashPathEffect) super.get((Float) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                if (obj instanceof Float) {
                    break;
                }
                break;
            default:
                if (obj instanceof Float) {
                    break;
                }
                break;
        }
        return (DashPathEffect) super.getOrDefault((Float) obj, (DashPathEffect) obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        switch (this.h) {
            case 0:
                if (obj instanceof Float) {
                    break;
                }
                break;
            default:
                if (obj instanceof Float) {
                    break;
                }
                break;
        }
        return (DashPathEffect) super.remove((Float) obj);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                if ((obj instanceof Float) && (obj2 instanceof DashPathEffect)) {
                    break;
                }
                break;
            default:
                if ((obj instanceof Float) && (obj2 instanceof DashPathEffect)) {
                    break;
                }
                break;
        }
        return super.remove((Float) obj, (DashPathEffect) obj2);
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        switch (this.h) {
            case 0:
                if (super.size() > 4) {
                }
                break;
            default:
                if (super.size() > 4) {
                }
                break;
        }
        return false;
    }
}
