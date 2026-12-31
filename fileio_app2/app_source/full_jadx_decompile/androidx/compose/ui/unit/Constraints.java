package androidx.compose.ui.unit;
/* compiled from: Constraints.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 02\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010#\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b+\u0010\tJ\u000f\u0010,\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/R\u0015\u0010\u0006\u001a\u00020\u00078Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\rR\u001a\u0010\u0017\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\rR\u0011\u0010\u001a\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tR\u0011\u0010\u001c\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\tR\u0011\u0010\u001e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\tR\u0011\u0010 \u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\"\u0010\u0012\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00061"}, d2 = {"Landroidx/compose/ui/unit/Constraints;", "", "value", "", "constructor-impl", "(J)J", "focusIndex", "", "getFocusIndex-impl", "(J)I", "hasBoundedHeight", "", "getHasBoundedHeight-impl", "(J)Z", "hasBoundedWidth", "getHasBoundedWidth-impl", "hasFixedHeight", "getHasFixedHeight$annotations", "()V", "getHasFixedHeight-impl", "hasFixedWidth", "getHasFixedWidth$annotations", "getHasFixedWidth-impl", "isZero", "isZero$annotations", "isZero-impl", "maxHeight", "getMaxHeight-impl", "maxWidth", "getMaxWidth-impl", "minHeight", "getMinHeight-impl", "minWidth", "getMinWidth-impl", "getValue$annotations", "copy", "copy-Zbe2FdA", "(JIIII)J", "equals", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "Companion", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Constraints {
    public static final androidx.compose.ui.unit.Constraints.Companion Companion = null;
    public static final int Infinity = Integer.MAX_VALUE;
    private final long value;

    /* compiled from: Constraints.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J5\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\fJ%\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0016J?\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/unit/Constraints$Companion;", "", "()V", "Infinity", "", "fitPrioritizingHeight", "Landroidx/compose/ui/unit/Constraints;", "minWidth", "maxWidth", "minHeight", "maxHeight", "fitPrioritizingHeight-Zbe2FdA", "(IIII)J", "fitPrioritizingWidth", "fitPrioritizingWidth-Zbe2FdA", "fixed", "width", "height", "fixed-JhjzzOo", "(II)J", "fixedHeight", "fixedHeight-OenEA2s", "(I)J", "fixedWidth", "fixedWidth-OenEA2s", "restrictConstraints", "prioritizeWidth", "", "restrictConstraints-xF2OJ5Q", "(IIIIZ)J", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: restrictConstraints-xF2OJ5Q$default  reason: not valid java name */
        public static /* synthetic */ long m6259restrictConstraintsxF2OJ5Q$default(androidx.compose.ui.unit.Constraints.Companion r6, int r7, int r8, int r9, int r10, boolean r11, int r12, java.lang.Object r13) {
                r12 = r12 & 16
                if (r12 == 0) goto L5
                r11 = 1
            L5:
                r5 = r11
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                long r6 = r0.m6265restrictConstraintsxF2OJ5Q(r1, r2, r3, r4, r5)
                return r6
        }

        /* renamed from: fitPrioritizingHeight-Zbe2FdA  reason: not valid java name */
        public final long m6260fitPrioritizingHeightZbe2FdA(int r3, int r4, int r5, int r6) {
                r2 = this;
                r0 = 262142(0x3fffe, float:3.67339E-40)
                int r5 = java.lang.Math.min(r5, r0)
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r6 != r1) goto Le
                r6 = r1
                goto L12
            Le:
                int r6 = java.lang.Math.min(r6, r0)
            L12:
                if (r6 != r1) goto L16
                r0 = r5
                goto L17
            L16:
                r0 = r6
            L17:
                int r0 = androidx.compose.ui.unit.ConstraintsKt.access$maxAllowedForSize(r0)
                if (r4 != r1) goto L1e
                goto L22
            L1e:
                int r1 = java.lang.Math.min(r0, r4)
            L22:
                int r3 = java.lang.Math.min(r0, r3)
                long r3 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r3, r1, r5, r6)
                return r3
        }

        /* renamed from: fitPrioritizingWidth-Zbe2FdA  reason: not valid java name */
        public final long m6261fitPrioritizingWidthZbe2FdA(int r3, int r4, int r5, int r6) {
                r2 = this;
                r0 = 262142(0x3fffe, float:3.67339E-40)
                int r3 = java.lang.Math.min(r3, r0)
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r4 != r1) goto Le
                r4 = r1
                goto L12
            Le:
                int r4 = java.lang.Math.min(r4, r0)
            L12:
                if (r4 != r1) goto L16
                r0 = r3
                goto L17
            L16:
                r0 = r4
            L17:
                int r0 = androidx.compose.ui.unit.ConstraintsKt.access$maxAllowedForSize(r0)
                if (r6 != r1) goto L1e
                goto L22
            L1e:
                int r1 = java.lang.Math.min(r0, r6)
            L22:
                int r5 = java.lang.Math.min(r0, r5)
                long r3 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r3, r4, r5, r1)
                return r3
        }

        /* renamed from: fixed-JhjzzOo  reason: not valid java name */
        public final long m6262fixedJhjzzOo(int r3, int r4) {
                r2 = this;
                if (r3 < 0) goto L6
                if (r4 < 0) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                if (r0 != 0) goto L2c
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "width("
                r0.<init>(r1)
                java.lang.StringBuilder r0 = r0.append(r3)
                java.lang.String r1 = ") and height("
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r4)
                java.lang.String r1 = ") must be >= 0"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                androidx.compose.ui.unit.InlineClassHelperKt.throwIllegalArgumentException(r0)
            L2c:
                long r3 = androidx.compose.ui.unit.ConstraintsKt.createConstraints(r3, r3, r4, r4)
                return r3
        }

        /* renamed from: fixedHeight-OenEA2s  reason: not valid java name */
        public final long m6263fixedHeightOenEA2s(int r4) {
                r3 = this;
                r0 = 0
                if (r4 < 0) goto L5
                r1 = 1
                goto L6
            L5:
                r1 = r0
            L6:
                if (r1 != 0) goto L20
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "height("
                r1.<init>(r2)
                java.lang.StringBuilder r1 = r1.append(r4)
                java.lang.String r2 = ") must be >= 0"
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                androidx.compose.ui.unit.InlineClassHelperKt.throwIllegalArgumentException(r1)
            L20:
                r1 = 2147483647(0x7fffffff, float:NaN)
                long r0 = androidx.compose.ui.unit.ConstraintsKt.createConstraints(r0, r1, r4, r4)
                return r0
        }

        /* renamed from: fixedWidth-OenEA2s  reason: not valid java name */
        public final long m6264fixedWidthOenEA2s(int r4) {
                r3 = this;
                r0 = 0
                if (r4 < 0) goto L5
                r1 = 1
                goto L6
            L5:
                r1 = r0
            L6:
                if (r1 != 0) goto L21
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "width("
                r1.<init>(r2)
                java.lang.StringBuilder r1 = r1.append(r4)
                java.lang.String r2 = ") must be >= 0"
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                androidx.compose.ui.unit.InlineClassHelperKt.throwIllegalArgumentException(r1)
            L21:
                r1 = 2147483647(0x7fffffff, float:NaN)
                long r0 = androidx.compose.ui.unit.ConstraintsKt.createConstraints(r4, r4, r0, r1)
                return r0
        }

        @kotlin.Deprecated(message = "Replace with fitPrioritizingWidth", replaceWith = @kotlin.ReplaceWith(expression = "Constraints.fitPrioritizingWidth(minWidth, maxWidth, minHeight, maxHeight)", imports = {}))
        /* renamed from: restrictConstraints-xF2OJ5Q  reason: not valid java name */
        public final long m6265restrictConstraintsxF2OJ5Q(int r1, int r2, int r3, int r4, boolean r5) {
                r0 = this;
                if (r5 == 0) goto L7
                long r1 = r0.m6261fitPrioritizingWidthZbe2FdA(r1, r2, r3, r4)
                goto Lb
            L7:
                long r1 = r0.m6260fitPrioritizingHeightZbe2FdA(r1, r2, r3, r4)
            Lb:
                return r1
        }
    }

    static {
            androidx.compose.ui.unit.Constraints$Companion r0 = new androidx.compose.ui.unit.Constraints$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.unit.Constraints.Companion = r0
            return
    }

    private /* synthetic */ Constraints(long r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.unit.Constraints m6240boximpl(long r1) {
            androidx.compose.ui.unit.Constraints r0 = new androidx.compose.ui.unit.Constraints
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m6241constructorimpl(long r0) {
            return r0
    }

    /* renamed from: copy-Zbe2FdA  reason: not valid java name */
    public static final long m6242copyZbe2FdA(long r3, int r5, int r6, int r7, int r8) {
            r3 = 1
            r4 = 0
            if (r7 < 0) goto L8
            if (r5 < 0) goto L8
            r0 = r3
            goto L9
        L8:
            r0 = r4
        L9:
            if (r0 != 0) goto L2d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "minHeight("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r1 = ") and minWidth("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = ") must be >= 0"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.unit.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L2d:
            if (r6 < r5) goto L31
            r0 = r3
            goto L32
        L31:
            r0 = r4
        L32:
            r1 = 41
            if (r0 != 0) goto L56
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "maxWidth("
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r2 = ") must be >= minWidth("
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.unit.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L56:
            if (r8 < r7) goto L59
            goto L5a
        L59:
            r3 = r4
        L5a:
            if (r3 != 0) goto L7c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "maxHeight("
            r3.<init>(r4)
            java.lang.StringBuilder r3 = r3.append(r8)
            java.lang.String r4 = ") must be >= minHeight("
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r7)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            androidx.compose.ui.unit.InlineClassHelperKt.throwIllegalArgumentException(r3)
        L7c:
            long r3 = androidx.compose.ui.unit.ConstraintsKt.createConstraints(r5, r6, r7, r8)
            return r3
    }

    /* renamed from: copy-Zbe2FdA$default  reason: not valid java name */
    public static /* synthetic */ long m6243copyZbe2FdA$default(long r6, int r8, int r9, int r10, int r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L8
            int r8 = m6254getMinWidthimpl(r6)
        L8:
            r2 = r8
            r8 = r12 & 2
            if (r8 == 0) goto L11
            int r9 = m6252getMaxWidthimpl(r6)
        L11:
            r3 = r9
            r8 = r12 & 4
            if (r8 == 0) goto L1a
            int r10 = m6253getMinHeightimpl(r6)
        L1a:
            r4 = r10
            r8 = r12 & 8
            if (r8 == 0) goto L23
            int r11 = m6251getMaxHeightimpl(r6)
        L23:
            r5 = r11
            r0 = r6
            long r6 = m6242copyZbe2FdA(r0, r2, r3, r4, r5)
            return r6
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m6244equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.ui.unit.Constraints
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.unit.Constraints r6 = (androidx.compose.ui.unit.Constraints) r6
            long r2 = r6.m6258unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m6245equalsimpl0(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    /* renamed from: getFocusIndex-impl  reason: not valid java name */
    private static final int m6246getFocusIndeximpl(long r2) {
            r0 = 3
            long r2 = r2 & r0
            int r2 = (int) r2
            return r2
    }

    /* renamed from: getHasBoundedHeight-impl  reason: not valid java name */
    public static final boolean m6247getHasBoundedHeightimpl(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r1 = r1 + r0
            int r0 = 18 - r1
            int r0 = r2 << r0
            int r0 = r0 - r2
            int r1 = r1 + 46
            long r3 = r3 >> r1
            int r3 = (int) r3
            r3 = r3 & r0
            if (r3 == 0) goto L1b
            goto L1c
        L1b:
            r2 = 0
        L1c:
            return r2
    }

    /* renamed from: getHasBoundedWidth-impl  reason: not valid java name */
    public static final boolean m6248getHasBoundedWidthimpl(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r1 = r1 + r0
            int r1 = r1 + 13
            int r0 = r2 << r1
            int r0 = r0 - r2
            r1 = 33
            long r3 = r3 >> r1
            int r3 = (int) r3
            r3 = r3 & r0
            if (r3 == 0) goto L1b
            goto L1c
        L1b:
            r2 = 0
        L1c:
            return r2
    }

    public static /* synthetic */ void getHasFixedHeight$annotations() {
            return
    }

    /* renamed from: getHasFixedHeight-impl  reason: not valid java name */
    public static final boolean m6249getHasFixedHeightimpl(long r5) {
            r0 = 3
            long r0 = r0 & r5
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r1 = r1 + r0
            int r0 = 18 - r1
            int r0 = r2 << r0
            int r0 = r0 - r2
            int r3 = r1 + 15
            long r3 = r5 >> r3
            int r3 = (int) r3
            r3 = r3 & r0
            int r1 = r1 + 46
            long r5 = r5 >> r1
            int r5 = (int) r5
            r5 = r5 & r0
            if (r5 != 0) goto L24
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L25
        L24:
            int r5 = r5 - r2
        L25:
            if (r3 != r5) goto L28
            goto L29
        L28:
            r2 = 0
        L29:
            return r2
    }

    public static /* synthetic */ void getHasFixedWidth$annotations() {
            return
    }

    /* renamed from: getHasFixedWidth-impl  reason: not valid java name */
    public static final boolean m6250getHasFixedWidthimpl(long r5) {
            r0 = 3
            long r0 = r0 & r5
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r3 = 2
            r0 = r0 & r3
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r1 = r1 + r0
            int r1 = r1 + 13
            int r0 = r2 << r1
            int r0 = r0 - r2
            long r3 = r5 >> r3
            int r1 = (int) r3
            r1 = r1 & r0
            r3 = 33
            long r5 = r5 >> r3
            int r5 = (int) r5
            r5 = r5 & r0
            if (r5 != 0) goto L22
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L23
        L22:
            int r5 = r5 - r2
        L23:
            if (r1 != r5) goto L26
            goto L27
        L26:
            r2 = 0
        L27:
            return r2
    }

    /* renamed from: getMaxHeight-impl  reason: not valid java name */
    public static final int m6251getMaxHeightimpl(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r1 = r1 + r0
            int r0 = 18 - r1
            int r0 = r2 << r0
            int r0 = r0 - r2
            int r1 = r1 + 46
            long r3 = r3 >> r1
            int r3 = (int) r3
            r3 = r3 & r0
            if (r3 != 0) goto L1e
            r3 = 2147483647(0x7fffffff, float:NaN)
            goto L1f
        L1e:
            int r3 = r3 - r2
        L1f:
            return r3
    }

    /* renamed from: getMaxWidth-impl  reason: not valid java name */
    public static final int m6252getMaxWidthimpl(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r1 = r1 + r0
            int r1 = r1 + 13
            int r0 = r2 << r1
            int r0 = r0 - r2
            r1 = 33
            long r3 = r3 >> r1
            int r3 = (int) r3
            r3 = r3 & r0
            if (r3 != 0) goto L1e
            r3 = 2147483647(0x7fffffff, float:NaN)
            goto L1f
        L1e:
            int r3 = r3 - r2
        L1f:
            return r3
    }

    /* renamed from: getMinHeight-impl  reason: not valid java name */
    public static final int m6253getMinHeightimpl(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r1 = r1 + r0
            int r0 = 18 - r1
            int r0 = r2 << r0
            int r0 = r0 - r2
            int r1 = r1 + 15
            long r3 = r3 >> r1
            int r3 = (int) r3
            r3 = r3 & r0
            return r3
    }

    /* renamed from: getMinWidth-impl  reason: not valid java name */
    public static final int m6254getMinWidthimpl(long r4) {
            r0 = 3
            long r0 = r0 & r4
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r3 = 2
            r0 = r0 & r3
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r1 = r1 + r0
            int r1 = r1 + 13
            int r0 = r2 << r1
            int r0 = r0 - r2
            long r4 = r4 >> r3
            int r4 = (int) r4
            r4 = r4 & r0
            return r4
    }

    public static /* synthetic */ void getValue$annotations() {
            return
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m6255hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public static /* synthetic */ void isZero$annotations() {
            return
    }

    /* renamed from: isZero-impl  reason: not valid java name */
    public static final boolean m6256isZeroimpl(long r5) {
            r0 = 3
            long r0 = r0 & r5
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r1 = r1 + r0
            r0 = 33
            long r3 = r5 >> r0
            int r0 = (int) r3
            int r3 = r1 + 13
            int r3 = r2 << r3
            int r3 = r3 - r2
            r0 = r0 & r3
            int r0 = r0 - r2
            if (r0 != 0) goto L1d
            return r2
        L1d:
            int r0 = r1 + 46
            long r5 = r5 >> r0
            int r5 = (int) r5
            int r6 = 18 - r1
            int r6 = r2 << r6
            int r6 = r6 - r2
            r5 = r5 & r6
            int r5 = r5 - r2
            if (r5 != 0) goto L2b
            goto L2c
        L2b:
            r2 = 0
        L2c:
            return r2
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m6257toStringimpl(long r4) {
            int r0 = m6252getMaxWidthimpl(r4)
            java.lang.String r1 = "Infinity"
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r2) goto Ld
            r0 = r1
            goto L11
        Ld:
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L11:
            int r3 = m6251getMaxHeightimpl(r4)
            if (r3 != r2) goto L18
            goto L1c
        L18:
            java.lang.String r1 = java.lang.String.valueOf(r3)
        L1c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Constraints(minWidth = "
            r2.<init>(r3)
            int r3 = m6254getMinWidthimpl(r4)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = ", maxWidth = "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = ", minHeight = "
            java.lang.StringBuilder r0 = r0.append(r2)
            int r4 = m6253getMinHeightimpl(r4)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r5 = ", maxHeight = "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r1)
            r5 = 41
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            return r4
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.value
            boolean r3 = m6244equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.value
            int r0 = m6255hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.value
            java.lang.String r0 = m6257toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m6258unboximpl() {
            r2 = this;
            long r0 = r2.value
            return r0
    }
}
