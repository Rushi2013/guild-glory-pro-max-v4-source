package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0005J\u001b\u0010\u0011\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsSides;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hasAny", "sides", "hasAny-bkgdKaI$foundation_layout_release", "(II)Z", "hashCode", "hashCode-impl", "plus", "plus-gK_yJZ4", "(II)I", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "valueToString", "valueToString-impl", "Companion", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WindowInsetsSides {
    private static final int AllowLeftInLtr = 0;
    private static final int AllowLeftInRtl = 0;
    private static final int AllowRightInLtr = 0;
    private static final int AllowRightInRtl = 0;
    private static final int Bottom = 0;
    public static final androidx.compose.foundation.layout.WindowInsetsSides.Companion Companion = null;
    private static final int End = 0;
    private static final int Horizontal = 0;
    private static final int Left = 0;
    private static final int Right = 0;
    private static final int Start = 0;
    private static final int Top = 0;
    private static final int Vertical = 0;
    private final int value;

    /* compiled from: WindowInsets.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u0004X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u00020\u0004X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\n\u001a\u00020\u0004X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u001c\u0010\f\u001a\u00020\u0004X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0011\u0010\u0006R\u0019\u0010\u0012\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0013\u0010\u0006R\u0019\u0010\u0014\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0015\u0010\u0006R\u0019\u0010\u0016\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0017\u0010\u0006R\u0019\u0010\u0018\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0019\u0010\u0006R\u0019\u0010\u001a\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u001b\u0010\u0006R\u0019\u0010\u001c\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u001d\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsSides$Companion;", "", "()V", "AllowLeftInLtr", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "getAllowLeftInLtr-JoeWqyM$foundation_layout_release", "()I", "I", "AllowLeftInRtl", "getAllowLeftInRtl-JoeWqyM$foundation_layout_release", "AllowRightInLtr", "getAllowRightInLtr-JoeWqyM$foundation_layout_release", "AllowRightInRtl", "getAllowRightInRtl-JoeWqyM$foundation_layout_release", "Bottom", "getBottom-JoeWqyM", "End", "getEnd-JoeWqyM", "Horizontal", "getHorizontal-JoeWqyM", "Left", "getLeft-JoeWqyM", "Right", "getRight-JoeWqyM", "Start", "getStart-JoeWqyM", "Top", "getTop-JoeWqyM", "Vertical", "getVertical-JoeWqyM", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getAllowLeftInLtr-JoeWqyM$foundation_layout_release  reason: not valid java name */
        public final int m768getAllowLeftInLtrJoeWqyM$foundation_layout_release() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getAllowLeftInLtr$cp()
                return r0
        }

        /* renamed from: getAllowLeftInRtl-JoeWqyM$foundation_layout_release  reason: not valid java name */
        public final int m769getAllowLeftInRtlJoeWqyM$foundation_layout_release() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getAllowLeftInRtl$cp()
                return r0
        }

        /* renamed from: getAllowRightInLtr-JoeWqyM$foundation_layout_release  reason: not valid java name */
        public final int m770getAllowRightInLtrJoeWqyM$foundation_layout_release() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getAllowRightInLtr$cp()
                return r0
        }

        /* renamed from: getAllowRightInRtl-JoeWqyM$foundation_layout_release  reason: not valid java name */
        public final int m771getAllowRightInRtlJoeWqyM$foundation_layout_release() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getAllowRightInRtl$cp()
                return r0
        }

        /* renamed from: getBottom-JoeWqyM  reason: not valid java name */
        public final int m772getBottomJoeWqyM() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getBottom$cp()
                return r0
        }

        /* renamed from: getEnd-JoeWqyM  reason: not valid java name */
        public final int m773getEndJoeWqyM() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getEnd$cp()
                return r0
        }

        /* renamed from: getHorizontal-JoeWqyM  reason: not valid java name */
        public final int m774getHorizontalJoeWqyM() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getHorizontal$cp()
                return r0
        }

        /* renamed from: getLeft-JoeWqyM  reason: not valid java name */
        public final int m775getLeftJoeWqyM() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getLeft$cp()
                return r0
        }

        /* renamed from: getRight-JoeWqyM  reason: not valid java name */
        public final int m776getRightJoeWqyM() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getRight$cp()
                return r0
        }

        /* renamed from: getStart-JoeWqyM  reason: not valid java name */
        public final int m777getStartJoeWqyM() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getStart$cp()
                return r0
        }

        /* renamed from: getTop-JoeWqyM  reason: not valid java name */
        public final int m778getTopJoeWqyM() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getTop$cp()
                return r0
        }

        /* renamed from: getVertical-JoeWqyM  reason: not valid java name */
        public final int m779getVerticalJoeWqyM() {
                r1 = this;
                int r0 = androidx.compose.foundation.layout.WindowInsetsSides.access$getVertical$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = new androidx.compose.foundation.layout.WindowInsetsSides$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.layout.WindowInsetsSides.Companion = r0
            r0 = 8
            int r0 = m759constructorimpl(r0)
            androidx.compose.foundation.layout.WindowInsetsSides.AllowLeftInLtr = r0
            r1 = 4
            int r1 = m759constructorimpl(r1)
            androidx.compose.foundation.layout.WindowInsetsSides.AllowRightInLtr = r1
            r2 = 2
            int r2 = m759constructorimpl(r2)
            androidx.compose.foundation.layout.WindowInsetsSides.AllowLeftInRtl = r2
            r3 = 1
            int r3 = m759constructorimpl(r3)
            androidx.compose.foundation.layout.WindowInsetsSides.AllowRightInRtl = r3
            int r4 = m764plusgK_yJZ4(r0, r3)
            androidx.compose.foundation.layout.WindowInsetsSides.Start = r4
            int r4 = m764plusgK_yJZ4(r1, r2)
            androidx.compose.foundation.layout.WindowInsetsSides.End = r4
            r4 = 16
            int r4 = m759constructorimpl(r4)
            androidx.compose.foundation.layout.WindowInsetsSides.Top = r4
            r5 = 32
            int r5 = m759constructorimpl(r5)
            androidx.compose.foundation.layout.WindowInsetsSides.Bottom = r5
            int r0 = m764plusgK_yJZ4(r0, r2)
            androidx.compose.foundation.layout.WindowInsetsSides.Left = r0
            int r1 = m764plusgK_yJZ4(r1, r3)
            androidx.compose.foundation.layout.WindowInsetsSides.Right = r1
            int r0 = m764plusgK_yJZ4(r0, r1)
            androidx.compose.foundation.layout.WindowInsetsSides.Horizontal = r0
            int r0 = m764plusgK_yJZ4(r4, r5)
            androidx.compose.foundation.layout.WindowInsetsSides.Vertical = r0
            return
    }

    private /* synthetic */ WindowInsetsSides(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getAllowLeftInLtr$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.AllowLeftInLtr
            return r0
    }

    public static final /* synthetic */ int access$getAllowLeftInRtl$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.AllowLeftInRtl
            return r0
    }

    public static final /* synthetic */ int access$getAllowRightInLtr$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.AllowRightInLtr
            return r0
    }

    public static final /* synthetic */ int access$getAllowRightInRtl$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.AllowRightInRtl
            return r0
    }

    public static final /* synthetic */ int access$getBottom$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.Bottom
            return r0
    }

    public static final /* synthetic */ int access$getEnd$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.End
            return r0
    }

    public static final /* synthetic */ int access$getHorizontal$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.Horizontal
            return r0
    }

    public static final /* synthetic */ int access$getLeft$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.Left
            return r0
    }

    public static final /* synthetic */ int access$getRight$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.Right
            return r0
    }

    public static final /* synthetic */ int access$getStart$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.Start
            return r0
    }

    public static final /* synthetic */ int access$getTop$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.Top
            return r0
    }

    public static final /* synthetic */ int access$getVertical$cp() {
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.Vertical
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.foundation.layout.WindowInsetsSides m758boximpl(int r1) {
            androidx.compose.foundation.layout.WindowInsetsSides r0 = new androidx.compose.foundation.layout.WindowInsetsSides
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m759constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m760equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.foundation.layout.WindowInsetsSides
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.foundation.layout.WindowInsetsSides r3 = (androidx.compose.foundation.layout.WindowInsetsSides) r3
            int r3 = r3.m767unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m761equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hasAny-bkgdKaI$foundation_layout_release  reason: not valid java name */
    public static final boolean m762hasAnybkgdKaI$foundation_layout_release(int r0, int r1) {
            r0 = r0 & r1
            if (r0 == 0) goto L5
            r0 = 1
            goto L6
        L5:
            r0 = 0
        L6:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m763hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: plus-gK_yJZ4  reason: not valid java name */
    public static final int m764plusgK_yJZ4(int r0, int r1) {
            r0 = r0 | r1
            int r0 = m759constructorimpl(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m765toStringimpl(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WindowInsetsSides("
            r0.<init>(r1)
            java.lang.String r2 = m766valueToStringimpl(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    /* renamed from: valueToString-impl  reason: not valid java name */
    private static final java.lang.String m766valueToStringimpl(int r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = androidx.compose.foundation.layout.WindowInsetsSides.Start
            r2 = r3 & r1
            if (r2 != r1) goto L10
            java.lang.String r1 = "Start"
            valueToString_impl$lambda$0$appendPlus(r0, r1)
        L10:
            int r1 = androidx.compose.foundation.layout.WindowInsetsSides.Left
            r2 = r3 & r1
            if (r2 != r1) goto L1b
            java.lang.String r1 = "Left"
            valueToString_impl$lambda$0$appendPlus(r0, r1)
        L1b:
            int r1 = androidx.compose.foundation.layout.WindowInsetsSides.Top
            r2 = r3 & r1
            if (r2 != r1) goto L26
            java.lang.String r1 = "Top"
            valueToString_impl$lambda$0$appendPlus(r0, r1)
        L26:
            int r1 = androidx.compose.foundation.layout.WindowInsetsSides.End
            r2 = r3 & r1
            if (r2 != r1) goto L31
            java.lang.String r1 = "End"
            valueToString_impl$lambda$0$appendPlus(r0, r1)
        L31:
            int r1 = androidx.compose.foundation.layout.WindowInsetsSides.Right
            r2 = r3 & r1
            if (r2 != r1) goto L3c
            java.lang.String r1 = "Right"
            valueToString_impl$lambda$0$appendPlus(r0, r1)
        L3c:
            int r1 = androidx.compose.foundation.layout.WindowInsetsSides.Bottom
            r3 = r3 & r1
            if (r3 != r1) goto L46
            java.lang.String r3 = "Bottom"
            valueToString_impl$lambda$0$appendPlus(r0, r3)
        L46:
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            return r3
    }

    private static final void valueToString_impl$lambda$0$appendPlus(java.lang.StringBuilder r1, java.lang.String r2) {
            r0 = r1
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto Le
            r0 = 43
            r1.append(r0)
        Le:
            r1.append(r2)
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m760equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m763hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m765toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m767unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
