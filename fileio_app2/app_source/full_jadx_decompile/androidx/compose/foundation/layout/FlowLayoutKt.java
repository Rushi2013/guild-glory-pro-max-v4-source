package androidx.compose.foundation.layout;
/* compiled from: FlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000Ô\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001ag\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0002\u0010\u0018\u001ag\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u001b2\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0002\u0010\u001d\u001a%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010!\u001a5\u0010\"\u001a\u00020#2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\u0010&\u001a\u0095\u0001\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2#\u0010,\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172#\u0010.\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172\u0006\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0002¢\u0006\u0002\u00102\u001a[\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\u0006\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0002¢\u0006\u0002\u00106\u001aS\u00107\u001a\u00020\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2#\u0010,\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172\u0006\u00108\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000fH\u0002\u001a\u0090\u0001\u00109\u001a\u00020\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2#\u0010,\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172#\u0010.\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172\u0006\u00108\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0002\u001a%\u0010:\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010;\u001a5\u0010<\u001a\u00020#2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\u0010=\u001a\\\u0010>\u001a\u00020?*\u00020@2\u0006\u0010A\u001a\u00020B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020J2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0000ø\u0001\u0000¢\u0006\u0004\bK\u0010L\u001a\u001c\u0010M\u001a\u00020\u000f*\u00020+2\u0006\u0010N\u001a\u00020O2\u0006\u0010,\u001a\u00020\u000fH\u0000\u001a\u001c\u0010P\u001a\u00020\u000f*\u00020+2\u0006\u0010N\u001a\u00020O2\u0006\u0010.\u001a\u00020\u000fH\u0000\u001a<\u0010Q\u001a\u00020(*\u00020E2\u0006\u0010A\u001a\u00020B2\u0006\u0010I\u001a\u00020R2\u0014\u0010S\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010T\u0012\u0004\u0012\u00020\u00070\u0014H\u0000ø\u0001\u0000¢\u0006\u0004\bU\u0010V\u001aT\u0010W\u001a\u00020?*\u00020@2\u0006\u0010I\u001a\u00020J2\u0006\u0010X\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f2\u0006\u00105\u001a\u0002042\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020?0[2\u0006\u0010\\\u001a\u00020B2\u0006\u0010]\u001a\u000204H\u0000ø\u0001\u0000¢\u0006\u0004\b^\u0010_\u001a\u001e\u0010`\u001a\u0004\u0018\u00010E*\b\u0012\u0004\u0012\u00020E0D2\b\u0010a\u001a\u0004\u0018\u00010bH\u0002\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006c"}, d2 = {"CROSS_AXIS_ALIGNMENT_START", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "getCROSS_AXIS_ALIGNMENT_START", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "CROSS_AXIS_ALIGNMENT_TOP", "getCROSS_AXIS_ALIGNMENT_TOP", "FlowColumn", "", "modifier", "Landroidx/compose/ui/Modifier;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "maxItemsInEachColumn", "", "maxLines", "overflow", "Landroidx/compose/foundation/layout/FlowColumnOverflow;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/FlowColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/FlowColumnOverflow;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "FlowRow", "maxItemsInEachRow", "Landroidx/compose/foundation/layout/FlowRowOverflow;", "Landroidx/compose/foundation/layout/FlowRowScope;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/FlowRowOverflow;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "columnMeasurementHelper", "Landroidx/compose/ui/layout/MeasurePolicy;", "maxItemsInMainAxis", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "columnMeasurementMultiContentHelper", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "overflowState", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "intrinsicCrossAxisSize", "Landroidx/collection/IntIntPair;", "children", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "mainAxisSize", "Lkotlin/Function3;", "crossAxisSize", "mainAxisAvailable", "mainAxisSpacing", "crossAxisSpacing", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)J", "mainAxisSizes", "", "crossAxisSizes", "(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)J", "maxIntrinsicMainAxisSize", "crossAxisAvailable", "minIntrinsicMainAxisSize", "rowMeasurementHelper", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "rowMeasurementMultiContentHelper", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "breakDownItems", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurePolicy", "Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "measurablesIterator", "", "Landroidx/compose/ui/layout/Measurable;", "mainAxisSpacingDp", "Landroidx/compose/ui/unit/Dp;", "crossAxisSpacingDp", "constraints", "Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "breakDownItems-di9J0FM", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)Landroidx/compose/ui/layout/MeasureResult;", "crossAxisMin", "isHorizontal", "", "mainAxisMin", "measureAndCache", "Landroidx/compose/ui/unit/Constraints;", "storePlaceable", "Landroidx/compose/ui/layout/Placeable;", "measureAndCache-rqJ1uqs", "(Landroidx/compose/ui/layout/Measurable;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;JLkotlin/jvm/functions/Function1;)J", "placeHelper", "mainAxisTotalSize", "crossAxisTotalSize", "items", "Landroidx/compose/runtime/collection/MutableVector;", "measureHelper", "outPosition", "placeHelper-BmaY500", "(Landroidx/compose/ui/layout/MeasureScope;JII[ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;[I)Landroidx/compose/ui/layout/MeasureResult;", "safeNext", "info", "Landroidx/compose/foundation/layout/FlowLineInfo;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FlowLayoutKt {
    private static final androidx.compose.foundation.layout.CrossAxisAlignment CROSS_AXIS_ALIGNMENT_START = null;
    private static final androidx.compose.foundation.layout.CrossAxisAlignment CROSS_AXIS_ALIGNMENT_TOP = null;

    static {
            androidx.compose.foundation.layout.CrossAxisAlignment$Companion r0 = androidx.compose.foundation.layout.CrossAxisAlignment.Companion
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getTop()
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = r0.vertical$foundation_layout_release(r1)
            androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_TOP = r0
            androidx.compose.foundation.layout.CrossAxisAlignment$Companion r0 = androidx.compose.foundation.layout.CrossAxisAlignment.Companion
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r1 = r1.getStart()
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = r0.horizontal$foundation_layout_release(r1)
            androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_START = r0
            return
    }

    public static final void FlowColumn(androidx.compose.ui.Modifier r18, androidx.compose.foundation.layout.Arrangement.Vertical r19, androidx.compose.foundation.layout.Arrangement.Horizontal r20, int r21, int r22, androidx.compose.foundation.layout.FlowColumnOverflow r23, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.FlowColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r7 = r24
            r8 = r26
            r0 = -1704849416(0xffffffff9a620ff8, float:-4.6748604E-23)
            r1 = r25
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(FlowColumn)P(4,6,1,2,3,5)157@6483L65,160@6573L172,167@6791L264,173@7060L105:FlowLayout.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r27 & 1
            if (r2 == 0) goto L1c
            r3 = r8 | 6
            r4 = r3
            r3 = r18
            goto L30
        L1c:
            r3 = r8 & 6
            if (r3 != 0) goto L2d
            r3 = r18
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r8
            goto L30
        L2d:
            r3 = r18
            r4 = r8
        L30:
            r5 = r27 & 2
            if (r5 == 0) goto L37
            r4 = r4 | 48
            goto L4a
        L37:
            r6 = r8 & 48
            if (r6 != 0) goto L4a
            r6 = r19
            boolean r9 = r1.changed(r6)
            if (r9 == 0) goto L46
            r9 = 32
            goto L48
        L46:
            r9 = 16
        L48:
            r4 = r4 | r9
            goto L4c
        L4a:
            r6 = r19
        L4c:
            r9 = r27 & 4
            if (r9 == 0) goto L53
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r10 = r8 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L66
            r10 = r20
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L62
            r11 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r11 = 128(0x80, float:1.8E-43)
        L64:
            r4 = r4 | r11
            goto L68
        L66:
            r10 = r20
        L68:
            r11 = r27 & 8
            if (r11 == 0) goto L6f
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r12 = r8 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L82
            r12 = r21
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L7e
            r13 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r13 = 1024(0x400, float:1.435E-42)
        L80:
            r4 = r4 | r13
            goto L84
        L82:
            r12 = r21
        L84:
            r13 = r27 & 16
            if (r13 == 0) goto L8b
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r14 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L9e
            r14 = r22
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto L9a
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r15 = 8192(0x2000, float:1.148E-41)
        L9c:
            r4 = r4 | r15
            goto La0
        L9e:
            r14 = r22
        La0:
            r15 = r27 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r15 == 0) goto Lab
            r4 = r4 | r16
            r0 = r23
            goto Lbe
        Lab:
            r16 = r8 & r16
            r0 = r23
            if (r16 != 0) goto Lbe
            boolean r16 = r1.changed(r0)
            if (r16 == 0) goto Lba
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lbc
        Lba:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lbc:
            r4 = r4 | r16
        Lbe:
            r16 = r27 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc7
            r4 = r4 | r17
            goto Ld8
        Lc7:
            r16 = r8 & r17
            if (r16 != 0) goto Ld8
            boolean r16 = r1.changedInstance(r7)
            if (r16 == 0) goto Ld4
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld6
        Ld4:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld6:
            r4 = r4 | r16
        Ld8:
            r16 = 599187(0x92493, float:8.3964E-40)
            r0 = r4 & r16
            r3 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r3) goto Lf5
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le9
            goto Lf5
        Le9:
            r1.skipToGroupEnd()
            r2 = r18
            r9 = r23
            r3 = r10
            r4 = r12
            r5 = r14
            goto L2ac
        Lf5:
            if (r2 == 0) goto Lfc
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto Lfe
        Lfc:
            r0 = r18
        Lfe:
            if (r5 == 0) goto L107
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r2 = r2.getTop()
            r6 = r2
        L107:
            if (r9 == 0) goto L110
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r2 = r2.getStart()
            goto L111
        L110:
            r2 = r10
        L111:
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r11 == 0) goto L118
            r5 = r3
            goto L119
        L118:
            r5 = r12
        L119:
            if (r13 == 0) goto L11c
            goto L11d
        L11c:
            r3 = r14
        L11d:
            if (r15 == 0) goto L127
            androidx.compose.foundation.layout.FlowColumnOverflow$Companion r9 = androidx.compose.foundation.layout.FlowColumnOverflow.Companion
            androidx.compose.foundation.layout.FlowColumnOverflow r9 = r9.getClip()
            r15 = r9
            goto L129
        L127:
            r15 = r23
        L129:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L138
            r9 = -1
            java.lang.String r10 = "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)"
            r11 = -1704849416(0xffffffff9a620ff8, float:-4.6748604E-23)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r4, r9, r10)
        L138:
            r9 = -1515615249(0xffffffffa5a98bef, float:-2.941165E-16)
            java.lang.String r14 = "CC(remember):FlowLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r14)
            r9 = 458752(0x70000, float:6.42848E-40)
            r13 = r4 & r9
            r12 = 0
            r11 = 1
            r9 = 131072(0x20000, float:1.83671E-40)
            if (r13 != r9) goto L14c
            r9 = r11
            goto L14d
        L14c:
            r9 = r12
        L14d:
            java.lang.Object r10 = r1.rememberedValue()
            if (r9 != 0) goto L15b
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L162
        L15b:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r10 = r15.createOverflowState$foundation_layout_release()
            r1.updateRememberedValue(r10)
        L162:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r10 = (androidx.compose.foundation.layout.FlowLayoutOverflowState) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            int r9 = r4 >> 3
            r9 = r9 & 8190(0x1ffe, float:1.1477E-41)
            r16 = r9
            r9 = r6
            r18 = r10
            r10 = r2
            r19 = r2
            r2 = r11
            r11 = r5
            r12 = r3
            r2 = r13
            r13 = r18
            r20 = r3
            r3 = r14
            r14 = r1
            r21 = r5
            r5 = r15
            r15 = r16
            androidx.compose.ui.layout.MultiContentMeasurePolicy r9 = columnMeasurementMultiContentHelper(r9, r10, r11, r12, r13, r14, r15)
            r10 = -1515605194(0xffffffffa5a9b336, float:-2.9438265E-16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r3)
            r3 = 131072(0x20000, float:1.83671E-40)
            if (r2 != r3) goto L192
            r12 = 1
            goto L193
        L192:
            r12 = 0
        L193:
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r4
            r3 = 1048576(0x100000, float:1.469368E-39)
            if (r2 != r3) goto L19c
            r2 = 1
            goto L19d
        L19c:
            r2 = 0
        L19d:
            r2 = r2 | r12
            java.lang.Object r3 = r1.rememberedValue()
            if (r2 != 0) goto L1ac
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L1cc
        L1ac:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = r2
            java.util.List r3 = (java.util.List) r3
            androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1 r2 = new androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$list$1$1
            r2.<init>(r7)
            r4 = 985886665(0x3ac36fc9, float:0.0014910634)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r10, r2)
            r3.add(r2)
            r10 = r18
            r5.addOverflowComposables$foundation_layout_release(r10, r3)
            r1.updateRememberedValue(r3)
        L1cc:
            java.util.List r3 = (java.util.List) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r2 = 1399185516(0x5365e06c, float:9.873127E11)
            java.lang.String r4 = "CC(Layout)P(!1,2)174@7002L62,171@6888L182:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r2, r4)
            kotlin.jvm.functions.Function2 r2 = androidx.compose.ui.layout.LayoutKt.combineAsVirtualLayouts(r3)
            r3 = -290761165(0xffffffffeeab5633, float:-2.6513073E28)
            java.lang.String r4 = "CC(remember):Layout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r4)
            boolean r3 = r1.changed(r9)
            java.lang.Object r4 = r1.rememberedValue()
            if (r3 != 0) goto L1f7
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L1fe
        L1f7:
            androidx.compose.ui.layout.MeasurePolicy r4 = androidx.compose.ui.layout.MultiContentMeasurePolicyKt.createMeasurePolicy(r9)
            r1.updateRememberedValue(r4)
        L1fe:
            androidx.compose.ui.layout.MeasurePolicy r4 = (androidx.compose.ui.layout.MeasurePolicy) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r9 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r9)
            r3 = 0
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r3)
            androidx.compose.runtime.CompositionLocalMap r10 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r14 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r13, r14)
            androidx.compose.runtime.Applier r13 = r1.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L231
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L231:
            r1.startReusableNode()
            boolean r13 = r1.getInserting()
            if (r13 == 0) goto L23e
            r1.createNode(r12)
            goto L241
        L23e:
            r1.useNode()
        L241:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r4, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r10, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetCompositeKeyHash()
            boolean r10 = r12.getInserting()
            if (r10 != 0) goto L271
            java.lang.Object r10 = r12.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r13)
            if (r10 != 0) goto L27f
        L271:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r12.updateRememberedValue(r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r12.apply(r9, r4)
        L27f:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r11, r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.invoke(r1, r3)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L2a4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2a4:
            r3 = r19
            r4 = r21
            r2 = r0
            r9 = r5
            r5 = r20
        L2ac:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L2c6
            androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1 r11 = new androidx.compose.foundation.layout.FlowLayoutKt$FlowColumn$1
            r0 = r11
            r1 = r2
            r2 = r6
            r6 = r9
            r7 = r24
            r8 = r26
            r9 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L2c6:
            return
    }

    public static final void FlowRow(androidx.compose.ui.Modifier r18, androidx.compose.foundation.layout.Arrangement.Horizontal r19, androidx.compose.foundation.layout.Arrangement.Vertical r20, int r21, int r22, androidx.compose.foundation.layout.FlowRowOverflow r23, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.FlowRowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r7 = r24
            r8 = r26
            r0 = 437853230(0x1a191c2e, float:3.1662422E-23)
            r1 = r25
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(FlowRow)P(4,1,6,2,3,5)93@4089L65,96@4179L166,103@4391L261,110@4658L105:FlowLayout.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r27 & 1
            if (r2 == 0) goto L1c
            r3 = r8 | 6
            r4 = r3
            r3 = r18
            goto L30
        L1c:
            r3 = r8 & 6
            if (r3 != 0) goto L2d
            r3 = r18
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r8
            goto L30
        L2d:
            r3 = r18
            r4 = r8
        L30:
            r5 = r27 & 2
            if (r5 == 0) goto L37
            r4 = r4 | 48
            goto L4a
        L37:
            r6 = r8 & 48
            if (r6 != 0) goto L4a
            r6 = r19
            boolean r9 = r1.changed(r6)
            if (r9 == 0) goto L46
            r9 = 32
            goto L48
        L46:
            r9 = 16
        L48:
            r4 = r4 | r9
            goto L4c
        L4a:
            r6 = r19
        L4c:
            r9 = r27 & 4
            if (r9 == 0) goto L53
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r10 = r8 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L66
            r10 = r20
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L62
            r11 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r11 = 128(0x80, float:1.8E-43)
        L64:
            r4 = r4 | r11
            goto L68
        L66:
            r10 = r20
        L68:
            r11 = r27 & 8
            if (r11 == 0) goto L6f
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r12 = r8 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L82
            r12 = r21
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L7e
            r13 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r13 = 1024(0x400, float:1.435E-42)
        L80:
            r4 = r4 | r13
            goto L84
        L82:
            r12 = r21
        L84:
            r13 = r27 & 16
            if (r13 == 0) goto L8b
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r14 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L9e
            r14 = r22
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto L9a
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r15 = 8192(0x2000, float:1.148E-41)
        L9c:
            r4 = r4 | r15
            goto La0
        L9e:
            r14 = r22
        La0:
            r15 = r27 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r15 == 0) goto Lab
            r4 = r4 | r16
            r0 = r23
            goto Lbe
        Lab:
            r16 = r8 & r16
            r0 = r23
            if (r16 != 0) goto Lbe
            boolean r16 = r1.changed(r0)
            if (r16 == 0) goto Lba
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lbc
        Lba:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lbc:
            r4 = r4 | r16
        Lbe:
            r16 = r27 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc7
            r4 = r4 | r17
            goto Ld8
        Lc7:
            r16 = r8 & r17
            if (r16 != 0) goto Ld8
            boolean r16 = r1.changedInstance(r7)
            if (r16 == 0) goto Ld4
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld6
        Ld4:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld6:
            r4 = r4 | r16
        Ld8:
            r16 = 599187(0x92493, float:8.3964E-40)
            r0 = r4 & r16
            r3 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r3) goto Lf5
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le9
            goto Lf5
        Le9:
            r1.skipToGroupEnd()
            r2 = r18
            r9 = r23
            r3 = r10
            r4 = r12
            r5 = r14
            goto L2ac
        Lf5:
            if (r2 == 0) goto Lfc
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto Lfe
        Lfc:
            r0 = r18
        Lfe:
            if (r5 == 0) goto L107
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r2 = r2.getStart()
            r6 = r2
        L107:
            if (r9 == 0) goto L110
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r2 = r2.getTop()
            goto L111
        L110:
            r2 = r10
        L111:
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r11 == 0) goto L118
            r5 = r3
            goto L119
        L118:
            r5 = r12
        L119:
            if (r13 == 0) goto L11c
            goto L11d
        L11c:
            r3 = r14
        L11d:
            if (r15 == 0) goto L127
            androidx.compose.foundation.layout.FlowRowOverflow$Companion r9 = androidx.compose.foundation.layout.FlowRowOverflow.Companion
            androidx.compose.foundation.layout.FlowRowOverflow r9 = r9.getClip()
            r15 = r9
            goto L129
        L127:
            r15 = r23
        L129:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L138
            r9 = -1
            java.lang.String r10 = "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)"
            r11 = 437853230(0x1a191c2e, float:3.1662422E-23)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r4, r9, r10)
        L138:
            r9 = 454955587(0x1b1e1243, float:1.3075354E-22)
            java.lang.String r14 = "CC(remember):FlowLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r14)
            r9 = 458752(0x70000, float:6.42848E-40)
            r13 = r4 & r9
            r12 = 0
            r11 = 1
            r9 = 131072(0x20000, float:1.83671E-40)
            if (r13 != r9) goto L14c
            r9 = r11
            goto L14d
        L14c:
            r9 = r12
        L14d:
            java.lang.Object r10 = r1.rememberedValue()
            if (r9 != 0) goto L15b
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L162
        L15b:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r10 = r15.createOverflowState$foundation_layout_release()
            r1.updateRememberedValue(r10)
        L162:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r10 = (androidx.compose.foundation.layout.FlowLayoutOverflowState) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            int r9 = r4 >> 3
            r9 = r9 & 8190(0x1ffe, float:1.1477E-41)
            r16 = r9
            r9 = r6
            r18 = r10
            r10 = r2
            r19 = r2
            r2 = r11
            r11 = r5
            r12 = r3
            r2 = r13
            r13 = r18
            r20 = r3
            r3 = r14
            r14 = r1
            r21 = r5
            r5 = r15
            r15 = r16
            androidx.compose.ui.layout.MultiContentMeasurePolicy r9 = rowMeasurementMultiContentHelper(r9, r10, r11, r12, r13, r14, r15)
            r10 = 454965447(0x1b1e38c7, float:1.30878E-22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r3)
            r3 = 131072(0x20000, float:1.83671E-40)
            if (r2 != r3) goto L192
            r12 = 1
            goto L193
        L192:
            r12 = 0
        L193:
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r4
            r3 = 1048576(0x100000, float:1.469368E-39)
            if (r2 != r3) goto L19c
            r2 = 1
            goto L19d
        L19c:
            r2 = 0
        L19d:
            r2 = r2 | r12
            java.lang.Object r3 = r1.rememberedValue()
            if (r2 != 0) goto L1ac
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L1cc
        L1ac:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = r2
            java.util.List r3 = (java.util.List) r3
            androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1 r2 = new androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$list$1$1
            r2.<init>(r7)
            r4 = -139531073(0xfffffffff7aeecbf, float:-7.0957925E33)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r10, r2)
            r3.add(r2)
            r10 = r18
            r5.addOverflowComposables$foundation_layout_release(r10, r3)
            r1.updateRememberedValue(r3)
        L1cc:
            java.util.List r3 = (java.util.List) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r2 = 1399185516(0x5365e06c, float:9.873127E11)
            java.lang.String r4 = "CC(Layout)P(!1,2)174@7002L62,171@6888L182:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r2, r4)
            kotlin.jvm.functions.Function2 r2 = androidx.compose.ui.layout.LayoutKt.combineAsVirtualLayouts(r3)
            r3 = -290761165(0xffffffffeeab5633, float:-2.6513073E28)
            java.lang.String r4 = "CC(remember):Layout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r4)
            boolean r3 = r1.changed(r9)
            java.lang.Object r4 = r1.rememberedValue()
            if (r3 != 0) goto L1f7
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L1fe
        L1f7:
            androidx.compose.ui.layout.MeasurePolicy r4 = androidx.compose.ui.layout.MultiContentMeasurePolicyKt.createMeasurePolicy(r9)
            r1.updateRememberedValue(r4)
        L1fe:
            androidx.compose.ui.layout.MeasurePolicy r4 = (androidx.compose.ui.layout.MeasurePolicy) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r9 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r9)
            r3 = 0
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r3)
            androidx.compose.runtime.CompositionLocalMap r10 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r14 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r13, r14)
            androidx.compose.runtime.Applier r13 = r1.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L231
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L231:
            r1.startReusableNode()
            boolean r13 = r1.getInserting()
            if (r13 == 0) goto L23e
            r1.createNode(r12)
            goto L241
        L23e:
            r1.useNode()
        L241:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r4, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r10, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetCompositeKeyHash()
            boolean r10 = r12.getInserting()
            if (r10 != 0) goto L271
            java.lang.Object r10 = r12.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r13)
            if (r10 != 0) goto L27f
        L271:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r12.updateRememberedValue(r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r12.apply(r9, r4)
        L27f:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r11, r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.invoke(r1, r3)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L2a4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2a4:
            r3 = r19
            r4 = r21
            r2 = r0
            r9 = r5
            r5 = r20
        L2ac:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L2c6
            androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1 r11 = new androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
            r0 = r11
            r1 = r2
            r2 = r6
            r6 = r9
            r7 = r24
            r8 = r26
            r9 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L2c6:
            return
    }

    public static final /* synthetic */ long access$intrinsicCrossAxisSize(java.util.List r0, kotlin.jvm.functions.Function3 r1, kotlin.jvm.functions.Function3 r2, int r3, int r4, int r5, int r6, int r7, androidx.compose.foundation.layout.FlowLayoutOverflowState r8) {
            long r0 = intrinsicCrossAxisSize(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static final /* synthetic */ int access$maxIntrinsicMainAxisSize(java.util.List r0, kotlin.jvm.functions.Function3 r1, int r2, int r3, int r4) {
            int r0 = maxIntrinsicMainAxisSize(r0, r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ int access$minIntrinsicMainAxisSize(java.util.List r0, kotlin.jvm.functions.Function3 r1, kotlin.jvm.functions.Function3 r2, int r3, int r4, int r5, int r6, int r7, androidx.compose.foundation.layout.FlowLayoutOverflowState r8) {
            int r0 = minIntrinsicMainAxisSize(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    /* renamed from: breakDownItems-di9J0FM  reason: not valid java name */
    public static final androidx.compose.ui.layout.MeasureResult m606breakDownItemsdi9J0FM(androidx.compose.ui.layout.MeasureScope r53, androidx.compose.foundation.layout.FlowLineMeasurePolicy r54, java.util.Iterator<? extends androidx.compose.ui.layout.Measurable> r55, float r56, float r57, long r58, int r60, int r61, androidx.compose.foundation.layout.FlowLayoutOverflowState r62) {
            r13 = r53
            r14 = r54
            r0 = r55
            androidx.compose.runtime.collection.MutableVector r15 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.layout.MeasureResult[] r1 = new androidx.compose.ui.layout.MeasureResult[r1]
            r12 = 0
            r15.<init>(r1, r12)
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r58)
            int r9 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r58)
            int r10 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r58)
            androidx.collection.MutableIntObjectMap r11 = androidx.collection.IntObjectMapKt.mutableIntObjectMapOf()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r8 = r2
            java.util.List r8 = (java.util.List) r8
            r2 = r56
            float r2 = r13.mo373toPx0680j_4(r2)
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r7 = (int) r2
            r2 = r57
            float r2 = r13.mo373toPx0680j_4(r2)
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r6 = (int) r2
            long r25 = androidx.compose.foundation.layout.OrientationIndependentConstraints.m648constructorimpl(r12, r1, r12, r10)
            r22 = 14
            r23 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r16 = r25
            long r2 = androidx.compose.foundation.layout.OrientationIndependentConstraints.m652copyyUG9Ft0$default(r16, r18, r19, r20, r21, r22, r23)
            boolean r4 = r54.isHorizontal()
            if (r4 == 0) goto L61
            androidx.compose.foundation.layout.LayoutOrientation r4 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            goto L63
        L61:
            androidx.compose.foundation.layout.LayoutOrientation r4 = androidx.compose.foundation.layout.LayoutOrientation.Vertical
        L63:
            long r4 = androidx.compose.foundation.layout.OrientationIndependentConstraints.m663toBoxConstraintsOenEA2s(r2, r4)
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            boolean r2 = r0 instanceof androidx.compose.foundation.layout.ContextualFlowItemIterator
            r27 = r8
            r28 = 0
            if (r2 == 0) goto L8a
            androidx.compose.foundation.layout.FlowLineInfo r2 = new androidx.compose.foundation.layout.FlowLineInfo
            float r19 = r13.mo370toDpu2uoSUM(r1)
            float r20 = r13.mo370toDpu2uoSUM(r10)
            r21 = 0
            r18 = 0
            r16 = r2
            r17 = r28
            r16.<init>(r17, r18, r19, r20, r21)
            goto L8b
        L8a:
            r2 = 0
        L8b:
            boolean r16 = r55.hasNext()
            if (r16 != 0) goto L93
            r8 = 0
            goto L99
        L93:
            androidx.compose.ui.layout.Measurable r16 = safeNext(r0, r2)
            r8 = r16
        L99:
            if (r8 == 0) goto Lab
            androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$nextSize$1$1 r12 = new androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$nextSize$1$1
            r12.<init>(r3)
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            long r16 = m607measureAndCacherqJ1uqs(r8, r14, r4, r12)
            androidx.collection.IntIntPair r12 = androidx.collection.IntIntPair.m21boximpl(r16)
            goto Lac
        Lab:
            r12 = 0
        Lac:
            if (r12 == 0) goto Lbd
            long r16 = r12.m32unboximpl()
            int r16 = androidx.collection.IntIntPair.m28getFirstimpl(r16)
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)
            r40 = r16
            goto Lbf
        Lbd:
            r40 = 0
        Lbf:
            if (r12 == 0) goto Ld2
            long r16 = r12.m32unboximpl()
            int r16 = androidx.collection.IntIntPair.m29getSecondimpl(r16)
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)
            r57 = r8
            r41 = r16
            goto Ld6
        Ld2:
            r57 = r8
            r41 = 0
        Ld6:
            androidx.collection.MutableIntList r8 = new androidx.collection.MutableIntList
            r42 = r4
            r5 = 1
            r56 = r2
            r2 = 0
            r4 = 0
            r8.<init>(r2, r5, r4)
            r44 = r8
            androidx.collection.MutableIntList r8 = new androidx.collection.MutableIntList
            r8.<init>(r2, r5, r4)
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks r45 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks
            r24 = 0
            r16 = r45
            r17 = r60
            r18 = r62
            r19 = r58
            r21 = r61
            r22 = r7
            r23 = r6
            r16.<init>(r17, r18, r19, r21, r22, r23, r24)
            boolean r30 = r55.hasNext()
            long r32 = androidx.collection.IntIntPair.m24constructorimpl(r1, r10)
            r38 = 0
            r39 = 0
            r31 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r29 = r45
            r34 = r12
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r16 = r29.m604getWrapInfoOpUlnko(r30, r31, r32, r34, r35, r36, r37, r38, r39)
            boolean r2 = r16.isLastItemInContainer()
            if (r2 == 0) goto L154
            if (r12 == 0) goto L124
            r12 = r5
            goto L125
        L124:
            r12 = 0
        L125:
            r17 = 0
            r18 = 0
            r19 = -1
            r46 = r56
            r2 = r45
            r47 = r3
            r3 = r16
            r20 = r4
            r48 = r42
            r4 = r12
            r12 = r5
            r5 = r19
            r23 = r6
            r6 = r17
            r24 = r7
            r7 = r1
            r17 = r57
            r19 = r9
            r42 = r15
            r12 = r27
            r9 = r44
            r15 = r8
            r8 = r18
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo r8 = r2.getWrapEllipsisInfo(r3, r4, r5, r6, r7, r8)
            goto L16a
        L154:
            r46 = r56
            r17 = r57
            r47 = r3
            r23 = r6
            r24 = r7
            r19 = r9
            r12 = r27
            r48 = r42
            r9 = r44
            r42 = r15
            r15 = r8
            r8 = 0
        L16a:
            r57 = r8
            r44 = r9
            r9 = r10
            r8 = r17
            r5 = r19
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r17 = r1
        L17a:
            boolean r16 = r16.isLastItemInContainer()
            if (r16 != 0) goto L32d
            if (r8 == 0) goto L32d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r40)
            int r16 = r40.intValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r41)
            r40 = r10
            int r10 = r41.intValue()
            int r6 = r6 + r16
            int r7 = java.lang.Math.max(r7, r10)
            int r10 = r17 - r16
            r41 = r15
            int r15 = r4 + 1
            r43 = r1
            r1 = r62
            r1.setItemShown$foundation_layout_release(r15)
            r12.add(r8)
            r8 = r47
            T r1 = r8.element
            r11.set(r4, r1)
            int r1 = r15 - r2
            r4 = r60
            r61 = r2
            r2 = r46
            if (r1 >= r4) goto L1bc
            r16 = 1
            goto L1be
        L1bc:
            r16 = 0
        L1be:
            if (r2 == 0) goto L201
            if (r16 == 0) goto L1c5
            r4 = r28
            goto L1c9
        L1c5:
            int r17 = r28 + 1
            r4 = r17
        L1c9:
            r46 = r11
            if (r16 == 0) goto L1cf
            r11 = r1
            goto L1d0
        L1cf:
            r11 = 0
        L1d0:
            if (r16 == 0) goto L1de
            r47 = r12
            int r12 = r10 - r24
            r50 = r15
            r15 = 0
            int r12 = kotlin.ranges.RangesKt.coerceAtLeast(r12, r15)
            goto L1e5
        L1de:
            r47 = r12
            r50 = r15
            r15 = 0
            r12 = r43
        L1e5:
            float r12 = r13.mo370toDpu2uoSUM(r12)
            if (r16 == 0) goto L1ef
            r17 = r5
            r5 = r9
            goto L1f9
        L1ef:
            int r16 = r9 - r7
            r17 = r5
            int r5 = r16 - r23
            int r5 = kotlin.ranges.RangesKt.coerceAtLeast(r5, r15)
        L1f9:
            float r5 = r13.mo370toDpu2uoSUM(r5)
            r2.m617update4j6BHR0$foundation_layout_release(r4, r11, r12, r5)
            goto L209
        L201:
            r17 = r5
            r46 = r11
            r47 = r12
            r50 = r15
        L209:
            boolean r4 = r55.hasNext()
            if (r4 != 0) goto L211
            r4 = 0
            goto L215
        L211:
            androidx.compose.ui.layout.Measurable r4 = safeNext(r0, r2)
        L215:
            r5 = 0
            r8.element = r5
            if (r4 == 0) goto L22d
            androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$1$1 r11 = new androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$1$1
            r11.<init>(r8)
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r12 = r6
            r5 = r48
            long r15 = m607measureAndCacherqJ1uqs(r4, r14, r5, r11)
            androidx.collection.IntIntPair r11 = androidx.collection.IntIntPair.m21boximpl(r15)
            goto L231
        L22d:
            r12 = r6
            r5 = r48
            r11 = 0
        L231:
            if (r11 == 0) goto L242
            long r15 = r11.m32unboximpl()
            int r15 = androidx.collection.IntIntPair.m28getFirstimpl(r15)
            int r15 = r15 + r24
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            goto L243
        L242:
            r15 = 0
        L243:
            if (r11 == 0) goto L254
            long r18 = r11.m32unboximpl()
            int r16 = androidx.collection.IntIntPair.m29getSecondimpl(r18)
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)
            r48 = r16
            goto L256
        L254:
            r48 = 0
        L256:
            boolean r30 = r55.hasNext()
            long r32 = androidx.collection.IntIntPair.m24constructorimpl(r10, r9)
            if (r11 != 0) goto L265
            r49 = r2
            r34 = 0
            goto L27f
        L265:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r15)
            int r0 = r15.intValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r48)
            r49 = r2
            int r2 = r48.intValue()
            long r18 = androidx.collection.IntIntPair.m24constructorimpl(r0, r2)
            androidx.collection.IntIntPair r0 = androidx.collection.IntIntPair.m21boximpl(r18)
            r34 = r0
        L27f:
            r38 = 0
            r39 = 0
            r29 = r45
            r31 = r1
            r35 = r28
            r36 = r3
            r37 = r7
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r0 = r29.m604getWrapInfoOpUlnko(r30, r31, r32, r34, r35, r36, r37, r38, r39)
            boolean r2 = r0.isLastItemInLine()
            if (r2 == 0) goto L2ef
            r2 = r12
            r12 = r17
            int r2 = java.lang.Math.max(r12, r2)
            r9 = r43
            int r2 = java.lang.Math.min(r2, r9)
            int r3 = r3 + r7
            if (r11 == 0) goto L2aa
            r18 = 1
            goto L2ac
        L2aa:
            r18 = 0
        L2ac:
            r16 = r45
            r17 = r0
            r19 = r28
            r20 = r3
            r21 = r10
            r22 = r1
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo r1 = r16.getWrapEllipsisInfo(r17, r18, r19, r20, r21, r22)
            r11 = r41
            r11.add(r7)
            int r10 = r40 - r3
            int r7 = r10 - r23
            r10 = r44
            r12 = r50
            r10.add(r12)
            if (r15 == 0) goto L2d9
            int r15 = r15.intValue()
            int r15 = r15 - r24
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            goto L2da
        L2d9:
            r15 = 0
        L2da:
            int r28 = r28 + 1
            int r3 = r3 + r23
            r16 = r0
            r18 = r9
            r0 = r10
            r17 = r12
            r19 = r15
            r10 = 0
            r15 = r7
            r7 = r2
            r9 = 0
            r2 = r1
            r1 = r18
            goto L308
        L2ef:
            r16 = r0
            r2 = r12
            r12 = r17
            r11 = r41
            r1 = r43
            r0 = r44
            r17 = r50
            r18 = r10
            r19 = r15
            r10 = r7
            r15 = r9
            r7 = r12
            r12 = r61
            r9 = r2
            r2 = r57
        L308:
            r44 = r0
            r57 = r2
            r2 = r12
            r12 = r47
            r41 = r48
            r0 = r55
            r47 = r8
            r8 = r4
            r4 = r17
            r17 = r18
            r51 = r5
            r5 = r7
            r6 = r9
            r7 = r10
            r9 = r15
            r10 = r40
            r15 = r11
            r40 = r19
            r11 = r46
            r46 = r49
            r48 = r51
            goto L17a
        L32d:
            r46 = r11
            r47 = r12
            r11 = r15
            r0 = r44
            r12 = r5
            if (r57 == 0) goto L390
            androidx.compose.ui.layout.Measurable r1 = r57.getEllipsis()
            r15 = r47
            r15.add(r1)
            int r1 = r15.size()
            r2 = 1
            int r1 = r1 - r2
            androidx.compose.ui.layout.Placeable r3 = r57.getPlaceable()
            r4 = r46
            r4.set(r1, r3)
            r8 = r0
            androidx.collection.IntList r8 = (androidx.collection.IntList) r8
            int r1 = r8._size
            int r1 = r1 - r2
            boolean r3 = r57.getPlaceEllipsisOnLastContentLine()
            if (r3 == 0) goto L37c
            int r3 = r0.getSize()
            int r3 = r3 - r2
            int r5 = r11.get(r1)
            long r6 = r57.m605getEllipsisSizeOO21N7I()
            int r6 = androidx.collection.IntIntPair.m29getSecondimpl(r6)
            int r5 = java.lang.Math.max(r5, r6)
            r11.set(r1, r5)
            int r1 = r0.last()
            int r1 = r1 + r2
            r0.set(r3, r1)
            goto L394
        L37c:
            long r5 = r57.m605getEllipsisSizeOO21N7I()
            int r1 = androidx.collection.IntIntPair.m29getSecondimpl(r5)
            r11.add(r1)
            int r1 = r0.last()
            int r1 = r1 + r2
            r0.add(r1)
            goto L394
        L390:
            r4 = r46
            r15 = r47
        L394:
            int r1 = r15.size()
            androidx.compose.ui.layout.Placeable[] r10 = new androidx.compose.ui.layout.Placeable[r1]
            r2 = 0
        L39b:
            if (r2 >= r1) goto L3a6
            java.lang.Object r3 = r4.get(r2)
            r10[r2] = r3
            int r2 = r2 + 1
            goto L39b
        L3a6:
            int r1 = r0.getSize()
            int[] r9 = new int[r1]
            r2 = 0
        L3ad:
            if (r2 >= r1) goto L3b6
            r16 = 0
            r9[r2] = r16
            int r2 = r2 + 1
            goto L3ad
        L3b6:
            r16 = 0
            int r1 = r0.getSize()
            int[] r8 = new int[r1]
            r2 = r16
        L3c0:
            if (r2 >= r1) goto L3c7
            r8[r2] = r16
            int r2 = r2 + 1
            goto L3c0
        L3c7:
            androidx.collection.IntList r0 = (androidx.collection.IntList) r0
            int[] r7 = r0.content
            int r6 = r0._size
            r5 = r12
            r12 = r16
            r17 = r12
            r18 = r17
        L3d4:
            if (r12 >= r6) goto L442
            r19 = r7[r12]
            int r4 = r11.get(r12)
            r0 = r14
            androidx.compose.foundation.layout.RowColumnMeasurePolicy r0 = (androidx.compose.foundation.layout.RowColumnMeasurePolicy) r0
            int r2 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r25)
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r25)
            r1 = r5
            r13 = r5
            r5 = r24
            r20 = r6
            r6 = r53
            r21 = r7
            r7 = r15
            r22 = r8
            r8 = r10
            r23 = r9
            r9 = r18
            r18 = r10
            r10 = r19
            r27 = r11
            r11 = r23
            r28 = r16
            r16 = r12
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.foundation.layout.RowColumnMeasurePolicyKt.measure(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            boolean r1 = r54.isHorizontal()
            if (r1 == 0) goto L418
            int r1 = r0.getWidth()
            int r2 = r0.getHeight()
            goto L420
        L418:
            int r1 = r0.getHeight()
            int r2 = r0.getWidth()
        L420:
            r22[r16] = r2
            int r17 = r17 + r2
            int r5 = java.lang.Math.max(r13, r1)
            r6 = r42
            r6.add(r0)
            int r12 = r16 + 1
            r13 = r53
            r10 = r18
            r18 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r11 = r27
            r16 = r28
            goto L3d4
        L442:
            r13 = r5
            r22 = r8
            r23 = r9
            r28 = r16
            r6 = r42
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L455
            r3 = r28
            r4 = r3
            goto L458
        L455:
            r3 = r13
            r4 = r17
        L458:
            r0 = r53
            r1 = r58
            r5 = r22
            r7 = r54
            r8 = r23
            androidx.compose.ui.layout.MeasureResult r0 = m608placeHelperBmaY500(r0, r1, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static final androidx.compose.ui.layout.MeasurePolicy columnMeasurementHelper(androidx.compose.foundation.layout.Arrangement.Vertical r17, androidx.compose.foundation.layout.Arrangement.Horizontal r18, int r19, androidx.compose.runtime.Composer r20, int r21) {
            r0 = r20
            r1 = r21
            java.lang.String r2 = "C(columnMeasurementHelper)P(2)443@15212L856:FlowLayout.kt#2w3rfo"
            r3 = -2013098357(0xffffffff88028e8b, float:-3.928801E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L18
            r2 = -1
            java.lang.String r4 = "androidx.compose.foundation.layout.columnMeasurementHelper (FlowLayout.kt:442)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L18:
            r2 = 1837869538(0x6d8ba9e2, float:5.402974E27)
            java.lang.String r3 = "CC(remember):FlowLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            r2 = r1 & 14
            r2 = r2 ^ 6
            r3 = 4
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L32
            r2 = r17
            boolean r6 = r0.changed(r2)
            if (r6 != 0) goto L38
            goto L34
        L32:
            r2 = r17
        L34:
            r6 = r1 & 6
            if (r6 != r3) goto L3a
        L38:
            r3 = r5
            goto L3b
        L3a:
            r3 = r4
        L3b:
            r6 = r1 & 112(0x70, float:1.57E-43)
            r6 = r6 ^ 48
            r7 = 32
            r8 = r18
            if (r6 <= r7) goto L4b
            boolean r6 = r0.changed(r8)
            if (r6 != 0) goto L4f
        L4b:
            r6 = r1 & 48
            if (r6 != r7) goto L51
        L4f:
            r6 = r5
            goto L52
        L51:
            r6 = r4
        L52:
            r3 = r3 | r6
            r6 = r1 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            r7 = 256(0x100, float:3.59E-43)
            r13 = r19
            if (r6 <= r7) goto L63
            boolean r6 = r0.changed(r13)
            if (r6 != 0) goto L67
        L63:
            r1 = r1 & 384(0x180, float:5.38E-43)
            if (r1 != r7) goto L68
        L67:
            r4 = r5
        L68:
            r1 = r3 | r4
            java.lang.Object r3 = r20.rememberedValue()
            if (r1 != 0) goto L78
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto La9
        L78:
            float r10 = r17.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.CrossAxisAlignment r11 = androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_START
            float r12 = r18.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.FlowRowOverflow$Companion r1 = androidx.compose.foundation.layout.FlowRowOverflow.Companion
            androidx.compose.foundation.layout.FlowRowOverflow r1 = r1.getVisible()
            androidx.compose.foundation.layout.FlowLayoutOverflowState r15 = r1.createOverflowState$foundation_layout_release()
            androidx.compose.foundation.layout.FlowMeasurePolicy r1 = new androidx.compose.foundation.layout.FlowMeasurePolicy
            r14 = 2147483647(0x7fffffff, float:NaN)
            r16 = 0
            r7 = 0
            r6 = r1
            r8 = r18
            r9 = r17
            r13 = r19
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1 r2 = new androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
            r2.<init>(r1)
            r3 = r2
            androidx.compose.ui.layout.MeasurePolicy r3 = (androidx.compose.ui.layout.MeasurePolicy) r3
            r0.updateRememberedValue(r3)
        La9:
            androidx.compose.ui.layout.MeasurePolicy r3 = (androidx.compose.ui.layout.MeasurePolicy) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lb7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb7:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            return r3
    }

    public static final androidx.compose.ui.layout.MultiContentMeasurePolicy columnMeasurementMultiContentHelper(androidx.compose.foundation.layout.Arrangement.Vertical r17, androidx.compose.foundation.layout.Arrangement.Horizontal r18, int r19, int r20, androidx.compose.foundation.layout.FlowLayoutOverflowState r21, androidx.compose.runtime.Composer r22, int r23) {
            r0 = r22
            r1 = r23
            java.lang.String r2 = "C(columnMeasurementMultiContentHelper)P(4)475@16365L652:FlowLayout.kt#2w3rfo"
            r3 = 748776953(0x2ca16df9, float:4.5881046E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L18
            r2 = -1
            java.lang.String r4 = "androidx.compose.foundation.layout.columnMeasurementMultiContentHelper (FlowLayout.kt:474)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L18:
            r2 = 287541334(0x11238856, float:1.2900445E-28)
            java.lang.String r3 = "CC(remember):FlowLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            r2 = r1 & 14
            r2 = r2 ^ 6
            r3 = 4
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L32
            r2 = r17
            boolean r6 = r0.changed(r2)
            if (r6 != 0) goto L38
            goto L34
        L32:
            r2 = r17
        L34:
            r6 = r1 & 6
            if (r6 != r3) goto L3a
        L38:
            r3 = r5
            goto L3b
        L3a:
            r3 = r4
        L3b:
            r6 = r1 & 112(0x70, float:1.57E-43)
            r6 = r6 ^ 48
            r7 = 32
            r8 = r18
            if (r6 <= r7) goto L4b
            boolean r6 = r0.changed(r8)
            if (r6 != 0) goto L4f
        L4b:
            r6 = r1 & 48
            if (r6 != r7) goto L51
        L4f:
            r6 = r5
            goto L52
        L51:
            r6 = r4
        L52:
            r3 = r3 | r6
            r6 = r1 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            r7 = 256(0x100, float:3.59E-43)
            r13 = r19
            if (r6 <= r7) goto L63
            boolean r6 = r0.changed(r13)
            if (r6 != 0) goto L67
        L63:
            r6 = r1 & 384(0x180, float:5.38E-43)
            if (r6 != r7) goto L69
        L67:
            r6 = r5
            goto L6a
        L69:
            r6 = r4
        L6a:
            r3 = r3 | r6
            r6 = r1 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 ^ 3072(0xc00, float:4.305E-42)
            r7 = 2048(0x800, float:2.87E-42)
            r14 = r20
            if (r6 <= r7) goto L7b
            boolean r6 = r0.changed(r14)
            if (r6 != 0) goto L7f
        L7b:
            r1 = r1 & 3072(0xc00, float:4.305E-42)
            if (r1 != r7) goto L80
        L7f:
            r4 = r5
        L80:
            r1 = r3 | r4
            r3 = r21
            boolean r4 = r0.changed(r3)
            r1 = r1 | r4
            java.lang.Object r4 = r22.rememberedValue()
            if (r1 != 0) goto L97
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto Lb7
        L97:
            float r10 = r17.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.CrossAxisAlignment r11 = androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_START
            float r12 = r18.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.FlowMeasurePolicy r4 = new androidx.compose.foundation.layout.FlowMeasurePolicy
            r7 = 0
            r16 = 0
            r6 = r4
            r8 = r18
            r9 = r17
            r13 = r19
            r14 = r20
            r15 = r21
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0.updateRememberedValue(r4)
        Lb7:
            androidx.compose.foundation.layout.FlowMeasurePolicy r4 = (androidx.compose.foundation.layout.FlowMeasurePolicy) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lc5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc5:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            androidx.compose.ui.layout.MultiContentMeasurePolicy r4 = (androidx.compose.ui.layout.MultiContentMeasurePolicy) r4
            return r4
    }

    public static final int crossAxisMin(androidx.compose.ui.layout.IntrinsicMeasurable r0, boolean r1, int r2) {
            if (r1 == 0) goto L7
            int r0 = r0.minIntrinsicHeight(r2)
            goto Lb
        L7:
            int r0 = r0.minIntrinsicWidth(r2)
        Lb:
            return r0
    }

    public static final androidx.compose.foundation.layout.CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_START() {
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_START
            return r0
    }

    public static final androidx.compose.foundation.layout.CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_TOP() {
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_TOP
            return r0
    }

    private static final long intrinsicCrossAxisSize(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r29, kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, ? super java.lang.Integer, java.lang.Integer> r30, kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, ? super java.lang.Integer, java.lang.Integer> r31, int r32, int r33, int r34, int r35, int r36, androidx.compose.foundation.layout.FlowLayoutOverflowState r37) {
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            boolean r4 = r29.isEmpty()
            r13 = 0
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)
            if (r4 == 0) goto L18
            long r0 = androidx.collection.IntIntPair.m24constructorimpl(r13, r13)
            return r0
        L18:
            r15 = 2147483647(0x7fffffff, float:NaN)
            long r7 = androidx.compose.foundation.layout.OrientationIndependentConstraints.m648constructorimpl(r13, r3, r13, r15)
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks r27 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks
            r12 = 0
            r4 = r27
            r5 = r35
            r6 = r37
            r9 = r36
            r10 = r33
            r11 = r34
            r4.<init>(r5, r6, r7, r9, r10, r11, r12)
            java.lang.Object r4 = kotlin.collections.CollectionsKt.getOrNull(r0, r13)
            androidx.compose.ui.layout.IntrinsicMeasurable r4 = (androidx.compose.ui.layout.IntrinsicMeasurable) r4
            if (r4 == 0) goto L48
            java.lang.Integer r5 = java.lang.Integer.valueOf(r32)
            java.lang.Object r5 = r2.invoke(r4, r14, r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            goto L49
        L48:
            r5 = r13
        L49:
            if (r4 == 0) goto L5a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            java.lang.Object r6 = r1.invoke(r4, r14, r6)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            goto L5b
        L5a:
            r6 = r13
        L5b:
            int r7 = r29.size()
            r8 = 1
            if (r7 <= r8) goto L65
            r17 = r8
            goto L67
        L65:
            r17 = r13
        L67:
            long r19 = androidx.collection.IntIntPair.m24constructorimpl(r3, r15)
            if (r4 != 0) goto L70
            r21 = 0
            goto L7a
        L70:
            long r9 = androidx.collection.IntIntPair.m24constructorimpl(r6, r5)
            androidx.collection.IntIntPair r9 = androidx.collection.IntIntPair.m21boximpl(r9)
            r21 = r9
        L7a:
            r25 = 0
            r26 = 0
            r18 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r16 = r27
            r22 = r9
            r23 = r10
            r24 = r11
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r12 = r16.m604getWrapInfoOpUlnko(r17, r18, r19, r21, r22, r23, r24, r25, r26)
            boolean r12 = r12.isLastItemInContainer()
            if (r12 == 0) goto Lb0
            r0 = r37
            if (r4 == 0) goto L9a
            goto L9b
        L9a:
            r8 = r13
        L9b:
            androidx.collection.IntIntPair r0 = r0.m609ellipsisSizeF35zmw$foundation_layout_release(r8, r13, r13)
            if (r0 == 0) goto Laa
            long r0 = r0.m32unboximpl()
            int r0 = androidx.collection.IntIntPair.m29getSecondimpl(r0)
            goto Lab
        Laa:
            r0 = r13
        Lab:
            long r0 = androidx.collection.IntIntPair.m24constructorimpl(r0, r13)
            return r0
        Lb0:
            int r4 = r29.size()
            r14 = r3
            r12 = r13
            r16 = r12
            r28 = r16
        Lba:
            if (r12 >= r4) goto L17c
            int r6 = r14 - r6
            int r14 = r12 + 1
            int r5 = java.lang.Math.max(r11, r5)
            java.lang.Object r11 = kotlin.collections.CollectionsKt.getOrNull(r0, r14)
            androidx.compose.ui.layout.IntrinsicMeasurable r11 = (androidx.compose.ui.layout.IntrinsicMeasurable) r11
            if (r11 == 0) goto Ldf
            java.lang.Integer r7 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r32)
            java.lang.Object r7 = r2.invoke(r11, r7, r8)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            goto Le0
        Ldf:
            r7 = r13
        Le0:
            if (r11 == 0) goto Lf7
            java.lang.Integer r8 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            java.lang.Object r8 = r1.invoke(r11, r8, r13)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            int r8 = r8 + r33
            goto Lf8
        Lf7:
            r8 = 0
        Lf8:
            int r12 = r12 + 2
            int r13 = r29.size()
            if (r12 >= r13) goto L103
            r17 = 1
            goto L105
        L103:
            r17 = 0
        L105:
            int r12 = r14 - r28
            long r19 = androidx.collection.IntIntPair.m24constructorimpl(r6, r15)
            if (r11 != 0) goto L110
            r21 = 0
            goto L11a
        L110:
            long r21 = androidx.collection.IntIntPair.m24constructorimpl(r8, r7)
            androidx.collection.IntIntPair r13 = androidx.collection.IntIntPair.m21boximpl(r21)
            r21 = r13
        L11a:
            r25 = 0
            r26 = 0
            r16 = r27
            r18 = r12
            r22 = r9
            r23 = r10
            r24 = r5
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo r13 = r16.m604getWrapInfoOpUlnko(r17, r18, r19, r21, r22, r23, r24, r25, r26)
            boolean r16 = r13.isLastItemInLine()
            if (r16 == 0) goto L170
            int r5 = r5 + r34
            int r10 = r10 + r5
            if (r11 == 0) goto L13a
            r18 = 1
            goto L13c
        L13a:
            r18 = 0
        L13c:
            r16 = r27
            r17 = r13
            r19 = r9
            r20 = r10
            r21 = r6
            r22 = r12
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo r5 = r16.getWrapEllipsisInfo(r17, r18, r19, r20, r21, r22)
            int r8 = r8 - r33
            int r9 = r9 + 1
            boolean r6 = r13.isLastItemInContainer()
            if (r6 == 0) goto L16a
            if (r5 == 0) goto L17e
            long r0 = r5.m605getEllipsisSizeOO21N7I()
            boolean r2 = r5.getPlaceEllipsisOnLastContentLine()
            if (r2 != 0) goto L17e
            int r0 = androidx.collection.IntIntPair.m29getSecondimpl(r0)
            int r0 = r0 + r34
            int r10 = r10 + r0
            goto L17e
        L16a:
            r5 = r3
            r6 = r8
            r28 = r14
            r11 = 0
            goto L173
        L170:
            r11 = r5
            r5 = r6
            r6 = r8
        L173:
            r12 = r14
            r16 = r12
            r8 = 1
            r13 = 0
            r14 = r5
            r5 = r7
            goto Lba
        L17c:
            r14 = r16
        L17e:
            int r10 = r10 - r34
            long r0 = androidx.collection.IntIntPair.m24constructorimpl(r10, r14)
            return r0
    }

    private static final long intrinsicCrossAxisSize(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r10, int[] r11, int[] r12, int r13, int r14, int r15, int r16, int r17, androidx.compose.foundation.layout.FlowLayoutOverflowState r18) {
            androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$1 r0 = new androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$1
            r1 = r11
            r0.<init>(r11)
            r2 = r0
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$2 r0 = new androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$2
            r1 = r12
            r0.<init>(r12)
            r3 = r0
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r1 = r10
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            long r0 = intrinsicCrossAxisSize(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public static final int mainAxisMin(androidx.compose.ui.layout.IntrinsicMeasurable r0, boolean r1, int r2) {
            if (r1 == 0) goto L7
            int r0 = r0.minIntrinsicWidth(r2)
            goto Lb
        L7:
            int r0 = r0.minIntrinsicHeight(r2)
        Lb:
            return r0
    }

    private static final int maxIntrinsicMainAxisSize(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r9, kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, ? super java.lang.Integer, java.lang.Integer> r10, int r11, int r12, int r13) {
            int r0 = r9.size()
            r1 = 0
            r2 = r1
            r3 = r2
            r4 = r3
            r5 = r4
        L9:
            if (r2 >= r0) goto L3d
            java.lang.Object r6 = r9.get(r2)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r11)
            java.lang.Object r6 = r10.invoke(r6, r7, r8)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            int r6 = r6 + r12
            int r7 = r2 + 1
            int r8 = r7 - r4
            if (r8 == r13) goto L33
            int r8 = r9.size()
            if (r7 != r8) goto L31
            goto L33
        L31:
            int r5 = r5 + r6
            goto L3b
        L33:
            int r5 = r5 + r6
            int r5 = r5 - r12
            int r3 = java.lang.Math.max(r3, r5)
            r5 = r1
            r4 = r2
        L3b:
            r2 = r7
            goto L9
        L3d:
            return r3
    }

    /* renamed from: measureAndCache-rqJ1uqs  reason: not valid java name */
    public static final long m607measureAndCacherqJ1uqs(androidx.compose.ui.layout.Measurable r3, androidx.compose.foundation.layout.FlowLineMeasurePolicy r4, long r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable, kotlin.Unit> r7) {
            r0 = r3
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = (androidx.compose.ui.layout.IntrinsicMeasurable) r0
            androidx.compose.foundation.layout.RowColumnParentData r1 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r0)
            float r1 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r1)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L3c
            androidx.compose.foundation.layout.RowColumnParentData r1 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r0)
            if (r1 == 0) goto L25
            androidx.compose.foundation.layout.FlowLayoutData r1 = r1.getFlowLayoutData()
            if (r1 == 0) goto L25
            float r1 = r1.getFillCrossAxisFraction()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            goto L26
        L25:
            r1 = 0
        L26:
            if (r1 != 0) goto L3c
            androidx.compose.ui.layout.Placeable r3 = r3.mo5175measureBRTryo0(r5)
            r7.invoke(r3)
            int r5 = r4.mainAxisSize(r3)
            int r3 = r4.crossAxisSize(r3)
            long r3 = androidx.collection.IntIntPair.m24constructorimpl(r5, r3)
            goto L53
        L3c:
            boolean r3 = r4.isHorizontal()
            r5 = 2147483647(0x7fffffff, float:NaN)
            int r3 = mainAxisMin(r0, r3, r5)
            boolean r4 = r4.isHorizontal()
            int r4 = crossAxisMin(r0, r4, r3)
            long r3 = androidx.collection.IntIntPair.m24constructorimpl(r3, r4)
        L53:
            return r3
    }

    private static final int minIntrinsicMainAxisSize(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r18, kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, ? super java.lang.Integer, java.lang.Integer> r19, kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, ? super java.lang.Integer, java.lang.Integer> r20, int r21, int r22, int r23, int r24, int r25, androidx.compose.foundation.layout.FlowLayoutOverflowState r26) {
            r0 = r21
            r10 = r24
            r11 = r25
            boolean r1 = r18.isEmpty()
            r2 = 0
            if (r1 == 0) goto Le
            return r2
        Le:
            int r1 = r18.size()
            int[] r12 = new int[r1]
            r3 = r2
        L15:
            if (r3 >= r1) goto L1c
            r12[r3] = r2
            int r3 = r3 + 1
            goto L15
        L1c:
            int r3 = r18.size()
            int[] r13 = new int[r3]
            r4 = r2
        L23:
            if (r4 >= r3) goto L2a
            r13[r4] = r2
            int r4 = r4 + 1
            goto L23
        L2a:
            int r4 = r18.size()
            r5 = r2
        L2f:
            if (r5 >= r4) goto L68
            r14 = r18
            java.lang.Object r6 = r14.get(r5)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r21)
            r9 = r19
            java.lang.Object r7 = r9.invoke(r6, r7, r8)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r12[r5] = r7
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r15 = r20
            java.lang.Object r6 = r15.invoke(r6, r8, r7)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r13[r5] = r6
            int r5 = r5 + 1
            goto L2f
        L68:
            r14 = r18
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r11 == r4) goto L73
            if (r10 == r4) goto L73
            int r4 = r10 * r11
        L73:
            int r5 = r18.size()
            r6 = 1
            if (r4 >= r5) goto L8c
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r5 = r26.getType$foundation_layout_release()
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r7 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandIndicator
            if (r5 == r7) goto L8a
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r5 = r26.getType$foundation_layout_release()
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r7 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator
            if (r5 != r7) goto L8c
        L8a:
            r5 = r6
            goto La2
        L8c:
            int r5 = r18.size()
            if (r4 < r5) goto La1
            int r5 = r26.getMinLinesToShowCollapse$foundation_layout_release()
            if (r11 < r5) goto La1
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r5 = r26.getType$foundation_layout_release()
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r7 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator
            if (r5 != r7) goto La1
            goto L8a
        La1:
            r5 = r2
        La2:
            int r4 = r4 - r5
            int r5 = r18.size()
            int r15 = java.lang.Math.min(r4, r5)
            int r4 = kotlin.collections.ArraysKt.sum(r12)
            int r5 = r18.size()
            int r5 = r5 - r6
            int r5 = r5 * r22
            int r4 = r4 + r5
            if (r3 == 0) goto L146
            r3 = r13[r2]
            kotlin.ranges.IntRange r5 = new kotlin.ranges.IntRange
            int r7 = kotlin.collections.ArraysKt.getLastIndex(r13)
            r5.<init>(r6, r7)
            kotlin.collections.IntIterator r5 = r5.iterator()
        Lc8:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto Ld8
            int r7 = r5.nextInt()
            r7 = r13[r7]
            if (r3 >= r7) goto Lc8
            r3 = r7
            goto Lc8
        Ld8:
            if (r1 == 0) goto L140
            r1 = r12[r2]
            kotlin.ranges.IntRange r2 = new kotlin.ranges.IntRange
            int r5 = kotlin.collections.ArraysKt.getLastIndex(r12)
            r2.<init>(r6, r5)
            kotlin.collections.IntIterator r2 = r2.iterator()
        Le9:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto Lf9
            int r5 = r2.nextInt()
            r5 = r12[r5]
            if (r1 >= r5) goto Le9
            r1 = r5
            goto Le9
        Lf9:
            r9 = r1
            r8 = r4
        Lfb:
            if (r9 > r8) goto L13f
            if (r3 != r0) goto L100
            return r4
        L100:
            int r1 = r9 + r8
            int r16 = r1 / 2
            r1 = r18
            r2 = r12
            r3 = r13
            r4 = r16
            r5 = r22
            r6 = r23
            r7 = r24
            r10 = r8
            r8 = r25
            r17 = r9
            r9 = r26
            long r1 = intrinsicCrossAxisSize(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            int r3 = androidx.collection.IntIntPair.m28getFirstimpl(r1)
            int r1 = androidx.collection.IntIntPair.m29getSecondimpl(r1)
            if (r3 > r0) goto L134
            if (r1 >= r15) goto L128
            goto L134
        L128:
            if (r3 >= r0) goto L133
            int r8 = r16 + (-1)
            r10 = r24
            r4 = r16
            r9 = r17
            goto Lfb
        L133:
            return r16
        L134:
            int r9 = r16 + 1
            if (r9 <= r10) goto L139
            return r9
        L139:
            r8 = r10
            r4 = r16
            r10 = r24
            goto Lfb
        L13f:
            return r4
        L140:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L146:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    /* renamed from: placeHelper-BmaY500  reason: not valid java name */
    public static final androidx.compose.ui.layout.MeasureResult m608placeHelperBmaY500(androidx.compose.ui.layout.MeasureScope r10, long r11, int r13, int r14, int[] r15, androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.layout.MeasureResult> r16, androidx.compose.foundation.layout.FlowLineMeasurePolicy r17, int[] r18) {
            r0 = r10
            boolean r1 = r17.isHorizontal()
            androidx.compose.foundation.layout.Arrangement$Vertical r2 = r17.getVerticalArrangement()
            androidx.compose.foundation.layout.Arrangement$Horizontal r3 = r17.getHorizontalArrangement()
            if (r1 == 0) goto L43
            if (r2 == 0) goto L37
            float r3 = r2.mo567getSpacingD9Ej5fM()
            int r3 = r10.mo367roundToPx0680j_4(r3)
            int r4 = r16.getSize()
            int r4 = r4 + (-1)
            int r3 = r3 * r4
            int r3 = r3 + r14
            int r4 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r11)
            int r5 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r11)
            int r3 = kotlin.ranges.RangesKt.coerceIn(r3, r4, r5)
            r4 = r0
            androidx.compose.ui.unit.Density r4 = (androidx.compose.ui.unit.Density) r4
            r6 = r15
            r8 = r18
            r2.arrange(r4, r3, r15, r8)
            goto L73
        L37:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "null verticalArrangement"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L43:
            r6 = r15
            r8 = r18
            if (r3 == 0) goto L9e
            float r2 = r3.mo567getSpacingD9Ej5fM()
            int r2 = r10.mo367roundToPx0680j_4(r2)
            int r4 = r16.getSize()
            int r4 = r4 + (-1)
            int r2 = r2 * r4
            int r2 = r2 + r14
            int r4 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r11)
            int r5 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r11)
            int r2 = kotlin.ranges.RangesKt.coerceIn(r2, r4, r5)
            r4 = r0
            androidx.compose.ui.unit.Density r4 = (androidx.compose.ui.unit.Density) r4
            androidx.compose.ui.unit.LayoutDirection r7 = r10.getLayoutDirection()
            r5 = r2
            r6 = r15
            r8 = r18
            r3.arrange(r4, r5, r6, r7, r8)
            r3 = r2
        L73:
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r11)
            int r4 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r11)
            r5 = r13
            int r2 = kotlin.ranges.RangesKt.coerceIn(r13, r2, r4)
            if (r1 == 0) goto L83
            goto L86
        L83:
            r9 = r3
            r3 = r2
            r2 = r9
        L86:
            androidx.compose.foundation.layout.FlowLayoutKt$placeHelper$5 r1 = new androidx.compose.foundation.layout.FlowLayoutKt$placeHelper$5
            r4 = r16
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r4 = 4
            r5 = 0
            r6 = 0
            r11 = r2
            r12 = r3
            r13 = r6
            r14 = r1
            r15 = r4
            r16 = r5
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r10, r11, r12, r13, r14, r15, r16)
            return r0
        L9e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "null horizontalArrangement"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static final androidx.compose.ui.layout.MeasurePolicy rowMeasurementHelper(androidx.compose.foundation.layout.Arrangement.Horizontal r17, androidx.compose.foundation.layout.Arrangement.Vertical r18, int r19, androidx.compose.runtime.Composer r20, int r21) {
            r0 = r20
            r1 = r21
            java.lang.String r2 = "C(rowMeasurementHelper)P(!1,2)380@13086L883:FlowLayout.kt#2w3rfo"
            r3 = 1479255111(0x582ba447, float:7.548882E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L18
            r2 = -1
            java.lang.String r4 = "androidx.compose.foundation.layout.rowMeasurementHelper (FlowLayout.kt:379)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L18:
            r2 = -75342195(0xfffffffffb825e8d, float:-1.3538326E36)
            java.lang.String r3 = "CC(remember):FlowLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            r2 = r1 & 14
            r2 = r2 ^ 6
            r3 = 4
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L32
            r2 = r17
            boolean r6 = r0.changed(r2)
            if (r6 != 0) goto L38
            goto L34
        L32:
            r2 = r17
        L34:
            r6 = r1 & 6
            if (r6 != r3) goto L3a
        L38:
            r3 = r5
            goto L3b
        L3a:
            r3 = r4
        L3b:
            r6 = r1 & 112(0x70, float:1.57E-43)
            r6 = r6 ^ 48
            r7 = 32
            r9 = r18
            if (r6 <= r7) goto L4b
            boolean r6 = r0.changed(r9)
            if (r6 != 0) goto L4f
        L4b:
            r6 = r1 & 48
            if (r6 != r7) goto L51
        L4f:
            r6 = r5
            goto L52
        L51:
            r6 = r4
        L52:
            r3 = r3 | r6
            r6 = r1 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            r7 = 256(0x100, float:3.59E-43)
            r13 = r19
            if (r6 <= r7) goto L63
            boolean r6 = r0.changed(r13)
            if (r6 != 0) goto L67
        L63:
            r1 = r1 & 384(0x180, float:5.38E-43)
            if (r1 != r7) goto L68
        L67:
            r4 = r5
        L68:
            r1 = r3 | r4
            java.lang.Object r3 = r20.rememberedValue()
            if (r1 != 0) goto L78
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto Lab
        L78:
            float r10 = r17.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.CrossAxisAlignment r11 = androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_TOP
            float r12 = r18.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.FlowRowOverflow$Companion r1 = androidx.compose.foundation.layout.FlowRowOverflow.Companion
            androidx.compose.foundation.layout.FlowRowOverflow r1 = r1.getVisible()
            androidx.compose.foundation.layout.FlowLayoutOverflowState r15 = r1.createOverflowState$foundation_layout_release()
            androidx.compose.foundation.layout.FlowMeasurePolicy r1 = new androidx.compose.foundation.layout.FlowMeasurePolicy
            r14 = 2147483647(0x7fffffff, float:NaN)
            r16 = 0
            r7 = 1
            r6 = r1
            r8 = r17
            r9 = r18
            r13 = r19
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            androidx.compose.ui.layout.MultiContentMeasurePolicy r1 = (androidx.compose.ui.layout.MultiContentMeasurePolicy) r1
            androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1 r2 = new androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
            r2.<init>(r1)
            r3 = r2
            androidx.compose.ui.layout.MeasurePolicy r3 = (androidx.compose.ui.layout.MeasurePolicy) r3
            r0.updateRememberedValue(r3)
        Lab:
            androidx.compose.ui.layout.MeasurePolicy r3 = (androidx.compose.ui.layout.MeasurePolicy) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lb9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb9:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            return r3
    }

    public static final androidx.compose.ui.layout.MultiContentMeasurePolicy rowMeasurementMultiContentHelper(androidx.compose.foundation.layout.Arrangement.Horizontal r17, androidx.compose.foundation.layout.Arrangement.Vertical r18, int r19, int r20, androidx.compose.foundation.layout.FlowLayoutOverflowState r21, androidx.compose.runtime.Composer r22, int r23) {
            r0 = r22
            r1 = r23
            java.lang.String r2 = "C(rowMeasurementMultiContentHelper)P(!1,4)414@14301L649:FlowLayout.kt#2w3rfo"
            r3 = -2134502475(0xffffffff80c613b5, float:-1.8190498E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L18
            r2 = -1
            java.lang.String r4 = "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:413)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L18:
            r2 = 744443043(0x2c5f4ca3, float:3.1732748E-12)
            java.lang.String r3 = "CC(remember):FlowLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            r2 = r1 & 14
            r2 = r2 ^ 6
            r3 = 4
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L32
            r2 = r17
            boolean r6 = r0.changed(r2)
            if (r6 != 0) goto L38
            goto L34
        L32:
            r2 = r17
        L34:
            r6 = r1 & 6
            if (r6 != r3) goto L3a
        L38:
            r3 = r5
            goto L3b
        L3a:
            r3 = r4
        L3b:
            r6 = r1 & 112(0x70, float:1.57E-43)
            r6 = r6 ^ 48
            r7 = 32
            r9 = r18
            if (r6 <= r7) goto L4b
            boolean r6 = r0.changed(r9)
            if (r6 != 0) goto L4f
        L4b:
            r6 = r1 & 48
            if (r6 != r7) goto L51
        L4f:
            r6 = r5
            goto L52
        L51:
            r6 = r4
        L52:
            r3 = r3 | r6
            r6 = r1 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            r7 = 256(0x100, float:3.59E-43)
            r13 = r19
            if (r6 <= r7) goto L63
            boolean r6 = r0.changed(r13)
            if (r6 != 0) goto L67
        L63:
            r6 = r1 & 384(0x180, float:5.38E-43)
            if (r6 != r7) goto L69
        L67:
            r6 = r5
            goto L6a
        L69:
            r6 = r4
        L6a:
            r3 = r3 | r6
            r6 = r1 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 ^ 3072(0xc00, float:4.305E-42)
            r7 = 2048(0x800, float:2.87E-42)
            r14 = r20
            if (r6 <= r7) goto L7b
            boolean r6 = r0.changed(r14)
            if (r6 != 0) goto L7f
        L7b:
            r1 = r1 & 3072(0xc00, float:4.305E-42)
            if (r1 != r7) goto L80
        L7f:
            r4 = r5
        L80:
            r1 = r3 | r4
            r3 = r21
            boolean r4 = r0.changed(r3)
            r1 = r1 | r4
            java.lang.Object r4 = r22.rememberedValue()
            if (r1 != 0) goto L97
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto Lb7
        L97:
            float r10 = r17.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.CrossAxisAlignment r11 = androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_TOP
            float r12 = r18.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.FlowMeasurePolicy r4 = new androidx.compose.foundation.layout.FlowMeasurePolicy
            r7 = 1
            r16 = 0
            r6 = r4
            r8 = r17
            r9 = r18
            r13 = r19
            r14 = r20
            r15 = r21
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0.updateRememberedValue(r4)
        Lb7:
            androidx.compose.foundation.layout.FlowMeasurePolicy r4 = (androidx.compose.foundation.layout.FlowMeasurePolicy) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lc5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc5:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            androidx.compose.ui.layout.MultiContentMeasurePolicy r4 = (androidx.compose.ui.layout.MultiContentMeasurePolicy) r4
            return r4
    }

    private static final androidx.compose.ui.layout.Measurable safeNext(java.util.Iterator<? extends androidx.compose.ui.layout.Measurable> r1, androidx.compose.foundation.layout.FlowLineInfo r2) {
            boolean r0 = r1 instanceof androidx.compose.foundation.layout.ContextualFlowItemIterator     // Catch: java.lang.IndexOutOfBoundsException -> L15
            if (r0 == 0) goto Le
            androidx.compose.foundation.layout.ContextualFlowItemIterator r1 = (androidx.compose.foundation.layout.ContextualFlowItemIterator) r1     // Catch: java.lang.IndexOutOfBoundsException -> L15
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.IndexOutOfBoundsException -> L15
            androidx.compose.ui.layout.Measurable r1 = r1.getNext$foundation_layout_release(r2)     // Catch: java.lang.IndexOutOfBoundsException -> L15
            goto L16
        Le:
            java.lang.Object r1 = r1.next()     // Catch: java.lang.IndexOutOfBoundsException -> L15
            androidx.compose.ui.layout.Measurable r1 = (androidx.compose.ui.layout.Measurable) r1     // Catch: java.lang.IndexOutOfBoundsException -> L15
            goto L16
        L15:
            r1 = 0
        L16:
            return r1
    }
}
