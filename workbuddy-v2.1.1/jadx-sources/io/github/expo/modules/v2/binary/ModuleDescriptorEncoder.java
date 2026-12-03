package io.github.expo.modules.v2.binary;

import defpackage.ya;
import defpackage.zc0;
import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.modules.ModuleEventDefinition;
import io.github.expo.modules.v2.modules.ModuleFunctionDefinition;
import io.github.expo.modules.v2.modules.ModulePropertyDefinition;
import io.github.expo.modules.v2.modules.ModuleSharedClassDefinition;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ja\u0010\u0014\u001a\u00020\u0011*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u000f*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u000f*\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J!\u0010\u001b\u001a\u00020\u000f*\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J!\u0010\u001d\u001a\u00020\u000f*\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0016JQ\u0010!\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\u001f\u0010 JG\u0010&\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lio/github/expo/modules/v2/binary/ModuleDescriptorEncoder;", "", "<init>", "()V", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "", "Lio/github/expo/modules/v2/modules/ModuleFunctionDefinition;", "functions", "Lio/github/expo/modules/v2/modules/ModulePropertyDefinition;", "properties", "Lio/github/expo/modules/v2/modules/ModuleSharedClassDefinition;", "sharedClasses", "Lio/github/expo/modules/v2/modules/ModuleEventDefinition;", "events", "Lkotlin/Function1;", "", "trailer", "", "writeDescriptor-yI7cM_0", "(Ljava/nio/ByteBuffer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)I", "writeDescriptor", "writeFunctions-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/List;)V", "writeFunctions", "writeSharedClasses-uOnPpUM", "writeSharedClasses", "writeEvents-uOnPpUM", "writeEvents", "writeProperties-uOnPpUM", "writeProperties", "buf", "encode-18NA9x0", "(Ljava/nio/ByteBuffer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)I", "encode", "", "reportsMemoryPressure", "encodeSharedClass-18NA9x0", "(Ljava/nio/ByteBuffer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)I", "encodeSharedClass", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ModuleDescriptorEncoder {
    public static final ModuleDescriptorEncoder INSTANCE = new ModuleDescriptorEncoder();

    private ModuleDescriptorEncoder() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: encode-18NA9x0$default, reason: not valid java name */
    public static /* synthetic */ int m112encode18NA9x0$default(ModuleDescriptorEncoder moduleDescriptorEncoder, ByteBuffer byteBuffer, List list, List list2, List list3, List list4, int i, Object obj) {
        int i2 = i & 8;
        zc0 zc0Var = zc0.h;
        if (i2 != 0) {
            list3 = zc0Var;
        }
        if ((i & 16) != 0) {
            list4 = zc0Var;
        }
        return moduleDescriptorEncoder.m119encode18NA9x0(byteBuffer, list, list2, list3, list4);
    }

    /* renamed from: writeDescriptor-yI7cM_0, reason: not valid java name */
    private final int m113writeDescriptoryI7cM_0(ByteBuffer byteBuffer, List<ModuleFunctionDefinition> list, List<ModulePropertyDefinition> list2, List<ModuleSharedClassDefinition> list3, List<ModuleEventDefinition> list4, Function1 function1) {
        int m36getPositionimpl = BinaryBuffer.m36getPositionimpl(byteBuffer);
        BinaryBuffer.m54putIntWPjWIpM(byteBuffer, 0);
        m116writeFunctionsuOnPpUM(byteBuffer, list);
        m117writePropertiesuOnPpUM(byteBuffer, list2);
        m118writeSharedClassesuOnPpUM(byteBuffer, list3);
        m115writeEventsuOnPpUM(byteBuffer, list4);
        function1.invoke(BinaryBuffer.m10boximpl(byteBuffer));
        int m36getPositionimpl2 = BinaryBuffer.m36getPositionimpl(byteBuffer);
        BinaryBuffer.m76setPositionimpl(byteBuffer, m36getPositionimpl);
        BinaryBuffer.m54putIntWPjWIpM(byteBuffer, m36getPositionimpl2);
        return m36getPositionimpl2;
    }

    /* renamed from: writeDescriptor-yI7cM_0$default, reason: not valid java name */
    public static /* synthetic */ int m114writeDescriptoryI7cM_0$default(ModuleDescriptorEncoder moduleDescriptorEncoder, ByteBuffer byteBuffer, List list, List list2, List list3, List list4, Function1 function1, int i, Object obj) {
        if ((i & 16) != 0) {
            function1 = new Function1() { // from class: io.github.expo.modules.v2.binary.ModuleDescriptorEncoder$writeDescriptor$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m122invokeR_h_rCc(((BinaryBuffer) obj2).getBuffer());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-R_h_rCc, reason: not valid java name */
                public final void m122invokeR_h_rCc(ByteBuffer byteBuffer2) {
                    byteBuffer2.getClass();
                }
            };
        }
        return moduleDescriptorEncoder.m113writeDescriptoryI7cM_0(byteBuffer, list, list2, list3, list4, function1);
    }

    /* renamed from: writeEvents-uOnPpUM, reason: not valid java name */
    private final void m115writeEventsuOnPpUM(ByteBuffer byteBuffer, List<ModuleEventDefinition> list) {
        BinaryBuffer.m54putIntWPjWIpM(byteBuffer, list.size());
        for (ModuleEventDefinition moduleEventDefinition : list) {
            BinaryBuffer.m62putStringWPjWIpM(byteBuffer, moduleEventDefinition.getJsName());
            BinaryBuffer.m55putIntArrayWPjWIpM(byteBuffer, moduleEventDefinition.getPayloadType());
        }
    }

    /* renamed from: writeFunctions-uOnPpUM, reason: not valid java name */
    private final void m116writeFunctionsuOnPpUM(ByteBuffer byteBuffer, List<ModuleFunctionDefinition> list) {
        BinaryBuffer.m54putIntWPjWIpM(byteBuffer, list.size());
        for (ModuleFunctionDefinition moduleFunctionDefinition : list) {
            BinaryBuffer.m62putStringWPjWIpM(byteBuffer, moduleFunctionDefinition.getJsName());
            BinaryBuffer.m62putStringWPjWIpM(byteBuffer, moduleFunctionDefinition.getMethodName());
            BinaryBuffer.m54putIntWPjWIpM(byteBuffer, moduleFunctionDefinition.getFlags());
            BinaryBuffer.m54putIntWPjWIpM(byteBuffer, moduleFunctionDefinition.getArgTypes().length);
            for (int[] iArr : moduleFunctionDefinition.getArgTypes()) {
                BinaryBuffer.m55putIntArrayWPjWIpM(byteBuffer, iArr);
            }
            BinaryBuffer.m55putIntArrayWPjWIpM(byteBuffer, moduleFunctionDefinition.getReturnType());
        }
    }

    /* renamed from: writeProperties-uOnPpUM, reason: not valid java name */
    private final void m117writePropertiesuOnPpUM(ByteBuffer byteBuffer, List<ModulePropertyDefinition> list) {
        BinaryBuffer.m54putIntWPjWIpM(byteBuffer, list.size());
        for (ModulePropertyDefinition modulePropertyDefinition : list) {
            BinaryBuffer.m62putStringWPjWIpM(byteBuffer, modulePropertyDefinition.getJsName());
            BinaryBuffer.m62putStringWPjWIpM(byteBuffer, modulePropertyDefinition.getGetterName());
            BinaryBuffer.m54putIntWPjWIpM(byteBuffer, modulePropertyDefinition.getFlags());
            BinaryBuffer.m55putIntArrayWPjWIpM(byteBuffer, modulePropertyDefinition.getGetterType());
            BinaryBuffer.m43putBooleanWPjWIpM(byteBuffer, modulePropertyDefinition.getSetterName() != null);
            String setterName = modulePropertyDefinition.getSetterName();
            if (setterName != null) {
                BinaryBuffer.m62putStringWPjWIpM(byteBuffer, setterName);
                int[] setterType = modulePropertyDefinition.getSetterType();
                if (setterType == null) {
                    ya.i("Required value was null.");
                    return;
                }
                BinaryBuffer.m55putIntArrayWPjWIpM(byteBuffer, setterType);
            }
        }
    }

    /* renamed from: writeSharedClasses-uOnPpUM, reason: not valid java name */
    private final void m118writeSharedClassesuOnPpUM(ByteBuffer byteBuffer, List<ModuleSharedClassDefinition> list) {
        BinaryBuffer.m54putIntWPjWIpM(byteBuffer, list.size());
        for (ModuleSharedClassDefinition moduleSharedClassDefinition : list) {
            BinaryBuffer.m62putStringWPjWIpM(byteBuffer, moduleSharedClassDefinition.getJsName());
            BinaryBuffer.m54putIntWPjWIpM(byteBuffer, moduleSharedClassDefinition.getClassId());
            BinaryBuffer.m62putStringWPjWIpM(byteBuffer, moduleSharedClassDefinition.getTrampolineName());
            BinaryBuffer.m54putIntWPjWIpM(byteBuffer, moduleSharedClassDefinition.getArgTypes().length);
            for (int[] iArr : moduleSharedClassDefinition.getArgTypes()) {
                BinaryBuffer.m55putIntArrayWPjWIpM(byteBuffer, iArr);
            }
        }
    }

    /* renamed from: encode-18NA9x0, reason: not valid java name */
    public final int m119encode18NA9x0(ByteBuffer buf, List<ModuleFunctionDefinition> functions, List<ModulePropertyDefinition> properties, List<ModuleSharedClassDefinition> sharedClasses, List<ModuleEventDefinition> events) {
        buf.getClass();
        functions.getClass();
        properties.getClass();
        sharedClasses.getClass();
        events.getClass();
        return m114writeDescriptoryI7cM_0$default(this, buf, functions, properties, sharedClasses, events, null, 16, null);
    }

    /* renamed from: encodeSharedClass-18NA9x0, reason: not valid java name */
    public final int m120encodeSharedClass18NA9x0(ByteBuffer buf, List<ModuleFunctionDefinition> functions, List<ModulePropertyDefinition> properties, List<ModuleEventDefinition> events, final boolean reportsMemoryPressure) {
        buf.getClass();
        functions.getClass();
        properties.getClass();
        events.getClass();
        return m113writeDescriptoryI7cM_0(buf, functions, properties, zc0.h, events, new Function1() { // from class: io.github.expo.modules.v2.binary.ModuleDescriptorEncoder$encodeSharedClass$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121invokeR_h_rCc(((BinaryBuffer) obj).getBuffer());
                return Unit.INSTANCE;
            }

            /* renamed from: invoke-R_h_rCc, reason: not valid java name */
            public final void m121invokeR_h_rCc(ByteBuffer byteBuffer) {
                byteBuffer.getClass();
                BinaryBuffer.m43putBooleanWPjWIpM(byteBuffer, reportsMemoryPressure);
            }
        });
    }
}
