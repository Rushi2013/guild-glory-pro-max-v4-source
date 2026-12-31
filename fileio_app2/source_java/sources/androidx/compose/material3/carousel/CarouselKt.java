package androidx.compose.material3.carousel;
/* compiled from: Carousel.kt */
@kotlin.Metadata(d1 = {"\u0000z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a»\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000526\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u001621\u0010\u0017\u001a-\u0012\u0004\u0012\u00020\u0018\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001bH\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0091\u0001\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00142\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\u00142\b\b\u0002\u0010\u000e\u001a\u00020\u000f21\u0010\u0017\u001a-\u0012\u0004\u0012\u00020\u0018\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a}\u0010$\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00142\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u000e\u001a\u00020\u000f21\u0010\u0017\u001a-\u0012\u0004\u0012\u00020\u0018\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a\u0018\u0010(\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*H\u0000\u001a\u0018\u0010+\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*H\u0001\u001a \u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\bH\u0002\u001a\u0019\u00101\u001a\u00020\b*\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u00102\u001a\u0019\u00103\u001a\u00020\b*\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u00102\u001a:\u00104\u001a\u00020\u0013*\u00020\u00132\u0006\u00105\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006;"}, d2 = {"Carousel", "", "state", "Landroidx/compose/material3/carousel/CarouselState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "keylineList", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "availableSpace", "itemSpacing", "Landroidx/compose/material3/carousel/KeylineList;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "maxNonFocalVisibleItemCount", "", "modifier", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Dp;", "flingBehavior", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "content", "Landroidx/compose/material3/carousel/CarouselItemScope;", "itemIndex", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "Carousel-V-95POc", "(Landroidx/compose/material3/carousel/CarouselState;Landroidx/compose/foundation/gestures/Orientation;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/PaddingValues;ILandroidx/compose/ui/Modifier;FLandroidx/compose/foundation/gestures/TargetedFlingBehavior;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "HorizontalMultiBrowseCarousel", "preferredItemWidth", "minSmallItemWidth", "maxSmallItemWidth", "HorizontalMultiBrowseCarousel-zCIJ0Nk", "(Landroidx/compose/material3/carousel/CarouselState;FLandroidx/compose/ui/Modifier;FLandroidx/compose/foundation/gestures/TargetedFlingBehavior;FFLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "HorizontalUncontainedCarousel", "itemWidth", "HorizontalUncontainedCarousel-9QcgTRs", "(Landroidx/compose/material3/carousel/CarouselState;FLandroidx/compose/ui/Modifier;FLandroidx/compose/foundation/gestures/TargetedFlingBehavior;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "calculateCurrentScrollOffset", "strategy", "Landroidx/compose/material3/carousel/Strategy;", "calculateMaxScrollOffset", "getProgress", "before", "Landroidx/compose/material3/carousel/Keyline;", "after", "unadjustedOffset", "calculateAfterContentPadding", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/runtime/Composer;I)F", "calculateBeforeContentPadding", "carouselItem", "index", "Lkotlin/Function0;", "carouselItemInfo", "Landroidx/compose/material3/carousel/CarouselItemInfoImpl;", "clipShape", "Landroidx/compose/ui/graphics/Shape;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CarouselKt {
    /* renamed from: Carousel-V-95POc  reason: not valid java name */
    public static final void m2563CarouselV95POc(androidx.compose.material3.carousel.CarouselState r32, androidx.compose.foundation.gestures.Orientation r33, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, androidx.compose.material3.carousel.KeylineList> r34, androidx.compose.foundation.layout.PaddingValues r35, int r36, androidx.compose.ui.Modifier r37, float r38, androidx.compose.foundation.gestures.TargetedFlingBehavior r39, kotlin.jvm.functions.Function4<? super androidx.compose.material3.carousel.CarouselItemScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, androidx.compose.runtime.Composer r41, int r42, int r43) {
            r6 = r32
            r7 = r33
            r8 = r34
            r9 = r35
            r10 = r40
            r11 = r42
            r12 = r43
            r13 = -2035733443(0xffffffff86a92c3d, float:-6.3635737E-35)
            r0 = r41
            androidx.compose.runtime.Composer r15 = r0.startRestartGroup(r13)
            java.lang.String r0 = "C(Carousel)P(8,7,4,1,5,6,3:c#ui.unit.Dp,2)239@11411L41,242@11572L42,243@11660L41,245@11729L118:Carousel.kt#dcf9yb"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r0)
            r0 = r12 & 1
            if (r0 == 0) goto L23
            r0 = r11 | 6
            goto L33
        L23:
            r0 = r11 & 6
            if (r0 != 0) goto L32
            boolean r0 = r15.changedInstance(r6)
            if (r0 == 0) goto L2f
            r0 = 4
            goto L30
        L2f:
            r0 = 2
        L30:
            r0 = r0 | r11
            goto L33
        L32:
            r0 = r11
        L33:
            r1 = r12 & 2
            if (r1 == 0) goto L3a
            r0 = r0 | 48
            goto L4a
        L3a:
            r1 = r11 & 48
            if (r1 != 0) goto L4a
            boolean r1 = r15.changed(r7)
            if (r1 == 0) goto L47
            r1 = 32
            goto L49
        L47:
            r1 = 16
        L49:
            r0 = r0 | r1
        L4a:
            r1 = r12 & 4
            if (r1 == 0) goto L51
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L61
        L51:
            r1 = r11 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L61
            boolean r1 = r15.changedInstance(r8)
            if (r1 == 0) goto L5e
            r1 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r1 = 128(0x80, float:1.8E-43)
        L60:
            r0 = r0 | r1
        L61:
            r1 = r12 & 8
            if (r1 == 0) goto L68
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L78
        L68:
            r1 = r11 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L78
            boolean r1 = r15.changed(r9)
            if (r1 == 0) goto L75
            r1 = 2048(0x800, float:2.87E-42)
            goto L77
        L75:
            r1 = 1024(0x400, float:1.435E-42)
        L77:
            r0 = r0 | r1
        L78:
            r1 = r12 & 16
            if (r1 == 0) goto L81
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r5 = r36
            goto L93
        L81:
            r1 = r11 & 24576(0x6000, float:3.4438E-41)
            r5 = r36
            if (r1 != 0) goto L93
            boolean r1 = r15.changed(r5)
            if (r1 == 0) goto L90
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L92
        L90:
            r1 = 8192(0x2000, float:1.148E-41)
        L92:
            r0 = r0 | r1
        L93:
            r1 = r12 & 32
            r2 = 196608(0x30000, float:2.75506E-40)
            if (r1 == 0) goto L9b
            r0 = r0 | r2
            goto Lad
        L9b:
            r2 = r2 & r11
            if (r2 != 0) goto Lad
            r2 = r37
            boolean r3 = r15.changed(r2)
            if (r3 == 0) goto La9
            r3 = 131072(0x20000, float:1.83671E-40)
            goto Lab
        La9:
            r3 = 65536(0x10000, float:9.1835E-41)
        Lab:
            r0 = r0 | r3
            goto Laf
        Lad:
            r2 = r37
        Laf:
            r3 = r12 & 64
            r4 = 1572864(0x180000, float:2.204052E-39)
            if (r3 == 0) goto Lb7
            r0 = r0 | r4
            goto Lca
        Lb7:
            r4 = r4 & r11
            if (r4 != 0) goto Lca
            r4 = r38
            boolean r16 = r15.changed(r4)
            if (r16 == 0) goto Lc5
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lc7
        Lc5:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lc7:
            r0 = r0 | r16
            goto Lcc
        Lca:
            r4 = r38
        Lcc:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r11 & r16
            if (r16 != 0) goto Le8
            r14 = r12 & 128(0x80, float:1.8E-43)
            if (r14 != 0) goto Le1
            r14 = r39
            boolean r16 = r15.changed(r14)
            if (r16 == 0) goto Le3
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Le5
        Le1:
            r14 = r39
        Le3:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Le5:
            r0 = r0 | r16
            goto Lea
        Le8:
            r14 = r39
        Lea:
            r13 = r12 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r13 == 0) goto Lf3
            r0 = r0 | r17
            goto L103
        Lf3:
            r13 = r11 & r17
            if (r13 != 0) goto L103
            boolean r13 = r15.changedInstance(r10)
            if (r13 == 0) goto L100
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            goto L102
        L100:
            r13 = 33554432(0x2000000, float:9.403955E-38)
        L102:
            r0 = r0 | r13
        L103:
            r13 = r0
            r0 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r0 & r13
            r2 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r2) goto L11d
            boolean r0 = r15.getSkipping()
            if (r0 != 0) goto L114
            goto L11d
        L114:
            r15.skipToGroupEnd()
            r7 = r37
            r8 = r4
            r2 = r15
            goto L2ec
        L11d:
            r15.startDefaults()
            r0 = r11 & 1
            r17 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r2 = 0
            if (r0 == 0) goto L13e
            boolean r0 = r15.getDefaultsInvalid()
            if (r0 == 0) goto L12f
            goto L13e
        L12f:
            r15.skipToGroupEnd()
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L138
            r13 = r13 & r17
        L138:
            r0 = r37
            r20 = r2
            r1 = r14
            goto L177
        L13e:
            if (r1 == 0) goto L147
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r18 = r0
            goto L149
        L147:
            r18 = r37
        L149:
            if (r3 == 0) goto L153
            float r0 = (float) r2
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r19 = r0
            goto L155
        L153:
            r19 = r4
        L155:
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L170
            androidx.compose.material3.carousel.CarouselDefaults r0 = androidx.compose.material3.carousel.CarouselDefaults.INSTANCE
            r1 = r13 & 14
            r4 = r1 | 384(0x180, float:5.38E-43)
            r14 = 2
            r3 = 0
            r1 = r32
            r20 = r2
            r2 = r3
            r3 = r15
            r5 = r14
            androidx.compose.foundation.gestures.TargetedFlingBehavior r0 = r0.singleAdvanceFlingBehavior(r1, r2, r3, r4, r5)
            r13 = r13 & r17
            r1 = r0
            goto L173
        L170:
            r20 = r2
            r1 = r14
        L173:
            r0 = r18
            r4 = r19
        L177:
            r15.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L189
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.carousel.Carousel (Carousel.kt:241)"
            r5 = -2035733443(0xffffffff86a92c3d, float:-6.3635737E-35)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r13, r2, r3)
        L189:
            int r2 = r13 >> 9
            r2 = r2 & 14
            r3 = r13 & 112(0x70, float:1.57E-43)
            r2 = r2 | r3
            float r3 = calculateBeforeContentPadding(r9, r7, r15, r2)
            float r2 = calculateAfterContentPadding(r9, r7, r15, r2)
            r5 = 2025986753(0x78c21ac1, float:3.1495257E34)
            java.lang.String r14 = "CC(remember):Carousel.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r5, r14)
            r5 = r13 & 896(0x380, float:1.256E-42)
            r14 = 256(0x100, float:3.59E-43)
            if (r5 != r14) goto L1a8
            r20 = 1
        L1a8:
            java.lang.Object r5 = r15.rememberedValue()
            if (r20 != 0) goto L1b6
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r5 != r14) goto L1be
        L1b6:
            androidx.compose.material3.carousel.CarouselPageSize r5 = new androidx.compose.material3.carousel.CarouselPageSize
            r5.<init>(r8, r3, r2)
            r15.updateRememberedValue(r5)
        L1be:
            androidx.compose.material3.carousel.CarouselPageSize r5 = (androidx.compose.material3.carousel.CarouselPageSize) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.foundation.gestures.snapping.SnapPosition r26 = androidx.compose.material3.carousel.KeylineSnapPositionKt.KeylineSnapPosition(r5)
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r3 = 54
            if (r7 != r2) goto L23a
            r2 = -1618653092(0xffffffff9f85505c, float:-5.6460634E-20)
            r15.startReplaceGroup(r2)
            java.lang.String r2 = "266@12589L1014,252@11960L1643"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r2)
            androidx.compose.foundation.pager.PagerState r14 = r32.getPagerState$material3_release()
            r2 = 1
            float r17 = r35.mo634calculateTopPaddingD9Ej5fM()
            float r19 = r35.mo631calculateBottomPaddingD9Ej5fM()
            r20 = 5
            r21 = 0
            r16 = 0
            r18 = 0
            androidx.compose.foundation.layout.PaddingValues r16 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r16, r17, r18, r19, r20, r21)
            r17 = r5
            androidx.compose.foundation.pager.PageSize r17 = (androidx.compose.foundation.pager.PageSize) r17
            androidx.compose.material3.carousel.CarouselKt$Carousel$1 r2 = new androidx.compose.material3.carousel.CarouselKt$Carousel$1
            r2.<init>(r6, r5, r10)
            r5 = 687111200(0x28f47c20, float:2.7143272E-14)
            r8 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r8, r2, r15, r3)
            r27 = r2
            kotlin.jvm.functions.Function4 r27 = (kotlin.jvm.functions.Function4) r27
            int r2 = r13 >> 12
            r2 = r2 & 112(0x70, float:1.57E-43)
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r13
            r2 = r2 | r3
            int r3 = r13 >> 3
            r5 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r5
            r2 = r2 | r3
            r3 = 29360128(0x1c00000, float:7.052966E-38)
            r3 = r3 & r13
            r29 = r2 | r3
            r30 = 3072(0xc00, float:4.305E-42)
            r31 = 3904(0xf40, float:5.47E-42)
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r2 = r15
            r15 = r0
            r18 = r36
            r19 = r4
            r21 = r1
            r28 = r2
            androidx.compose.foundation.pager.PagerKt.m918HorizontalPageroI3XNZo(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r2.endReplaceGroup()
            goto L2e0
        L23a:
            r2 = r15
            androidx.compose.foundation.gestures.Orientation r8 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r7 != r8) goto L2d7
            r8 = -1616959128(0xffffffff9f9f2968, float:-6.740762E-20)
            r2.startReplaceGroup(r8)
            java.lang.String r8 = "300@13962L7,301@14054L7,309@14347L1014,295@13666L1695"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r8)
            androidx.compose.foundation.pager.PagerState r14 = r32.getPagerState$material3_release()
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r15 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r15, r3)
            java.lang.Object r3 = r2.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.LayoutDirection r3 = (androidx.compose.ui.unit.LayoutDirection) r3
            float r15 = androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(r9, r3)
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            r8 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r7 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r7)
            java.lang.Object r3 = r2.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.LayoutDirection r3 = (androidx.compose.ui.unit.LayoutDirection) r3
            float r17 = androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(r9, r3)
            r19 = 10
            r20 = 0
            r16 = 0
            r18 = 0
            androidx.compose.foundation.layout.PaddingValues r16 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r15, r16, r17, r18, r19, r20)
            r17 = r5
            androidx.compose.foundation.pager.PageSize r17 = (androidx.compose.foundation.pager.PageSize) r17
            androidx.compose.material3.carousel.CarouselKt$Carousel$2 r3 = new androidx.compose.material3.carousel.CarouselKt$Carousel$2
            r3.<init>(r6, r5, r10)
            r5 = -817308503(0xffffffffcf48dca9, float:-3.3699044E9)
            r7 = 54
            r8 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r8, r3, r2, r7)
            r27 = r3
            kotlin.jvm.functions.Function4 r27 = (kotlin.jvm.functions.Function4) r27
            int r3 = r13 >> 12
            r3 = r3 & 112(0x70, float:1.57E-43)
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r13
            r3 = r3 | r5
            int r5 = r13 >> 3
            r7 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r7
            r3 = r3 | r5
            r5 = 29360128(0x1c00000, float:7.052966E-38)
            r5 = r5 & r13
            r29 = r3 | r5
            r30 = 3072(0xc00, float:4.305E-42)
            r31 = 3904(0xf40, float:5.47E-42)
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r15 = r0
            r18 = r36
            r19 = r4
            r21 = r1
            r28 = r2
            androidx.compose.foundation.pager.PagerKt.m919VerticalPageroI3XNZo(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r2.endReplaceGroup()
            goto L2e0
        L2d7:
            r3 = -1615314857(0xffffffff9fb84057, float:-7.803347E-20)
            r2.startReplaceGroup(r3)
            r2.endReplaceGroup()
        L2e0:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L2e9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2e9:
            r7 = r0
            r14 = r1
            r8 = r4
        L2ec:
            androidx.compose.runtime.ScopeUpdateScope r13 = r2.endRestartGroup()
            if (r13 == 0) goto L310
            androidx.compose.material3.carousel.CarouselKt$Carousel$3 r15 = new androidx.compose.material3.carousel.CarouselKt$Carousel$3
            r0 = r15
            r1 = r32
            r2 = r33
            r3 = r34
            r4 = r35
            r5 = r36
            r6 = r7
            r7 = r8
            r8 = r14
            r9 = r40
            r10 = r42
            r11 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r13.updateScope(r15)
        L310:
            return
    }

    /* renamed from: HorizontalMultiBrowseCarousel-zCIJ0Nk  reason: not valid java name */
    public static final void m2564HorizontalMultiBrowseCarouselzCIJ0Nk(androidx.compose.material3.carousel.CarouselState r25, float r26, androidx.compose.ui.Modifier r27, float r28, androidx.compose.foundation.gestures.TargetedFlingBehavior r29, float r30, float r31, androidx.compose.foundation.layout.PaddingValues r32, kotlin.jvm.functions.Function4<? super androidx.compose.material3.carousel.CarouselItemScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
            r12 = r25
            r13 = r35
            r14 = r36
            r6 = -1825706865(0xffffffff932dec8f, float:-2.1952302E-27)
            r0 = r34
            androidx.compose.runtime.Composer r15 = r0.startRestartGroup(r6)
            java.lang.String r0 = "C(HorizontalMultiBrowseCarousel)P(8,7:c#ui.unit.Dp,6,3:c#ui.unit.Dp,2,5:c#ui.unit.Dp,4:c#ui.unit.Dp,1)106@5374L41,112@5703L7,116@5816L554,113@5715L1048:Carousel.kt#dcf9yb"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r0)
            r0 = r14 & 1
            if (r0 == 0) goto L1b
            r0 = r13 | 6
            goto L2b
        L1b:
            r0 = r13 & 6
            if (r0 != 0) goto L2a
            boolean r0 = r15.changedInstance(r12)
            if (r0 == 0) goto L27
            r0 = 4
            goto L28
        L27:
            r0 = 2
        L28:
            r0 = r0 | r13
            goto L2b
        L2a:
            r0 = r13
        L2b:
            r1 = r14 & 2
            if (r1 == 0) goto L34
            r0 = r0 | 48
            r11 = r26
            goto L46
        L34:
            r1 = r13 & 48
            r11 = r26
            if (r1 != 0) goto L46
            boolean r1 = r15.changed(r11)
            if (r1 == 0) goto L43
            r1 = 32
            goto L45
        L43:
            r1 = 16
        L45:
            r0 = r0 | r1
        L46:
            r1 = r14 & 4
            if (r1 == 0) goto L4d
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L60
        L4d:
            r2 = r13 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L60
            r2 = r27
            boolean r3 = r15.changed(r2)
            if (r3 == 0) goto L5c
            r3 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r3 = 128(0x80, float:1.8E-43)
        L5e:
            r0 = r0 | r3
            goto L62
        L60:
            r2 = r27
        L62:
            r3 = r14 & 8
            if (r3 == 0) goto L69
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L7c
        L69:
            r4 = r13 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L7c
            r4 = r28
            boolean r5 = r15.changed(r4)
            if (r5 == 0) goto L78
            r5 = 2048(0x800, float:2.87E-42)
            goto L7a
        L78:
            r5 = 1024(0x400, float:1.435E-42)
        L7a:
            r0 = r0 | r5
            goto L7e
        L7c:
            r4 = r28
        L7e:
            r5 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L97
            r5 = r14 & 16
            if (r5 != 0) goto L91
            r5 = r29
            boolean r8 = r15.changed(r5)
            if (r8 == 0) goto L93
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L91:
            r5 = r29
        L93:
            r8 = 8192(0x2000, float:1.148E-41)
        L95:
            r0 = r0 | r8
            goto L99
        L97:
            r5 = r29
        L99:
            r8 = r14 & 32
            r10 = 196608(0x30000, float:2.75506E-40)
            if (r8 == 0) goto La1
            r0 = r0 | r10
            goto Lb4
        La1:
            r10 = r10 & r13
            if (r10 != 0) goto Lb4
            r10 = r30
            boolean r16 = r15.changed(r10)
            if (r16 == 0) goto Laf
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb1
        Laf:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb1:
            r0 = r0 | r16
            goto Lb6
        Lb4:
            r10 = r30
        Lb6:
            r16 = r14 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc1
            r0 = r0 | r17
            r9 = r31
            goto Ld4
        Lc1:
            r17 = r13 & r17
            r9 = r31
            if (r17 != 0) goto Ld4
            boolean r18 = r15.changed(r9)
            if (r18 == 0) goto Ld0
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Ld0:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r0 = r0 | r18
        Ld4:
            r7 = r14 & 128(0x80, float:1.8E-43)
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            if (r7 == 0) goto Ldf
            r0 = r0 | r19
            r6 = r32
            goto Lf2
        Ldf:
            r19 = r13 & r19
            r6 = r32
            if (r19 != 0) goto Lf2
            boolean r20 = r15.changed(r6)
            if (r20 == 0) goto Lee
            r20 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf0
        Lee:
            r20 = 4194304(0x400000, float:5.877472E-39)
        Lf0:
            r0 = r0 | r20
        Lf2:
            r2 = r14 & 256(0x100, float:3.59E-43)
            r20 = 100663296(0x6000000, float:2.4074124E-35)
            if (r2 == 0) goto Lfb
            r0 = r0 | r20
            goto L10f
        Lfb:
            r2 = r13 & r20
            if (r2 != 0) goto L10f
            r2 = r33
            boolean r20 = r15.changedInstance(r2)
            if (r20 == 0) goto L10a
            r20 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10c
        L10a:
            r20 = 33554432(0x2000000, float:9.403955E-38)
        L10c:
            r0 = r0 | r20
            goto L111
        L10f:
            r2 = r33
        L111:
            r20 = r0
            r0 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r20 & r0
            r2 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r2) goto L12e
            boolean r0 = r15.getSkipping()
            if (r0 != 0) goto L124
            goto L12e
        L124:
            r15.skipToGroupEnd()
            r3 = r27
            r8 = r6
            r7 = r9
            r6 = r10
            goto L278
        L12e:
            r15.startDefaults()
            r0 = r13 & 1
            r21 = -57345(0xffffffffffff1fff, float:NaN)
            r2 = 0
            if (r0 == 0) goto L159
            boolean r0 = r15.getDefaultsInvalid()
            if (r0 == 0) goto L140
            goto L159
        L140:
            r15.skipToGroupEnd()
            r0 = r14 & 16
            if (r0 == 0) goto L149
            r20 = r20 & r21
        L149:
            r22 = r27
            r0 = r2
            r23 = r4
        L14e:
            r16 = r5
            r24 = r6
        L152:
            r21 = r9
            r1 = r20
            r20 = r10
            goto L1aa
        L159:
            if (r1 == 0) goto L162
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r22 = r0
            goto L164
        L162:
            r22 = r27
        L164:
            if (r3 == 0) goto L16e
            float r0 = (float) r2
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r23 = r0
            goto L170
        L16e:
            r23 = r4
        L170:
            r0 = r14 & 16
            if (r0 == 0) goto L187
            androidx.compose.material3.carousel.CarouselDefaults r0 = androidx.compose.material3.carousel.CarouselDefaults.INSTANCE
            r1 = r20 & 14
            r4 = r1 | 384(0x180, float:5.38E-43)
            r5 = 2
            r3 = 0
            r1 = r25
            r2 = r3
            r3 = r15
            androidx.compose.foundation.gestures.TargetedFlingBehavior r0 = r0.singleAdvanceFlingBehavior(r1, r2, r3, r4, r5)
            r20 = r20 & r21
            r5 = r0
        L187:
            if (r8 == 0) goto L190
            androidx.compose.material3.carousel.CarouselDefaults r0 = androidx.compose.material3.carousel.CarouselDefaults.INSTANCE
            float r0 = r0.m2561getMinSmallItemSizeD9Ej5fM$material3_release()
            r10 = r0
        L190:
            if (r16 == 0) goto L199
            androidx.compose.material3.carousel.CarouselDefaults r0 = androidx.compose.material3.carousel.CarouselDefaults.INSTANCE
            float r0 = r0.m2560getMaxSmallItemSizeD9Ej5fM$material3_release()
            r9 = r0
        L199:
            r0 = 0
            if (r7 == 0) goto L14e
            float r1 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.foundation.layout.PaddingValues r1 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r1)
            r24 = r1
            r16 = r5
            goto L152
        L1aa:
            r15.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1bc
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:111)"
            r4 = -1825706865(0xffffffff932dec8f, float:-2.1952302E-27)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L1bc:
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r3, r4)
            java.lang.Object r2 = r15.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.ui.unit.Density r2 = (androidx.compose.ui.unit.Density) r2
            androidx.compose.foundation.gestures.Orientation r3 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r4 = 1995157598(0x76ebb05e, float:2.3901698E33)
            java.lang.String r5 = "CC(remember):Carousel.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r4, r5)
            boolean r4 = r15.changed(r2)
            r5 = r1 & 112(0x70, float:1.57E-43)
            r6 = 1
            r7 = 32
            if (r5 != r7) goto L1ea
            r5 = r6
            goto L1eb
        L1ea:
            r5 = r0
        L1eb:
            r4 = r4 | r5
            boolean r5 = r15.changedInstance(r12)
            r4 = r4 | r5
            r5 = 458752(0x70000, float:6.42848E-40)
            r7 = r1 & r5
            r8 = 131072(0x20000, float:1.83671E-40)
            if (r7 != r8) goto L1fb
            r7 = r6
            goto L1fc
        L1fb:
            r7 = r0
        L1fc:
            r4 = r4 | r7
            r7 = 3670016(0x380000, float:5.142788E-39)
            r7 = r7 & r1
            r8 = 1048576(0x100000, float:1.469368E-39)
            if (r7 != r8) goto L205
            goto L206
        L205:
            r6 = r0
        L206:
            r0 = r4 | r6
            java.lang.Object r4 = r15.rememberedValue()
            if (r0 != 0) goto L216
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto L22d
        L216:
            androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1 r0 = new androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$1$1
            r27 = r0
            r28 = r2
            r29 = r26
            r30 = r25
            r31 = r20
            r32 = r21
            r27.<init>(r28, r29, r30, r31, r32)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r15.updateRememberedValue(r4)
        L22d:
            r2 = r4
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r0 = r1 & 14
            r0 = r0 | 24624(0x6030, float:3.4506E-41)
            int r4 = r1 >> 12
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r4
            int r4 = r1 << 9
            r5 = r5 & r4
            r0 = r0 | r5
            r5 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r4
            r0 = r0 | r5
            r5 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r4 & r5
            r0 = r0 | r4
            r4 = 234881024(0xe000000, float:1.5777218E-30)
            r1 = r1 & r4
            r10 = r0 | r1
            r17 = 0
            r4 = 2
            r0 = r25
            r1 = r3
            r3 = r24
            r5 = r22
            r6 = r23
            r7 = r16
            r8 = r33
            r9 = r15
            r11 = r17
            m2563CarouselV95POc(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L26c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L26c:
            r5 = r16
            r6 = r20
            r7 = r21
            r3 = r22
            r4 = r23
            r8 = r24
        L278:
            androidx.compose.runtime.ScopeUpdateScope r15 = r15.endRestartGroup()
            if (r15 == 0) goto L296
            androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2 r16 = new androidx.compose.material3.carousel.CarouselKt$HorizontalMultiBrowseCarousel$2
            r0 = r16
            r1 = r25
            r2 = r26
            r9 = r33
            r10 = r35
            r11 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L296:
            return
    }

    /* renamed from: HorizontalUncontainedCarousel-9QcgTRs  reason: not valid java name */
    public static final void m2565HorizontalUncontainedCarousel9QcgTRs(androidx.compose.material3.carousel.CarouselState r22, float r23, androidx.compose.ui.Modifier r24, float r25, androidx.compose.foundation.gestures.TargetedFlingBehavior r26, androidx.compose.foundation.layout.PaddingValues r27, kotlin.jvm.functions.Function4<? super androidx.compose.material3.carousel.CarouselItemScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            r2 = r23
            r8 = r30
            r0 = 529322840(0x1f8cd358, float:5.9641945E-20)
            r1 = r29
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(HorizontalUncontainedCarousel)P(6,4:c#ui.unit.Dp,5,3:c#ui.unit.Dp,2,1)175@8483L21,179@8666L7,183@8779L337,180@8678L818:Carousel.kt#dcf9yb"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r31 & 1
            if (r3 == 0) goto L1c
            r3 = r8 | 6
            r4 = r3
            r3 = r22
            goto L30
        L1c:
            r3 = r8 & 6
            if (r3 != 0) goto L2d
            r3 = r22
            boolean r4 = r1.changedInstance(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r8
            goto L30
        L2d:
            r3 = r22
            r4 = r8
        L30:
            r5 = r31 & 2
            if (r5 == 0) goto L37
            r4 = r4 | 48
            goto L47
        L37:
            r5 = r8 & 48
            if (r5 != 0) goto L47
            boolean r5 = r1.changed(r2)
            if (r5 == 0) goto L44
            r5 = 32
            goto L46
        L44:
            r5 = 16
        L46:
            r4 = r4 | r5
        L47:
            r5 = r31 & 4
            if (r5 == 0) goto L4e
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L61
        L4e:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L61
            r7 = r24
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L5d
            r9 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r9 = 128(0x80, float:1.8E-43)
        L5f:
            r4 = r4 | r9
            goto L63
        L61:
            r7 = r24
        L63:
            r9 = r31 & 8
            if (r9 == 0) goto L6a
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7d
        L6a:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L7d
            r10 = r25
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L79
            r11 = 2048(0x800, float:2.87E-42)
            goto L7b
        L79:
            r11 = 1024(0x400, float:1.435E-42)
        L7b:
            r4 = r4 | r11
            goto L7f
        L7d:
            r10 = r25
        L7f:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L98
            r11 = r31 & 16
            if (r11 != 0) goto L92
            r11 = r26
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L94
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L92:
            r11 = r26
        L94:
            r12 = 8192(0x2000, float:1.148E-41)
        L96:
            r4 = r4 | r12
            goto L9a
        L98:
            r11 = r26
        L9a:
            r12 = r31 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto La2
            r4 = r4 | r13
            goto Lb4
        La2:
            r13 = r13 & r8
            if (r13 != 0) goto Lb4
            r13 = r27
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto Lb0
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lb0:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r4 = r4 | r14
            goto Lb6
        Lb4:
            r13 = r27
        Lb6:
            r14 = r31 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lc0
            r4 = r4 | r15
            r15 = r28
            goto Ld2
        Lc0:
            r14 = r8 & r15
            r15 = r28
            if (r14 != 0) goto Ld2
            boolean r14 = r1.changedInstance(r15)
            if (r14 == 0) goto Lcf
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r14 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r4 = r4 | r14
        Ld2:
            r14 = 599187(0x92493, float:8.3964E-40)
            r14 = r14 & r4
            r6 = 599186(0x92492, float:8.39638E-40)
            if (r14 != r6) goto Lea
            boolean r6 = r1.getSkipping()
            if (r6 != 0) goto Le2
            goto Lea
        Le2:
            r1.skipToGroupEnd()
            r4 = r10
            r5 = r11
            r6 = r13
            goto L1da
        Lea:
            r1.startDefaults()
            r6 = r8 & 1
            r14 = -57345(0xffffffffffff1fff, float:NaN)
            r0 = 6
            if (r6 == 0) goto L10b
            boolean r6 = r1.getDefaultsInvalid()
            if (r6 == 0) goto Lfc
            goto L10b
        Lfc:
            r1.skipToGroupEnd()
            r5 = r31 & 16
            if (r5 == 0) goto L104
            r4 = r4 & r14
        L104:
            r9 = r4
            r4 = r10
            r6 = r11
            r21 = r13
            r5 = 0
            goto L13e
        L10b:
            if (r5 == 0) goto L112
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r7 = r5
        L112:
            if (r9 == 0) goto L11b
            r5 = 0
            float r6 = (float) r5
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            r10 = r5
        L11b:
            r5 = r31 & 16
            if (r5 == 0) goto L127
            androidx.compose.material3.carousel.CarouselDefaults r5 = androidx.compose.material3.carousel.CarouselDefaults.INSTANCE
            androidx.compose.foundation.gestures.TargetedFlingBehavior r5 = r5.noSnapFlingBehavior(r1, r0)
            r4 = r4 & r14
            r11 = r5
        L127:
            r5 = 0
            if (r12 == 0) goto L139
            float r6 = (float) r5
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            androidx.compose.foundation.layout.PaddingValues r6 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r6)
            r9 = r4
            r21 = r6
            r4 = r10
            r6 = r11
            goto L13e
        L139:
            r9 = r4
            r4 = r10
            r6 = r11
            r21 = r13
        L13e:
            r1.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L150
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:178)"
            r12 = 529322840(0x1f8cd358, float:5.9641945E-20)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r9, r10, r11)
        L150:
            androidx.compose.runtime.ProvidableCompositionLocal r10 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r10 = (androidx.compose.runtime.CompositionLocal) r10
            r11 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r12 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r12)
            java.lang.Object r10 = r1.consume(r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.unit.Density r10 = (androidx.compose.ui.unit.Density) r10
            androidx.compose.foundation.gestures.Orientation r11 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r12 = 1883505148(0x704401fc, float:2.4264584E29)
            java.lang.String r13 = "CC(remember):Carousel.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r12, r13)
            boolean r12 = r1.changed(r10)
            r13 = r9 & 112(0x70, float:1.57E-43)
            r14 = 32
            if (r13 != r14) goto L17c
            r5 = 1
        L17c:
            r5 = r5 | r12
            java.lang.Object r12 = r1.rememberedValue()
            if (r5 != 0) goto L18b
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r12 != r5) goto L196
        L18b:
            androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1 r5 = new androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$1$1
            r5.<init>(r10, r2)
            r12 = r5
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r1.updateRememberedValue(r12)
        L196:
            r5 = r12
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r10 = r9 & 14
            r10 = r10 | 24624(0x6030, float:3.4506E-41)
            int r12 = r9 >> 6
            r12 = r12 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r12
            int r12 = r9 << 9
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r12
            r10 = r10 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r12
            r10 = r10 | r13
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            r12 = r12 & r13
            r10 = r10 | r12
            r12 = 234881024(0xe000000, float:1.5777218E-30)
            int r0 = r9 << 6
            r0 = r0 & r12
            r19 = r10 | r0
            r20 = 0
            r13 = 0
            r9 = r22
            r10 = r11
            r11 = r5
            r12 = r21
            r14 = r7
            r15 = r4
            r16 = r6
            r17 = r28
            r18 = r1
            m2563CarouselV95POc(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1d7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1d7:
            r5 = r6
            r6 = r21
        L1da:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L1f6
            androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$2 r11 = new androidx.compose.material3.carousel.CarouselKt$HorizontalUncontainedCarousel$2
            r0 = r11
            r1 = r22
            r2 = r23
            r3 = r7
            r7 = r28
            r8 = r30
            r9 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L1f6:
            return
    }

    public static final /* synthetic */ float access$getProgress(androidx.compose.material3.carousel.Keyline r0, androidx.compose.material3.carousel.Keyline r1, float r2) {
            float r0 = getProgress(r0, r1, r2)
            return r0
    }

    private static final float calculateAfterContentPadding(androidx.compose.foundation.layout.PaddingValues r3, androidx.compose.foundation.gestures.Orientation r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(calculateAfterContentPadding)*361@16056L7:Carousel.kt#dcf9yb"
            r1 = 1018496720(0x3cb506d0, float:0.022097975)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.carousel.calculateAfterContentPadding (Carousel.kt:353)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            r6 = -587616383(0xffffffffdcf9af81, float:-5.622419E17)
            r5.startReplaceGroup(r6)
            java.lang.String r6 = "358@16007L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r6)
            androidx.compose.foundation.gestures.Orientation r6 = androidx.compose.foundation.gestures.Orientation.Vertical
            java.lang.String r0 = "CC:CompositionLocal.kt#9igjgp"
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            if (r4 != r6) goto L2d
            float r3 = r3.mo631calculateBottomPaddingD9Ej5fM()
            goto L43
        L2d:
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            java.lang.Object r4 = r5.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.ui.unit.LayoutDirection r4 = (androidx.compose.ui.unit.LayoutDirection) r4
            float r3 = androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(r3, r4)
        L43:
            r5.endReplaceGroup()
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            java.lang.Object r4 = r5.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.ui.unit.Density r4 = (androidx.compose.ui.unit.Density) r4
            float r3 = r4.mo373toPx0680j_4(r3)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L65
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L65:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return r3
    }

    private static final float calculateBeforeContentPadding(androidx.compose.foundation.layout.PaddingValues r3, androidx.compose.foundation.gestures.Orientation r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(calculateBeforeContentPadding)*349@15698L7:Carousel.kt#dcf9yb"
            r1 = 1896839347(0x710f78b3, float:7.104364E29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.carousel.calculateBeforeContentPadding (Carousel.kt:341)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            r6 = 295830617(0x11a20459, float:2.5561773E-28)
            r5.startReplaceGroup(r6)
            java.lang.String r6 = "346@15649L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r6)
            androidx.compose.foundation.gestures.Orientation r6 = androidx.compose.foundation.gestures.Orientation.Vertical
            java.lang.String r0 = "CC:CompositionLocal.kt#9igjgp"
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            if (r4 != r6) goto L2d
            float r3 = r3.mo634calculateTopPaddingD9Ej5fM()
            goto L43
        L2d:
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            java.lang.Object r4 = r5.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.ui.unit.LayoutDirection r4 = (androidx.compose.ui.unit.LayoutDirection) r4
            float r3 = androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(r3, r4)
        L43:
            r5.endReplaceGroup()
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            java.lang.Object r4 = r5.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.ui.unit.Density r4 = (androidx.compose.ui.unit.Density) r4
            float r3 = r4.mo373toPx0680j_4(r3)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L65
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L65:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return r3
    }

    public static final float calculateCurrentScrollOffset(androidx.compose.material3.carousel.CarouselState r3, androidx.compose.material3.carousel.Strategy r4) {
            float r0 = r4.getItemMainAxisSize()
            float r1 = r4.getItemSpacing()
            float r0 = r0 + r1
            androidx.compose.foundation.pager.PagerState r1 = r3.getPagerState$material3_release()
            int r1 = r1.getCurrentPage()
            float r1 = (float) r1
            float r1 = r1 * r0
            androidx.compose.foundation.pager.PagerState r2 = r3.getPagerState$material3_release()
            float r2 = r2.getCurrentPageOffsetFraction()
            float r2 = r2 * r0
            float r1 = r1 + r2
            androidx.compose.foundation.pager.PagerState r0 = r3.getPagerState$material3_release()
            int r0 = r0.getCurrentPage()
            androidx.compose.foundation.pager.PagerState r3 = r3.getPagerState$material3_release()
            int r3 = r3.getPageCount()
            int r3 = androidx.compose.material3.carousel.KeylineSnapPositionKt.getSnapPositionOffset(r4, r0, r3)
            float r3 = (float) r3
            float r1 = r1 - r3
            return r1
    }

    public static final float calculateMaxScrollOffset(androidx.compose.material3.carousel.CarouselState r3, androidx.compose.material3.carousel.Strategy r4) {
            androidx.compose.foundation.pager.PagerState r3 = r3.getPagerState$material3_release()
            int r3 = r3.getPageCount()
            float r3 = (float) r3
            float r0 = r4.getItemMainAxisSize()
            float r0 = r0 * r3
            float r1 = r4.getItemSpacing()
            r2 = 1
            float r2 = (float) r2
            float r3 = r3 - r2
            float r1 = r1 * r3
            float r0 = r0 + r1
            float r3 = r4.getAvailableSpace()
            float r0 = r0 - r3
            r3 = 0
            float r3 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r3)
            return r3
    }

    public static final androidx.compose.ui.Modifier carouselItem(androidx.compose.ui.Modifier r7, int r8, androidx.compose.material3.carousel.CarouselState r9, kotlin.jvm.functions.Function0<androidx.compose.material3.carousel.Strategy> r10, androidx.compose.material3.carousel.CarouselItemInfoImpl r11, androidx.compose.ui.graphics.Shape r12) {
            androidx.compose.material3.carousel.CarouselKt$carouselItem$1 r6 = new androidx.compose.material3.carousel.CarouselKt$carouselItem$1
            r0 = r6
            r1 = r10
            r2 = r9
            r3 = r8
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.layout.LayoutModifierKt.layout(r7, r6)
            return r7
    }

    private static final float getProgress(androidx.compose.material3.carousel.Keyline r1, androidx.compose.material3.carousel.Keyline r2, float r3) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L9
            r1 = 1065353216(0x3f800000, float:1.0)
            return r1
        L9:
            float r2 = r2.getUnadjustedOffset()
            float r0 = r1.getUnadjustedOffset()
            float r2 = r2 - r0
            float r1 = r1.getUnadjustedOffset()
            float r3 = r3 - r1
            float r3 = r3 / r2
            return r3
    }
}
