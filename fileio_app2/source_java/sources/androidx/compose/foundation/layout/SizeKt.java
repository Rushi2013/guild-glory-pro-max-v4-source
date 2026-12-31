package androidx.compose.foundation.layout;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u000b\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0016\u0010\u0012\u001a\u00020\f*\u00020\f2\b\b\u0003\u0010\u0013\u001a\u00020\u0014H\u0007\u001a\u0016\u0010\u0015\u001a\u00020\f*\u00020\f2\b\b\u0003\u0010\u0013\u001a\u00020\u0014H\u0007\u001a\u0016\u0010\u0016\u001a\u00020\f*\u00020\f2\b\b\u0003\u0010\u0013\u001a\u00020\u0014H\u0007\u001a\u001e\u0010\u0017\u001a\u00020\f*\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a*\u0010\u001a\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0011\u001a\u001e\u0010\u001e\u001a\u00020\f*\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0019\u001a*\u0010 \u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0011\u001a\u001e\u0010\"\u001a\u00020\f*\u00020\f2\u0006\u0010#\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010\u0019\u001a&\u0010\"\u001a\u00020\f*\u00020\f2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010\u0011\u001a\u001e\u0010\"\u001a\u00020\f*\u00020\f2\u0006\u0010#\u001a\u00020'H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a>\u0010*\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010+\u001a\u00020\u000e2\b\b\u0002\u0010,\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a\u001e\u0010/\u001a\u00020\f*\u00020\f2\u0006\u0010%\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b0\u0010\u0019\u001a*\u00101\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b2\u0010\u0011\u001a\u001e\u0010#\u001a\u00020\f*\u00020\f2\u0006\u0010#\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b3\u0010\u0019\u001a&\u0010#\u001a\u00020\f*\u00020\f2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b4\u0010\u0011\u001a\u001e\u0010#\u001a\u00020\f*\u00020\f2\u0006\u0010#\u001a\u00020'H\u0007ø\u0001\u0000¢\u0006\u0004\b5\u0010)\u001a>\u00106\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010+\u001a\u00020\u000e2\b\b\u0002\u0010,\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b7\u0010.\u001a\u001e\u0010%\u001a\u00020\f*\u00020\f2\u0006\u0010%\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b8\u0010\u0019\u001a*\u00109\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b:\u0010\u0011\u001a \u0010;\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020?H\u0007\u001a \u0010@\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010<\u001a\u00020A2\b\b\u0002\u0010>\u001a\u00020?H\u0007\u001a \u0010B\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010<\u001a\u00020C2\b\b\u0002\u0010>\u001a\u00020?H\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006D"}, d2 = {"FillWholeMaxHeight", "Landroidx/compose/foundation/layout/FillElement;", "FillWholeMaxSize", "FillWholeMaxWidth", "WrapContentHeightCenter", "Landroidx/compose/foundation/layout/WrapContentElement;", "WrapContentHeightTop", "WrapContentSizeCenter", "WrapContentSizeTopStart", "WrapContentWidthCenter", "WrapContentWidthStart", "defaultMinSize", "Landroidx/compose/ui/Modifier;", "minWidth", "Landroidx/compose/ui/unit/Dp;", "minHeight", "defaultMinSize-VpY3zN4", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "fillMaxHeight", "fraction", "", "fillMaxSize", "fillMaxWidth", "height", "height-3ABfNKs", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "heightIn", "min", "max", "heightIn-VpY3zN4", "requiredHeight", "requiredHeight-3ABfNKs", "requiredHeightIn", "requiredHeightIn-VpY3zN4", "requiredSize", "size", "requiredSize-3ABfNKs", "width", "requiredSize-VpY3zN4", "Landroidx/compose/ui/unit/DpSize;", "requiredSize-6HolHcs", "(Landroidx/compose/ui/Modifier;J)Landroidx/compose/ui/Modifier;", "requiredSizeIn", "maxWidth", "maxHeight", "requiredSizeIn-qDBjuR0", "(Landroidx/compose/ui/Modifier;FFFF)Landroidx/compose/ui/Modifier;", "requiredWidth", "requiredWidth-3ABfNKs", "requiredWidthIn", "requiredWidthIn-VpY3zN4", "size-3ABfNKs", "size-VpY3zN4", "size-6HolHcs", "sizeIn", "sizeIn-qDBjuR0", "width-3ABfNKs", "widthIn", "widthIn-VpY3zN4", "wrapContentHeight", "align", "Landroidx/compose/ui/Alignment$Vertical;", "unbounded", "", "wrapContentSize", "Landroidx/compose/ui/Alignment;", "wrapContentWidth", "Landroidx/compose/ui/Alignment$Horizontal;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SizeKt {
    private static final androidx.compose.foundation.layout.FillElement FillWholeMaxHeight = null;
    private static final androidx.compose.foundation.layout.FillElement FillWholeMaxSize = null;
    private static final androidx.compose.foundation.layout.FillElement FillWholeMaxWidth = null;
    private static final androidx.compose.foundation.layout.WrapContentElement WrapContentHeightCenter = null;
    private static final androidx.compose.foundation.layout.WrapContentElement WrapContentHeightTop = null;
    private static final androidx.compose.foundation.layout.WrapContentElement WrapContentSizeCenter = null;
    private static final androidx.compose.foundation.layout.WrapContentElement WrapContentSizeTopStart = null;
    private static final androidx.compose.foundation.layout.WrapContentElement WrapContentWidthCenter = null;
    private static final androidx.compose.foundation.layout.WrapContentElement WrapContentWidthStart = null;

    static {
            androidx.compose.foundation.layout.FillElement$Companion r0 = androidx.compose.foundation.layout.FillElement.Companion
            r1 = 1065353216(0x3f800000, float:1.0)
            androidx.compose.foundation.layout.FillElement r0 = r0.width(r1)
            androidx.compose.foundation.layout.SizeKt.FillWholeMaxWidth = r0
            androidx.compose.foundation.layout.FillElement$Companion r0 = androidx.compose.foundation.layout.FillElement.Companion
            androidx.compose.foundation.layout.FillElement r0 = r0.height(r1)
            androidx.compose.foundation.layout.SizeKt.FillWholeMaxHeight = r0
            androidx.compose.foundation.layout.FillElement$Companion r0 = androidx.compose.foundation.layout.FillElement.Companion
            androidx.compose.foundation.layout.FillElement r0 = r0.size(r1)
            androidx.compose.foundation.layout.SizeKt.FillWholeMaxSize = r0
            androidx.compose.foundation.layout.WrapContentElement$Companion r0 = androidx.compose.foundation.layout.WrapContentElement.Companion
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r1 = r1.getCenterHorizontally()
            r2 = 0
            androidx.compose.foundation.layout.WrapContentElement r0 = r0.width(r1, r2)
            androidx.compose.foundation.layout.SizeKt.WrapContentWidthCenter = r0
            androidx.compose.foundation.layout.WrapContentElement$Companion r0 = androidx.compose.foundation.layout.WrapContentElement.Companion
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r1 = r1.getStart()
            androidx.compose.foundation.layout.WrapContentElement r0 = r0.width(r1, r2)
            androidx.compose.foundation.layout.SizeKt.WrapContentWidthStart = r0
            androidx.compose.foundation.layout.WrapContentElement$Companion r0 = androidx.compose.foundation.layout.WrapContentElement.Companion
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getCenterVertically()
            androidx.compose.foundation.layout.WrapContentElement r0 = r0.height(r1, r2)
            androidx.compose.foundation.layout.SizeKt.WrapContentHeightCenter = r0
            androidx.compose.foundation.layout.WrapContentElement$Companion r0 = androidx.compose.foundation.layout.WrapContentElement.Companion
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getTop()
            androidx.compose.foundation.layout.WrapContentElement r0 = r0.height(r1, r2)
            androidx.compose.foundation.layout.SizeKt.WrapContentHeightTop = r0
            androidx.compose.foundation.layout.WrapContentElement$Companion r0 = androidx.compose.foundation.layout.WrapContentElement.Companion
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
            androidx.compose.foundation.layout.WrapContentElement r0 = r0.size(r1, r2)
            androidx.compose.foundation.layout.SizeKt.WrapContentSizeCenter = r0
            androidx.compose.foundation.layout.WrapContentElement$Companion r0 = androidx.compose.foundation.layout.WrapContentElement.Companion
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopStart()
            androidx.compose.foundation.layout.WrapContentElement r0 = r0.size(r1, r2)
            androidx.compose.foundation.layout.SizeKt.WrapContentSizeTopStart = r0
            return
    }

    /* renamed from: defaultMinSize-VpY3zN4  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m710defaultMinSizeVpY3zN4(androidx.compose.ui.Modifier r2, float r3, float r4) {
            androidx.compose.foundation.layout.UnspecifiedConstraintsElement r0 = new androidx.compose.foundation.layout.UnspecifiedConstraintsElement
            r1 = 0
            r0.<init>(r3, r4, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }

    /* renamed from: defaultMinSize-VpY3zN4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m711defaultMinSizeVpY3zN4$default(androidx.compose.ui.Modifier r0, float r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto L14
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        L14:
            androidx.compose.ui.Modifier r0 = m710defaultMinSizeVpY3zN4(r0, r1, r2)
            return r0
    }

    public static final androidx.compose.ui.Modifier fillMaxHeight(androidx.compose.ui.Modifier r1, float r2) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L9
            androidx.compose.foundation.layout.FillElement r2 = androidx.compose.foundation.layout.SizeKt.FillWholeMaxHeight
            goto Lf
        L9:
            androidx.compose.foundation.layout.FillElement$Companion r0 = androidx.compose.foundation.layout.FillElement.Companion
            androidx.compose.foundation.layout.FillElement r2 = r0.height(r2)
        Lf:
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier fillMaxHeight$default(androidx.compose.ui.Modifier r0, float r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 1065353216(0x3f800000, float:1.0)
        L6:
            androidx.compose.ui.Modifier r0 = fillMaxHeight(r0, r1)
            return r0
    }

    public static final androidx.compose.ui.Modifier fillMaxSize(androidx.compose.ui.Modifier r1, float r2) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L9
            androidx.compose.foundation.layout.FillElement r2 = androidx.compose.foundation.layout.SizeKt.FillWholeMaxSize
            goto Lf
        L9:
            androidx.compose.foundation.layout.FillElement$Companion r0 = androidx.compose.foundation.layout.FillElement.Companion
            androidx.compose.foundation.layout.FillElement r2 = r0.size(r2)
        Lf:
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier fillMaxSize$default(androidx.compose.ui.Modifier r0, float r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 1065353216(0x3f800000, float:1.0)
        L6:
            androidx.compose.ui.Modifier r0 = fillMaxSize(r0, r1)
            return r0
    }

    public static final androidx.compose.ui.Modifier fillMaxWidth(androidx.compose.ui.Modifier r1, float r2) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L9
            androidx.compose.foundation.layout.FillElement r2 = androidx.compose.foundation.layout.SizeKt.FillWholeMaxWidth
            goto Lf
        L9:
            androidx.compose.foundation.layout.FillElement$Companion r0 = androidx.compose.foundation.layout.FillElement.Companion
            androidx.compose.foundation.layout.FillElement r2 = r0.width(r2)
        Lf:
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier fillMaxWidth$default(androidx.compose.ui.Modifier r0, float r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 1065353216(0x3f800000, float:1.0)
        L6:
            androidx.compose.ui.Modifier r0 = fillMaxWidth(r0, r1)
            return r0
    }

    /* renamed from: height-3ABfNKs  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m712height3ABfNKs(androidx.compose.ui.Modifier r10, float r11) {
            androidx.compose.foundation.layout.SizeElement r9 = new androidx.compose.foundation.layout.SizeElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.layout.SizeKt$height-3ABfNKs$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$height-3ABfNKs$$inlined$debugInspectorInfo$1
            r0.<init>(r11)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r6 = r0
            r7 = 5
            r8 = 0
            r1 = 0
            r3 = 0
            r5 = 1
            r0 = r9
            r2 = r11
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Modifier r10 = r10.then(r9)
            return r10
    }

    /* renamed from: heightIn-VpY3zN4  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m713heightInVpY3zN4(androidx.compose.ui.Modifier r10, float r11, float r12) {
            androidx.compose.foundation.layout.SizeElement r9 = new androidx.compose.foundation.layout.SizeElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.layout.SizeKt$heightIn-VpY3zN4$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$heightIn-VpY3zN4$$inlined$debugInspectorInfo$1
            r0.<init>(r11, r12)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r6 = r0
            r7 = 5
            r8 = 0
            r1 = 0
            r3 = 0
            r5 = 1
            r0 = r9
            r2 = r11
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Modifier r10 = r10.then(r9)
            return r10
    }

    /* renamed from: heightIn-VpY3zN4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m714heightInVpY3zN4$default(androidx.compose.ui.Modifier r0, float r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto L14
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        L14:
            androidx.compose.ui.Modifier r0 = m713heightInVpY3zN4(r0, r1, r2)
            return r0
    }

    /* renamed from: requiredHeight-3ABfNKs  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m715requiredHeight3ABfNKs(androidx.compose.ui.Modifier r10, float r11) {
            androidx.compose.foundation.layout.SizeElement r9 = new androidx.compose.foundation.layout.SizeElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.layout.SizeKt$requiredHeight-3ABfNKs$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$requiredHeight-3ABfNKs$$inlined$debugInspectorInfo$1
            r0.<init>(r11)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r6 = r0
            r7 = 5
            r8 = 0
            r1 = 0
            r3 = 0
            r5 = 0
            r0 = r9
            r2 = r11
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Modifier r10 = r10.then(r9)
            return r10
    }

    /* renamed from: requiredHeightIn-VpY3zN4  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m716requiredHeightInVpY3zN4(androidx.compose.ui.Modifier r10, float r11, float r12) {
            androidx.compose.foundation.layout.SizeElement r9 = new androidx.compose.foundation.layout.SizeElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.layout.SizeKt$requiredHeightIn-VpY3zN4$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$requiredHeightIn-VpY3zN4$$inlined$debugInspectorInfo$1
            r0.<init>(r11, r12)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r6 = r0
            r7 = 5
            r8 = 0
            r1 = 0
            r3 = 0
            r5 = 0
            r0 = r9
            r2 = r11
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Modifier r10 = r10.then(r9)
            return r10
    }

    /* renamed from: requiredHeightIn-VpY3zN4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m717requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier r0, float r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto L14
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        L14:
            androidx.compose.ui.Modifier r0 = m716requiredHeightInVpY3zN4(r0, r1, r2)
            return r0
    }

    /* renamed from: requiredSize-3ABfNKs  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m718requiredSize3ABfNKs(androidx.compose.ui.Modifier r9, float r10) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.layout.SizeKt$requiredSize-3ABfNKs$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$requiredSize-3ABfNKs$$inlined$debugInspectorInfo$1
            r0.<init>(r10)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            r7 = r0
            androidx.compose.foundation.layout.SizeElement r0 = new androidx.compose.foundation.layout.SizeElement
            r6 = 0
            r8 = 0
            r1 = r0
            r2 = r10
            r3 = r10
            r4 = r10
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r9 = r9.then(r0)
            return r9
    }

    /* renamed from: requiredSize-6HolHcs  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m719requiredSize6HolHcs(androidx.compose.ui.Modifier r1, long r2) {
            float r0 = androidx.compose.ui.unit.DpSize.m6397getWidthD9Ej5fM(r2)
            float r2 = androidx.compose.ui.unit.DpSize.m6395getHeightD9Ej5fM(r2)
            androidx.compose.ui.Modifier r1 = m720requiredSizeVpY3zN4(r1, r0, r2)
            return r1
    }

    /* renamed from: requiredSize-VpY3zN4  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m720requiredSizeVpY3zN4(androidx.compose.ui.Modifier r9, float r10, float r11) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.layout.SizeKt$requiredSize-VpY3zN4$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$requiredSize-VpY3zN4$$inlined$debugInspectorInfo$1
            r0.<init>(r10, r11)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            r7 = r0
            androidx.compose.foundation.layout.SizeElement r0 = new androidx.compose.foundation.layout.SizeElement
            r6 = 0
            r8 = 0
            r1 = r0
            r2 = r10
            r3 = r11
            r4 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r9 = r9.then(r0)
            return r9
    }

    /* renamed from: requiredSizeIn-qDBjuR0  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m721requiredSizeInqDBjuR0(androidx.compose.ui.Modifier r9, float r10, float r11, float r12, float r13) {
            androidx.compose.foundation.layout.SizeElement r8 = new androidx.compose.foundation.layout.SizeElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.layout.SizeKt$requiredSizeIn-qDBjuR0$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$requiredSizeIn-qDBjuR0$$inlined$debugInspectorInfo$1
            r0.<init>(r10, r11, r12, r13)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r6 = r0
            r7 = 0
            r5 = 0
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r9 = r9.then(r8)
            return r9
    }

    /* renamed from: requiredSizeIn-qDBjuR0$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m722requiredSizeInqDBjuR0$default(androidx.compose.ui.Modifier r0, float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
        La:
            r6 = r5 & 2
            if (r6 == 0) goto L14
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        L14:
            r6 = r5 & 4
            if (r6 == 0) goto L1e
            androidx.compose.ui.unit.Dp$Companion r3 = androidx.compose.ui.unit.Dp.Companion
            float r3 = r3.m6319getUnspecifiedD9Ej5fM()
        L1e:
            r5 = r5 & 8
            if (r5 == 0) goto L28
            androidx.compose.ui.unit.Dp$Companion r4 = androidx.compose.ui.unit.Dp.Companion
            float r4 = r4.m6319getUnspecifiedD9Ej5fM()
        L28:
            androidx.compose.ui.Modifier r0 = m721requiredSizeInqDBjuR0(r0, r1, r2, r3, r4)
            return r0
    }

    /* renamed from: requiredWidth-3ABfNKs  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m723requiredWidth3ABfNKs(androidx.compose.ui.Modifier r10, float r11) {
            androidx.compose.foundation.layout.SizeElement r9 = new androidx.compose.foundation.layout.SizeElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.layout.SizeKt$requiredWidth-3ABfNKs$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$requiredWidth-3ABfNKs$$inlined$debugInspectorInfo$1
            r0.<init>(r11)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r6 = r0
            r7 = 10
            r8 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r0 = r9
            r1 = r11
            r3 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Modifier r10 = r10.then(r9)
            return r10
    }

    /* renamed from: requiredWidthIn-VpY3zN4  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m724requiredWidthInVpY3zN4(androidx.compose.ui.Modifier r10, float r11, float r12) {
            androidx.compose.foundation.layout.SizeElement r9 = new androidx.compose.foundation.layout.SizeElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.layout.SizeKt$requiredWidthIn-VpY3zN4$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$requiredWidthIn-VpY3zN4$$inlined$debugInspectorInfo$1
            r0.<init>(r11, r12)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r6 = r0
            r7 = 10
            r8 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r0 = r9
            r1 = r11
            r3 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Modifier r10 = r10.then(r9)
            return r10
    }

    /* renamed from: requiredWidthIn-VpY3zN4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m725requiredWidthInVpY3zN4$default(androidx.compose.ui.Modifier r0, float r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto L14
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        L14:
            androidx.compose.ui.Modifier r0 = m724requiredWidthInVpY3zN4(r0, r1, r2)
            return r0
    }

    /* renamed from: size-3ABfNKs  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m726size3ABfNKs(androidx.compose.ui.Modifier r9, float r10) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.layout.SizeKt$size-3ABfNKs$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$size-3ABfNKs$$inlined$debugInspectorInfo$1
            r0.<init>(r10)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            r7 = r0
            androidx.compose.foundation.layout.SizeElement r0 = new androidx.compose.foundation.layout.SizeElement
            r6 = 1
            r8 = 0
            r1 = r0
            r2 = r10
            r3 = r10
            r4 = r10
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r9 = r9.then(r0)
            return r9
    }

    /* renamed from: size-6HolHcs  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m727size6HolHcs(androidx.compose.ui.Modifier r1, long r2) {
            float r0 = androidx.compose.ui.unit.DpSize.m6397getWidthD9Ej5fM(r2)
            float r2 = androidx.compose.ui.unit.DpSize.m6395getHeightD9Ej5fM(r2)
            androidx.compose.ui.Modifier r1 = m728sizeVpY3zN4(r1, r0, r2)
            return r1
    }

    /* renamed from: size-VpY3zN4  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m728sizeVpY3zN4(androidx.compose.ui.Modifier r9, float r10, float r11) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.layout.SizeKt$size-VpY3zN4$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$size-VpY3zN4$$inlined$debugInspectorInfo$1
            r0.<init>(r10, r11)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            r7 = r0
            androidx.compose.foundation.layout.SizeElement r0 = new androidx.compose.foundation.layout.SizeElement
            r6 = 1
            r8 = 0
            r1 = r0
            r2 = r10
            r3 = r11
            r4 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r9 = r9.then(r0)
            return r9
    }

    /* renamed from: sizeIn-qDBjuR0  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m729sizeInqDBjuR0(androidx.compose.ui.Modifier r9, float r10, float r11, float r12, float r13) {
            androidx.compose.foundation.layout.SizeElement r8 = new androidx.compose.foundation.layout.SizeElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.layout.SizeKt$sizeIn-qDBjuR0$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$sizeIn-qDBjuR0$$inlined$debugInspectorInfo$1
            r0.<init>(r10, r11, r12, r13)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r6 = r0
            r7 = 0
            r5 = 1
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r9 = r9.then(r8)
            return r9
    }

    /* renamed from: sizeIn-qDBjuR0$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m730sizeInqDBjuR0$default(androidx.compose.ui.Modifier r0, float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
        La:
            r6 = r5 & 2
            if (r6 == 0) goto L14
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        L14:
            r6 = r5 & 4
            if (r6 == 0) goto L1e
            androidx.compose.ui.unit.Dp$Companion r3 = androidx.compose.ui.unit.Dp.Companion
            float r3 = r3.m6319getUnspecifiedD9Ej5fM()
        L1e:
            r5 = r5 & 8
            if (r5 == 0) goto L28
            androidx.compose.ui.unit.Dp$Companion r4 = androidx.compose.ui.unit.Dp.Companion
            float r4 = r4.m6319getUnspecifiedD9Ej5fM()
        L28:
            androidx.compose.ui.Modifier r0 = m729sizeInqDBjuR0(r0, r1, r2, r3, r4)
            return r0
    }

    /* renamed from: width-3ABfNKs  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m731width3ABfNKs(androidx.compose.ui.Modifier r10, float r11) {
            androidx.compose.foundation.layout.SizeElement r9 = new androidx.compose.foundation.layout.SizeElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.layout.SizeKt$width-3ABfNKs$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$width-3ABfNKs$$inlined$debugInspectorInfo$1
            r0.<init>(r11)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r6 = r0
            r7 = 10
            r8 = 0
            r2 = 0
            r4 = 0
            r5 = 1
            r0 = r9
            r1 = r11
            r3 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Modifier r10 = r10.then(r9)
            return r10
    }

    /* renamed from: widthIn-VpY3zN4  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m732widthInVpY3zN4(androidx.compose.ui.Modifier r10, float r11, float r12) {
            androidx.compose.foundation.layout.SizeElement r9 = new androidx.compose.foundation.layout.SizeElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.layout.SizeKt$widthIn-VpY3zN4$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.SizeKt$widthIn-VpY3zN4$$inlined$debugInspectorInfo$1
            r0.<init>(r11, r12)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r6 = r0
            r7 = 10
            r8 = 0
            r2 = 0
            r4 = 0
            r5 = 1
            r0 = r9
            r1 = r11
            r3 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Modifier r10 = r10.then(r9)
            return r10
    }

    /* renamed from: widthIn-VpY3zN4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m733widthInVpY3zN4$default(androidx.compose.ui.Modifier r0, float r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto L14
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        L14:
            androidx.compose.ui.Modifier r0 = m732widthInVpY3zN4(r0, r1, r2)
            return r0
    }

    public static final androidx.compose.ui.Modifier wrapContentHeight(androidx.compose.ui.Modifier r1, androidx.compose.ui.Alignment.Vertical r2, boolean r3) {
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r0 = r0.getCenterVertically()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L11
            if (r3 != 0) goto L11
            androidx.compose.foundation.layout.WrapContentElement r2 = androidx.compose.foundation.layout.SizeKt.WrapContentHeightCenter
            goto L28
        L11:
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r0 = r0.getTop()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L22
            if (r3 != 0) goto L22
            androidx.compose.foundation.layout.WrapContentElement r2 = androidx.compose.foundation.layout.SizeKt.WrapContentHeightTop
            goto L28
        L22:
            androidx.compose.foundation.layout.WrapContentElement$Companion r0 = androidx.compose.foundation.layout.WrapContentElement.Companion
            androidx.compose.foundation.layout.WrapContentElement r2 = r0.height(r2, r3)
        L28:
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier wrapContentHeight$default(androidx.compose.ui.Modifier r0, androidx.compose.ui.Alignment.Vertical r1, boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getCenterVertically()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto Lf
            r2 = 0
        Lf:
            androidx.compose.ui.Modifier r0 = wrapContentHeight(r0, r1, r2)
            return r0
    }

    public static final androidx.compose.ui.Modifier wrapContentSize(androidx.compose.ui.Modifier r1, androidx.compose.ui.Alignment r2, boolean r3) {
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getCenter()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L11
            if (r3 != 0) goto L11
            androidx.compose.foundation.layout.WrapContentElement r2 = androidx.compose.foundation.layout.SizeKt.WrapContentSizeCenter
            goto L28
        L11:
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getTopStart()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L22
            if (r3 != 0) goto L22
            androidx.compose.foundation.layout.WrapContentElement r2 = androidx.compose.foundation.layout.SizeKt.WrapContentSizeTopStart
            goto L28
        L22:
            androidx.compose.foundation.layout.WrapContentElement$Companion r0 = androidx.compose.foundation.layout.WrapContentElement.Companion
            androidx.compose.foundation.layout.WrapContentElement r2 = r0.size(r2, r3)
        L28:
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier wrapContentSize$default(androidx.compose.ui.Modifier r0, androidx.compose.ui.Alignment r1, boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto Lf
            r2 = 0
        Lf:
            androidx.compose.ui.Modifier r0 = wrapContentSize(r0, r1, r2)
            return r0
    }

    public static final androidx.compose.ui.Modifier wrapContentWidth(androidx.compose.ui.Modifier r1, androidx.compose.ui.Alignment.Horizontal r2, boolean r3) {
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r0 = r0.getCenterHorizontally()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L11
            if (r3 != 0) goto L11
            androidx.compose.foundation.layout.WrapContentElement r2 = androidx.compose.foundation.layout.SizeKt.WrapContentWidthCenter
            goto L28
        L11:
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r0 = r0.getStart()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L22
            if (r3 != 0) goto L22
            androidx.compose.foundation.layout.WrapContentElement r2 = androidx.compose.foundation.layout.SizeKt.WrapContentWidthStart
            goto L28
        L22:
            androidx.compose.foundation.layout.WrapContentElement$Companion r0 = androidx.compose.foundation.layout.WrapContentElement.Companion
            androidx.compose.foundation.layout.WrapContentElement r2 = r0.width(r2, r3)
        L28:
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier wrapContentWidth$default(androidx.compose.ui.Modifier r0, androidx.compose.ui.Alignment.Horizontal r1, boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r1 = r1.getCenterHorizontally()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto Lf
            r2 = 0
        Lf:
            androidx.compose.ui.Modifier r0 = wrapContentWidth(r0, r1, r2)
            return r0
    }
}
