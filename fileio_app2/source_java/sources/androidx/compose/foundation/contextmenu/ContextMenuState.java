package androidx.compose.foundation.contextmenu;
/* compiled from: ContextMenuState.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R+\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0004¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/contextmenu/ContextMenuState;", "", "initialStatus", "Landroidx/compose/foundation/contextmenu/ContextMenuState$Status;", "(Landroidx/compose/foundation/contextmenu/ContextMenuState$Status;)V", "<set-?>", "status", "getStatus", "()Landroidx/compose/foundation/contextmenu/ContextMenuState$Status;", "setStatus", "status$delegate", "Landroidx/compose/runtime/MutableState;", "equals", "", "other", "hashCode", "", "toString", "", "Status", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextMenuState {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState status$delegate;

    /* compiled from: ContextMenuState.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/contextmenu/ContextMenuState$Status;", "", "()V", "Closed", "Open", "Landroidx/compose/foundation/contextmenu/ContextMenuState$Status$Closed;", "Landroidx/compose/foundation/contextmenu/ContextMenuState$Status$Open;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static abstract class Status {
        public static final int $stable = 0;

        /* compiled from: ContextMenuState.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/contextmenu/ContextMenuState$Status$Closed;", "Landroidx/compose/foundation/contextmenu/ContextMenuState$Status;", "()V", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class Closed extends androidx.compose.foundation.contextmenu.ContextMenuState.Status {
            public static final int $stable = 0;
            public static final androidx.compose.foundation.contextmenu.ContextMenuState.Status.Closed INSTANCE = null;

            static {
                    androidx.compose.foundation.contextmenu.ContextMenuState$Status$Closed r0 = new androidx.compose.foundation.contextmenu.ContextMenuState$Status$Closed
                    r0.<init>()
                    androidx.compose.foundation.contextmenu.ContextMenuState.Status.Closed.INSTANCE = r0
                    return
            }

            private Closed() {
                    r1 = this;
                    r0 = 0
                    r1.<init>(r0)
                    return
            }

            public java.lang.String toString() {
                    r1 = this;
                    java.lang.String r0 = "Closed"
                    return r0
            }
        }

        /* compiled from: ContextMenuState.android.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/contextmenu/ContextMenuState$Status$Open;", "Landroidx/compose/foundation/contextmenu/ContextMenuState$Status;", "offset", "Landroidx/compose/ui/geometry/Offset;", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getOffset-F1C5BW0", "()J", "J", "equals", "", "other", "", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class Open extends androidx.compose.foundation.contextmenu.ContextMenuState.Status {
            public static final int $stable = 0;
            private final long offset;

            static {
                    return
            }

            private Open(long r2) {
                    r1 = this;
                    r0 = 0
                    r1.<init>(r0)
                    r1.offset = r2
                    boolean r2 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r2)
                    if (r2 == 0) goto Ld
                    return
                Ld:
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r3 = "ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead."
                    java.lang.String r3 = r3.toString()
                    r2.<init>(r3)
                    throw r2
            }

            public /* synthetic */ Open(long r1, kotlin.jvm.internal.DefaultConstructorMarker r3) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            public boolean equals(java.lang.Object r5) {
                    r4 = this;
                    if (r5 != r4) goto L4
                    r5 = 1
                    return r5
                L4:
                    boolean r0 = r5 instanceof androidx.compose.foundation.contextmenu.ContextMenuState.Status.Open
                    if (r0 != 0) goto La
                    r5 = 0
                    return r5
                La:
                    long r0 = r4.offset
                    androidx.compose.foundation.contextmenu.ContextMenuState$Status$Open r5 = (androidx.compose.foundation.contextmenu.ContextMenuState.Status.Open) r5
                    long r2 = r5.offset
                    boolean r5 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r0, r2)
                    return r5
            }

            /* renamed from: getOffset-F1C5BW0  reason: not valid java name */
            public final long m359getOffsetF1C5BW0() {
                    r2 = this;
                    long r0 = r2.offset
                    return r0
            }

            public int hashCode() {
                    r2 = this;
                    long r0 = r2.offset
                    int r0 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r0)
                    return r0
            }

            public java.lang.String toString() {
                    r3 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "Open(offset="
                    r0.<init>(r1)
                    long r1 = r3.offset
                    java.lang.String r1 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r1)
                    java.lang.StringBuilder r0 = r0.append(r1)
                    r1 = 41
                    java.lang.StringBuilder r0 = r0.append(r1)
                    java.lang.String r0 = r0.toString()
                    return r0
            }
        }

        static {
                return
        }

        private Status() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Status(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            return
    }

    public ContextMenuState() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public ContextMenuState(androidx.compose.foundation.contextmenu.ContextMenuState.Status r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r0, r1, r0)
            r2.status$delegate = r3
            return
    }

    public /* synthetic */ ContextMenuState(androidx.compose.foundation.contextmenu.ContextMenuState.Status r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L8
            androidx.compose.foundation.contextmenu.ContextMenuState$Status$Closed r1 = androidx.compose.foundation.contextmenu.ContextMenuState.Status.Closed.INSTANCE
            androidx.compose.foundation.contextmenu.ContextMenuState$Status r1 = (androidx.compose.foundation.contextmenu.ContextMenuState.Status) r1
        L8:
            r0.<init>(r1)
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof androidx.compose.foundation.contextmenu.ContextMenuState
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            androidx.compose.foundation.contextmenu.ContextMenuState r2 = (androidx.compose.foundation.contextmenu.ContextMenuState) r2
            androidx.compose.foundation.contextmenu.ContextMenuState$Status r2 = r2.getStatus()
            androidx.compose.foundation.contextmenu.ContextMenuState$Status r0 = r1.getStatus()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            return r2
    }

    public final androidx.compose.foundation.contextmenu.ContextMenuState.Status getStatus() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.status$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.contextmenu.ContextMenuState$Status r0 = (androidx.compose.foundation.contextmenu.ContextMenuState.Status) r0
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.foundation.contextmenu.ContextMenuState$Status r0 = r1.getStatus()
            int r0 = r0.hashCode()
            return r0
    }

    public final void setStatus(androidx.compose.foundation.contextmenu.ContextMenuState.Status r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.status$delegate
            r0.setValue(r2)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContextMenuState(status="
            r0.<init>(r1)
            androidx.compose.foundation.contextmenu.ContextMenuState$Status r1 = r2.getStatus()
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
