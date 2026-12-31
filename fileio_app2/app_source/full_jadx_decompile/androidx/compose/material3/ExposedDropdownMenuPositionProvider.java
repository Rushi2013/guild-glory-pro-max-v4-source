package androidx.compose.material3;
/* compiled from: ExposedDropdownMenu.android.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u00128\b\u0002\u0010\n\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0002\u0010\u0011J2\u0010%\u001a\u00020&2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020(H\u0016ø\u0001\u0000¢\u0006\u0004\b,\u0010-R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000RA\u0010\n\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, d2 = {"Landroidx/compose/material3/ExposedDropdownMenuPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "density", "Landroidx/compose/ui/unit/Density;", "topWindowInsets", "", "keyboardSignalState", "Landroidx/compose/runtime/State;", "", "verticalMargin", "onPositionCalculated", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntRect;", "Lkotlin/ParameterName;", "name", "anchorBounds", "menuBounds", "(Landroidx/compose/ui/unit/Density;ILandroidx/compose/runtime/State;ILkotlin/jvm/functions/Function2;)V", "bottomToAnchorTop", "Landroidx/compose/material3/internal/MenuPosition$Vertical;", "bottomToWindowBottom", "getDensity", "()Landroidx/compose/ui/unit/Density;", "endToAnchorEnd", "Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "getKeyboardSignalState", "()Landroidx/compose/runtime/State;", "leftToWindowLeft", "getOnPositionCalculated", "()Lkotlin/jvm/functions/Function2;", "rightToWindowRight", "startToAnchorStart", "topToAnchorBottom", "topToWindowTop", "getTopWindowInsets", "()I", "getVerticalMargin", "calculatePosition", "Landroidx/compose/ui/unit/IntOffset;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "popupContentSize", "calculatePosition-llwVHH4", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ExposedDropdownMenuPositionProvider implements androidx.compose.ui.window.PopupPositionProvider {
    public static final int $stable = 0;
    private final androidx.compose.material3.internal.MenuPosition.Vertical bottomToAnchorTop;
    private final androidx.compose.material3.internal.MenuPosition.Vertical bottomToWindowBottom;
    private final androidx.compose.ui.unit.Density density;
    private final androidx.compose.material3.internal.MenuPosition.Horizontal endToAnchorEnd;
    private final androidx.compose.runtime.State<kotlin.Unit> keyboardSignalState;
    private final androidx.compose.material3.internal.MenuPosition.Horizontal leftToWindowLeft;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> onPositionCalculated;
    private final androidx.compose.material3.internal.MenuPosition.Horizontal rightToWindowRight;
    private final androidx.compose.material3.internal.MenuPosition.Horizontal startToAnchorStart;
    private final androidx.compose.material3.internal.MenuPosition.Vertical topToAnchorBottom;
    private final androidx.compose.material3.internal.MenuPosition.Vertical topToWindowTop;
    private final int topWindowInsets;
    private final int verticalMargin;


    static {
            return
    }

    public ExposedDropdownMenuPositionProvider(androidx.compose.ui.unit.Density r1, int r2, androidx.compose.runtime.State<kotlin.Unit> r3, int r4, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntRect, ? super androidx.compose.ui.unit.IntRect, kotlin.Unit> r5) {
            r0 = this;
            r0.<init>()
            r0.density = r1
            r0.topWindowInsets = r2
            r0.keyboardSignalState = r3
            r0.verticalMargin = r4
            r0.onPositionCalculated = r5
            androidx.compose.material3.internal.MenuPosition r1 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            r2 = 0
            r3 = 1
            r5 = 0
            androidx.compose.material3.internal.MenuPosition$Horizontal r1 = androidx.compose.material3.internal.MenuPosition.startToAnchorStart$default(r1, r2, r3, r5)
            r0.startToAnchorStart = r1
            androidx.compose.material3.internal.MenuPosition r1 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Horizontal r1 = androidx.compose.material3.internal.MenuPosition.endToAnchorEnd$default(r1, r2, r3, r5)
            r0.endToAnchorEnd = r1
            androidx.compose.material3.internal.MenuPosition r1 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Horizontal r1 = androidx.compose.material3.internal.MenuPosition.leftToWindowLeft$default(r1, r2, r3, r5)
            r0.leftToWindowLeft = r1
            androidx.compose.material3.internal.MenuPosition r1 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Horizontal r1 = androidx.compose.material3.internal.MenuPosition.rightToWindowRight$default(r1, r2, r3, r5)
            r0.rightToWindowRight = r1
            androidx.compose.material3.internal.MenuPosition r1 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Vertical r1 = androidx.compose.material3.internal.MenuPosition.topToAnchorBottom$default(r1, r2, r3, r5)
            r0.topToAnchorBottom = r1
            androidx.compose.material3.internal.MenuPosition r1 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Vertical r1 = androidx.compose.material3.internal.MenuPosition.bottomToAnchorTop$default(r1, r2, r3, r5)
            r0.bottomToAnchorTop = r1
            androidx.compose.material3.internal.MenuPosition r1 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Vertical r1 = r1.topToWindowTop(r4)
            r0.topToWindowTop = r1
            androidx.compose.material3.internal.MenuPosition r1 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Vertical r1 = r1.bottomToWindowBottom(r4)
            r0.bottomToWindowBottom = r1
            return
    }

    public /* synthetic */ ExposedDropdownMenuPositionProvider(androidx.compose.ui.unit.Density r7, int r8, androidx.compose.runtime.State r9, int r10, kotlin.jvm.functions.Function2 r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r6 = this;
            r13 = r12 & 4
            if (r13 == 0) goto L5
            r9 = 0
        L5:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto L12
            float r9 = androidx.compose.material3.MenuKt.getMenuVerticalMargin()
            int r10 = r7.mo367roundToPx0680j_4(r9)
        L12:
            r4 = r10
            r9 = r12 & 16
            if (r9 == 0) goto L1c
            androidx.compose.material3.ExposedDropdownMenuPositionProvider$2 r9 = androidx.compose.material3.ExposedDropdownMenuPositionProvider.AnonymousClass2.INSTANCE
            r11 = r9
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
        L1c:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public long mo345calculatePositionllwVHH4(androidx.compose.ui.unit.IntRect r17, long r18, androidx.compose.ui.unit.LayoutDirection r20, long r21) {
            r16 = this;
            r0 = r16
            r7 = r17
            androidx.compose.runtime.State<kotlin.Unit> r1 = r0.keyboardSignalState
            if (r1 == 0) goto Lb
            r1.getValue()
        Lb:
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r18)
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r18)
            int r3 = r0.topWindowInsets
            int r2 = r2 + r3
            long r8 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r2)
            r10 = 3
            androidx.compose.material3.internal.MenuPosition$Horizontal[] r1 = new androidx.compose.material3.internal.MenuPosition.Horizontal[r10]
            androidx.compose.material3.internal.MenuPosition$Horizontal r2 = r0.startToAnchorStart
            r11 = 0
            r1[r11] = r2
            androidx.compose.material3.internal.MenuPosition$Horizontal r2 = r0.endToAnchorEnd
            r12 = 1
            r1[r12] = r2
            long r2 = r17.m6450getCenternOccac()
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r8)
            r13 = 2
            int r3 = r3 / r13
            if (r2 >= r3) goto L3a
            androidx.compose.material3.internal.MenuPosition$Horizontal r2 = r0.leftToWindowLeft
            goto L3c
        L3a:
            androidx.compose.material3.internal.MenuPosition$Horizontal r2 = r0.rightToWindowRight
        L3c:
            r1[r13] = r2
            java.util.List r14 = kotlin.collections.CollectionsKt.listOf(r1)
            int r15 = r14.size()
            r6 = r11
        L47:
            if (r6 >= r15) goto L75
            java.lang.Object r1 = r14.get(r6)
            androidx.compose.material3.internal.MenuPosition$Horizontal r1 = (androidx.compose.material3.internal.MenuPosition.Horizontal) r1
            int r5 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r21)
            r2 = r17
            r3 = r8
            r13 = r6
            r6 = r20
            int r1 = r1.mo2571position95KtPRI(r2, r3, r5, r6)
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r14)
            if (r13 == r2) goto L76
            if (r1 < 0) goto L71
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r21)
            int r2 = r2 + r1
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r8)
            if (r2 > r3) goto L71
            goto L76
        L71:
            int r6 = r13 + 1
            r13 = 2
            goto L47
        L75:
            r1 = r11
        L76:
            androidx.compose.material3.internal.MenuPosition$Vertical[] r2 = new androidx.compose.material3.internal.MenuPosition.Vertical[r10]
            androidx.compose.material3.internal.MenuPosition$Vertical r3 = r0.topToAnchorBottom
            r2[r11] = r3
            androidx.compose.material3.internal.MenuPosition$Vertical r3 = r0.bottomToAnchorTop
            r2[r12] = r3
            long r3 = r17.m6450getCenternOccac()
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r3)
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r8)
            r5 = 2
            int r4 = r4 / r5
            if (r3 >= r4) goto L93
            androidx.compose.material3.internal.MenuPosition$Vertical r3 = r0.topToWindowTop
            goto L95
        L93:
            androidx.compose.material3.internal.MenuPosition$Vertical r3 = r0.bottomToWindowBottom
        L95:
            r2[r5] = r3
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            int r3 = r2.size()
            r4 = r11
        La0:
            if (r4 >= r3) goto Lc8
            java.lang.Object r5 = r2.get(r4)
            androidx.compose.material3.internal.MenuPosition$Vertical r5 = (androidx.compose.material3.internal.MenuPosition.Vertical) r5
            int r6 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r21)
            int r5 = r5.mo2572positionJVtK1S4(r7, r8, r6)
            int r6 = kotlin.collections.CollectionsKt.getLastIndex(r2)
            if (r4 == r6) goto Lc7
            if (r5 < 0) goto Lc4
            int r6 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r21)
            int r6 = r6 + r5
            int r10 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r8)
            if (r6 > r10) goto Lc4
            goto Lc7
        Lc4:
            int r4 = r4 + 1
            goto La0
        Lc7:
            r11 = r5
        Lc8:
            long r1 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r1, r11)
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> r3 = r0.onPositionCalculated
            r4 = r21
            androidx.compose.ui.unit.IntRect r4 = androidx.compose.ui.unit.IntRectKt.m6459IntRectVbeCjmY(r1, r4)
            r3.invoke(r7, r4)
            return r1
    }

    public final androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final androidx.compose.runtime.State<kotlin.Unit> getKeyboardSignalState() {
            r1 = this;
            androidx.compose.runtime.State<kotlin.Unit> r0 = r1.keyboardSignalState
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> getOnPositionCalculated() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> r0 = r1.onPositionCalculated
            return r0
    }

    public final int getTopWindowInsets() {
            r1 = this;
            int r0 = r1.topWindowInsets
            return r0
    }

    public final int getVerticalMargin() {
            r1 = this;
            int r0 = r1.verticalMargin
            return r0
    }
}
