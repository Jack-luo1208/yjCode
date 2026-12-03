package io.github.expo.modules.v2.modules;

import defpackage.a21;
import defpackage.gy2;
import defpackage.jv1;
import defpackage.ka1;
import defpackage.mc;
import defpackage.st2;
import defpackage.us;
import defpackage.ya;
import io.github.expo.modules.v2.SharedObject;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import io.github.expo.modules.v2.types.AnyType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c¢\u0006\u0002\u0010\u001dJ>\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\u00152\b\b\u0002\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u001cJ?\u0010$\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u000e\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0%2\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u00182\u0006\u0010'\u001a\u00020\u0015¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0018J\u0010\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u0015H\u0002J\u0010\u0010,\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0015H\u0002J\f\u0010-\u001a\u00020\u0015*\u00020\u0015H\u0002R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\b¨\u0006/"}, d2 = {"Lio/github/expo/modules/v2/modules/ModuleBuilder;", "", "<init>", "()V", "functions", "", "Lio/github/expo/modules/v2/modules/ModuleFunctionDefinition;", "getFunctions$react_release", "()Ljava/util/List;", "properties", "Lio/github/expo/modules/v2/modules/ModulePropertyDefinition;", "getProperties$react_release", "sharedClasses", "Lio/github/expo/modules/v2/modules/ModuleSharedClassDefinition;", "getSharedClasses$react_release", "events", "Lio/github/expo/modules/v2/modules/ModuleEventDefinition;", "getEvents$react_release", "function", "", "jsName", "", "argTypes", "", "Lio/github/expo/modules/v2/types/AnyType;", "returns", "methodName", "isAsync", "", "(Ljava/lang/String;[Lio/github/expo/modules/v2/types/AnyType;Lio/github/expo/modules/v2/types/AnyType;Ljava/lang/String;Z)V", "property", "type", "mutable", "propertyName", "setterType", "constant", "sharedClass", "Ljava/lang/Class;", "Lio/github/expo/modules/v2/SharedObject;", "trampolineName", "(Ljava/lang/String;Ljava/lang/Class;[Lio/github/expo/modules/v2/types/AnyType;Ljava/lang/String;)V", "event", "requireAvailableExportName", "name", "hasIsPrefix", "accessorSuffix", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ModuleBuilder {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> RESERVED_EXPORT_NAMES = mc.E0(new String[]{"addListener", "removeListener", "removeAllListeners", "listenerCount", "emit"});
    private final List<ModuleFunctionDefinition> functions = new ArrayList();
    private final List<ModulePropertyDefinition> properties = new ArrayList();
    private final List<ModuleSharedClassDefinition> sharedClasses = new ArrayList();
    private final List<ModuleEventDefinition> events = new ArrayList();

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/github/expo/modules/v2/modules/ModuleBuilder$Companion;", "", "<init>", "()V", "RESERVED_EXPORT_NAMES", "", "", "getRESERVED_EXPORT_NAMES", "()Ljava/util/Set;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<String> getRESERVED_EXPORT_NAMES() {
            return ModuleBuilder.RESERVED_EXPORT_NAMES;
        }
    }

    private final String accessorSuffix(String str) {
        String valueOf;
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char charAt = str.charAt(0);
        if (Character.isLowerCase(charAt)) {
            String valueOf2 = String.valueOf(charAt);
            valueOf2.getClass();
            Locale locale = Locale.ROOT;
            valueOf = valueOf2.toUpperCase(locale);
            valueOf.getClass();
            if (valueOf.length() <= 1) {
                valueOf = String.valueOf(Character.toTitleCase(charAt));
            } else if (charAt != 329) {
                char charAt2 = valueOf.charAt(0);
                String lowerCase = valueOf.substring(1).toLowerCase(locale);
                lowerCase.getClass();
                valueOf = charAt2 + lowerCase;
            }
        } else {
            valueOf = String.valueOf(charAt);
        }
        sb.append((Object) valueOf);
        sb.append(str.substring(1));
        return sb.toString();
    }

    public static /* synthetic */ void function$default(ModuleBuilder moduleBuilder, String str, AnyType[] anyTypeArr, AnyType anyType, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = str;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        moduleBuilder.function(str, anyTypeArr, anyType, str2, z);
    }

    private final boolean hasIsPrefix(String propertyName) {
        return propertyName.length() > 2 && gy2.D0(propertyName, "is", false) && !Character.isLowerCase(propertyName.charAt(2));
    }

    public static /* synthetic */ void property$default(ModuleBuilder moduleBuilder, String str, AnyType anyType, boolean z, String str2, AnyType anyType2, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str2 = str;
        }
        if ((i & 16) != 0) {
            anyType2 = anyType;
        }
        if ((i & 32) != 0) {
            z2 = false;
        }
        moduleBuilder.property(str, anyType, z, str2, anyType2, z2);
    }

    private final void requireAvailableExportName(String name) {
        Set<String> set = RESERVED_EXPORT_NAMES;
        if (set.contains(name)) {
            throw new IllegalArgumentException(("Export '" + name + "' is reserved: every module and shared object carries the event emitter members " + us.o0(set, null, null, null, null, 63)).toString());
        }
        List<ModuleFunctionDefinition> list = this.functions;
        if (list == null || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (a21.h(((ModuleFunctionDefinition) it.next()).getJsName(), name)) {
                    break;
                }
            }
        }
        List<ModulePropertyDefinition> list2 = this.properties;
        if (list2 == null || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (a21.h(((ModulePropertyDefinition) it2.next()).getJsName(), name)) {
                    break;
                }
            }
        }
        List<ModuleSharedClassDefinition> list3 = this.sharedClasses;
        if (list3 == null || !list3.isEmpty()) {
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                if (a21.h(((ModuleSharedClassDefinition) it3.next()).getJsName(), name)) {
                    break;
                }
            }
        }
        List<ModuleEventDefinition> list4 = this.events;
        if (list4 == null || !list4.isEmpty()) {
            Iterator<T> it4 = list4.iterator();
            while (it4.hasNext()) {
                if (a21.h(((ModuleEventDefinition) it4.next()).getJsName(), name)) {
                    ya.f(jv1.g("Export '", name, "' is already declared in this module or shared-object class"));
                    return;
                }
            }
        }
    }

    public final void event(String jsName, AnyType type) {
        jsName.getClass();
        type.getClass();
        requireAvailableExportName(jsName);
        this.events.add(new ModuleEventDefinition(jsName, type.m195getCodespj4Pta4()));
    }

    public final void function(String jsName, AnyType[] argTypes, AnyType returns, String methodName, boolean isAsync) {
        jsName.getClass();
        argTypes.getClass();
        returns.getClass();
        methodName.getClass();
        if (argTypes.length > 8) {
            ka1.b(argTypes.length, jsName, "' declares ", " arguments; at most 8 are supported", "Function '");
            return;
        }
        requireAvailableExportName(jsName);
        List<ModuleFunctionDefinition> list = this.functions;
        int length = argTypes.length;
        int[][] iArr = new int[length][];
        for (int i = 0; i < length; i++) {
            iArr[i] = argTypes[i].m195getCodespj4Pta4();
        }
        list.add(new ModuleFunctionDefinition(jsName, methodName, iArr, returns.m195getCodespj4Pta4(), isAsync));
    }

    public final List<ModuleEventDefinition> getEvents$react_release() {
        return this.events;
    }

    public final List<ModuleFunctionDefinition> getFunctions$react_release() {
        return this.functions;
    }

    public final List<ModulePropertyDefinition> getProperties$react_release() {
        return this.properties;
    }

    public final List<ModuleSharedClassDefinition> getSharedClasses$react_release() {
        return this.sharedClasses;
    }

    public final void property(String jsName, AnyType type, boolean mutable, String propertyName, AnyType setterType, boolean constant) {
        jsName.getClass();
        type.getClass();
        propertyName.getClass();
        setterType.getClass();
        requireAvailableExportName(jsName);
        String j = hasIsPrefix(propertyName) ? propertyName : st2.j("get", accessorSuffix(propertyName));
        String concat = mutable ? hasIsPrefix(propertyName) ? "set".concat(propertyName.substring(2)) : st2.j("set", accessorSuffix(propertyName)) : null;
        this.properties.add(new ModulePropertyDefinition(jsName, j, concat, type.m195getCodespj4Pta4(), concat != null ? setterType.m195getCodespj4Pta4() : null, constant));
    }

    public final void sharedClass(String jsName, Class<? extends SharedObject> sharedClass, AnyType[] argTypes, String trampolineName) {
        jsName.getClass();
        sharedClass.getClass();
        argTypes.getClass();
        trampolineName.getClass();
        if (argTypes.length > 8) {
            ka1.b(argTypes.length, jsName, "' declares ", " arguments; at most 8 are supported", "Constructor of '");
            return;
        }
        requireAvailableExportName(jsName);
        List<ModuleSharedClassDefinition> list = this.sharedClasses;
        int m193classIdFortOptiM$react_release = SharedObjectRegistry.INSTANCE.m193classIdFortOptiM$react_release(sharedClass);
        int length = argTypes.length;
        int[][] iArr = new int[length][];
        for (int i = 0; i < length; i++) {
            iArr[i] = argTypes[i].m195getCodespj4Pta4();
        }
        list.add(new ModuleSharedClassDefinition(jsName, m193classIdFortOptiM$react_release, iArr, trampolineName));
    }
}
