package androidx.compose.material3;
/* compiled from: ListItem.kt */
@kotlin.Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a©\u0001\u0010\u0016\u001a\u00020\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\u0002\b\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0015\b\u0002\u0010\u001d\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0015\b\u0002\u0010\u001e\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0015\b\u0002\u0010\u001f\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0015\b\u0002\u0010 \u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00012\b\b\u0002\u0010$\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001at\u0010'\u001a\u00020\u00172\u0013\u0010(\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0013\u0010)\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0011\u0010*\u001a\r\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\u0002\b\u001a2\u0013\u0010+\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0013\u0010,\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001aH\u0003¢\u0006\u0002\u0010-\u001a5\u0010.\u001a\u00020\u00172\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0011\u00103\u001a\r\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\u0002\b\u001aH\u0003ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a\u001a\u00106\u001a\u00020\u00012\u0006\u00107\u001a\u000208H\u0002ø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001aV\u0010;\u001a\u00020<*\u00020=2\u0006\u0010>\u001a\u00020<2\u0006\u0010?\u001a\u00020<2\u0006\u0010@\u001a\u00020<2\u0006\u0010A\u001a\u00020<2\u0006\u0010B\u001a\u00020<2\u0006\u00107\u001a\u0002082\u0006\u00106\u001a\u00020<2\u0006\u0010C\u001a\u00020DH\u0002ø\u0001\u0000¢\u0006\u0004\bE\u0010F\u001aN\u0010G\u001a\u00020<*\u00020=2\u0006\u0010H\u001a\u00020<2\u0006\u0010I\u001a\u00020<2\u0006\u0010J\u001a\u00020<2\u0006\u0010K\u001a\u00020<2\u0006\u0010L\u001a\u00020<2\u0006\u0010M\u001a\u00020<2\u0006\u0010C\u001a\u00020DH\u0002ø\u0001\u0000¢\u0006\u0004\bN\u0010O\u001a\u0014\u0010P\u001a\u00020Q*\u00020R2\u0006\u0010S\u001a\u00020<H\u0002\u001an\u0010T\u001a\u00020U*\u00020V2\u0006\u0010W\u001a\u00020<2\u0006\u0010X\u001a\u00020<2\b\u0010Y\u001a\u0004\u0018\u00010Z2\b\u0010[\u001a\u0004\u0018\u00010Z2\b\u0010\\\u001a\u0004\u0018\u00010Z2\b\u0010]\u001a\u0004\u0018\u00010Z2\b\u0010^\u001a\u0004\u0018\u00010Z2\u0006\u0010_\u001a\u00020Q2\u0006\u0010`\u001a\u00020<2\u0006\u0010a\u001a\u00020<2\u0006\u0010b\u001a\u00020<H\u0002\u001a\u0014\u0010c\u001a\u00020<*\u00020<2\u0006\u0010d\u001a\u00020<H\u0002\"\u001e\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001e\u0010\u0007\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\b\u0010\u0003\u001a\u0004\b\t\u0010\u0005\"\u001e\u0010\n\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\u0005\"\u001e\u0010\r\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\u0005\"\u001e\u0010\u0010\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0012\u0010\u0005\"\u001e\u0010\u0013\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006e"}, d2 = {"LeadingContentEndPadding", "Landroidx/compose/ui/unit/Dp;", "getLeadingContentEndPadding$annotations", "()V", "getLeadingContentEndPadding", "()F", "F", "ListItemEndPadding", "getListItemEndPadding$annotations", "getListItemEndPadding", "ListItemStartPadding", "getListItemStartPadding$annotations", "getListItemStartPadding", "ListItemThreeLineVerticalPadding", "getListItemThreeLineVerticalPadding$annotations", "getListItemThreeLineVerticalPadding", "ListItemVerticalPadding", "getListItemVerticalPadding$annotations", "getListItemVerticalPadding", "TrailingContentStartPadding", "getTrailingContentStartPadding$annotations", "getTrailingContentStartPadding", "ListItem", "", "headlineContent", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "overlineContent", "supportingContent", "leadingContent", "trailingContent", "colors", "Landroidx/compose/material3/ListItemColors;", "tonalElevation", "shadowElevation", "ListItem-HXNGIdc", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/ListItemColors;FFLandroidx/compose/runtime/Composer;II)V", "ListItemLayout", "leading", "trailing", "headline", "overline", "supporting", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ProvideTextStyleFromToken", "color", "Landroidx/compose/ui/graphics/Color;", "textToken", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "content", "ProvideTextStyleFromToken-3J-VO9M", "(JLandroidx/compose/material3/tokens/TypographyKeyTokens;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "verticalPadding", "listItemType", "Landroidx/compose/material3/ListItemType;", "verticalPadding-yh95HIg", "(I)F", "calculateHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "leadingHeight", "trailingHeight", "headlineHeight", "overlineHeight", "supportingHeight", "constraints", "Landroidx/compose/ui/unit/Constraints;", "calculateHeight-N4Jib3Y", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;IIIIIIIJ)I", "calculateWidth", "leadingWidth", "trailingWidth", "headlineWidth", "overlineWidth", "supportingWidth", "horizontalPadding", "calculateWidth-yeHjK3Y", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;IIIIIIJ)I", "isSupportingMultilineHeuristic", "", "Landroidx/compose/ui/unit/Density;", "estimatedSupportingHeight", "place", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "width", "height", "leadingPlaceable", "Landroidx/compose/ui/layout/Placeable;", "trailingPlaceable", "headlinePlaceable", "overlinePlaceable", "supportingPlaceable", "isThreeLine", "startPadding", "endPadding", "topPadding", "subtractConstraintSafely", "n", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ListItemKt {
    private static final float LeadingContentEndPadding = 0.0f;
    private static final float ListItemEndPadding = 0.0f;
    private static final float ListItemStartPadding = 0.0f;
    private static final float ListItemThreeLineVerticalPadding = 0.0f;
    private static final float ListItemVerticalPadding = 0.0f;
    private static final float TrailingContentStartPadding = 0.0f;

    static {
            r0 = 8
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ListItemKt.ListItemVerticalPadding = r0
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ListItemKt.ListItemThreeLineVerticalPadding = r0
            r0 = 16
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ListItemKt.ListItemStartPadding = r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ListItemKt.ListItemEndPadding = r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ListItemKt.LeadingContentEndPadding = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ListItemKt.TrailingContentStartPadding = r0
            return
    }

    /* renamed from: ListItem-HXNGIdc  reason: not valid java name */
    public static final void m1875ListItemHXNGIdc(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, androidx.compose.ui.Modifier r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r41, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r42, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r43, androidx.compose.material3.ListItemColors r44, float r45, float r46, androidx.compose.runtime.Composer r47, int r48, int r49) {
            r1 = r38
            r10 = r48
            r11 = r49
            r0 = -1647707763(0xffffffff9dc9f98d, float:-5.3462286E-21)
            r2 = r47
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(ListItem)P(1,3,4,6,2,8!1,7:c#ui.unit.Dp,5:c#ui.unit.Dp)100@4555L8,104@4735L176,157@6562L5,162@6761L288,155@6438L611:ListItem.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r11 & 1
            if (r3 == 0) goto L1b
            r3 = r10 | 6
            goto L2b
        L1b:
            r3 = r10 & 6
            if (r3 != 0) goto L2a
            boolean r3 = r2.changedInstance(r1)
            if (r3 == 0) goto L27
            r3 = 4
            goto L28
        L27:
            r3 = 2
        L28:
            r3 = r3 | r10
            goto L2b
        L2a:
            r3 = r10
        L2b:
            r4 = r11 & 2
            if (r4 == 0) goto L32
            r3 = r3 | 48
            goto L45
        L32:
            r5 = r10 & 48
            if (r5 != 0) goto L45
            r5 = r39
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
            r5 = r39
        L47:
            r6 = r11 & 4
            if (r6 == 0) goto L4e
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L61
        L4e:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L61
            r7 = r40
            boolean r8 = r2.changedInstance(r7)
            if (r8 == 0) goto L5d
            r8 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r8 = 128(0x80, float:1.8E-43)
        L5f:
            r3 = r3 | r8
            goto L63
        L61:
            r7 = r40
        L63:
            r8 = r11 & 8
            if (r8 == 0) goto L6a
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7d
        L6a:
            r9 = r10 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7d
            r9 = r41
            boolean r12 = r2.changedInstance(r9)
            if (r12 == 0) goto L79
            r12 = 2048(0x800, float:2.87E-42)
            goto L7b
        L79:
            r12 = 1024(0x400, float:1.435E-42)
        L7b:
            r3 = r3 | r12
            goto L7f
        L7d:
            r9 = r41
        L7f:
            r12 = r11 & 16
            if (r12 == 0) goto L86
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L99
        L86:
            r13 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L99
            r13 = r42
            boolean r14 = r2.changedInstance(r13)
            if (r14 == 0) goto L95
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L95:
            r14 = 8192(0x2000, float:1.148E-41)
        L97:
            r3 = r3 | r14
            goto L9b
        L99:
            r13 = r42
        L9b:
            r14 = r11 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto La3
            r3 = r3 | r15
            goto Lb6
        La3:
            r15 = r15 & r10
            if (r15 != 0) goto Lb6
            r15 = r43
            boolean r16 = r2.changedInstance(r15)
            if (r16 == 0) goto Lb1
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb3
        Lb1:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb3:
            r3 = r3 | r16
            goto Lb8
        Lb6:
            r15 = r43
        Lb8:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r10 & r16
            if (r16 != 0) goto Ld2
            r16 = r11 & 64
            r0 = r44
            if (r16 != 0) goto Lcd
            boolean r16 = r2.changed(r0)
            if (r16 == 0) goto Lcd
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcf
        Lcd:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcf:
            r3 = r3 | r16
            goto Ld4
        Ld2:
            r0 = r44
        Ld4:
            r15 = r11 & 128(0x80, float:1.8E-43)
            r34 = 12582912(0xc00000, float:1.7632415E-38)
            if (r15 == 0) goto Ldd
            r3 = r3 | r34
            goto Lf3
        Ldd:
            r16 = r10 & r34
            if (r16 != 0) goto Lf3
            r16 = r15
            r15 = r45
            boolean r17 = r2.changed(r15)
            if (r17 == 0) goto Lee
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf0
        Lee:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf0:
            r3 = r3 | r17
            goto Lf7
        Lf3:
            r16 = r15
            r15 = r45
        Lf7:
            r15 = r11 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r15 == 0) goto L100
            r3 = r3 | r17
            goto L116
        L100:
            r17 = r10 & r17
            if (r17 != 0) goto L116
            r17 = r15
            r15 = r46
            boolean r18 = r2.changed(r15)
            if (r18 == 0) goto L111
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L113
        L111:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L113:
            r3 = r3 | r18
            goto L11a
        L116:
            r17 = r15
            r15 = r46
        L11a:
            r18 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r3 & r18
            r5 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r5) goto L13a
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto L12b
            goto L13a
        L12b:
            r2.skipToGroupEnd()
            r3 = r39
            r6 = r43
            r8 = r44
            r4 = r9
            r5 = r13
            r9 = r45
            goto L2f5
        L13a:
            r2.startDefaults()
            r0 = r10 & 1
            r5 = -3670017(0xffffffffffc7ffff, float:NaN)
            r35 = 0
            if (r0 == 0) goto L162
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto L14d
            goto L162
        L14d:
            r2.skipToGroupEnd()
            r0 = r11 & 64
            if (r0 == 0) goto L155
            r3 = r3 & r5
        L155:
            r0 = r39
            r6 = r43
            r5 = r45
            r12 = r3
            r4 = r13
            r8 = r15
            r3 = r44
            goto L1cb
        L162:
            if (r4 == 0) goto L169
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L16b
        L169:
            r0 = r39
        L16b:
            if (r6 == 0) goto L16f
            r7 = r35
        L16f:
            if (r8 == 0) goto L173
            r9 = r35
        L173:
            if (r12 == 0) goto L178
            r4 = r35
            goto L179
        L178:
            r4 = r13
        L179:
            if (r14 == 0) goto L17e
            r6 = r35
            goto L180
        L17e:
            r6 = r43
        L180:
            r8 = r11 & 64
            if (r8 == 0) goto L1aa
            androidx.compose.material3.ListItemDefaults r12 = androidx.compose.material3.ListItemDefaults.INSTANCE
            r32 = 805306368(0x30000000, float:4.656613E-10)
            r33 = 511(0x1ff, float:7.16E-43)
            r13 = 0
            r18 = 0
            r8 = r16
            r36 = r17
            r15 = r18
            r17 = 0
            r19 = 0
            r21 = 0
            r23 = 0
            r25 = 0
            r27 = 0
            r29 = 0
            r31 = r2
            androidx.compose.material3.ListItemColors r12 = r12.m1873colorsJ08w3E(r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r32, r33)
            r3 = r3 & r5
            goto L1b0
        L1aa:
            r8 = r16
            r36 = r17
            r12 = r44
        L1b0:
            if (r8 == 0) goto L1b9
            androidx.compose.material3.ListItemDefaults r5 = androidx.compose.material3.ListItemDefaults.INSTANCE
            float r5 = r5.m1874getElevationD9Ej5fM()
            goto L1bb
        L1b9:
            r5 = r45
        L1bb:
            if (r36 == 0) goto L1c4
            androidx.compose.material3.ListItemDefaults r8 = androidx.compose.material3.ListItemDefaults.INSTANCE
            float r8 = r8.m1874getElevationD9Ej5fM()
            goto L1c6
        L1c4:
            r8 = r46
        L1c6:
            r37 = r12
            r12 = r3
            r3 = r37
        L1cb:
            r2.endDefaults()
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L1dd
            r13 = -1
            java.lang.String r14 = "androidx.compose.material3.ListItem (ListItem.kt:103)"
            r15 = -1647707763(0xffffffff9dc9f98d, float:-5.3462286E-21)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r12, r13, r14)
        L1dd:
            androidx.compose.material3.ListItemKt$ListItem$decoratedHeadlineContent$1 r13 = new androidx.compose.material3.ListItemKt$ListItem$decoratedHeadlineContent$1
            r13.<init>(r3, r1)
            r14 = -403249643(0xffffffffe7f6e615, float:-2.3318928E24)
            r15 = 1
            r1 = 54
            androidx.compose.runtime.internal.ComposableLambda r13 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r15, r13, r2, r1)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r14 = 1640970492(0x61cf38fc, float:4.7782277E20)
            r2.startReplaceGroup(r14)
            java.lang.String r14 = "*113@5021L204"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r14)
            if (r9 != 0) goto L200
            r45 = r9
            r9 = r35
            goto L210
        L200:
            androidx.compose.material3.ListItemKt$ListItem$decoratedSupportingContent$1$1 r14 = new androidx.compose.material3.ListItemKt$ListItem$decoratedSupportingContent$1$1
            r14.<init>(r3, r9)
            r45 = r9
            r9 = -1020860251(0xffffffffc326e8a5, float:-166.90877)
            androidx.compose.runtime.internal.ComposableLambda r9 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r9, r15, r14, r2, r1)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
        L210:
            r2.endReplaceGroup()
            r14 = 1640980724(0x61cf60f4, float:4.7818278E20)
            r2.startReplaceGroup(r14)
            java.lang.String r14 = "*123@5341L196"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r14)
            if (r7 != 0) goto L225
            r46 = r7
            r7 = r35
            goto L235
        L225:
            androidx.compose.material3.ListItemKt$ListItem$decoratedOverlineContent$1$1 r14 = new androidx.compose.material3.ListItemKt$ListItem$decoratedOverlineContent$1$1
            r14.<init>(r3, r7)
            r46 = r7
            r7 = -764441232(0xffffffffd26f8d70, float:-2.5721753E11)
            androidx.compose.runtime.internal.ComposableLambda r7 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r15, r14, r2, r1)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
        L235:
            r2.endReplaceGroup()
            r14 = 1640990750(0x61cf881e, float:4.7853554E20)
            r2.startReplaceGroup(r14)
            java.lang.String r14 = "*133@5651L302"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r14)
            if (r4 != 0) goto L24a
            r47 = r4
            r4 = r35
            goto L25a
        L24a:
            androidx.compose.material3.ListItemKt$ListItem$decoratedLeadingContent$1$1 r14 = new androidx.compose.material3.ListItemKt$ListItem$decoratedLeadingContent$1$1
            r14.<init>(r3, r4)
            r47 = r4
            r4 = 1400509200(0x537a1310, float:1.07406164E12)
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r15, r14, r2, r1)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
        L25a:
            r2.endReplaceGroup()
            r14 = 1641004177(0x61cfbc91, float:4.7900796E20)
            r2.startReplaceGroup(r14)
            java.lang.String r14 = "*144@6069L353"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r14)
            if (r6 != 0) goto L26d
            r25 = r6
            goto L27f
        L26d:
            androidx.compose.material3.ListItemKt$ListItem$decoratedTrailingContent$1$1 r14 = new androidx.compose.material3.ListItemKt$ListItem$decoratedTrailingContent$1$1
            r14.<init>(r3, r6)
            r25 = r6
            r6 = 1512306332(0x5a23f69c, float:1.1537893E16)
            androidx.compose.runtime.internal.ComposableLambda r6 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r15, r14, r2, r1)
            r35 = r6
            kotlin.jvm.functions.Function2 r35 = (kotlin.jvm.functions.Function2) r35
        L27f:
            r2.endReplaceGroup()
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            androidx.compose.material3.ListItemKt$ListItem$1 r14 = androidx.compose.material3.ListItemKt$ListItem$1.INSTANCE
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            androidx.compose.ui.Modifier r6 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r6, r15, r14)
            androidx.compose.ui.Modifier r6 = r6.then(r0)
            androidx.compose.material3.ListItemDefaults r14 = androidx.compose.material3.ListItemDefaults.INSTANCE
            r1 = 6
            androidx.compose.ui.graphics.Shape r1 = r14.getShape(r2, r1)
            long r17 = r3.m1858containerColor0d7_KjU$material3_release()
            long r19 = r3.m1868headlineColorvNxB06k$material3_release(r15)
            androidx.compose.material3.ListItemKt$ListItem$2 r14 = new androidx.compose.material3.ListItemKt$ListItem$2
            r39 = r14
            r40 = r4
            r41 = r35
            r42 = r13
            r43 = r7
            r44 = r9
            r39.<init>(r40, r41, r42, r43, r44)
            r4 = 1502590376(0x598fb5a8, float:5.056332E15)
            r7 = 54
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r15, r14, r2, r7)
            r21 = r4
            kotlin.jvm.functions.Function2 r21 = (kotlin.jvm.functions.Function2) r21
            int r4 = r12 >> 9
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r4
            r7 = r7 | r34
            r9 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r9
            r23 = r7 | r4
            r24 = 64
            r4 = 0
            r12 = r6
            r13 = r1
            r14 = r17
            r16 = r19
            r18 = r5
            r19 = r8
            r20 = r4
            r22 = r2
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r12, r13, r14, r16, r18, r19, r20, r21, r22, r23, r24)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2e9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2e9:
            r4 = r45
            r7 = r46
            r9 = r5
            r15 = r8
            r6 = r25
            r5 = r47
            r8 = r3
            r3 = r0
        L2f5:
            androidx.compose.runtime.ScopeUpdateScope r12 = r2.endRestartGroup()
            if (r12 == 0) goto L311
            androidx.compose.material3.ListItemKt$ListItem$3 r13 = new androidx.compose.material3.ListItemKt$ListItem$3
            r0 = r13
            r1 = r38
            r2 = r3
            r3 = r7
            r7 = r8
            r8 = r9
            r9 = r15
            r10 = r48
            r11 = r49
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L311:
            return
    }

    private static final void ListItemLayout(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r9, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r11, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r12, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r13, androidx.compose.runtime.Composer r14, int r15) {
            r0 = 2052297037(0x7a53914d, float:2.7463042E35)
            androidx.compose.runtime.Composer r14 = r14.startRestartGroup(r0)
            java.lang.String r1 = "C(ListItemLayout)P(1,4)181@7324L36,182@7365L261:ListItem.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r1)
            r1 = r15 & 6
            r2 = 4
            r3 = 2
            if (r1 != 0) goto L1d
            boolean r1 = r14.changedInstance(r9)
            if (r1 == 0) goto L1a
            r1 = r2
            goto L1b
        L1a:
            r1 = r3
        L1b:
            r1 = r1 | r15
            goto L1e
        L1d:
            r1 = r15
        L1e:
            r4 = r15 & 48
            if (r4 != 0) goto L2e
            boolean r4 = r14.changedInstance(r10)
            if (r4 == 0) goto L2b
            r4 = 32
            goto L2d
        L2b:
            r4 = 16
        L2d:
            r1 = r1 | r4
        L2e:
            r4 = r15 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L3e
            boolean r4 = r14.changedInstance(r11)
            if (r4 == 0) goto L3b
            r4 = 256(0x100, float:3.59E-43)
            goto L3d
        L3b:
            r4 = 128(0x80, float:1.8E-43)
        L3d:
            r1 = r1 | r4
        L3e:
            r4 = r15 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L4e
            boolean r4 = r14.changedInstance(r12)
            if (r4 == 0) goto L4b
            r4 = 2048(0x800, float:2.87E-42)
            goto L4d
        L4b:
            r4 = 1024(0x400, float:1.435E-42)
        L4d:
            r1 = r1 | r4
        L4e:
            r4 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L5e
            boolean r4 = r14.changedInstance(r13)
            if (r4 == 0) goto L5b
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L5d
        L5b:
            r4 = 8192(0x2000, float:1.148E-41)
        L5d:
            r1 = r1 | r4
        L5e:
            r4 = r1 & 9363(0x2493, float:1.312E-41)
            r5 = 9362(0x2492, float:1.3119E-41)
            if (r4 != r5) goto L70
            boolean r4 = r14.getSkipping()
            if (r4 != 0) goto L6b
            goto L70
        L6b:
            r14.skipToGroupEnd()
            goto L1ab
        L70:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L7c
            r4 = -1
            java.lang.String r5 = "androidx.compose.material3.ListItemLayout (ListItem.kt:180)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r4, r5)
        L7c:
            r0 = -748109790(0xffffffffd368c022, float:-9.9965587E11)
            java.lang.String r1 = "CC(remember):ListItem.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r0, r1)
            java.lang.Object r0 = r14.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L98
            androidx.compose.material3.ListItemMeasurePolicy r0 = new androidx.compose.material3.ListItemMeasurePolicy
            r0.<init>()
            r14.updateRememberedValue(r0)
        L98:
            androidx.compose.material3.ListItemMeasurePolicy r0 = (androidx.compose.material3.ListItemMeasurePolicy) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r1 = 5
            kotlin.jvm.functions.Function2[] r1 = new kotlin.jvm.functions.Function2[r1]
            r4 = 0
            r1[r4] = r11
            if (r12 != 0) goto Lac
            androidx.compose.material3.ComposableSingletons$ListItemKt r5 = androidx.compose.material3.ComposableSingletons$ListItemKt.INSTANCE
            kotlin.jvm.functions.Function2 r5 = r5.m1645getLambda1$material3_release()
            goto Lad
        Lac:
            r5 = r12
        Lad:
            r6 = 1
            r1[r6] = r5
            if (r13 != 0) goto Lb9
            androidx.compose.material3.ComposableSingletons$ListItemKt r5 = androidx.compose.material3.ComposableSingletons$ListItemKt.INSTANCE
            kotlin.jvm.functions.Function2 r5 = r5.m1646getLambda2$material3_release()
            goto Lba
        Lb9:
            r5 = r13
        Lba:
            r1[r3] = r5
            if (r9 != 0) goto Lc5
            androidx.compose.material3.ComposableSingletons$ListItemKt r3 = androidx.compose.material3.ComposableSingletons$ListItemKt.INSTANCE
            kotlin.jvm.functions.Function2 r3 = r3.m1647getLambda3$material3_release()
            goto Lc6
        Lc5:
            r3 = r9
        Lc6:
            r5 = 3
            r1[r5] = r3
            if (r10 != 0) goto Ld2
            androidx.compose.material3.ComposableSingletons$ListItemKt r3 = androidx.compose.material3.ComposableSingletons$ListItemKt.INSTANCE
            kotlin.jvm.functions.Function2 r3 = r3.m1648getLambda4$material3_release()
            goto Ld3
        Ld2:
            r3 = r10
        Ld3:
            r1[r2] = r3
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            r2 = 1399185516(0x5365e06c, float:9.873127E11)
            java.lang.String r3 = "CC(Layout)P(!1,2)173@6976L62,170@6862L182:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r2, r3)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            kotlin.jvm.functions.Function2 r1 = androidx.compose.ui.layout.LayoutKt.combineAsVirtualLayouts(r1)
            r3 = -290761997(0xffffffffeeab52f3, float:-2.6511108E28)
            java.lang.String r5 = "CC(remember):Layout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r5)
            java.lang.Object r3 = r14.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r3 != r5) goto L106
            androidx.compose.ui.layout.MultiContentMeasurePolicy r0 = (androidx.compose.ui.layout.MultiContentMeasurePolicy) r0
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.ui.layout.MultiContentMeasurePolicyKt.createMeasurePolicy(r0)
            r14.updateRememberedValue(r3)
        L106:
            androidx.compose.ui.layout.MeasurePolicy r3 = (androidx.compose.ui.layout.MeasurePolicy) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r0 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r5 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r0, r5)
            int r0 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r4)
            androidx.compose.runtime.CompositionLocalMap r5 = r14.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r6.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r8 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r7, r8)
            androidx.compose.runtime.Applier r7 = r14.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto L138
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L138:
            r14.startReusableNode()
            boolean r7 = r14.getInserting()
            if (r7 == 0) goto L145
            r14.createNode(r6)
            goto L148
        L145:
            r14.useNode()
        L148:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r3, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r5, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r5 = r6.getInserting()
            if (r5 != 0) goto L178
            java.lang.Object r5 = r6.rememberedValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)
            if (r5 != 0) goto L186
        L178:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r6.updateRememberedValue(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.apply(r0, r3)
        L186:
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r2, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.invoke(r14, r0)
            r14.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1ab
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ab:
            androidx.compose.runtime.ScopeUpdateScope r14 = r14.endRestartGroup()
            if (r14 == 0) goto L1c2
            androidx.compose.material3.ListItemKt$ListItemLayout$1 r7 = new androidx.compose.material3.ListItemKt$ListItemLayout$1
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r14.updateScope(r7)
        L1c2:
            return
    }

    /* renamed from: ProvideTextStyleFromToken-3J-VO9M  reason: not valid java name */
    private static final void m1876ProvideTextStyleFromToken3JVO9M(long r7, androidx.compose.material3.tokens.TypographyKeyTokens r9, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.Composer r11, int r12) {
            r0 = 1133967795(0x4396f9b3, float:301.95078)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(ProvideTextStyleFromToken)P(0:c#ui.graphics.Color,2)659@26906L5,657@26816L128:ListItem.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r12 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r11.changed(r7)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r12
            goto L1c
        L1b:
            r1 = r12
        L1c:
            r2 = r12 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r11.changed(r9)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r12 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r2 = r11.changedInstance(r10)
            if (r2 == 0) goto L39
            r2 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r2 = 128(0x80, float:1.8E-43)
        L3b:
            r1 = r1 | r2
        L3c:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L4d
            boolean r2 = r11.getSkipping()
            if (r2 != 0) goto L49
            goto L4d
        L49:
            r11.skipToGroupEnd()
            goto L72
        L4d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L59
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.ProvideTextStyleFromToken (ListItem.kt:657)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L59:
            int r0 = r1 >> 3
            r0 = r0 & 14
            androidx.compose.ui.text.TextStyle r3 = androidx.compose.material3.TypographyKt.getValue(r9, r11, r0)
            r6 = r1 & 910(0x38e, float:1.275E-42)
            r1 = r7
            r4 = r10
            r5 = r11
            androidx.compose.material3.internal.ProvideContentColorTextStyleKt.m2583ProvideContentColorTextStyle3JVO9M(r1, r3, r4, r5, r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L72
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L72:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto L87
            androidx.compose.material3.ListItemKt$ProvideTextStyleFromToken$1 r6 = new androidx.compose.material3.ListItemKt$ProvideTextStyleFromToken$1
            r0 = r6
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r12
            r0.<init>(r1, r3, r4, r5)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r11.updateScope(r6)
        L87:
            return
    }

    public static final /* synthetic */ void access$ListItemLayout(kotlin.jvm.functions.Function2 r0, kotlin.jvm.functions.Function2 r1, kotlin.jvm.functions.Function2 r2, kotlin.jvm.functions.Function2 r3, kotlin.jvm.functions.Function2 r4, androidx.compose.runtime.Composer r5, int r6) {
            ListItemLayout(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    /* renamed from: access$ProvideTextStyleFromToken-3J-VO9M  reason: not valid java name */
    public static final /* synthetic */ void m1877access$ProvideTextStyleFromToken3JVO9M(long r0, androidx.compose.material3.tokens.TypographyKeyTokens r2, kotlin.jvm.functions.Function2 r3, androidx.compose.runtime.Composer r4, int r5) {
            m1876ProvideTextStyleFromToken3JVO9M(r0, r2, r3, r4, r5)
            return
    }

    /* renamed from: access$calculateHeight-N4Jib3Y  reason: not valid java name */
    public static final /* synthetic */ int m1878access$calculateHeightN4Jib3Y(androidx.compose.ui.layout.IntrinsicMeasureScope r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, long r8) {
            int r0 = m1881calculateHeightN4Jib3Y(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    /* renamed from: access$calculateWidth-yeHjK3Y  reason: not valid java name */
    public static final /* synthetic */ int m1879access$calculateWidthyeHjK3Y(androidx.compose.ui.layout.IntrinsicMeasureScope r0, int r1, int r2, int r3, int r4, int r5, int r6, long r7) {
            int r0 = m1882calculateWidthyeHjK3Y(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static final /* synthetic */ boolean access$isSupportingMultilineHeuristic(androidx.compose.ui.unit.Density r0, int r1) {
            boolean r0 = isSupportingMultilineHeuristic(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.layout.MeasureResult access$place(androidx.compose.ui.layout.MeasureScope r0, int r1, int r2, androidx.compose.ui.layout.Placeable r3, androidx.compose.ui.layout.Placeable r4, androidx.compose.ui.layout.Placeable r5, androidx.compose.ui.layout.Placeable r6, androidx.compose.ui.layout.Placeable r7, boolean r8, int r9, int r10, int r11) {
            androidx.compose.ui.layout.MeasureResult r0 = place(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    public static final /* synthetic */ int access$subtractConstraintSafely(int r0, int r1) {
            int r0 = subtractConstraintSafely(r0, r1)
            return r0
    }

    /* renamed from: access$verticalPadding-yh95HIg  reason: not valid java name */
    public static final /* synthetic */ float m1880access$verticalPaddingyh95HIg(int r0) {
            float r0 = m1883verticalPaddingyh95HIg(r0)
            return r0
    }

    /* renamed from: calculateHeight-N4Jib3Y  reason: not valid java name */
    private static final int m1881calculateHeightN4Jib3Y(androidx.compose.ui.layout.IntrinsicMeasureScope r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, long r9) {
            androidx.compose.material3.ListItemType$Companion r0 = androidx.compose.material3.ListItemType.Companion
            int r0 = r0.m1893getOneLineAlXitO8()
            boolean r0 = androidx.compose.material3.ListItemType.m1888equalsimpl0(r7, r0)
            if (r0 == 0) goto L13
            androidx.compose.material3.tokens.ListTokens r7 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            float r7 = r7.m2991getListItemOneLineContainerHeightD9Ej5fM()
            goto L2c
        L13:
            androidx.compose.material3.ListItemType$Companion r0 = androidx.compose.material3.ListItemType.Companion
            int r0 = r0.m1895getTwoLineAlXitO8()
            boolean r7 = androidx.compose.material3.ListItemType.m1888equalsimpl0(r7, r0)
            if (r7 == 0) goto L26
            androidx.compose.material3.tokens.ListTokens r7 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            float r7 = r7.m2996getListItemTwoLineContainerHeightD9Ej5fM()
            goto L2c
        L26:
            androidx.compose.material3.tokens.ListTokens r7 = androidx.compose.material3.tokens.ListTokens.INSTANCE
            float r7 = r7.m2993getListItemThreeLineContainerHeightD9Ej5fM()
        L2c:
            int r0 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r9)
            int r1 = r1.mo367roundToPx0680j_4(r7)
            int r1 = java.lang.Math.max(r0, r1)
            int r4 = r4 + r5
            int r4 = r4 + r6
            int r3 = java.lang.Math.max(r4, r3)
            int r2 = java.lang.Math.max(r2, r3)
            int r8 = r8 + r2
            int r1 = java.lang.Math.max(r1, r8)
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r9)
            int r1 = kotlin.ranges.RangesKt.coerceAtMost(r1, r2)
            return r1
    }

    /* renamed from: calculateWidth-yeHjK3Y  reason: not valid java name */
    private static final int m1882calculateWidthyeHjK3Y(androidx.compose.ui.layout.IntrinsicMeasureScope r0, int r1, int r2, int r3, int r4, int r5, int r6, long r7) {
            boolean r0 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r7)
            if (r0 == 0) goto Lb
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r7)
            return r0
        Lb:
            int r0 = java.lang.Math.max(r4, r5)
            int r0 = java.lang.Math.max(r3, r0)
            int r6 = r6 + r1
            int r6 = r6 + r0
            int r6 = r6 + r2
            return r6
    }

    public static final float getLeadingContentEndPadding() {
            float r0 = androidx.compose.material3.ListItemKt.LeadingContentEndPadding
            return r0
    }

    public static /* synthetic */ void getLeadingContentEndPadding$annotations() {
            return
    }

    public static final float getListItemEndPadding() {
            float r0 = androidx.compose.material3.ListItemKt.ListItemEndPadding
            return r0
    }

    public static /* synthetic */ void getListItemEndPadding$annotations() {
            return
    }

    public static final float getListItemStartPadding() {
            float r0 = androidx.compose.material3.ListItemKt.ListItemStartPadding
            return r0
    }

    public static /* synthetic */ void getListItemStartPadding$annotations() {
            return
    }

    public static final float getListItemThreeLineVerticalPadding() {
            float r0 = androidx.compose.material3.ListItemKt.ListItemThreeLineVerticalPadding
            return r0
    }

    public static /* synthetic */ void getListItemThreeLineVerticalPadding$annotations() {
            return
    }

    public static final float getListItemVerticalPadding() {
            float r0 = androidx.compose.material3.ListItemKt.ListItemVerticalPadding
            return r0
    }

    public static /* synthetic */ void getListItemVerticalPadding$annotations() {
            return
    }

    public static final float getTrailingContentStartPadding() {
            float r0 = androidx.compose.material3.ListItemKt.TrailingContentStartPadding
            return r0
    }

    public static /* synthetic */ void getTrailingContentStartPadding$annotations() {
            return
    }

    private static final boolean isSupportingMultilineHeuristic(androidx.compose.ui.unit.Density r2, int r3) {
            r0 = 30
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            int r2 = r2.mo366roundToPxR2X_6o(r0)
            if (r3 <= r2) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
    }

    private static final androidx.compose.ui.layout.MeasureResult place(androidx.compose.ui.layout.MeasureScope r13, int r14, int r15, androidx.compose.ui.layout.Placeable r16, androidx.compose.ui.layout.Placeable r17, androidx.compose.ui.layout.Placeable r18, androidx.compose.ui.layout.Placeable r19, androidx.compose.ui.layout.Placeable r20, boolean r21, int r22, int r23, int r24) {
            androidx.compose.material3.ListItemKt$place$1 r12 = new androidx.compose.material3.ListItemKt$place$1
            r0 = r12
            r1 = r16
            r2 = r17
            r3 = r22
            r4 = r21
            r5 = r24
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r15
            r10 = r14
            r11 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = r12
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1 = 4
            r2 = 0
            r3 = 0
            r16 = r13
            r17 = r14
            r18 = r15
            r19 = r3
            r20 = r0
            r21 = r1
            r22 = r2
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r16, r17, r18, r19, r20, r21, r22)
            return r0
    }

    private static final int subtractConstraintSafely(int r1, int r2) {
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r0) goto L6
            return r1
        L6:
            int r1 = r1 - r2
            return r1
    }

    /* renamed from: verticalPadding-yh95HIg  reason: not valid java name */
    private static final float m1883verticalPaddingyh95HIg(int r1) {
            androidx.compose.material3.ListItemType$Companion r0 = androidx.compose.material3.ListItemType.Companion
            int r0 = r0.m1894getThreeLineAlXitO8()
            boolean r1 = androidx.compose.material3.ListItemType.m1888equalsimpl0(r1, r0)
            if (r1 == 0) goto Lf
            float r1 = androidx.compose.material3.ListItemKt.ListItemThreeLineVerticalPadding
            goto L11
        Lf:
            float r1 = androidx.compose.material3.ListItemKt.ListItemVerticalPadding
        L11:
            return r1
    }
}
