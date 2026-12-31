package androidx.compose.foundation;
/* compiled from: Magnifier.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0099\u0001\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n\u0012\u001b\b\u0002\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\n\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001aJ\b\u0010R\u001a\u00020\u000eH\u0016J\b\u0010S\u001a\u00020\u000eH\u0016J\u0010\u0010T\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020/H\u0016J\b\u0010V\u001a\u00020\u000eH\u0016J\b\u0010W\u001a\u00020\u000eH\u0002J\u0092\u0001\u0010X\u001a\u00020\u000e2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\u0019\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00122\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u0019ø\u0001\u0000¢\u0006\u0004\bY\u0010ZJ\b\u0010[\u001a\u00020\u000eH\u0002J\b\u0010\\\u001a\u00020\u000eH\u0002J\f\u0010]\u001a\u00020\u000e*\u00020^H\u0016J\f\u0010_\u001a\u00020\u000e*\u00020`H\u0016R\u001a\u0010\u001b\u001a\u00020\t8BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0014\u001a\u00020\u0015X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0010\u0010)\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0016\u001a\u00020\u0015X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R/\u00100\u001a\u0004\u0018\u00010/2\b\u0010.\u001a\u0004\u0018\u00010/8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R-\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010:\"\u0004\b>\u0010<R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010C\u001a\u0004\u0018\u00010DX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\u00020\rX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010H\u001a\u0004\bE\u0010\u001d\"\u0004\bF\u0010GR+\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010:\"\u0004\bJ\u0010<R\u0016\u0010K\u001a\u00020\tX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010HR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010!\"\u0004\bM\u0010#R\u0010\u0010N\u001a\u0004\u0018\u00010OX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010%\"\u0004\bQ\u0010'\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006a"}, d2 = {"Landroidx/compose/foundation/MagnifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "sourceCenter", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ExtensionFunctionType;", "magnifierCenter", "onSizeChanged", "Landroidx/compose/ui/unit/DpSize;", "", "zoom", "", "useTextDefault", "", "size", "cornerRadius", "Landroidx/compose/ui/unit/Dp;", "elevation", "clippingEnabled", "platformMagnifierFactory", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/PlatformMagnifierFactory;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "anchorPositionInRoot", "getAnchorPositionInRoot-F1C5BW0", "()J", "anchorPositionInRootState", "Landroidx/compose/runtime/State;", "getClippingEnabled", "()Z", "setClippingEnabled", "(Z)V", "getCornerRadius-D9Ej5fM", "()F", "setCornerRadius-0680j_4", "(F)V", "F", "density", "drawSignalChannel", "Lkotlinx/coroutines/channels/Channel;", "getElevation-D9Ej5fM", "setElevation-0680j_4", "<set-?>", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layoutCoordinates", "getLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setLayoutCoordinates", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "layoutCoordinates$delegate", "Landroidx/compose/runtime/MutableState;", "magnifier", "Landroidx/compose/foundation/PlatformMagnifier;", "getMagnifierCenter", "()Lkotlin/jvm/functions/Function1;", "setMagnifierCenter", "(Lkotlin/jvm/functions/Function1;)V", "getOnSizeChanged", "setOnSizeChanged", "getPlatformMagnifierFactory", "()Landroidx/compose/foundation/PlatformMagnifierFactory;", "setPlatformMagnifierFactory", "(Landroidx/compose/foundation/PlatformMagnifierFactory;)V", "previousSize", "Landroidx/compose/ui/unit/IntSize;", "getSize-MYxV2XQ", "setSize-EaSLcWc", "(J)V", "J", "getSourceCenter", "setSourceCenter", "sourceCenterInRoot", "getUseTextDefault", "setUseTextDefault", "view", "Landroid/view/View;", "getZoom", "setZoom", "onAttach", "onDetach", "onGloballyPositioned", "coordinates", "onObservedReadsChanged", "recreateMagnifier", "update", "update-5F03MCQ", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/PlatformMagnifierFactory;)V", "updateMagnifier", "updateSizeIfNecessary", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MagnifierNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.GlobalPositionAwareModifierNode, androidx.compose.ui.node.DrawModifierNode, androidx.compose.ui.node.SemanticsModifierNode, androidx.compose.ui.node.ObserverModifierNode {
    public static final int $stable = 8;
    private androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> anchorPositionInRootState;
    private boolean clippingEnabled;
    private float cornerRadius;
    private androidx.compose.ui.unit.Density density;
    private kotlinx.coroutines.channels.Channel<kotlin.Unit> drawSignalChannel;
    private float elevation;
    private final androidx.compose.runtime.MutableState layoutCoordinates$delegate;
    private androidx.compose.foundation.PlatformMagnifier magnifier;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> magnifierCenter;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.DpSize, kotlin.Unit> onSizeChanged;
    private androidx.compose.foundation.PlatformMagnifierFactory platformMagnifierFactory;
    private androidx.compose.ui.unit.IntSize previousSize;
    private long size;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> sourceCenter;
    private long sourceCenterInRoot;
    private boolean useTextDefault;
    private android.view.View view;
    private float zoom;

    static {
            return
    }

    private MagnifierNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.DpSize, kotlin.Unit> r3, float r4, boolean r5, long r6, float r8, float r9, boolean r10, androidx.compose.foundation.PlatformMagnifierFactory r11) {
            r0 = this;
            r0.<init>()
            r0.sourceCenter = r1
            r0.magnifierCenter = r2
            r0.onSizeChanged = r3
            r0.zoom = r4
            r0.useTextDefault = r5
            r0.size = r6
            r0.cornerRadius = r8
            r0.elevation = r9
            r0.clippingEnabled = r10
            r0.platformMagnifierFactory = r11
            r1 = 0
            androidx.compose.runtime.SnapshotMutationPolicy r2 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r1, r2)
            r0.layoutCoordinates$delegate = r1
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3614getUnspecifiedF1C5BW0()
            r0.sourceCenterInRoot = r1
            return
    }

    public /* synthetic */ MagnifierNode(kotlin.jvm.functions.Function1 r17, kotlin.jvm.functions.Function1 r18, kotlin.jvm.functions.Function1 r19, float r20, boolean r21, long r22, float r24, float r25, boolean r26, androidx.compose.foundation.PlatformMagnifierFactory r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
            r16 = this;
            r0 = r28
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L9
            r5 = r2
            goto Lb
        L9:
            r5 = r18
        Lb:
            r1 = r0 & 4
            if (r1 == 0) goto L11
            r6 = r2
            goto L13
        L11:
            r6 = r19
        L13:
            r1 = r0 & 8
            if (r1 == 0) goto L1b
            r1 = 2143289344(0x7fc00000, float:NaN)
            r7 = r1
            goto L1d
        L1b:
            r7 = r20
        L1d:
            r1 = r0 & 16
            if (r1 == 0) goto L24
            r1 = 0
            r8 = r1
            goto L26
        L24:
            r8 = r21
        L26:
            r1 = r0 & 32
            if (r1 == 0) goto L32
            androidx.compose.ui.unit.DpSize$Companion r1 = androidx.compose.ui.unit.DpSize.Companion
            long r1 = r1.m6406getUnspecifiedMYxV2XQ()
            r9 = r1
            goto L34
        L32:
            r9 = r22
        L34:
            r1 = r0 & 64
            if (r1 == 0) goto L40
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
            r11 = r1
            goto L42
        L40:
            r11 = r24
        L42:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L4e
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
            r12 = r1
            goto L50
        L4e:
            r12 = r25
        L50:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L57
            r1 = 1
            r13 = r1
            goto L59
        L57:
            r13 = r26
        L59:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L65
            androidx.compose.foundation.PlatformMagnifierFactory$Companion r0 = androidx.compose.foundation.PlatformMagnifierFactory.Companion
            androidx.compose.foundation.PlatformMagnifierFactory r0 = r0.getForCurrentPlatform()
            r14 = r0
            goto L67
        L65:
            r14 = r27
        L67:
            r15 = 0
            r3 = r16
            r4 = r17
            r3.<init>(r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15)
            return
    }

    public /* synthetic */ MagnifierNode(kotlin.jvm.functions.Function1 r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function1 r3, float r4, boolean r5, long r6, float r8, float r9, boolean r10, androidx.compose.foundation.PlatformMagnifierFactory r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
            return
    }

    public static final /* synthetic */ kotlinx.coroutines.channels.Channel access$getDrawSignalChannel$p(androidx.compose.foundation.MagnifierNode r0) {
            kotlinx.coroutines.channels.Channel<kotlin.Unit> r0 = r0.drawSignalChannel
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.layout.LayoutCoordinates access$getLayoutCoordinates(androidx.compose.foundation.MagnifierNode r0) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getLayoutCoordinates()
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.PlatformMagnifier access$getMagnifier$p(androidx.compose.foundation.MagnifierNode r0) {
            androidx.compose.foundation.PlatformMagnifier r0 = r0.magnifier
            return r0
    }

    public static final /* synthetic */ long access$getSourceCenterInRoot$p(androidx.compose.foundation.MagnifierNode r2) {
            long r0 = r2.sourceCenterInRoot
            return r0
    }

    public static final /* synthetic */ void access$updateMagnifier(androidx.compose.foundation.MagnifierNode r0) {
            r0.updateMagnifier()
            return
    }

    /* renamed from: getAnchorPositionInRoot-F1C5BW0  reason: not valid java name */
    private final long m293getAnchorPositionInRootF1C5BW0() {
            r2 = this;
            androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> r0 = r2.anchorPositionInRootState
            if (r0 != 0) goto L11
            androidx.compose.foundation.MagnifierNode$anchorPositionInRoot$1 r0 = new androidx.compose.foundation.MagnifierNode$anchorPositionInRoot$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r0)
            r2.anchorPositionInRootState = r0
        L11:
            androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> r0 = r2.anchorPositionInRootState
            if (r0 == 0) goto L20
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            long r0 = r0.m3609unboximpl()
            goto L26
        L20:
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
        L26:
            return r0
    }

    private final androidx.compose.ui.layout.LayoutCoordinates getLayoutCoordinates() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.layoutCoordinates$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    private final void recreateMagnifier() {
            r11 = this;
            androidx.compose.foundation.PlatformMagnifier r0 = r11.magnifier
            if (r0 == 0) goto L7
            r0.dismiss()
        L7:
            android.view.View r0 = r11.view
            if (r0 != 0) goto L12
            r0 = r11
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            android.view.View r0 = androidx.compose.ui.node.DelegatableNode_androidKt.requireView(r0)
        L12:
            r2 = r0
            r11.view = r2
            androidx.compose.ui.unit.Density r0 = r11.density
            if (r0 != 0) goto L20
            r0 = r11
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.unit.Density r0 = androidx.compose.ui.node.DelegatableNodeKt.requireDensity(r0)
        L20:
            r9 = r0
            r11.density = r9
            androidx.compose.foundation.PlatformMagnifierFactory r1 = r11.platformMagnifierFactory
            boolean r3 = r11.useTextDefault
            long r4 = r11.size
            float r6 = r11.cornerRadius
            float r7 = r11.elevation
            boolean r8 = r11.clippingEnabled
            float r10 = r11.zoom
            androidx.compose.foundation.PlatformMagnifier r0 = r1.mo327createnHHXs2Y(r2, r3, r4, r6, r7, r8, r9, r10)
            r11.magnifier = r0
            r11.updateSizeIfNecessary()
            return
    }

    private final void setLayoutCoordinates(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.layoutCoordinates$delegate
            r0.setValue(r2)
            return
    }

    private final void updateMagnifier() {
            r8 = this;
            androidx.compose.ui.unit.Density r0 = r8.density
            if (r0 != 0) goto Ld
            r0 = r8
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.unit.Density r0 = androidx.compose.ui.node.DelegatableNodeKt.requireDensity(r0)
            r8.density = r0
        Ld:
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r1 = r8.sourceCenter
            java.lang.Object r1 = r1.invoke(r0)
            androidx.compose.ui.geometry.Offset r1 = (androidx.compose.ui.geometry.Offset) r1
            long r1 = r1.m3609unboximpl()
            boolean r3 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r1)
            if (r3 == 0) goto L7d
            long r3 = r8.m293getAnchorPositionInRootF1C5BW0()
            boolean r3 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r3)
            if (r3 == 0) goto L7d
            long r3 = r8.m293getAnchorPositionInRootF1C5BW0()
            long r1 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r3, r1)
            r8.sourceCenterInRoot = r1
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r1 = r8.magnifierCenter
            if (r1 == 0) goto L60
            java.lang.Object r0 = r1.invoke(r0)
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            long r0 = r0.m3609unboximpl()
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r0)
            long r1 = r0.m3609unboximpl()
            boolean r1 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r1)
            if (r1 == 0) goto L50
            goto L51
        L50:
            r0 = 0
        L51:
            if (r0 == 0) goto L60
            long r0 = r0.m3609unboximpl()
            long r2 = r8.m293getAnchorPositionInRootF1C5BW0()
            long r0 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r2, r0)
            goto L66
        L60:
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
        L66:
            r5 = r0
            androidx.compose.foundation.PlatformMagnifier r0 = r8.magnifier
            if (r0 != 0) goto L6e
            r8.recreateMagnifier()
        L6e:
            androidx.compose.foundation.PlatformMagnifier r2 = r8.magnifier
            if (r2 == 0) goto L79
            long r3 = r8.sourceCenterInRoot
            float r7 = r8.zoom
            r2.mo326updateWko1d7g(r3, r5, r7)
        L79:
            r8.updateSizeIfNecessary()
            return
        L7d:
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
            r8.sourceCenterInRoot = r0
            androidx.compose.foundation.PlatformMagnifier r0 = r8.magnifier
            if (r0 == 0) goto L8c
            r0.dismiss()
        L8c:
            return
    }

    private final void updateSizeIfNecessary() {
            r5 = this;
            androidx.compose.foundation.PlatformMagnifier r0 = r5.magnifier
            if (r0 != 0) goto L5
            return
        L5:
            androidx.compose.ui.unit.Density r1 = r5.density
            if (r1 != 0) goto La
            return
        La:
            long r2 = r0.mo325getSizeYbymL2g()
            androidx.compose.ui.unit.IntSize r4 = r5.previousSize
            boolean r2 = androidx.compose.ui.unit.IntSize.m6466equalsimpl(r2, r4)
            if (r2 != 0) goto L37
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.DpSize, kotlin.Unit> r2 = r5.onSizeChanged
            if (r2 == 0) goto L2d
            long r3 = r0.mo325getSizeYbymL2g()
            long r3 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r3)
            long r3 = r1.mo371toDpSizekrfVVM(r3)
            androidx.compose.ui.unit.DpSize r1 = androidx.compose.ui.unit.DpSize.m6385boximpl(r3)
            r2.invoke(r1)
        L2d:
            long r0 = r0.mo325getSizeYbymL2g()
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m6461boximpl(r0)
            r5.previousSize = r0
        L37:
            return
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            r2 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.foundation.Magnifier_androidKt.getMagnifierPositionInRoot()
            androidx.compose.foundation.MagnifierNode$applySemantics$1 r1 = new androidx.compose.foundation.MagnifierNode$applySemantics$1
            r1.<init>(r2)
            r3.set(r0, r1)
            return
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r2) {
            r1 = this;
            r2.drawContent()
            kotlinx.coroutines.channels.Channel<kotlin.Unit> r2 = r1.drawSignalChannel
            if (r2 == 0) goto L10
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.mo8126trySendJP2dKIU(r0)
            kotlinx.coroutines.channels.ChannelResult.m8136boximpl(r2)
        L10:
            return
    }

    public final boolean getClippingEnabled() {
            r1 = this;
            boolean r0 = r1.clippingEnabled
            return r0
    }

    /* renamed from: getCornerRadius-D9Ej5fM  reason: not valid java name */
    public final float m294getCornerRadiusD9Ej5fM() {
            r1 = this;
            float r0 = r1.cornerRadius
            return r0
    }

    /* renamed from: getElevation-D9Ej5fM  reason: not valid java name */
    public final float m295getElevationD9Ej5fM() {
            r1 = this;
            float r0 = r1.elevation
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> getMagnifierCenter() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r0 = r1.magnifierCenter
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.DpSize, kotlin.Unit> getOnSizeChanged() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.DpSize, kotlin.Unit> r0 = r1.onSizeChanged
            return r0
    }

    public final androidx.compose.foundation.PlatformMagnifierFactory getPlatformMagnifierFactory() {
            r1 = this;
            androidx.compose.foundation.PlatformMagnifierFactory r0 = r1.platformMagnifierFactory
            return r0
    }

    /* renamed from: getSize-MYxV2XQ  reason: not valid java name */
    public final long m296getSizeMYxV2XQ() {
            r2 = this;
            long r0 = r2.size
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> getSourceCenter() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r0 = r1.sourceCenter
            return r0
    }

    public final boolean getUseTextDefault() {
            r1 = this;
            boolean r0 = r1.useTextDefault
            return r0
    }

    public final float getZoom() {
            r1 = this;
            float r0 = r1.zoom
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r9 = this;
            r9.onObservedReadsChanged()
            r0 = 7
            r1 = 0
            r2 = 0
            kotlinx.coroutines.channels.Channel r0 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r1, r2, r2, r0, r2)
            r9.drawSignalChannel = r0
            kotlinx.coroutines.CoroutineScope r3 = r9.getCoroutineScope()
            androidx.compose.foundation.MagnifierNode$onAttach$1 r0 = new androidx.compose.foundation.MagnifierNode$onAttach$1
            r0.<init>(r9, r2)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r1 = this;
            androidx.compose.foundation.PlatformMagnifier r0 = r1.magnifier
            if (r0 == 0) goto L7
            r0.dismiss()
        L7:
            r0 = 0
            r1.magnifier = r0
            return
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0 = this;
            r0.setLayoutCoordinates(r1)
            return
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public void onObservedReadsChanged() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            androidx.compose.foundation.MagnifierNode$onObservedReadsChanged$1 r1 = new androidx.compose.foundation.MagnifierNode$onObservedReadsChanged$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.node.ObserverModifierNodeKt.observeReads(r0, r1)
            return
    }

    public final void setClippingEnabled(boolean r1) {
            r0 = this;
            r0.clippingEnabled = r1
            return
    }

    /* renamed from: setCornerRadius-0680j_4  reason: not valid java name */
    public final void m297setCornerRadius0680j_4(float r1) {
            r0 = this;
            r0.cornerRadius = r1
            return
    }

    /* renamed from: setElevation-0680j_4  reason: not valid java name */
    public final void m298setElevation0680j_4(float r1) {
            r0 = this;
            r0.elevation = r1
            return
    }

    public final void setMagnifierCenter(kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r1) {
            r0 = this;
            r0.magnifierCenter = r1
            return
    }

    public final void setOnSizeChanged(kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.DpSize, kotlin.Unit> r1) {
            r0 = this;
            r0.onSizeChanged = r1
            return
    }

    public final void setPlatformMagnifierFactory(androidx.compose.foundation.PlatformMagnifierFactory r1) {
            r0 = this;
            r0.platformMagnifierFactory = r1
            return
    }

    /* renamed from: setSize-EaSLcWc  reason: not valid java name */
    public final void m299setSizeEaSLcWc(long r1) {
            r0 = this;
            r0.size = r1
            return
    }

    public final void setSourceCenter(kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r1) {
            r0 = this;
            r0.sourceCenter = r1
            return
    }

    public final void setUseTextDefault(boolean r1) {
            r0 = this;
            r0.useTextDefault = r1
            return
    }

    public final void setZoom(float r1) {
            r0 = this;
            r0.zoom = r1
            return
    }

    /* renamed from: update-5F03MCQ  reason: not valid java name */
    public final void m300update5F03MCQ(kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r21, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r22, float r23, boolean r24, long r25, float r27, float r28, boolean r29, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.DpSize, kotlin.Unit> r30, androidx.compose.foundation.PlatformMagnifierFactory r31) {
            r20 = this;
            r0 = r20
            r1 = r23
            r2 = r24
            r3 = r25
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r31
            float r9 = r0.zoom
            long r10 = r0.size
            float r12 = r0.cornerRadius
            boolean r13 = r0.useTextDefault
            float r14 = r0.elevation
            boolean r15 = r0.clippingEnabled
            r16 = r15
            androidx.compose.foundation.PlatformMagnifierFactory r15 = r0.platformMagnifierFactory
            r17 = r15
            android.view.View r15 = r0.view
            r18 = r15
            androidx.compose.ui.unit.Density r15 = r0.density
            r19 = r15
            r15 = r21
            r0.sourceCenter = r15
            r15 = r22
            r0.magnifierCenter = r15
            r0.zoom = r1
            r0.useTextDefault = r2
            r0.size = r3
            r0.cornerRadius = r5
            r0.elevation = r6
            r0.clippingEnabled = r7
            r15 = r30
            r0.onSizeChanged = r15
            r0.platformMagnifierFactory = r8
            r15 = r0
            androidx.compose.ui.node.DelegatableNode r15 = (androidx.compose.ui.node.DelegatableNode) r15
            android.view.View r8 = androidx.compose.ui.node.DelegatableNode_androidKt.requireView(r15)
            androidx.compose.ui.unit.Density r15 = androidx.compose.ui.node.DelegatableNodeKt.requireDensity(r15)
            r21 = r8
            androidx.compose.foundation.PlatformMagnifier r8 = r0.magnifier
            if (r8 == 0) goto L98
            boolean r1 = androidx.compose.foundation.Magnifier_androidKt.equalsIncludingNaN(r1, r9)
            if (r1 != 0) goto L61
            boolean r1 = r31.getCanUpdateZoom()
            if (r1 == 0) goto L95
        L61:
            boolean r1 = androidx.compose.ui.unit.DpSize.m6394equalsimpl0(r3, r10)
            if (r1 == 0) goto L95
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r5, r12)
            if (r1 == 0) goto L95
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r6, r14)
            if (r1 == 0) goto L95
            if (r2 != r13) goto L95
            r1 = r16
            if (r7 != r1) goto L95
            r3 = r21
            r1 = r31
            r2 = r17
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L95
            r1 = r18
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r1 == 0) goto L95
            r1 = r19
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r1)
            if (r1 != 0) goto L98
        L95:
            r20.recreateMagnifier()
        L98:
            r20.updateMagnifier()
            return
    }
}
