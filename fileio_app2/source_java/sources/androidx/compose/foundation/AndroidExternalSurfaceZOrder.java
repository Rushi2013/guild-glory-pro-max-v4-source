package androidx.compose.foundation;
/* compiled from: AndroidExternalSurface.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/AndroidExternalSurfaceZOrder;", "", "zOrder", "", "constructor-impl", "(I)I", "getZOrder", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidExternalSurfaceZOrder {
    private static final int Behind = 0;
    public static final androidx.compose.foundation.AndroidExternalSurfaceZOrder.Companion Companion = null;
    private static final int MediaOverlay = 0;
    private static final int OnTop = 0;
    private final int zOrder;

    /* compiled from: AndroidExternalSurface.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/AndroidExternalSurfaceZOrder$Companion;", "", "()V", "Behind", "Landroidx/compose/foundation/AndroidExternalSurfaceZOrder;", "getBehind-B_4ceCc", "()I", "I", "MediaOverlay", "getMediaOverlay-B_4ceCc", "OnTop", "getOnTop-B_4ceCc", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getBehind-B_4ceCc  reason: not valid java name */
        public final int m230getBehindB_4ceCc() {
                r1 = this;
                int r0 = androidx.compose.foundation.AndroidExternalSurfaceZOrder.access$getBehind$cp()
                return r0
        }

        /* renamed from: getMediaOverlay-B_4ceCc  reason: not valid java name */
        public final int m231getMediaOverlayB_4ceCc() {
                r1 = this;
                int r0 = androidx.compose.foundation.AndroidExternalSurfaceZOrder.access$getMediaOverlay$cp()
                return r0
        }

        /* renamed from: getOnTop-B_4ceCc  reason: not valid java name */
        public final int m232getOnTopB_4ceCc() {
                r1 = this;
                int r0 = androidx.compose.foundation.AndroidExternalSurfaceZOrder.access$getOnTop$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.AndroidExternalSurfaceZOrder$Companion r0 = new androidx.compose.foundation.AndroidExternalSurfaceZOrder$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.AndroidExternalSurfaceZOrder.Companion = r0
            r0 = 0
            int r0 = m224constructorimpl(r0)
            androidx.compose.foundation.AndroidExternalSurfaceZOrder.Behind = r0
            r0 = 1
            int r0 = m224constructorimpl(r0)
            androidx.compose.foundation.AndroidExternalSurfaceZOrder.MediaOverlay = r0
            r0 = 2
            int r0 = m224constructorimpl(r0)
            androidx.compose.foundation.AndroidExternalSurfaceZOrder.OnTop = r0
            return
    }

    private /* synthetic */ AndroidExternalSurfaceZOrder(int r1) {
            r0 = this;
            r0.<init>()
            r0.zOrder = r1
            return
    }

    public static final /* synthetic */ int access$getBehind$cp() {
            int r0 = androidx.compose.foundation.AndroidExternalSurfaceZOrder.Behind
            return r0
    }

    public static final /* synthetic */ int access$getMediaOverlay$cp() {
            int r0 = androidx.compose.foundation.AndroidExternalSurfaceZOrder.MediaOverlay
            return r0
    }

    public static final /* synthetic */ int access$getOnTop$cp() {
            int r0 = androidx.compose.foundation.AndroidExternalSurfaceZOrder.OnTop
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.foundation.AndroidExternalSurfaceZOrder m223boximpl(int r1) {
            androidx.compose.foundation.AndroidExternalSurfaceZOrder r0 = new androidx.compose.foundation.AndroidExternalSurfaceZOrder
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m224constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m225equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.foundation.AndroidExternalSurfaceZOrder
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.foundation.AndroidExternalSurfaceZOrder r3 = (androidx.compose.foundation.AndroidExternalSurfaceZOrder) r3
            int r3 = r3.m229unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m226equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m227hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m228toStringimpl(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AndroidExternalSurfaceZOrder(zOrder="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.zOrder
            boolean r2 = m225equalsimpl(r0, r2)
            return r2
    }

    public final int getZOrder() {
            r1 = this;
            int r0 = r1.zOrder
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.zOrder
            int r0 = m227hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.zOrder
            java.lang.String r0 = m228toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m229unboximpl() {
            r1 = this;
            int r0 = r1.zOrder
            return r0
    }
}
