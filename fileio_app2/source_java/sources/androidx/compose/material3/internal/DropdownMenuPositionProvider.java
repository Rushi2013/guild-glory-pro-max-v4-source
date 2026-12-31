package androidx.compose.material3.internal;
/* compiled from: MenuPosition.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00128\b\u0002\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\u0002\u0010\u0010J2\u0010%\u001a\u00020&2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020(H\u0016ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u0016\u0010.\u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b/\u0010\u0016J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J9\u00102\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\tHÆ\u0003Jk\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u000728\b\u0002\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\tHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u0007HÖ\u0001J\t\u0010;\u001a\u00020<HÖ\u0001R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000RA\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006="}, d2 = {"Landroidx/compose/material3/internal/DropdownMenuPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "contentOffset", "Landroidx/compose/ui/unit/DpOffset;", "density", "Landroidx/compose/ui/unit/Density;", "verticalMargin", "", "onPositionCalculated", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntRect;", "Lkotlin/ParameterName;", "name", "anchorBounds", "menuBounds", "", "(JLandroidx/compose/ui/unit/Density;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "bottomToAnchorTop", "Landroidx/compose/material3/internal/MenuPosition$Vertical;", "bottomToWindowBottom", "centerToAnchorTop", "getContentOffset-RKDOV3M", "()J", "J", "getDensity", "()Landroidx/compose/ui/unit/Density;", "endToAnchorEnd", "Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "leftToWindowLeft", "getOnPositionCalculated", "()Lkotlin/jvm/functions/Function2;", "rightToWindowRight", "startToAnchorStart", "topToAnchorBottom", "topToWindowTop", "getVerticalMargin", "()I", "calculatePosition", "Landroidx/compose/ui/unit/IntOffset;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "popupContentSize", "calculatePosition-llwVHH4", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "component1", "component1-RKDOV3M", "component2", "component3", "component4", "copy", "copy-uVxBXkw", "(JLandroidx/compose/ui/unit/Density;ILkotlin/jvm/functions/Function2;)Landroidx/compose/material3/internal/DropdownMenuPositionProvider;", "equals", "", "other", "", "hashCode", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DropdownMenuPositionProvider implements androidx.compose.ui.window.PopupPositionProvider {
    public static final int $stable = 0;
    private final androidx.compose.material3.internal.MenuPosition.Vertical bottomToAnchorTop;
    private final androidx.compose.material3.internal.MenuPosition.Vertical bottomToWindowBottom;
    private final androidx.compose.material3.internal.MenuPosition.Vertical centerToAnchorTop;
    private final long contentOffset;
    private final androidx.compose.ui.unit.Density density;
    private final androidx.compose.material3.internal.MenuPosition.Horizontal endToAnchorEnd;
    private final androidx.compose.material3.internal.MenuPosition.Horizontal leftToWindowLeft;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> onPositionCalculated;
    private final androidx.compose.material3.internal.MenuPosition.Horizontal rightToWindowRight;
    private final androidx.compose.material3.internal.MenuPosition.Horizontal startToAnchorStart;
    private final androidx.compose.material3.internal.MenuPosition.Vertical topToAnchorBottom;
    private final androidx.compose.material3.internal.MenuPosition.Vertical topToWindowTop;
    private final int verticalMargin;


    static {
            return
    }

    private DropdownMenuPositionProvider(long r2, androidx.compose.ui.unit.Density r4, int r5, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntRect, ? super androidx.compose.ui.unit.IntRect, kotlin.Unit> r6) {
            r1 = this;
            r1.<init>()
            r1.contentOffset = r2
            r1.density = r4
            r1.verticalMargin = r5
            r1.onPositionCalculated = r6
            float r6 = androidx.compose.ui.unit.DpOffset.m6360getXD9Ej5fM(r2)
            int r6 = r4.mo367roundToPx0680j_4(r6)
            androidx.compose.material3.internal.MenuPosition r0 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Horizontal r0 = r0.startToAnchorStart(r6)
            r1.startToAnchorStart = r0
            androidx.compose.material3.internal.MenuPosition r0 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Horizontal r6 = r0.endToAnchorEnd(r6)
            r1.endToAnchorEnd = r6
            androidx.compose.material3.internal.MenuPosition r6 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            r0 = 0
            androidx.compose.material3.internal.MenuPosition$Horizontal r6 = r6.leftToWindowLeft(r0)
            r1.leftToWindowLeft = r6
            androidx.compose.material3.internal.MenuPosition r6 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Horizontal r6 = r6.rightToWindowRight(r0)
            r1.rightToWindowRight = r6
            float r2 = androidx.compose.ui.unit.DpOffset.m6362getYD9Ej5fM(r2)
            int r2 = r4.mo367roundToPx0680j_4(r2)
            androidx.compose.material3.internal.MenuPosition r3 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Vertical r3 = r3.topToAnchorBottom(r2)
            r1.topToAnchorBottom = r3
            androidx.compose.material3.internal.MenuPosition r3 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Vertical r3 = r3.bottomToAnchorTop(r2)
            r1.bottomToAnchorTop = r3
            androidx.compose.material3.internal.MenuPosition r3 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Vertical r2 = r3.centerToAnchorTop(r2)
            r1.centerToAnchorTop = r2
            androidx.compose.material3.internal.MenuPosition r2 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Vertical r2 = r2.topToWindowTop(r5)
            r1.topToWindowTop = r2
            androidx.compose.material3.internal.MenuPosition r2 = androidx.compose.material3.internal.MenuPosition.INSTANCE
            androidx.compose.material3.internal.MenuPosition$Vertical r2 = r2.bottomToWindowBottom(r5)
            r1.bottomToWindowBottom = r2
            return
    }

    public /* synthetic */ DropdownMenuPositionProvider(long r8, androidx.compose.ui.unit.Density r10, int r11, kotlin.jvm.functions.Function2 r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 4
            if (r14 == 0) goto Lc
            float r11 = androidx.compose.material3.MenuKt.getMenuVerticalMargin()
            int r11 = r10.mo367roundToPx0680j_4(r11)
        Lc:
            r4 = r11
            r11 = r13 & 8
            if (r11 == 0) goto L16
            androidx.compose.material3.internal.DropdownMenuPositionProvider$2 r11 = androidx.compose.material3.internal.DropdownMenuPositionProvider.AnonymousClass2.INSTANCE
            r12 = r11
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
        L16:
            r5 = r12
            r6 = 0
            r0 = r7
            r1 = r8
            r3 = r10
            r0.<init>(r1, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ DropdownMenuPositionProvider(long r1, androidx.compose.ui.unit.Density r3, int r4, kotlin.jvm.functions.Function2 r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r3, r4, r5)
            return
    }

    /* renamed from: copy-uVxBXkw$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.internal.DropdownMenuPositionProvider m2577copyuVxBXkw$default(androidx.compose.material3.internal.DropdownMenuPositionProvider r6, long r7, androidx.compose.ui.unit.Density r9, int r10, kotlin.jvm.functions.Function2 r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L6
            long r7 = r6.contentOffset
        L6:
            r1 = r7
            r7 = r12 & 2
            if (r7 == 0) goto Ld
            androidx.compose.ui.unit.Density r9 = r6.density
        Ld:
            r3 = r9
            r7 = r12 & 4
            if (r7 == 0) goto L14
            int r10 = r6.verticalMargin
        L14:
            r4 = r10
            r7 = r12 & 8
            if (r7 == 0) goto L1b
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> r11 = r6.onPositionCalculated
        L1b:
            r5 = r11
            r0 = r6
            androidx.compose.material3.internal.DropdownMenuPositionProvider r6 = r0.m2579copyuVxBXkw(r1, r3, r4, r5)
            return r6
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public long mo345calculatePositionllwVHH4(androidx.compose.ui.unit.IntRect r16, long r17, androidx.compose.ui.unit.LayoutDirection r19, long r20) {
            r15 = this;
            r0 = r15
            r7 = r16
            r8 = 3
            androidx.compose.material3.internal.MenuPosition$Horizontal[] r1 = new androidx.compose.material3.internal.MenuPosition.Horizontal[r8]
            androidx.compose.material3.internal.MenuPosition$Horizontal r2 = r0.startToAnchorStart
            r9 = 0
            r1[r9] = r2
            androidx.compose.material3.internal.MenuPosition$Horizontal r2 = r0.endToAnchorEnd
            r10 = 1
            r1[r10] = r2
            long r2 = r16.m6450getCenternOccac()
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r17)
            r11 = 2
            int r3 = r3 / r11
            if (r2 >= r3) goto L23
            androidx.compose.material3.internal.MenuPosition$Horizontal r2 = r0.leftToWindowLeft
            goto L25
        L23:
            androidx.compose.material3.internal.MenuPosition$Horizontal r2 = r0.rightToWindowRight
        L25:
            r1[r11] = r2
            java.util.List r12 = kotlin.collections.CollectionsKt.listOf(r1)
            int r13 = r12.size()
            r14 = r9
        L30:
            if (r14 >= r13) goto L5d
            java.lang.Object r1 = r12.get(r14)
            androidx.compose.material3.internal.MenuPosition$Horizontal r1 = (androidx.compose.material3.internal.MenuPosition.Horizontal) r1
            int r5 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r20)
            r2 = r16
            r3 = r17
            r6 = r19
            int r1 = r1.mo2571position95KtPRI(r2, r3, r5, r6)
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r12)
            if (r14 == r2) goto L5e
            if (r1 < 0) goto L5a
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r20)
            int r2 = r2 + r1
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r17)
            if (r2 > r3) goto L5a
            goto L5e
        L5a:
            int r14 = r14 + 1
            goto L30
        L5d:
            r1 = r9
        L5e:
            r2 = 4
            androidx.compose.material3.internal.MenuPosition$Vertical[] r2 = new androidx.compose.material3.internal.MenuPosition.Vertical[r2]
            androidx.compose.material3.internal.MenuPosition$Vertical r3 = r0.topToAnchorBottom
            r2[r9] = r3
            androidx.compose.material3.internal.MenuPosition$Vertical r3 = r0.bottomToAnchorTop
            r2[r10] = r3
            androidx.compose.material3.internal.MenuPosition$Vertical r3 = r0.centerToAnchorTop
            r2[r11] = r3
            long r3 = r16.m6450getCenternOccac()
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r3)
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r17)
            int r4 = r4 / r11
            if (r3 >= r4) goto L7f
            androidx.compose.material3.internal.MenuPosition$Vertical r3 = r0.topToWindowTop
            goto L81
        L7f:
            androidx.compose.material3.internal.MenuPosition$Vertical r3 = r0.bottomToWindowBottom
        L81:
            r2[r8] = r3
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            int r3 = r2.size()
            r4 = r9
        L8c:
            if (r4 >= r3) goto Lbb
            java.lang.Object r5 = r2.get(r4)
            androidx.compose.material3.internal.MenuPosition$Vertical r5 = (androidx.compose.material3.internal.MenuPosition.Vertical) r5
            int r6 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r20)
            r10 = r17
            int r5 = r5.mo2572positionJVtK1S4(r7, r10, r6)
            int r6 = kotlin.collections.CollectionsKt.getLastIndex(r2)
            if (r4 == r6) goto Lba
            int r6 = r0.verticalMargin
            if (r5 < r6) goto Lb7
            int r6 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r20)
            int r6 = r6 + r5
            int r8 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r17)
            int r12 = r0.verticalMargin
            int r8 = r8 - r12
            if (r6 > r8) goto Lb7
            goto Lba
        Lb7:
            int r4 = r4 + 1
            goto L8c
        Lba:
            r9 = r5
        Lbb:
            long r1 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r1, r9)
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> r3 = r0.onPositionCalculated
            r4 = r20
            androidx.compose.ui.unit.IntRect r4 = androidx.compose.ui.unit.IntRectKt.m6459IntRectVbeCjmY(r1, r4)
            r3.invoke(r7, r4)
            return r1
    }

    /* renamed from: component1-RKDOV3M  reason: not valid java name */
    public final long m2578component1RKDOV3M() {
            r2 = this;
            long r0 = r2.contentOffset
            return r0
    }

    public final androidx.compose.ui.unit.Density component2() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final int component3() {
            r1 = this;
            int r0 = r1.verticalMargin
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> component4() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> r0 = r1.onPositionCalculated
            return r0
    }

    /* renamed from: copy-uVxBXkw  reason: not valid java name */
    public final androidx.compose.material3.internal.DropdownMenuPositionProvider m2579copyuVxBXkw(long r9, androidx.compose.ui.unit.Density r11, int r12, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntRect, ? super androidx.compose.ui.unit.IntRect, kotlin.Unit> r13) {
            r8 = this;
            androidx.compose.material3.internal.DropdownMenuPositionProvider r7 = new androidx.compose.material3.internal.DropdownMenuPositionProvider
            r6 = 0
            r0 = r7
            r1 = r9
            r3 = r11
            r4 = r12
            r5 = r13
            r0.<init>(r1, r3, r4, r5, r6)
            return r7
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.material3.internal.DropdownMenuPositionProvider
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.material3.internal.DropdownMenuPositionProvider r8 = (androidx.compose.material3.internal.DropdownMenuPositionProvider) r8
            long r3 = r7.contentOffset
            long r5 = r8.contentOffset
            boolean r1 = androidx.compose.ui.unit.DpOffset.m6359equalsimpl0(r3, r5)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.unit.Density r1 = r7.density
            androidx.compose.ui.unit.Density r3 = r8.density
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r7.verticalMargin
            int r3 = r8.verticalMargin
            if (r1 == r3) goto L29
            return r2
        L29:
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> r1 = r7.onPositionCalculated
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> r8 = r8.onPositionCalculated
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L34
            return r2
        L34:
            return r0
    }

    /* renamed from: getContentOffset-RKDOV3M  reason: not valid java name */
    public final long m2580getContentOffsetRKDOV3M() {
            r2 = this;
            long r0 = r2.contentOffset
            return r0
    }

    public final androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> getOnPositionCalculated() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> r0 = r1.onPositionCalculated
            return r0
    }

    public final int getVerticalMargin() {
            r1 = this;
            int r0 = r1.verticalMargin
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.contentOffset
            int r0 = androidx.compose.ui.unit.DpOffset.m6364hashCodeimpl(r0)
            int r0 = r0 * 31
            androidx.compose.ui.unit.Density r1 = r2.density
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.verticalMargin
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> r1 = r2.onPositionCalculated
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DropdownMenuPositionProvider(contentOffset="
            r0.<init>(r1)
            long r1 = r3.contentOffset
            java.lang.String r1 = androidx.compose.ui.unit.DpOffset.m6367toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", density="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.unit.Density r1 = r3.density
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", verticalMargin="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.verticalMargin
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", onPositionCalculated="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit> r1 = r3.onPositionCalculated
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
