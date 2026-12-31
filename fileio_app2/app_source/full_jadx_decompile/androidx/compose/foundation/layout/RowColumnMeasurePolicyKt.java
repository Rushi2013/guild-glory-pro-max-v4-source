package androidx.compose.foundation.layout;
/* compiled from: RowColumnMeasurePolicy.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\u001a\u0085\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;", "mainAxisMin", "", "crossAxisMin", "mainAxisMax", "crossAxisMax", "arrangementSpacingInt", "measureScope", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "startIndex", "endIndex", "crossAxisOffset", "", "currentLineIndex", "(Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;IIIIILandroidx/compose/ui/layout/MeasureScope;Ljava/util/List;[Landroidx/compose/ui/layout/Placeable;II[II)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RowColumnMeasurePolicyKt {
    public static final androidx.compose.ui.layout.MeasureResult measure(androidx.compose.foundation.layout.RowColumnMeasurePolicy r59, int r60, int r61, int r62, int r63, int r64, androidx.compose.ui.layout.MeasureScope r65, java.util.List<? extends androidx.compose.ui.layout.Measurable> r66, androidx.compose.ui.layout.Placeable[] r67, int r68, int r69, int[] r70, int r71) {
            r0 = r59
            r9 = r60
            r10 = r62
            r11 = r63
            r12 = r64
            r13 = r66
            r14 = r69
            long r7 = (long) r12
            int r15 = r14 - r68
            int[] r6 = new int[r15]
            r16 = 0
            r4 = r68
            r18 = r7
            r8 = r16
            r1 = 0
            r2 = 0
            r3 = 0
            r7 = 0
            r17 = 0
        L21:
            r20 = 0
            r21 = r6
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r4 >= r14) goto L121
            java.lang.Object r22 = r13.get(r4)
            r23 = r7
            r7 = r22
            androidx.compose.ui.layout.Measurable r7 = (androidx.compose.ui.layout.Measurable) r7
            r22 = r7
            androidx.compose.ui.layout.IntrinsicMeasurable r22 = (androidx.compose.ui.layout.IntrinsicMeasurable) r22
            androidx.compose.foundation.layout.RowColumnParentData r22 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r22)
            float r24 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r22)
            if (r17 != 0) goto L4c
            boolean r17 = androidx.compose.foundation.layout.RowColumnImplKt.isRelative(r22)
            if (r17 == 0) goto L49
            goto L4c
        L49:
            r17 = 0
            goto L4e
        L4c:
            r17 = 1
        L4e:
            int r25 = (r24 > r16 ? 1 : (r24 == r16 ? 0 : -1))
            if (r25 <= 0) goto L62
            float r8 = r8 + r24
            int r3 = r3 + 1
            r24 = r4
            r34 = r18
            r7 = r21
            r18 = r15
            r15 = r8
            r8 = 0
            goto L115
        L62:
            if (r11 != r6) goto L65
            goto L7b
        L65:
            if (r22 == 0) goto L7b
            androidx.compose.foundation.layout.FlowLayoutData r1 = r22.getFlowLayoutData()
            if (r1 == 0) goto L7b
            float r1 = r1.getFillCrossAxisFraction()
            float r5 = (float) r11
            float r1 = r1 * r5
            int r1 = java.lang.Math.round(r1)
            java.lang.Integer r20 = java.lang.Integer.valueOf(r1)
        L7b:
            int r5 = r10 - r2
            r1 = r67[r4]
            if (r1 != 0) goto Lda
            if (r20 == 0) goto L8a
            int r1 = r20.intValue()
            r24 = r1
            goto L8c
        L8a:
            r24 = 0
        L8c:
            if (r10 != r6) goto L92
            r22 = r6
            r6 = 0
            goto L99
        L92:
            r6 = 0
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r5, r6)
            r22 = r1
        L99:
            if (r20 == 0) goto La2
            int r1 = r20.intValue()
            r20 = r1
            goto La4
        La2:
            r20 = r11
        La4:
            r25 = 16
            r26 = 0
            r27 = 0
            r28 = 0
            r1 = r59
            r29 = r2
            r2 = r27
            r30 = r3
            r3 = r24
            r24 = r4
            r4 = r22
            r22 = r5
            r5 = r20
            r31 = r21
            r6 = r28
            r36 = r7
            r34 = r18
            r33 = r23
            r7 = r25
            r18 = r15
            r15 = r8
            r8 = r26
            long r1 = androidx.compose.foundation.layout.RowColumnMeasurePolicy.m706createConstraintsxF2OJ5Q$default(r1, r2, r3, r4, r5, r6, r7, r8)
            r3 = r36
            androidx.compose.ui.layout.Placeable r1 = r3.mo5175measureBRTryo0(r1)
            goto Leb
        Lda:
            r29 = r2
            r30 = r3
            r24 = r4
            r22 = r5
            r34 = r18
            r31 = r21
            r33 = r23
            r18 = r15
            r15 = r8
        Leb:
            int r2 = r0.mainAxisSize(r1)
            int r3 = r0.crossAxisSize(r1)
            int r4 = r24 - r68
            r7 = r31
            r7[r4] = r2
            int r5 = r22 - r2
            r8 = 0
            int r4 = kotlin.ranges.RangesKt.coerceAtLeast(r5, r8)
            int r4 = java.lang.Math.min(r12, r4)
            int r2 = r2 + r4
            r5 = r29
            int r2 = r2 + r5
            r5 = r33
            int r3 = java.lang.Math.max(r5, r3)
            r67[r24] = r1
            r23 = r3
            r1 = r4
            r3 = r30
        L115:
            int r4 = r24 + 1
            r6 = r7
            r8 = r15
            r15 = r18
            r7 = r23
            r18 = r34
            goto L21
        L121:
            r5 = r2
            r4 = r3
            r23 = r7
            r34 = r18
            r7 = r21
            r18 = r15
            r15 = r8
            r8 = 0
            if (r4 != 0) goto L13b
            int r2 = r5 - r1
            r13 = r2
            r31 = r7
            r5 = r8
            r14 = r9
            r7 = r23
            r2 = r0
            goto L493
        L13b:
            if (r10 == r6) goto L13f
            r12 = r10
            goto L140
        L13f:
            r12 = r9
        L140:
            int r3 = r4 + (-1)
            long r1 = (long) r3
            r31 = r7
            r6 = r34
            long r2 = r6 * r1
            int r1 = r12 - r5
            long r8 = (long) r1
            long r8 = r8 - r2
            r0 = 0
            long r8 = kotlin.ranges.RangesKt.coerceAtLeast(r8, r0)
            float r0 = (float) r8
            float r1 = r0 / r15
            r0 = r68
            r24 = r8
        L15a:
            java.lang.String r11 = "weightedSize "
            r64 = r11
            java.lang.String r11 = "weightUnitSpace "
            r21 = r11
            java.lang.String r11 = "totalWeight "
            r26 = r15
            java.lang.String r15 = "remainingToTarget "
            r27 = r11
            java.lang.String r11 = "arrangementSpacingTotal "
            r28 = r8
            java.lang.String r8 = "fixedSpace "
            java.lang.String r9 = "weightChildrenCount "
            r30 = r15
            java.lang.String r15 = "arrangementSpacingPx "
            r32 = r2
            java.lang.String r2 = "targetSpace "
            java.lang.String r3 = "mainAxisMin "
            if (r0 >= r14) goto L23b
            java.lang.Object r34 = r13.get(r0)
            androidx.compose.ui.layout.Measurable r34 = (androidx.compose.ui.layout.Measurable) r34
            androidx.compose.ui.layout.IntrinsicMeasurable r34 = (androidx.compose.ui.layout.IntrinsicMeasurable) r34
            androidx.compose.foundation.layout.RowColumnParentData r34 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r34)
            float r13 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r34)
            float r14 = r1 * r13
            int r2 = java.lang.Math.round(r14)     // Catch: java.lang.IllegalArgumentException -> L1a9
            long r2 = (long) r2
            long r24 = r24 - r2
            int r0 = r0 + 1
            r13 = r66
            r14 = r69
            r15 = r26
            r8 = r28
            r2 = r32
            goto L15a
        L1a9:
            r0 = move-exception
            r16 = r0
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r59 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r34 = r14
            java.lang.String r14 = "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax "
            r0.<init>(r14)
            java.lang.StringBuilder r10 = r0.append(r10)
            java.lang.StringBuilder r3 = r10.append(r3)
            r14 = r60
            java.lang.StringBuilder r3 = r3.append(r14)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.StringBuilder r2 = r2.append(r12)
            java.lang.StringBuilder r2 = r2.append(r15)
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.StringBuilder r2 = r2.append(r9)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.StringBuilder r2 = r2.append(r11)
            r3 = r32
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = r30
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = r28
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = r27
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = r26
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = r21
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = "itemWeight "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r13)
            r13 = r64
            r1.append(r13)
            r1 = r34
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r59
            r1.<init>(r0)
            r0 = r16
            java.lang.Exception r0 = (java.lang.Exception) r0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.lang.Throwable r0 = r1.initCause(r0)
            throw r0
        L23b:
            r14 = r60
            r13 = r64
            r40 = r21
            r39 = r26
            r41 = r27
            r37 = r28
            r42 = r30
            r26 = r32
            r34 = r6
            r43 = r23
            r0 = 0
            r7 = r68
            r6 = r69
        L254:
            if (r7 >= r6) goto L480
            r21 = r67[r7]
            if (r21 != 0) goto L431
            r6 = r66
            java.lang.Object r21 = r6.get(r7)
            r6 = r21
            androidx.compose.ui.layout.Measurable r6 = (androidx.compose.ui.layout.Measurable) r6
            r21 = r6
            androidx.compose.ui.layout.IntrinsicMeasurable r21 = (androidx.compose.ui.layout.IntrinsicMeasurable) r21
            androidx.compose.foundation.layout.RowColumnParentData r21 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r21)
            r64 = r6
            float r6 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r21)
            r23 = r2
            r44 = r13
            r2 = 2147483647(0x7fffffff, float:NaN)
            r13 = r63
            if (r13 != r2) goto L282
        L27d:
            r28 = r3
            r3 = r20
            goto L29b
        L282:
            if (r21 == 0) goto L27d
            androidx.compose.foundation.layout.FlowLayoutData r2 = r21.getFlowLayoutData()
            if (r2 == 0) goto L27d
            float r2 = r2.getFillCrossAxisFraction()
            r28 = r3
            float r3 = (float) r13
            float r2 = r2 * r3
            int r2 = java.lang.Math.round(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = r2
        L29b:
            int r2 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r2 <= 0) goto L425
            int r2 = kotlin.math.MathKt.getSign(r24)
            r30 = r4
            r29 = r5
            long r4 = (long) r2
            long r24 = r24 - r4
            float r5 = r1 * r6
            int r4 = java.lang.Math.round(r5)
            int r4 = r4 + r2
            r32 = r1
            r1 = 0
            int r4 = java.lang.Math.max(r1, r4)
            boolean r1 = androidx.compose.foundation.layout.RowColumnImplKt.getFill(r21)     // Catch: java.lang.IllegalArgumentException -> L34c
            if (r1 == 0) goto L2c6
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r1) goto L2c9
            r19 = r4
            goto L2cb
        L2c6:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L2c9:
            r19 = 0
        L2cb:
            if (r3 == 0) goto L2d2
            int r21 = r3.intValue()     // Catch: java.lang.IllegalArgumentException -> L34c
            goto L2d4
        L2d2:
            r21 = 0
        L2d4:
            if (r3 == 0) goto L2db
            int r33 = r3.intValue()     // Catch: java.lang.IllegalArgumentException -> L34c
            goto L2dd
        L2db:
            r33 = r13
        L2dd:
            r36 = 1
            r45 = r32
            r32 = r1
            r1 = r59
            r48 = r2
            r49 = r23
            r46 = r26
            r2 = r19
            r50 = r3
            r51 = r28
            r3 = r21
            r19 = r4
            r52 = r30
            r53 = r5
            r13 = r29
            r5 = r33
            r54 = r6
            r21 = r8
            r23 = r11
            r26 = r32
            r11 = r64
            r64 = r9
            r8 = r34
            r6 = r36
            long r1 = r1.mo596createConstraintsxF2OJ5Q(r2, r3, r4, r5, r6)     // Catch: java.lang.IllegalArgumentException -> L34a
            androidx.compose.ui.layout.Placeable r1 = r11.mo5175measureBRTryo0(r1)
            r2 = r59
            int r3 = r2.mainAxisSize(r1)
            int r4 = r2.crossAxisSize(r1)
            int r5 = r7 - r68
            r31[r5] = r3
            int r0 = r0 + r3
            r3 = r43
            int r43 = java.lang.Math.max(r3, r4)
            r67[r7] = r1
            r6 = r64
            r35 = r21
            r34 = r23
            r29 = r37
            r1 = r39
            r23 = r40
            r32 = r41
            r33 = r42
            r21 = r44
            r19 = r45
            r27 = r46
            r5 = r49
            r4 = r51
            r11 = r52
            goto L45a
        L34a:
            r0 = move-exception
            goto L36b
        L34c:
            r0 = move-exception
            r48 = r2
            r50 = r3
            r19 = r4
            r53 = r5
            r54 = r6
            r21 = r8
            r64 = r9
            r49 = r23
            r46 = r26
            r51 = r28
            r13 = r29
            r52 = r30
            r45 = r32
            r8 = r34
            r23 = r11
        L36b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax "
            r2.<init>(r3)
            java.lang.StringBuilder r3 = r2.append(r10)
            r4 = r51
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r14)
            r5 = r49
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.StringBuilder r3 = r3.append(r12)
            java.lang.StringBuilder r3 = r3.append(r15)
            java.lang.StringBuilder r3 = r3.append(r8)
            r6 = r64
            java.lang.StringBuilder r3 = r3.append(r6)
            r11 = r52
            java.lang.StringBuilder r3 = r3.append(r11)
            r4 = r21
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r13)
            r4 = r23
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r46
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r42
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r37
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r41
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r39
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r40
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r45
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = "weight "
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r54
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r44
            r3.append(r4)
            r3 = r53
            java.lang.StringBuilder r3 = r2.append(r3)
            java.lang.String r4 = "crossAxisDesiredSize "
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r50
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = "remainderUnit "
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r48
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = "childMainAxisSize "
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r19
            r3.append(r4)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            java.lang.Exception r0 = (java.lang.Exception) r0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.lang.Throwable r0 = r1.initCause(r0)
            throw r0
        L425:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "All weights <= 0 should have placeables"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L431:
            r19 = r1
            r6 = r9
            r21 = r13
            r27 = r26
            r29 = r37
            r1 = r39
            r23 = r40
            r32 = r41
            r33 = r42
            r26 = 2147483647(0x7fffffff, float:NaN)
            r13 = r5
            r5 = r2
            r2 = r59
            r55 = r4
            r4 = r3
            r3 = r43
            r56 = r11
            r11 = r55
            r57 = r34
            r35 = r8
            r34 = r56
            r8 = r57
        L45a:
            int r7 = r7 + 1
            r39 = r1
            r3 = r4
            r2 = r5
            r4 = r11
            r5 = r13
            r1 = r19
            r13 = r21
            r40 = r23
            r26 = r27
            r37 = r29
            r41 = r32
            r42 = r33
            r11 = r34
            r55 = r6
            r6 = r69
            r56 = r8
            r9 = r55
            r8 = r35
            r34 = r56
            goto L254
        L480:
            r2 = r59
            r13 = r5
            r27 = r26
            r3 = r43
            long r0 = (long) r0
            long r0 = r0 + r27
            int r0 = (int) r0
            int r1 = r10 - r13
            r4 = 0
            int r5 = kotlin.ranges.RangesKt.coerceIn(r0, r4, r1)
            r7 = r3
        L493:
            if (r17 == 0) goto L4dc
            r3 = r68
            r11 = r69
            r0 = 0
            r1 = 0
        L49b:
            if (r3 >= r11) goto L4da
            r4 = r67[r3]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            androidx.compose.foundation.layout.RowColumnParentData r6 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r4)
            androidx.compose.foundation.layout.CrossAxisAlignment r6 = androidx.compose.foundation.layout.RowColumnImplKt.getCrossAxisAlignment(r6)
            if (r6 == 0) goto L4b1
            java.lang.Integer r6 = r6.calculateAlignmentLinePosition$foundation_layout_release(r4)
            goto L4b3
        L4b1:
            r6 = r20
        L4b3:
            if (r6 == 0) goto L4d7
            r8 = r6
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            int r4 = r2.crossAxisSize(r4)
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r8 == r9) goto L4c9
            int r6 = r6.intValue()
            goto L4ca
        L4c9:
            r6 = 0
        L4ca:
            int r0 = java.lang.Math.max(r0, r6)
            if (r8 == r9) goto L4d1
            goto L4d2
        L4d1:
            r8 = r4
        L4d2:
            int r4 = r4 - r8
            int r1 = java.lang.Math.max(r1, r4)
        L4d7:
            int r3 = r3 + 1
            goto L49b
        L4da:
            r4 = r0
            goto L4e0
        L4dc:
            r11 = r69
            r1 = 0
            r4 = 0
        L4e0:
            int r13 = r13 + r5
            r0 = 0
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r13, r0)
            int r6 = java.lang.Math.max(r3, r14)
            int r1 = r1 + r4
            r3 = r61
            int r1 = java.lang.Math.max(r3, r1)
            int r7 = java.lang.Math.max(r7, r1)
            r1 = r18
            int[] r5 = new int[r1]
            r3 = r0
        L4fa:
            if (r3 >= r1) goto L501
            r5[r3] = r0
            int r3 = r3 + 1
            goto L4fa
        L501:
            r3 = r65
            r8 = r31
            r2.populateMainAxisPositions(r6, r8, r5, r3)
            r1 = r59
            r2 = r67
            r8 = r70
            r9 = r71
            r10 = r68
            r11 = r69
            androidx.compose.ui.layout.MeasureResult r0 = r1.placeHelper(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.layout.MeasureResult measure$default(androidx.compose.foundation.layout.RowColumnMeasurePolicy r15, int r16, int r17, int r18, int r19, int r20, androidx.compose.ui.layout.MeasureScope r21, java.util.List r22, androidx.compose.ui.layout.Placeable[] r23, int r24, int r25, int[] r26, int r27, int r28, java.lang.Object r29) {
            r0 = r28
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L9
            r1 = 0
            r13 = r1
            goto Lb
        L9:
            r13 = r26
        Lb:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L12
            r0 = 0
            r14 = r0
            goto L14
        L12:
            r14 = r27
        L14:
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            androidx.compose.ui.layout.MeasureResult r0 = measure(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
    }
}
