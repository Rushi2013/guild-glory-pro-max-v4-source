package androidx.compose.foundation.lazy.layout;
/* compiled from: ObservableScopeInvalidator.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0081@\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\b\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "", "state", "Landroidx/compose/runtime/MutableState;", "", "constructor-impl", "(Landroidx/compose/runtime/MutableState;)Landroidx/compose/runtime/MutableState;", "attachToScope", "attachToScope-impl", "(Landroidx/compose/runtime/MutableState;)V", "equals", "", "other", "equals-impl", "(Landroidx/compose/runtime/MutableState;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Landroidx/compose/runtime/MutableState;)I", "invalidateScope", "invalidateScope-impl", "toString", "", "toString-impl", "(Landroidx/compose/runtime/MutableState;)Ljava/lang/String;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ObservableScopeInvalidator {
    private final androidx.compose.runtime.MutableState<kotlin.Unit> state;

    private /* synthetic */ ObservableScopeInvalidator(androidx.compose.runtime.MutableState r1) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            return
    }

    /* renamed from: attachToScope-impl  reason: not valid java name */
    public static final void m855attachToScopeimpl(androidx.compose.runtime.MutableState<kotlin.Unit> r0) {
            r0.getValue()
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator m856boximpl(androidx.compose.runtime.MutableState r1) {
            androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator r0 = new androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static androidx.compose.runtime.MutableState<kotlin.Unit> m857constructorimpl(androidx.compose.runtime.MutableState<kotlin.Unit> r0) {
            return r0
    }

    /* renamed from: constructor-impl$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.runtime.MutableState m858constructorimpl$default(androidx.compose.runtime.MutableState r0, int r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r1 = r1 & 1
            if (r1 == 0) goto Le
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.SnapshotMutationPolicy r1 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r0, r1)
        Le:
            androidx.compose.runtime.MutableState r0 = m857constructorimpl(r0)
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m859equalsimpl(androidx.compose.runtime.MutableState<kotlin.Unit> r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator r3 = (androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator) r3
            androidx.compose.runtime.MutableState r3 = r3.m864unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m860equalsimpl0(androidx.compose.runtime.MutableState<kotlin.Unit> r0, androidx.compose.runtime.MutableState<kotlin.Unit> r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m861hashCodeimpl(androidx.compose.runtime.MutableState<kotlin.Unit> r0) {
            int r0 = r0.hashCode()
            return r0
    }

    /* renamed from: invalidateScope-impl  reason: not valid java name */
    public static final void m862invalidateScopeimpl(androidx.compose.runtime.MutableState<kotlin.Unit> r1) {
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.setValue(r0)
            return
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m863toStringimpl(androidx.compose.runtime.MutableState<kotlin.Unit> r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ObservableScopeInvalidator(state="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.state
            boolean r2 = m859equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.state
            int r0 = m861hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.state
            java.lang.String r0 = m863toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ androidx.compose.runtime.MutableState m864unboximpl() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.state
            return r0
    }
}
