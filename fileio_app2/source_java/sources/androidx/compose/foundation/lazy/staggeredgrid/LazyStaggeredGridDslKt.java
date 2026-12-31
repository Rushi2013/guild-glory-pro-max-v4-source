package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridDsl.kt */
@kotlin.Metadata(d1 = {"\u0000\u009a\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0083\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0083\u0001\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\"\u001a%\u0010#\u001a\u00020!2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010$\u001aÐ\u0001\u0010%\u001a\u00020\u0001\"\u0004\b\u0000\u0010&*\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H&0'2%\b\n\u0010(\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020,\u0018\u00010\u00142%\b\u0006\u0010-\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0006\u0012\u0004\u0018\u00010,0\u00142%\b\n\u0010.\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020/\u0018\u00010\u001423\b\u0004\u00100\u001a-\u0012\u0004\u0012\u000202\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u000101¢\u0006\u0002\b3¢\u0006\u0002\b\u0016H\u0086\b¢\u0006\u0002\u00104\u001aÐ\u0001\u0010%\u001a\u00020\u0001\"\u0004\b\u0000\u0010&*\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H&052%\b\n\u0010(\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020,\u0018\u00010\u00142%\b\u0006\u0010-\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0006\u0012\u0004\u0018\u00010,0\u00142%\b\n\u0010.\u001a\u001f\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020/\u0018\u00010\u001423\b\u0004\u00100\u001a-\u0012\u0004\u0012\u000202\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u000101¢\u0006\u0002\b3¢\u0006\u0002\b\u0016H\u0086\b¢\u0006\u0002\u00106\u001a¤\u0002\u00107\u001a\u00020\u0001\"\u0004\b\u0000\u0010&*\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H&0'2:\b\n\u0010(\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020,\u0018\u0001012:\b\u0006\u0010-\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0006\u0012\u0004\u0018\u00010,012:\b\n\u0010.\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020/\u0018\u0001012H\b\u0004\u00100\u001aB\u0012\u0004\u0012\u000202\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u00010:¢\u0006\u0002\b3¢\u0006\u0002\b\u0016H\u0086\b¢\u0006\u0002\u0010;\u001a¤\u0002\u00107\u001a\u00020\u0001\"\u0004\b\u0000\u0010&*\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H&052:\b\n\u0010(\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020,\u0018\u0001012:\b\u0006\u0010-\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0006\u0012\u0004\u0018\u00010,012:\b\n\u0010.\u001a4\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020/\u0018\u0001012H\b\u0004\u00100\u001aB\u0012\u0004\u0012\u000202\u0012\u0013\u0012\u001108¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(9\u0012\u0013\u0012\u0011H&¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u00010:¢\u0006\u0002\b3¢\u0006\u0002\b\u0016H\u0086\b¢\u0006\u0002\u0010<\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006="}, d2 = {"LazyHorizontalStaggeredGrid", "", "rows", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalItemSpacing", "Landroidx/compose/ui/unit/Dp;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;", "Lkotlin/ExtensionFunctionType;", "LazyHorizontalStaggeredGrid-cJHQLPU", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "LazyVerticalStaggeredGrid", "columns", "verticalItemSpacing", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "LazyVerticalStaggeredGrid-zadm560", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/layout/PaddingValues;ZFLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "rememberColumnSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "rememberRowSlots", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "items", "T", "", "key", "Lkotlin/ParameterName;", "name", "item", "", "contentType", "span", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;", "itemContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "itemsIndexed", "", "index", "Lkotlin/Function3;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridDslKt {
    /* renamed from: LazyHorizontalStaggeredGrid-cJHQLPU  reason: not valid java name */
    public static final void m876LazyHorizontalStaggeredGridcJHQLPU(androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells r28, androidx.compose.ui.Modifier r29, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r30, androidx.compose.foundation.layout.PaddingValues r31, boolean r32, androidx.compose.foundation.layout.Arrangement.Vertical r33, float r34, androidx.compose.foundation.gestures.FlingBehavior r35, boolean r36, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope, kotlin.Unit> r37, androidx.compose.runtime.Composer r38, int r39, int r40) {
            r1 = r28
            r11 = r39
            r12 = r40
            r0 = -8666074(0xffffffffff7bc426, float:-3.3465469E38)
            r2 = r38
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(LazyHorizontalStaggeredGrid)P(6,4,7,1,5,9,3:c#ui.unit.Dp,2,8)154@6993L32,159@7288L15,173@7803L59,163@7399L496:LazyStaggeredGridDsl.kt#fzvcnm"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r12 & 1
            if (r3 == 0) goto L1b
            r3 = r11 | 6
            goto L2b
        L1b:
            r3 = r11 & 6
            if (r3 != 0) goto L2a
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L27
            r3 = 4
            goto L28
        L27:
            r3 = 2
        L28:
            r3 = r3 | r11
            goto L2b
        L2a:
            r3 = r11
        L2b:
            r4 = r12 & 2
            if (r4 == 0) goto L32
            r3 = r3 | 48
            goto L45
        L32:
            r5 = r11 & 48
            if (r5 != 0) goto L45
            r5 = r29
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L41
            r6 = 32
            goto L43
        L41:
            r6 = 16
        L43:
            r3 = r3 | r6
            goto L47
        L45:
            r5 = r29
        L47:
            r6 = r11 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L60
            r6 = r12 & 4
            if (r6 != 0) goto L5a
            r6 = r30
            boolean r7 = r2.changedInstance(r6)
            if (r7 == 0) goto L5c
            r7 = 256(0x100, float:3.59E-43)
            goto L5e
        L5a:
            r6 = r30
        L5c:
            r7 = 128(0x80, float:1.8E-43)
        L5e:
            r3 = r3 | r7
            goto L62
        L60:
            r6 = r30
        L62:
            r7 = r12 & 8
            if (r7 == 0) goto L69
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7c
        L69:
            r8 = r11 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L7c
            r8 = r31
            boolean r9 = r2.changed(r8)
            if (r9 == 0) goto L78
            r9 = 2048(0x800, float:2.87E-42)
            goto L7a
        L78:
            r9 = 1024(0x400, float:1.435E-42)
        L7a:
            r3 = r3 | r9
            goto L7e
        L7c:
            r8 = r31
        L7e:
            r9 = r12 & 16
            if (r9 == 0) goto L85
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L98
        L85:
            r10 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L98
            r10 = r32
            boolean r13 = r2.changed(r10)
            if (r13 == 0) goto L94
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r13 = 8192(0x2000, float:1.148E-41)
        L96:
            r3 = r3 | r13
            goto L9a
        L98:
            r10 = r32
        L9a:
            r13 = r12 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La2
            r3 = r3 | r14
            goto Lb4
        La2:
            r14 = r14 & r11
            if (r14 != 0) goto Lb4
            r14 = r33
            boolean r15 = r2.changed(r14)
            if (r15 == 0) goto Lb0
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lb0:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r3 = r3 | r15
            goto Lb6
        Lb4:
            r14 = r33
        Lb6:
            r15 = r12 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lc1
            r3 = r3 | r16
            r0 = r34
            goto Ld4
        Lc1:
            r16 = r11 & r16
            r0 = r34
            if (r16 != 0) goto Ld4
            boolean r17 = r2.changed(r0)
            if (r17 == 0) goto Ld0
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Ld0:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r3 = r3 | r17
        Ld4:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r11 & r17
            if (r17 != 0) goto Lf0
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto Le9
            r0 = r35
            boolean r17 = r2.changed(r0)
            if (r17 == 0) goto Leb
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Led
        Le9:
            r0 = r35
        Leb:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Led:
            r3 = r3 | r17
            goto Lf2
        Lf0:
            r0 = r35
        Lf2:
            r0 = r12 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lfd
            r3 = r3 | r17
            r5 = r36
            goto L110
        Lfd:
            r17 = r11 & r17
            r5 = r36
            if (r17 != 0) goto L110
            boolean r17 = r2.changed(r5)
            if (r17 == 0) goto L10c
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10e
        L10c:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L10e:
            r3 = r3 | r17
        L110:
            r5 = r12 & 512(0x200, float:7.17E-43)
            r17 = 805306368(0x30000000, float:4.656613E-10)
            if (r5 == 0) goto L119
            r3 = r3 | r17
            goto L12d
        L119:
            r5 = r11 & r17
            if (r5 != 0) goto L12d
            r5 = r37
            boolean r17 = r2.changedInstance(r5)
            if (r17 == 0) goto L128
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12a
        L128:
            r17 = 268435456(0x10000000, float:2.524355E-29)
        L12a:
            r3 = r3 | r17
            goto L12f
        L12d:
            r5 = r37
        L12f:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r5 = r3 & r17
            r6 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r6) goto L152
            boolean r5 = r2.getSkipping()
            if (r5 != 0) goto L140
            goto L152
        L140:
            r2.skipToGroupEnd()
            r4 = r29
            r3 = r30
            r9 = r35
            r7 = r8
            r5 = r10
            r6 = r14
            r8 = r34
            r10 = r36
            goto L253
        L152:
            r2.startDefaults()
            r5 = r11 & 1
            r6 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            if (r5 == 0) goto L17e
            boolean r5 = r2.getDefaultsInvalid()
            if (r5 == 0) goto L163
            goto L17e
        L163:
            r2.skipToGroupEnd()
            r0 = r12 & 4
            if (r0 == 0) goto L16c
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L16c:
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L171
            r3 = r3 & r6
        L171:
            r4 = r29
            r5 = r30
            r6 = r34
            r9 = r35
            r0 = r36
            r7 = r8
            r8 = r14
            goto L1d9
        L17e:
            if (r4 == 0) goto L185
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L187
        L185:
            r4 = r29
        L187:
            r5 = r12 & 4
            r6 = 0
            if (r5 == 0) goto L194
            r5 = 3
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r5 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(r6, r6, r2, r6, r5)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L196
        L194:
            r5 = r30
        L196:
            if (r7 == 0) goto L1a2
            float r7 = (float) r6
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            androidx.compose.foundation.layout.PaddingValues r7 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r7)
            goto L1a3
        L1a2:
            r7 = r8
        L1a3:
            if (r9 == 0) goto L1a6
            r10 = r6
        L1a6:
            if (r13 == 0) goto L1b6
            androidx.compose.foundation.layout.Arrangement r8 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            float r9 = (float) r6
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r8 = r8.m561spacedBy0680j_4(r9)
            androidx.compose.foundation.layout.Arrangement$Vertical r8 = (androidx.compose.foundation.layout.Arrangement.Vertical) r8
            goto L1b7
        L1b6:
            r8 = r14
        L1b7:
            if (r15 == 0) goto L1bf
            float r6 = (float) r6
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            goto L1c1
        L1bf:
            r6 = r34
        L1c1:
            r9 = r12 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L1d1
            androidx.compose.foundation.gestures.ScrollableDefaults r9 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE
            r13 = 6
            androidx.compose.foundation.gestures.FlingBehavior r9 = r9.flingBehavior(r2, r13)
            r13 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r13
            goto L1d3
        L1d1:
            r9 = r35
        L1d3:
            if (r0 == 0) goto L1d7
            r0 = 1
            goto L1d9
        L1d7:
            r0 = r36
        L1d9:
            r2.endDefaults()
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L1eb
            r13 = -1
            java.lang.String r14 = "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)"
            r15 = -8666074(0xffffffffff7bc426, float:-3.3465469E38)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r3, r13, r14)
        L1eb:
            androidx.compose.foundation.gestures.Orientation r14 = androidx.compose.foundation.gestures.Orientation.Horizontal
            float r22 = r8.mo567getSpacingD9Ej5fM()
            r13 = r3 & 14
            int r15 = r3 >> 12
            r15 = r15 & 112(0x70, float:1.57E-43)
            r13 = r13 | r15
            int r15 = r3 >> 3
            r11 = r15 & 896(0x380, float:1.256E-42)
            r11 = r11 | r13
            androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider r11 = rememberRowSlots(r1, r8, r7, r2, r11)
            int r13 = r3 >> 6
            r13 = r13 & 14
            r13 = r13 | 48
            int r1 = r3 << 6
            r29 = r8
            r8 = r1 & 7168(0x1c00, float:1.0045E-41)
            r8 = r8 | r13
            int r13 = r3 << 3
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r13 & r16
            r8 = r8 | r16
            r16 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r16
            r8 = r8 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r15
            r8 = r8 | r13
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            r13 = r13 & r15
            r8 = r8 | r13
            r13 = 234881024(0xe000000, float:1.5777218E-30)
            r1 = r1 & r13
            r25 = r8 | r1
            int r1 = r3 >> 27
            r26 = r1 & 14
            r27 = 0
            r13 = r5
            r15 = r11
            r16 = r4
            r17 = r7
            r18 = r10
            r19 = r9
            r20 = r0
            r21 = r6
            r23 = r37
            r24 = r2
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m882LazyStaggeredGridLJWHXA8(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L24d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L24d:
            r3 = r5
            r8 = r6
            r5 = r10
            r6 = r29
            r10 = r0
        L253:
            androidx.compose.runtime.ScopeUpdateScope r13 = r2.endRestartGroup()
            if (r13 == 0) goto L271
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1 r14 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyHorizontalStaggeredGrid$1
            r0 = r14
            r1 = r28
            r2 = r4
            r4 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r37
            r11 = r39
            r12 = r40
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L271:
            return
    }

    /* renamed from: LazyVerticalStaggeredGrid-zadm560  reason: not valid java name */
    public static final void m877LazyVerticalStaggeredGridzadm560(androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells r29, androidx.compose.ui.Modifier r30, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r31, androidx.compose.foundation.layout.PaddingValues r32, boolean r33, float r34, androidx.compose.foundation.layout.Arrangement.Horizontal r35, androidx.compose.foundation.gestures.FlingBehavior r36, boolean r37, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope, kotlin.Unit> r38, androidx.compose.runtime.Composer r39, int r40, int r41) {
            r1 = r29
            r11 = r40
            r12 = r41
            r0 = 1695323794(0x650c9692, float:4.1494302E22)
            r2 = r39
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(LazyVerticalStaggeredGrid)P(!1,5,7,2,6,9:c#ui.unit.Dp,4,3,8)64@3068L32,69@3365L15,83@3878L67,73@3476L502:LazyStaggeredGridDsl.kt#fzvcnm"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r12 & 1
            if (r3 == 0) goto L1b
            r3 = r11 | 6
            goto L2b
        L1b:
            r3 = r11 & 6
            if (r3 != 0) goto L2a
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L27
            r3 = 4
            goto L28
        L27:
            r3 = 2
        L28:
            r3 = r3 | r11
            goto L2b
        L2a:
            r3 = r11
        L2b:
            r4 = r12 & 2
            if (r4 == 0) goto L32
            r3 = r3 | 48
            goto L45
        L32:
            r5 = r11 & 48
            if (r5 != 0) goto L45
            r5 = r30
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L41
            r6 = 32
            goto L43
        L41:
            r6 = 16
        L43:
            r3 = r3 | r6
            goto L47
        L45:
            r5 = r30
        L47:
            r6 = r11 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L60
            r6 = r12 & 4
            if (r6 != 0) goto L5a
            r6 = r31
            boolean r7 = r2.changedInstance(r6)
            if (r7 == 0) goto L5c
            r7 = 256(0x100, float:3.59E-43)
            goto L5e
        L5a:
            r6 = r31
        L5c:
            r7 = 128(0x80, float:1.8E-43)
        L5e:
            r3 = r3 | r7
            goto L62
        L60:
            r6 = r31
        L62:
            r7 = r12 & 8
            if (r7 == 0) goto L69
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7c
        L69:
            r8 = r11 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L7c
            r8 = r32
            boolean r9 = r2.changed(r8)
            if (r9 == 0) goto L78
            r9 = 2048(0x800, float:2.87E-42)
            goto L7a
        L78:
            r9 = 1024(0x400, float:1.435E-42)
        L7a:
            r3 = r3 | r9
            goto L7e
        L7c:
            r8 = r32
        L7e:
            r9 = r12 & 16
            if (r9 == 0) goto L85
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L98
        L85:
            r10 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L98
            r10 = r33
            boolean r13 = r2.changed(r10)
            if (r13 == 0) goto L94
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r13 = 8192(0x2000, float:1.148E-41)
        L96:
            r3 = r3 | r13
            goto L9a
        L98:
            r10 = r33
        L9a:
            r13 = r12 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La2
            r3 = r3 | r14
            goto Lb4
        La2:
            r14 = r14 & r11
            if (r14 != 0) goto Lb4
            r14 = r34
            boolean r15 = r2.changed(r14)
            if (r15 == 0) goto Lb0
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lb0:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r3 = r3 | r15
            goto Lb6
        Lb4:
            r14 = r34
        Lb6:
            r15 = r12 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lc1
            r3 = r3 | r16
            r0 = r35
            goto Ld4
        Lc1:
            r16 = r11 & r16
            r0 = r35
            if (r16 != 0) goto Ld4
            boolean r17 = r2.changed(r0)
            if (r17 == 0) goto Ld0
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Ld0:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r3 = r3 | r17
        Ld4:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r11 & r17
            if (r17 != 0) goto Lf0
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto Le9
            r0 = r36
            boolean r17 = r2.changed(r0)
            if (r17 == 0) goto Leb
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Led
        Le9:
            r0 = r36
        Leb:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Led:
            r3 = r3 | r17
            goto Lf2
        Lf0:
            r0 = r36
        Lf2:
            r0 = r12 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lfd
            r3 = r3 | r17
            r5 = r37
            goto L110
        Lfd:
            r17 = r11 & r17
            r5 = r37
            if (r17 != 0) goto L110
            boolean r17 = r2.changed(r5)
            if (r17 == 0) goto L10c
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10e
        L10c:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L10e:
            r3 = r3 | r17
        L110:
            r5 = r12 & 512(0x200, float:7.17E-43)
            r17 = 805306368(0x30000000, float:4.656613E-10)
            if (r5 == 0) goto L119
            r3 = r3 | r17
            goto L12d
        L119:
            r5 = r11 & r17
            if (r5 != 0) goto L12d
            r5 = r38
            boolean r17 = r2.changedInstance(r5)
            if (r17 == 0) goto L128
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12a
        L128:
            r17 = 268435456(0x10000000, float:2.524355E-29)
        L12a:
            r3 = r3 | r17
            goto L12f
        L12d:
            r5 = r38
        L12f:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r5 = r3 & r17
            r6 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r6) goto L152
            boolean r5 = r2.getSkipping()
            if (r5 != 0) goto L140
            goto L152
        L140:
            r2.skipToGroupEnd()
            r4 = r30
            r3 = r31
            r9 = r36
            r7 = r8
            r5 = r10
            r6 = r14
            r8 = r35
            r10 = r37
            goto L255
        L152:
            r2.startDefaults()
            r5 = r11 & 1
            r6 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            if (r5 == 0) goto L17e
            boolean r5 = r2.getDefaultsInvalid()
            if (r5 == 0) goto L163
            goto L17e
        L163:
            r2.skipToGroupEnd()
            r0 = r12 & 4
            if (r0 == 0) goto L16c
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L16c:
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L171
            r3 = r3 & r6
        L171:
            r4 = r30
            r5 = r31
            r6 = r35
            r9 = r36
            r0 = r37
            r7 = r8
            r8 = r14
            goto L1d9
        L17e:
            if (r4 == 0) goto L185
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L187
        L185:
            r4 = r30
        L187:
            r5 = r12 & 4
            r6 = 0
            if (r5 == 0) goto L194
            r5 = 3
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r5 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(r6, r6, r2, r6, r5)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L196
        L194:
            r5 = r31
        L196:
            if (r7 == 0) goto L1a2
            float r7 = (float) r6
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            androidx.compose.foundation.layout.PaddingValues r7 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r7)
            goto L1a3
        L1a2:
            r7 = r8
        L1a3:
            if (r9 == 0) goto L1a6
            r10 = r6
        L1a6:
            if (r13 == 0) goto L1ae
            float r8 = (float) r6
            float r8 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            goto L1af
        L1ae:
            r8 = r14
        L1af:
            if (r15 == 0) goto L1bf
            androidx.compose.foundation.layout.Arrangement r9 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            float r6 = (float) r6
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r6 = r9.m561spacedBy0680j_4(r6)
            androidx.compose.foundation.layout.Arrangement$Horizontal r6 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r6
            goto L1c1
        L1bf:
            r6 = r35
        L1c1:
            r9 = r12 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L1d1
            androidx.compose.foundation.gestures.ScrollableDefaults r9 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE
            r13 = 6
            androidx.compose.foundation.gestures.FlingBehavior r9 = r9.flingBehavior(r2, r13)
            r13 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r13
            goto L1d3
        L1d1:
            r9 = r36
        L1d3:
            if (r0 == 0) goto L1d7
            r0 = 1
            goto L1d9
        L1d7:
            r0 = r37
        L1d9:
            r2.endDefaults()
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L1eb
            r13 = -1
            java.lang.String r14 = "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)"
            r15 = 1695323794(0x650c9692, float:4.1494302E22)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r3, r13, r14)
        L1eb:
            androidx.compose.foundation.gestures.Orientation r14 = androidx.compose.foundation.gestures.Orientation.Vertical
            float r22 = r6.mo567getSpacingD9Ej5fM()
            r13 = r3 & 14
            int r15 = r3 >> 15
            r15 = r15 & 112(0x70, float:1.57E-43)
            r13 = r13 | r15
            int r15 = r3 >> 3
            r11 = r15 & 896(0x380, float:1.256E-42)
            r11 = r11 | r13
            androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider r11 = rememberColumnSlots(r1, r6, r7, r2, r11)
            int r13 = r3 >> 6
            r13 = r13 & 14
            r13 = r13 | 48
            int r1 = r3 << 6
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r13
            int r13 = r3 << 3
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r13 & r16
            r1 = r1 | r16
            r16 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r16
            r1 = r1 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r15
            r1 = r1 | r13
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            r13 = r13 & r15
            r1 = r1 | r13
            int r13 = r3 << 9
            r15 = 234881024(0xe000000, float:1.5777218E-30)
            r13 = r13 & r15
            r25 = r1 | r13
            int r1 = r3 >> 27
            r26 = r1 & 14
            r27 = 0
            r13 = r5
            r15 = r11
            r16 = r4
            r17 = r7
            r18 = r10
            r19 = r9
            r20 = r0
            r21 = r8
            r23 = r38
            r24 = r2
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt.m882LazyStaggeredGridLJWHXA8(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L24d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L24d:
            r3 = r5
            r5 = r10
            r10 = r0
            r28 = r8
            r8 = r6
            r6 = r28
        L255:
            androidx.compose.runtime.ScopeUpdateScope r13 = r2.endRestartGroup()
            if (r13 == 0) goto L273
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1 r14 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1
            r0 = r14
            r1 = r29
            r2 = r4
            r4 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r38
            r11 = r40
            r12 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L273:
            return
    }

    public static final <T> void items(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope r3, java.util.List<? extends T> r4, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r6, kotlin.jvm.functions.Function1<? super T, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> r7, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r8) {
            int r0 = r4.size()
            r1 = 0
            if (r5 == 0) goto L10
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$2$1 r2 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$2$1
            r2.<init>(r5, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r5 = r2
            goto L11
        L10:
            r5 = r1
        L11:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$3 r2 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$3
            r2.<init>(r6, r4)
            r6 = r2
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            if (r7 == 0) goto L22
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$4$1 r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$4$1
            r1.<init>(r7, r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
        L22:
            r7 = r1
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$5 r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$5
            r1.<init>(r8, r4)
            r4 = -886456479(0xffffffffcb29bf61, float:-1.1124577E7)
            r8 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r8, r1)
            r8 = r4
            kotlin.jvm.functions.Function4 r8 = (kotlin.jvm.functions.Function4) r8
            r4 = r0
            r3.items(r4, r5, r6, r7, r8)
            return
    }

    public static final <T> void items(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope r3, T[] r4, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r6, kotlin.jvm.functions.Function1<? super T, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> r7, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r8) {
            int r0 = r4.length
            r1 = 0
            if (r5 == 0) goto Ld
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$7$1 r2 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$7$1
            r2.<init>(r5, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r5 = r2
            goto Le
        Ld:
            r5 = r1
        Le:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$8 r2 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$8
            r2.<init>(r6, r4)
            r6 = r2
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            if (r7 == 0) goto L1f
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$9$1 r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$9$1
            r1.<init>(r7, r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
        L1f:
            r7 = r1
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$10 r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$10
            r1.<init>(r8, r4)
            r4 = 2101296000(0x7d3f3b80, float:1.5886968E37)
            r8 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r8, r1)
            r8 = r4
            kotlin.jvm.functions.Function4 r8 = (kotlin.jvm.functions.Function4) r8
            r4 = r0
            r3.items(r4, r5, r6, r7, r8)
            return
    }

    public static /* synthetic */ void items$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope r7, java.util.List r8, kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function1 r11, kotlin.jvm.functions.Function4 r12, int r13, java.lang.Object r14) {
            r14 = r13 & 2
            r0 = 0
            if (r14 == 0) goto L6
            r9 = r0
        L6:
            r14 = r13 & 4
            if (r14 == 0) goto Le
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$1 r10 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$1.INSTANCE
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
        Le:
            r13 = r13 & 8
            if (r13 == 0) goto L13
            r11 = r0
        L13:
            int r2 = r8.size()
            if (r9 == 0) goto L22
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$2$1 r13 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$2$1
            r13.<init>(r9, r8)
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r3 = r13
            goto L23
        L22:
            r3 = r0
        L23:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$3 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$3
            r9.<init>(r10, r8)
            r4 = r9
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            if (r11 == 0) goto L35
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$4$1 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$4$1
            r9.<init>(r11, r8)
            r0 = r9
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
        L35:
            r5 = r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$5 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$5
            r9.<init>(r12, r8)
            r8 = -886456479(0xffffffffcb29bf61, float:-1.1124577E7)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r8 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r8, r10, r9)
            r6 = r8
            kotlin.jvm.functions.Function4 r6 = (kotlin.jvm.functions.Function4) r6
            r1 = r7
            r1.items(r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void items$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope r7, java.lang.Object[] r8, kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function1 r11, kotlin.jvm.functions.Function4 r12, int r13, java.lang.Object r14) {
            r14 = r13 & 2
            r0 = 0
            if (r14 == 0) goto L6
            r9 = r0
        L6:
            r14 = r13 & 4
            if (r14 == 0) goto Le
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$6 r10 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$6.INSTANCE
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
        Le:
            r13 = r13 & 8
            if (r13 == 0) goto L13
            r11 = r0
        L13:
            int r2 = r8.length
            if (r9 == 0) goto L1f
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$7$1 r13 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$7$1
            r13.<init>(r9, r8)
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r3 = r13
            goto L20
        L1f:
            r3 = r0
        L20:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$8 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$8
            r9.<init>(r10, r8)
            r4 = r9
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            if (r11 == 0) goto L32
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$9$1 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$9$1
            r9.<init>(r11, r8)
            r0 = r9
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
        L32:
            r5 = r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$10 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$10
            r9.<init>(r12, r8)
            r8 = 2101296000(0x7d3f3b80, float:1.5886968E37)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r8 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r8, r10, r9)
            r6 = r8
            kotlin.jvm.functions.Function4 r6 = (kotlin.jvm.functions.Function4) r6
            r1 = r7
            r1.items(r2, r3, r4, r5, r6)
            return
    }

    public static final <T> void itemsIndexed(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope r3, java.util.List<? extends T> r4, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> r6, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> r7, kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super java.lang.Integer, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r8) {
            int r0 = r4.size()
            r1 = 0
            if (r5 == 0) goto L10
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$2$1 r2 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$2$1
            r2.<init>(r5, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r5 = r2
            goto L11
        L10:
            r5 = r1
        L11:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$3 r2 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$3
            r2.<init>(r6, r4)
            r6 = r2
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            if (r7 == 0) goto L22
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$4$1 r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$4$1
            r1.<init>(r7, r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
        L22:
            r7 = r1
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$5 r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$5
            r1.<init>(r8, r4)
            r4 = 284833944(0x10fa3898, float:9.869481E-29)
            r8 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r8, r1)
            r8 = r4
            kotlin.jvm.functions.Function4 r8 = (kotlin.jvm.functions.Function4) r8
            r4 = r0
            r3.items(r4, r5, r6, r7, r8)
            return
    }

    public static final <T> void itemsIndexed(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope r3, T[] r4, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> r6, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan> r7, kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope, ? super java.lang.Integer, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r8) {
            int r0 = r4.length
            r1 = 0
            if (r5 == 0) goto Ld
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$7$1 r2 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$7$1
            r2.<init>(r5, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r5 = r2
            goto Le
        Ld:
            r5 = r1
        Le:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$8 r2 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$8
            r2.<init>(r6, r4)
            r6 = r2
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            if (r7 == 0) goto L1f
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$9$1 r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$9$1
            r1.<init>(r7, r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
        L1f:
            r7 = r1
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$10 r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$10
            r1.<init>(r8, r4)
            r4 = -804487775(0xffffffffd00c7da1, float:-9.428174E9)
            r8 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r8, r1)
            r8 = r4
            kotlin.jvm.functions.Function4 r8 = (kotlin.jvm.functions.Function4) r8
            r4 = r0
            r3.items(r4, r5, r6, r7, r8)
            return
    }

    public static /* synthetic */ void itemsIndexed$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope r7, java.util.List r8, kotlin.jvm.functions.Function2 r9, kotlin.jvm.functions.Function2 r10, kotlin.jvm.functions.Function2 r11, kotlin.jvm.functions.Function5 r12, int r13, java.lang.Object r14) {
            r14 = r13 & 2
            r0 = 0
            if (r14 == 0) goto L6
            r9 = r0
        L6:
            r14 = r13 & 4
            if (r14 == 0) goto Le
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$1 r10 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$1.INSTANCE
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
        Le:
            r13 = r13 & 8
            if (r13 == 0) goto L13
            r11 = r0
        L13:
            int r2 = r8.size()
            if (r9 == 0) goto L22
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$2$1 r13 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$2$1
            r13.<init>(r9, r8)
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r3 = r13
            goto L23
        L22:
            r3 = r0
        L23:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$3 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$3
            r9.<init>(r10, r8)
            r4 = r9
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            if (r11 == 0) goto L35
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$4$1 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$4$1
            r9.<init>(r11, r8)
            r0 = r9
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
        L35:
            r5 = r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$5 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$5
            r9.<init>(r12, r8)
            r8 = 284833944(0x10fa3898, float:9.869481E-29)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r8 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r8, r10, r9)
            r6 = r8
            kotlin.jvm.functions.Function4 r6 = (kotlin.jvm.functions.Function4) r6
            r1 = r7
            r1.items(r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void itemsIndexed$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope r7, java.lang.Object[] r8, kotlin.jvm.functions.Function2 r9, kotlin.jvm.functions.Function2 r10, kotlin.jvm.functions.Function2 r11, kotlin.jvm.functions.Function5 r12, int r13, java.lang.Object r14) {
            r14 = r13 & 2
            r0 = 0
            if (r14 == 0) goto L6
            r9 = r0
        L6:
            r14 = r13 & 4
            if (r14 == 0) goto Le
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$6 r10 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$6.INSTANCE
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
        Le:
            r13 = r13 & 8
            if (r13 == 0) goto L13
            r11 = r0
        L13:
            int r2 = r8.length
            if (r9 == 0) goto L1f
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$7$1 r13 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$7$1
            r13.<init>(r9, r8)
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r3 = r13
            goto L20
        L1f:
            r3 = r0
        L20:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$8 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$8
            r9.<init>(r10, r8)
            r4 = r9
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            if (r11 == 0) goto L32
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$9$1 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$9$1
            r9.<init>(r11, r8)
            r0 = r9
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
        L32:
            r5 = r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$10 r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$10
            r9.<init>(r12, r8)
            r8 = -804487775(0xffffffffd00c7da1, float:-9.428174E9)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r8 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r8, r10, r9)
            r6 = r8
            kotlin.jvm.functions.Function4 r6 = (kotlin.jvm.functions.Function4) r6
            r1 = r7
            r1.items(r2, r3, r4, r5, r6)
            return
    }

    private static final androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider rememberColumnSlots(androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells r5, androidx.compose.foundation.layout.Arrangement.Horizontal r6, androidx.compose.foundation.layout.PaddingValues r7, androidx.compose.runtime.Composer r8, int r9) {
            java.lang.String r0 = "C(rememberColumnSlots)P(!1,2)94@4216L1114:LazyStaggeredGridDsl.kt#fzvcnm"
            r1 = -1267076841(0xffffffffb479f117, float:-2.327764E-7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.staggeredgrid.rememberColumnSlots (LazyStaggeredGridDsl.kt:94)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r0, r2)
        L14:
            r0 = 463564400(0x1ba16e70, float:2.6706584E-22)
            java.lang.String r1 = "CC(remember):LazyStaggeredGridDsl.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r1)
            r0 = r9 & 14
            r0 = r0 ^ 6
            r1 = 4
            r2 = 0
            r3 = 1
            if (r0 <= r1) goto L2b
            boolean r0 = r8.changed(r5)
            if (r0 != 0) goto L2f
        L2b:
            r0 = r9 & 6
            if (r0 != r1) goto L31
        L2f:
            r0 = r3
            goto L32
        L31:
            r0 = r2
        L32:
            r1 = r9 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r4 = 32
            if (r1 <= r4) goto L40
            boolean r1 = r8.changed(r6)
            if (r1 != 0) goto L44
        L40:
            r1 = r9 & 48
            if (r1 != r4) goto L46
        L44:
            r1 = r3
            goto L47
        L46:
            r1 = r2
        L47:
            r0 = r0 | r1
            r1 = r9 & 896(0x380, float:1.256E-42)
            r1 = r1 ^ 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r1 <= r4) goto L56
            boolean r1 = r8.changed(r7)
            if (r1 != 0) goto L5a
        L56:
            r9 = r9 & 384(0x180, float:5.38E-43)
            if (r9 != r4) goto L5b
        L5a:
            r2 = r3
        L5b:
            r9 = r0 | r2
            java.lang.Object r0 = r8.rememberedValue()
            if (r9 != 0) goto L6b
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r0 != r9) goto L7d
        L6b:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlotCache r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlotCache
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1 r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
            r0.<init>(r7, r5, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r9.<init>(r0)
            r0 = r9
            androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider) r0
            r8.updateRememberedValue(r0)
        L7d:
            androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L8b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            return r0
    }

    private static final androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider rememberRowSlots(androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells r5, androidx.compose.foundation.layout.Arrangement.Vertical r6, androidx.compose.foundation.layout.PaddingValues r7, androidx.compose.runtime.Composer r8, int r9) {
            java.lang.String r0 = "C(rememberRowSlots)P(1,2)184@8120L940:LazyStaggeredGridDsl.kt#fzvcnm"
            r1 = -1532383053(0xffffffffa4a9b0b3, float:-7.359141E-17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.staggeredgrid.rememberRowSlots (LazyStaggeredGridDsl.kt:184)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r0, r2)
        L14:
            r0 = 1011137904(0x3c44bd70, float:0.012008056)
            java.lang.String r1 = "CC(remember):LazyStaggeredGridDsl.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r1)
            r0 = r9 & 14
            r0 = r0 ^ 6
            r1 = 4
            r2 = 0
            r3 = 1
            if (r0 <= r1) goto L2b
            boolean r0 = r8.changed(r5)
            if (r0 != 0) goto L2f
        L2b:
            r0 = r9 & 6
            if (r0 != r1) goto L31
        L2f:
            r0 = r3
            goto L32
        L31:
            r0 = r2
        L32:
            r1 = r9 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r4 = 32
            if (r1 <= r4) goto L40
            boolean r1 = r8.changed(r6)
            if (r1 != 0) goto L44
        L40:
            r1 = r9 & 48
            if (r1 != r4) goto L46
        L44:
            r1 = r3
            goto L47
        L46:
            r1 = r2
        L47:
            r0 = r0 | r1
            r1 = r9 & 896(0x380, float:1.256E-42)
            r1 = r1 ^ 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r1 <= r4) goto L56
            boolean r1 = r8.changed(r7)
            if (r1 != 0) goto L5a
        L56:
            r9 = r9 & 384(0x180, float:5.38E-43)
            if (r9 != r4) goto L5b
        L5a:
            r2 = r3
        L5b:
            r9 = r0 | r2
            java.lang.Object r0 = r8.rememberedValue()
            if (r9 != 0) goto L6b
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r0 != r9) goto L7d
        L6b:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlotCache r9 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlotCache
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberRowSlots$1$1 r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberRowSlots$1$1
            r0.<init>(r7, r5, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r9.<init>(r0)
            r0 = r9
            androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider) r0
            r8.updateRememberedValue(r0)
        L7d:
            androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L8b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            return r0
    }
}
