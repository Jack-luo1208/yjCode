package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class qm implements k71, Serializable {
    public static final Object NO_RECEIVER = pm.i;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient k71 reflected;
    private final String signature;

    public qm(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.k71
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.k71
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public k71 compute() {
        k71 k71Var = this.reflected;
        if (k71Var != null) {
            return k71Var;
        }
        k71 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public abstract k71 computeReflected();

    @Override // defpackage.j71
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // defpackage.k71
    public String getName() {
        return this.name;
    }

    public e81 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? ah2.a.c(cls) : ah2.a.b(cls);
    }

    @Override // defpackage.k71
    public List<h91> getParameters() {
        return getReflected().getParameters();
    }

    public abstract k71 getReflected();

    @Override // defpackage.k71
    public da1 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.k71
    public List<ga1> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.k71
    public ma1 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.k71
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.k71
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.k71
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
