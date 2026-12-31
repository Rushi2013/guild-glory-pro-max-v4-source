package androidx.compose.ui.layout;
/* compiled from: BeyondBoundsLayout.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\f\rJ=\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\u0007¢\u0006\u0002\b\tH&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/BeyondBoundsLayout;", "", "layout", "T", "direction", "Landroidx/compose/ui/layout/BeyondBoundsLayout$LayoutDirection;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "Lkotlin/ExtensionFunctionType;", "layout-o7g1Pn8", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "BeyondBoundsScope", "LayoutDirection", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface BeyondBoundsLayout {

    /* compiled from: BeyondBoundsLayout.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "", "hasMoreContent", "", "getHasMoreContent", "()Z", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface BeyondBoundsScope {
        boolean getHasMoreContent();
    }

    /* compiled from: BeyondBoundsLayout.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/layout/BeyondBoundsLayout$LayoutDirection;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class LayoutDirection {
        private static final int Above = 0;
        private static final int After = 0;
        private static final int Before = 0;
        private static final int Below = 0;
        public static final androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion Companion = null;
        private static final int Left = 0;
        private static final int Right = 0;
        private final int value;

        /* compiled from: BeyondBoundsLayout.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0011\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/layout/BeyondBoundsLayout$LayoutDirection$Companion;", "", "()V", "Above", "Landroidx/compose/ui/layout/BeyondBoundsLayout$LayoutDirection;", "getAbove-hoxUOeE", "()I", "I", "After", "getAfter-hoxUOeE", "Before", "getBefore-hoxUOeE", "Below", "getBelow-hoxUOeE", "Left", "getLeft-hoxUOeE", "Right", "getRight-hoxUOeE", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            /* renamed from: getAbove-hoxUOeE  reason: not valid java name */
            public final int m5159getAbovehoxUOeE() {
                    r1 = this;
                    int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.access$getAbove$cp()
                    return r0
            }

            /* renamed from: getAfter-hoxUOeE  reason: not valid java name */
            public final int m5160getAfterhoxUOeE() {
                    r1 = this;
                    int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.access$getAfter$cp()
                    return r0
            }

            /* renamed from: getBefore-hoxUOeE  reason: not valid java name */
            public final int m5161getBeforehoxUOeE() {
                    r1 = this;
                    int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.access$getBefore$cp()
                    return r0
            }

            /* renamed from: getBelow-hoxUOeE  reason: not valid java name */
            public final int m5162getBelowhoxUOeE() {
                    r1 = this;
                    int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.access$getBelow$cp()
                    return r0
            }

            /* renamed from: getLeft-hoxUOeE  reason: not valid java name */
            public final int m5163getLefthoxUOeE() {
                    r1 = this;
                    int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.access$getLeft$cp()
                    return r0
            }

            /* renamed from: getRight-hoxUOeE  reason: not valid java name */
            public final int m5164getRighthoxUOeE() {
                    r1 = this;
                    int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.access$getRight$cp()
                    return r0
            }
        }

        static {
                androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = new androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion = r0
                r0 = 1
                int r0 = m5153constructorimpl(r0)
                androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Before = r0
                r0 = 2
                int r0 = m5153constructorimpl(r0)
                androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.After = r0
                r0 = 3
                int r0 = m5153constructorimpl(r0)
                androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Left = r0
                r0 = 4
                int r0 = m5153constructorimpl(r0)
                androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Right = r0
                r0 = 5
                int r0 = m5153constructorimpl(r0)
                androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Above = r0
                r0 = 6
                int r0 = m5153constructorimpl(r0)
                androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Below = r0
                return
        }

        private /* synthetic */ LayoutDirection(int r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        public static final /* synthetic */ int access$getAbove$cp() {
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Above
                return r0
        }

        public static final /* synthetic */ int access$getAfter$cp() {
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.After
                return r0
        }

        public static final /* synthetic */ int access$getBefore$cp() {
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Before
                return r0
        }

        public static final /* synthetic */ int access$getBelow$cp() {
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Below
                return r0
        }

        public static final /* synthetic */ int access$getLeft$cp() {
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Left
                return r0
        }

        public static final /* synthetic */ int access$getRight$cp() {
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Right
                return r0
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection m5152boximpl(int r1) {
                androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection r0 = new androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static int m5153constructorimpl(int r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m5154equalsimpl(int r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection r3 = (androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection) r3
                int r3 = r3.m5158unboximpl()
                if (r2 == r3) goto Lf
                return r1
            Lf:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m5155equalsimpl0(int r0, int r1) {
                if (r0 != r1) goto L4
                r0 = 1
                goto L5
            L4:
                r0 = 0
            L5:
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m5156hashCodeimpl(int r0) {
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m5157toStringimpl(int r1) {
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Before
                boolean r0 = m5155equalsimpl0(r1, r0)
                if (r0 == 0) goto Lb
                java.lang.String r1 = "Before"
                goto L44
            Lb:
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.After
                boolean r0 = m5155equalsimpl0(r1, r0)
                if (r0 == 0) goto L16
                java.lang.String r1 = "After"
                goto L44
            L16:
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Left
                boolean r0 = m5155equalsimpl0(r1, r0)
                if (r0 == 0) goto L21
                java.lang.String r1 = "Left"
                goto L44
            L21:
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Right
                boolean r0 = m5155equalsimpl0(r1, r0)
                if (r0 == 0) goto L2c
                java.lang.String r1 = "Right"
                goto L44
            L2c:
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Above
                boolean r0 = m5155equalsimpl0(r1, r0)
                if (r0 == 0) goto L37
                java.lang.String r1 = "Above"
                goto L44
            L37:
                int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Below
                boolean r1 = m5155equalsimpl0(r1, r0)
                if (r1 == 0) goto L42
                java.lang.String r1 = "Below"
                goto L44
            L42:
                java.lang.String r1 = "invalid LayoutDirection"
            L44:
                return r1
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                int r0 = r1.value
                boolean r2 = m5154equalsimpl(r0, r2)
                return r2
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.value
                int r0 = m5156hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                int r0 = r1.value
                java.lang.String r0 = m5157toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ int m5158unboximpl() {
                r1 = this;
                int r0 = r1.value
                return r0
        }
    }

    /* renamed from: layout-o7g1Pn8 */
    <T> T mo834layouto7g1Pn8(int r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.BeyondBoundsLayout.BeyondBoundsScope, ? extends T> r2);
}
