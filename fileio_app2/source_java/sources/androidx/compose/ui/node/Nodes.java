package androidx.compose.ui.node;
/* compiled from: NodeKind.kt */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R'\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\bR'\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\bR'\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\bR'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0014\u0010\bR'\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u0017\u0010\u0002\u001a\u0004\b\u0018\u0010\bR'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u001b\u0010\u0002\u001a\u0004\b\u001c\u0010\bR'\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u001f\u0010\u0002\u001a\u0004\b \u0010\bR'\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b#\u0010\u0002\u001a\u0004\b$\u0010\bR'\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b'\u0010\u0002\u001a\u0004\b(\u0010\bR'\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b+\u0010\u0002\u001a\u0004\b,\u0010\bR'\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b/\u0010\u0002\u001a\u0004\b0\u0010\bR'\u00101\u001a\b\u0012\u0004\u0012\u0002020\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b3\u0010\u0002\u001a\u0004\b4\u0010\bR'\u00105\u001a\b\u0012\u0004\u0012\u0002060\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b7\u0010\u0002\u001a\u0004\b8\u0010\bR'\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b;\u0010\u0002\u001a\u0004\b<\u0010\bR'\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b?\u0010\u0002\u001a\u0004\b@\u0010\bR'\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\bC\u0010\u0002\u001a\u0004\bD\u0010\bR'\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\bG\u0010\u0002\u001a\u0004\bH\u0010\bR'\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\u00048Æ\u0002X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\bK\u0010\u0002\u001a\u0004\bL\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, d2 = {"Landroidx/compose/ui/node/Nodes;", "", "()V", "Any", "Landroidx/compose/ui/node/NodeKind;", "Landroidx/compose/ui/Modifier$Node;", "getAny-OLwlOKw$annotations", "getAny-OLwlOKw", "()I", "ApproachMeasure", "Landroidx/compose/ui/layout/ApproachLayoutModifierNode;", "getApproachMeasure-OLwlOKw$annotations", "getApproachMeasure-OLwlOKw", "CompositionLocalConsumer", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "getCompositionLocalConsumer-OLwlOKw$annotations", "getCompositionLocalConsumer-OLwlOKw", "Draw", "Landroidx/compose/ui/node/DrawModifierNode;", "getDraw-OLwlOKw$annotations", "getDraw-OLwlOKw", "FocusEvent", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "getFocusEvent-OLwlOKw$annotations", "getFocusEvent-OLwlOKw", "FocusProperties", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "getFocusProperties-OLwlOKw$annotations", "getFocusProperties-OLwlOKw", "FocusTarget", "Landroidx/compose/ui/focus/FocusTargetNode;", "getFocusTarget-OLwlOKw$annotations", "getFocusTarget-OLwlOKw", "GlobalPositionAware", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "getGlobalPositionAware-OLwlOKw$annotations", "getGlobalPositionAware-OLwlOKw", "KeyInput", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "getKeyInput-OLwlOKw$annotations", "getKeyInput-OLwlOKw", "Layout", "Landroidx/compose/ui/node/LayoutModifierNode;", "getLayout-OLwlOKw$annotations", "getLayout-OLwlOKw", "LayoutAware", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "getLayoutAware-OLwlOKw$annotations", "getLayoutAware-OLwlOKw", "Locals", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "getLocals-OLwlOKw$annotations", "getLocals-OLwlOKw", "ParentData", "Landroidx/compose/ui/node/ParentDataModifierNode;", "getParentData-OLwlOKw$annotations", "getParentData-OLwlOKw", "PointerInput", "Landroidx/compose/ui/node/PointerInputModifierNode;", "getPointerInput-OLwlOKw$annotations", "getPointerInput-OLwlOKw", "RotaryInput", "Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;", "getRotaryInput-OLwlOKw$annotations", "getRotaryInput-OLwlOKw", "Semantics", "Landroidx/compose/ui/node/SemanticsModifierNode;", "getSemantics-OLwlOKw$annotations", "getSemantics-OLwlOKw", "SoftKeyboardKeyInput", "Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;", "getSoftKeyboardKeyInput-OLwlOKw$annotations", "getSoftKeyboardKeyInput-OLwlOKw", "Traversable", "Landroidx/compose/ui/node/TraversableNode;", "getTraversable-OLwlOKw$annotations", "getTraversable-OLwlOKw", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Nodes {
    public static final int $stable = 0;
    public static final androidx.compose.ui.node.Nodes INSTANCE = null;

    static {
            androidx.compose.ui.node.Nodes r0 = new androidx.compose.ui.node.Nodes
            r0.<init>()
            androidx.compose.ui.node.Nodes.INSTANCE = r0
            return
    }

    private Nodes() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: getAny-OLwlOKw  reason: not valid java name */
    public static final int m5421getAnyOLwlOKw() {
            r0 = 1
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getAny-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5422getAnyOLwlOKw$annotations() {
            return
    }

    /* renamed from: getApproachMeasure-OLwlOKw  reason: not valid java name */
    public static final int m5423getApproachMeasureOLwlOKw() {
            r0 = 512(0x200, float:7.17E-43)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getApproachMeasure-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5424getApproachMeasureOLwlOKw$annotations() {
            return
    }

    /* renamed from: getCompositionLocalConsumer-OLwlOKw  reason: not valid java name */
    public static final int m5425getCompositionLocalConsumerOLwlOKw() {
            r0 = 32768(0x8000, float:4.5918E-41)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getCompositionLocalConsumer-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5426getCompositionLocalConsumerOLwlOKw$annotations() {
            return
    }

    /* renamed from: getDraw-OLwlOKw  reason: not valid java name */
    public static final int m5427getDrawOLwlOKw() {
            r0 = 4
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getDraw-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5428getDrawOLwlOKw$annotations() {
            return
    }

    /* renamed from: getFocusEvent-OLwlOKw  reason: not valid java name */
    public static final int m5429getFocusEventOLwlOKw() {
            r0 = 4096(0x1000, float:5.74E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getFocusEvent-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5430getFocusEventOLwlOKw$annotations() {
            return
    }

    /* renamed from: getFocusProperties-OLwlOKw  reason: not valid java name */
    public static final int m5431getFocusPropertiesOLwlOKw() {
            r0 = 2048(0x800, float:2.87E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getFocusProperties-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5432getFocusPropertiesOLwlOKw$annotations() {
            return
    }

    /* renamed from: getFocusTarget-OLwlOKw  reason: not valid java name */
    public static final int m5433getFocusTargetOLwlOKw() {
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getFocusTarget-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5434getFocusTargetOLwlOKw$annotations() {
            return
    }

    /* renamed from: getGlobalPositionAware-OLwlOKw  reason: not valid java name */
    public static final int m5435getGlobalPositionAwareOLwlOKw() {
            r0 = 256(0x100, float:3.59E-43)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getGlobalPositionAware-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5436getGlobalPositionAwareOLwlOKw$annotations() {
            return
    }

    /* renamed from: getKeyInput-OLwlOKw  reason: not valid java name */
    public static final int m5437getKeyInputOLwlOKw() {
            r0 = 8192(0x2000, float:1.148E-41)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getKeyInput-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5438getKeyInputOLwlOKw$annotations() {
            return
    }

    /* renamed from: getLayout-OLwlOKw  reason: not valid java name */
    public static final int m5439getLayoutOLwlOKw() {
            r0 = 2
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getLayout-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5440getLayoutOLwlOKw$annotations() {
            return
    }

    /* renamed from: getLayoutAware-OLwlOKw  reason: not valid java name */
    public static final int m5441getLayoutAwareOLwlOKw() {
            r0 = 128(0x80, float:1.8E-43)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getLayoutAware-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5442getLayoutAwareOLwlOKw$annotations() {
            return
    }

    /* renamed from: getLocals-OLwlOKw  reason: not valid java name */
    public static final int m5443getLocalsOLwlOKw() {
            r0 = 32
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getLocals-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5444getLocalsOLwlOKw$annotations() {
            return
    }

    /* renamed from: getParentData-OLwlOKw  reason: not valid java name */
    public static final int m5445getParentDataOLwlOKw() {
            r0 = 64
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getParentData-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5446getParentDataOLwlOKw$annotations() {
            return
    }

    /* renamed from: getPointerInput-OLwlOKw  reason: not valid java name */
    public static final int m5447getPointerInputOLwlOKw() {
            r0 = 16
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getPointerInput-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5448getPointerInputOLwlOKw$annotations() {
            return
    }

    /* renamed from: getRotaryInput-OLwlOKw  reason: not valid java name */
    public static final int m5449getRotaryInputOLwlOKw() {
            r0 = 16384(0x4000, float:2.2959E-41)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getRotaryInput-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5450getRotaryInputOLwlOKw$annotations() {
            return
    }

    /* renamed from: getSemantics-OLwlOKw  reason: not valid java name */
    public static final int m5451getSemanticsOLwlOKw() {
            r0 = 8
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getSemantics-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5452getSemanticsOLwlOKw$annotations() {
            return
    }

    /* renamed from: getSoftKeyboardKeyInput-OLwlOKw  reason: not valid java name */
    public static final int m5453getSoftKeyboardKeyInputOLwlOKw() {
            r0 = 131072(0x20000, float:1.83671E-40)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getSoftKeyboardKeyInput-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5454getSoftKeyboardKeyInputOLwlOKw$annotations() {
            return
    }

    /* renamed from: getTraversable-OLwlOKw  reason: not valid java name */
    public static final int m5455getTraversableOLwlOKw() {
            r0 = 262144(0x40000, float:3.67342E-40)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: getTraversable-OLwlOKw$annotations  reason: not valid java name */
    public static /* synthetic */ void m5456getTraversableOLwlOKw$annotations() {
            return
    }
}
