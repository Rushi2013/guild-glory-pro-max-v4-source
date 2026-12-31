package androidx.compose.ui.input.pointer;
/* compiled from: PointerInputTestUtil.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\n\u001a@\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0000\u001aD\u0010\u000b\u001a\u00020\f*\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\rj\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aL\u0010\u0016\u001a\u00020\f*\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\rj\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001aX\u0010\u001a\u001a\u00020\f*\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\rj\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\u0012\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u001c\"\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001aR\u0010\u001a\u001a\u00020\f*\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\rj\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001f\u001a(\u0010 \u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020\u0006H\u0000\u001a(\u0010#\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0000\u001a\u0014\u0010$\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000*<\b\u0000\u0010%\"\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\r2\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, d2 = {"down", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "id", "", "durationMillis", "x", "", "y", "historicalData", "", "Landroidx/compose/ui/input/pointer/HistoricalChange;", "invokeOverAllPasses", "", "Lkotlin/Function3;", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/input/pointer/PointerInputHandler;", "pointerEvent", "size", "invokeOverAllPasses-H0pRuoY", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/PointerEvent;J)V", "invokeOverPass", "pointerEventPass", "invokeOverPass-hUlJWOE", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "invokeOverPasses", "pointerEventPasses", "", "invokeOverPasses-hUlJWOE", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/PointerEvent;[Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/PointerEvent;Ljava/util/List;J)V", "moveBy", "dx", "dy", "moveTo", "up", "PointerInputHandler", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerInputTestUtilKt {
    public static final androidx.compose.ui.input.pointer.PointerInputChange down(long r25, long r27, float r29, float r30, java.util.List<androidx.compose.ui.input.pointer.HistoricalChange> r31) {
            r3 = r27
            r9 = r27
            androidx.compose.ui.input.pointer.PointerInputChange r24 = new androidx.compose.ui.input.pointer.PointerInputChange
            r0 = r24
            long r1 = androidx.compose.ui.input.pointer.PointerId.m5026constructorimpl(r25)
            long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r29, r30)
            long r11 = androidx.compose.ui.geometry.OffsetKt.Offset(r29, r30)
            r18 = 1536(0x600, float:2.152E-42)
            r19 = 0
            r7 = 1
            r8 = 1065353216(0x3f800000, float:1.0)
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r0.<init>(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16, r18, r19)
            r0 = r31
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L4e
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L30
            goto L4e
        L30:
            r22 = 767(0x2ff, float:1.075E-42)
            r23 = 0
            r6 = 0
            r8 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r5 = r24
            r19 = r31
            androidx.compose.ui.input.pointer.PointerInputChange r0 = androidx.compose.ui.input.pointer.PointerInputChange.m5035copyOHpmEuE$default(r5, r6, r8, r10, r12, r13, r15, r17, r18, r19, r20, r22, r23)
            return r0
        L4e:
            return r24
    }

    public static /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange down$default(long r7, long r9, float r11, float r12, java.util.List r13, int r14, java.lang.Object r15) {
            r15 = r14 & 2
            if (r15 == 0) goto L6
            r9 = 0
        L6:
            r2 = r9
            r9 = r14 & 4
            r10 = 0
            if (r9 == 0) goto Le
            r4 = r10
            goto Lf
        Le:
            r4 = r11
        Lf:
            r9 = r14 & 8
            if (r9 == 0) goto L15
            r5 = r10
            goto L16
        L15:
            r5 = r12
        L16:
            r9 = r14 & 16
            if (r9 == 0) goto L1b
            r13 = 0
        L1b:
            r6 = r13
            r0 = r7
            androidx.compose.ui.input.pointer.PointerInputChange r7 = down(r0, r2, r4, r5, r6)
            return r7
    }

    /* renamed from: invokeOverAllPasses-H0pRuoY  reason: not valid java name */
    public static final void m5097invokeOverAllPassesH0pRuoY(kotlin.jvm.functions.Function3<? super androidx.compose.ui.input.pointer.PointerEvent, ? super androidx.compose.ui.input.pointer.PointerEventPass, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r3, androidx.compose.ui.input.pointer.PointerEvent r4, long r5) {
            r0 = 3
            androidx.compose.ui.input.pointer.PointerEventPass[] r0 = new androidx.compose.ui.input.pointer.PointerEventPass[r0]
            r1 = 0
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            r0[r1] = r2
            r1 = 1
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            r0[r1] = r2
            r1 = 2
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r0[r1] = r2
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            m5101invokeOverPasseshUlJWOE(r3, r4, r0, r5)
            return
    }

    /* renamed from: invokeOverAllPasses-H0pRuoY$default  reason: not valid java name */
    public static /* synthetic */ void m5098invokeOverAllPassesH0pRuoY$default(kotlin.jvm.functions.Function3 r0, androidx.compose.ui.input.pointer.PointerEvent r1, long r2, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r2 = 2147483647(0x7fffffff, float:NaN)
            long r2 = androidx.compose.ui.unit.IntSizeKt.IntSize(r2, r2)
        Lb:
            m5097invokeOverAllPassesH0pRuoY(r0, r1, r2)
            return
    }

    /* renamed from: invokeOverPass-hUlJWOE  reason: not valid java name */
    public static final void m5099invokeOverPasshUlJWOE(kotlin.jvm.functions.Function3<? super androidx.compose.ui.input.pointer.PointerEvent, ? super androidx.compose.ui.input.pointer.PointerEventPass, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r0, androidx.compose.ui.input.pointer.PointerEvent r1, androidx.compose.ui.input.pointer.PointerEventPass r2, long r3) {
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            m5101invokeOverPasseshUlJWOE(r0, r1, r2, r3)
            return
    }

    /* renamed from: invokeOverPass-hUlJWOE$default  reason: not valid java name */
    public static /* synthetic */ void m5100invokeOverPasshUlJWOE$default(kotlin.jvm.functions.Function3 r0, androidx.compose.ui.input.pointer.PointerEvent r1, androidx.compose.ui.input.pointer.PointerEventPass r2, long r3, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r3 = 2147483647(0x7fffffff, float:NaN)
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r3)
        Lb:
            m5099invokeOverPasshUlJWOE(r0, r1, r2, r3)
            return
    }

    /* renamed from: invokeOverPasses-hUlJWOE  reason: not valid java name */
    public static final void m5101invokeOverPasseshUlJWOE(kotlin.jvm.functions.Function3<? super androidx.compose.ui.input.pointer.PointerEvent, ? super androidx.compose.ui.input.pointer.PointerEventPass, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r4, androidx.compose.ui.input.pointer.PointerEvent r5, java.util.List<? extends androidx.compose.ui.input.pointer.PointerEventPass> r6, long r7) {
            java.util.List r0 = r5.getChanges()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L39
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2d
            int r0 = r6.size()
            r1 = 0
        L1a:
            if (r1 >= r0) goto L2c
            java.lang.Object r2 = r6.get(r1)
            androidx.compose.ui.input.pointer.PointerEventPass r2 = (androidx.compose.ui.input.pointer.PointerEventPass) r2
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r7)
            r4.invoke(r5, r2, r3)
            int r1 = r1 + 1
            goto L1a
        L2c:
            return
        L2d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "invokeOverPasses called with no passes"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L39:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "invokeOverPasses called with no changes"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    /* renamed from: invokeOverPasses-hUlJWOE  reason: not valid java name */
    public static final void m5102invokeOverPasseshUlJWOE(kotlin.jvm.functions.Function3<? super androidx.compose.ui.input.pointer.PointerEvent, ? super androidx.compose.ui.input.pointer.PointerEventPass, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r0, androidx.compose.ui.input.pointer.PointerEvent r1, androidx.compose.ui.input.pointer.PointerEventPass[] r2, long r3) {
            java.util.List r2 = kotlin.collections.ArraysKt.toList(r2)
            m5101invokeOverPasseshUlJWOE(r0, r1, r2, r3)
            return
    }

    /* renamed from: invokeOverPasses-hUlJWOE$default  reason: not valid java name */
    public static /* synthetic */ void m5103invokeOverPasseshUlJWOE$default(kotlin.jvm.functions.Function3 r0, androidx.compose.ui.input.pointer.PointerEvent r1, java.util.List r2, long r3, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r3 = 2147483647(0x7fffffff, float:NaN)
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r3)
        Lb:
            m5101invokeOverPasseshUlJWOE(r0, r1, r2, r3)
            return
    }

    /* renamed from: invokeOverPasses-hUlJWOE$default  reason: not valid java name */
    public static /* synthetic */ void m5104invokeOverPasseshUlJWOE$default(kotlin.jvm.functions.Function3 r0, androidx.compose.ui.input.pointer.PointerEvent r1, androidx.compose.ui.input.pointer.PointerEventPass[] r2, long r3, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r3 = 2147483647(0x7fffffff, float:NaN)
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r3)
        Lb:
            m5102invokeOverPasseshUlJWOE(r0, r1, r2, r3)
            return
    }

    public static final androidx.compose.ui.input.pointer.PointerInputChange moveBy(androidx.compose.ui.input.pointer.PointerInputChange r21, long r22, float r24, float r25) {
            long r1 = r21.m5044getIdJ3iCeTQ()
            long r9 = r21.getUptimeMillis()
            boolean r13 = r21.getPressed()
            long r11 = r21.m5046getPositionF1C5BW0()
            long r3 = r21.getUptimeMillis()
            long r3 = r3 + r22
            long r5 = r21.m5046getPositionF1C5BW0()
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r0 = r0 + r24
            long r5 = r21.m5046getPositionF1C5BW0()
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            float r5 = r5 + r25
            long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r5)
            androidx.compose.ui.input.pointer.PointerInputChange r20 = new androidx.compose.ui.input.pointer.PointerInputChange
            r0 = r20
            r18 = 1536(0x600, float:2.152E-42)
            r19 = 0
            r7 = 1
            r8 = 1065353216(0x3f800000, float:1.0)
            r14 = 0
            r15 = 0
            r16 = 0
            r0.<init>(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16, r18, r19)
            return r20
    }

    public static /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange moveBy$default(androidx.compose.ui.input.pointer.PointerInputChange r1, long r2, float r4, float r5, int r6, java.lang.Object r7) {
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r4 = r0
        L6:
            r6 = r6 & 4
            if (r6 == 0) goto Lb
            r5 = r0
        Lb:
            androidx.compose.ui.input.pointer.PointerInputChange r1 = moveBy(r1, r2, r4, r5)
            return r1
    }

    public static final androidx.compose.ui.input.pointer.PointerInputChange moveTo(androidx.compose.ui.input.pointer.PointerInputChange r21, long r22, float r24, float r25) {
            r3 = r22
            long r1 = r21.m5044getIdJ3iCeTQ()
            long r9 = r21.getUptimeMillis()
            boolean r13 = r21.getPressed()
            long r11 = r21.m5046getPositionF1C5BW0()
            long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r24, r25)
            androidx.compose.ui.input.pointer.PointerInputChange r20 = new androidx.compose.ui.input.pointer.PointerInputChange
            r0 = r20
            r18 = 1536(0x600, float:2.152E-42)
            r19 = 0
            r7 = 1
            r8 = 1065353216(0x3f800000, float:1.0)
            r14 = 0
            r15 = 0
            r16 = 0
            r0.<init>(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16, r18, r19)
            return r20
    }

    public static /* synthetic */ androidx.compose.ui.input.pointer.PointerInputChange moveTo$default(androidx.compose.ui.input.pointer.PointerInputChange r1, long r2, float r4, float r5, int r6, java.lang.Object r7) {
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r4 = r0
        L6:
            r6 = r6 & 4
            if (r6 == 0) goto Lb
            r5 = r0
        Lb:
            androidx.compose.ui.input.pointer.PointerInputChange r1 = moveTo(r1, r2, r4, r5)
            return r1
    }

    public static final androidx.compose.ui.input.pointer.PointerInputChange up(androidx.compose.ui.input.pointer.PointerInputChange r21, long r22) {
            r3 = r22
            long r1 = r21.m5044getIdJ3iCeTQ()
            long r9 = r21.getUptimeMillis()
            boolean r13 = r21.getPressed()
            long r11 = r21.m5046getPositionF1C5BW0()
            long r5 = r21.m5046getPositionF1C5BW0()
            androidx.compose.ui.input.pointer.PointerInputChange r20 = new androidx.compose.ui.input.pointer.PointerInputChange
            r0 = r20
            r18 = 1536(0x600, float:2.152E-42)
            r19 = 0
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r14 = 0
            r15 = 0
            r16 = 0
            r0.<init>(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16, r18, r19)
            return r20
    }
}
