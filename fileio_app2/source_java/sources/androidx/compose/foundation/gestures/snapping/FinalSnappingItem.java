package androidx.compose.foundation.gestures.snapping;
/* compiled from: LazyListSnapLayoutInfoProvider.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0081@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/FinalSnappingItem;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FinalSnappingItem {
    private static final int ClosestItem = 0;
    public static final androidx.compose.foundation.gestures.snapping.FinalSnappingItem.Companion Companion = null;
    private static final int NextItem = 0;
    private static final int PreviousItem = 0;
    private final int value;

    /* compiled from: LazyListSnapLayoutInfoProvider.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/FinalSnappingItem$Companion;", "", "()V", "ClosestItem", "Landroidx/compose/foundation/gestures/snapping/FinalSnappingItem;", "getClosestItem-bbeMdSM", "()I", "I", "NextItem", "getNextItem-bbeMdSM", "PreviousItem", "getPreviousItem-bbeMdSM", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getClosestItem-bbeMdSM  reason: not valid java name */
        public final int m524getClosestItembbeMdSM() {
                r1 = this;
                int r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.access$getClosestItem$cp()
                return r0
        }

        /* renamed from: getNextItem-bbeMdSM  reason: not valid java name */
        public final int m525getNextItembbeMdSM() {
                r1 = this;
                int r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.access$getNextItem$cp()
                return r0
        }

        /* renamed from: getPreviousItem-bbeMdSM  reason: not valid java name */
        public final int m526getPreviousItembbeMdSM() {
                r1 = this;
                int r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.access$getPreviousItem$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem$Companion r0 = new androidx.compose.foundation.gestures.snapping.FinalSnappingItem$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem.Companion = r0
            r0 = 0
            int r0 = m518constructorimpl(r0)
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem.ClosestItem = r0
            r0 = 1
            int r0 = m518constructorimpl(r0)
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem.NextItem = r0
            r0 = 2
            int r0 = m518constructorimpl(r0)
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem.PreviousItem = r0
            return
    }

    private /* synthetic */ FinalSnappingItem(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getClosestItem$cp() {
            int r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.ClosestItem
            return r0
    }

    public static final /* synthetic */ int access$getNextItem$cp() {
            int r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.NextItem
            return r0
    }

    public static final /* synthetic */ int access$getPreviousItem$cp() {
            int r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.PreviousItem
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.foundation.gestures.snapping.FinalSnappingItem m517boximpl(int r1) {
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem r0 = new androidx.compose.foundation.gestures.snapping.FinalSnappingItem
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m518constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m519equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.foundation.gestures.snapping.FinalSnappingItem
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem r3 = (androidx.compose.foundation.gestures.snapping.FinalSnappingItem) r3
            int r3 = r3.m523unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m520equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m521hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m522toStringimpl(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FinalSnappingItem(value="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m519equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m521hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m522toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m523unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
