package androidx.compose.ui.platform;
/* compiled from: NestedScrollInteropConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0002J#\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/platform/NestedScrollInteropConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "consumedScrollCache", "", "nestedScrollChildHelper", "Landroidx/core/view/NestedScrollingChildHelper;", "interruptOngoingScrolls", "", "onPostFling", "Landroidx/compose/ui/unit/Velocity;", "consumed", "available", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NestedScrollInteropConnection implements androidx.compose.ui.input.nestedscroll.NestedScrollConnection {
    public static final int $stable = 8;
    private final int[] consumedScrollCache;
    private final androidx.core.view.NestedScrollingChildHelper nestedScrollChildHelper;
    private final android.view.View view;

    static {
            return
    }

    public NestedScrollInteropConnection(android.view.View r3) {
            r2 = this;
            r2.<init>()
            r2.view = r3
            androidx.core.view.NestedScrollingChildHelper r0 = new androidx.core.view.NestedScrollingChildHelper
            r0.<init>(r3)
            r1 = 1
            r0.setNestedScrollingEnabled(r1)
            r2.nestedScrollChildHelper = r0
            r0 = 2
            int[] r0 = new int[r0]
            r2.consumedScrollCache = r0
            androidx.core.view.ViewCompat.setNestedScrollingEnabled(r3, r1)
            return
    }

    private final void interruptOngoingScrolls() {
            r2 = this;
            androidx.core.view.NestedScrollingChildHelper r0 = r2.nestedScrollChildHelper
            r1 = 0
            boolean r0 = r0.hasNestedScrollingParent(r1)
            if (r0 == 0) goto Le
            androidx.core.view.NestedScrollingChildHelper r0 = r2.nestedScrollChildHelper
            r0.stopNestedScroll(r1)
        Le:
            androidx.core.view.NestedScrollingChildHelper r0 = r2.nestedScrollChildHelper
            r1 = 1
            boolean r0 = r0.hasNestedScrollingParent(r1)
            if (r0 == 0) goto L1c
            androidx.core.view.NestedScrollingChildHelper r0 = r2.nestedScrollChildHelper
            r0.stopNestedScroll(r1)
        L1c:
            return
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public java.lang.Object mo482onPostFlingRZ2iAVY(long r2, long r4, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r6) {
            r1 = this;
            androidx.core.view.NestedScrollingChildHelper r2 = r1.nestedScrollChildHelper
            float r3 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r4)
            float r3 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.access$toViewVelocity(r3)
            float r6 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r4)
            float r6 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.access$toViewVelocity(r6)
            r0 = 1
            boolean r2 = r2.dispatchNestedFling(r3, r6, r0)
            if (r2 == 0) goto L1a
            goto L20
        L1a:
            androidx.compose.ui.unit.Velocity$Companion r2 = androidx.compose.ui.unit.Velocity.Companion
            long r4 = r2.m6547getZero9UxMQ8M()
        L20:
            r1.interruptOngoingScrolls()
            androidx.compose.ui.unit.Velocity r2 = androidx.compose.ui.unit.Velocity.m6527boximpl(r4)
            return r2
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo483onPostScrollDzOQY0M(long r17, long r19, int r21) {
            r16 = this;
            r0 = r16
            androidx.core.view.NestedScrollingChildHelper r1 = r0.nestedScrollChildHelper
            int r2 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.m5558access$getScrollAxesk4lQ0M(r19)
            int r3 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.m5560access$toViewTypeGyEprt8(r21)
            boolean r1 = r1.startNestedScroll(r2, r3)
            if (r1 == 0) goto L51
            int[] r2 = r0.consumedScrollCache
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            kotlin.collections.ArraysKt.fill$default(r2, r3, r4, r5, r6, r7)
            androidx.core.view.NestedScrollingChildHelper r8 = r0.nestedScrollChildHelper
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r17)
            int r9 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.composeToViewOffset(r1)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r17)
            int r10 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.composeToViewOffset(r1)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r19)
            int r11 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.composeToViewOffset(r1)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r19)
            int r12 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.composeToViewOffset(r1)
            int r14 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.m5560access$toViewTypeGyEprt8(r21)
            int[] r15 = r0.consumedScrollCache
            r13 = 0
            r8.dispatchNestedScroll(r9, r10, r11, r12, r13, r14, r15)
            int[] r1 = r0.consumedScrollCache
            r2 = r19
            long r1 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.m5559access$toOffsetUv8p0NA(r1, r2)
            return r1
        L51:
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            return r1
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public java.lang.Object mo756onPreFlingQWom1Mo(long r3, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r5) {
            r2 = this;
            androidx.core.view.NestedScrollingChildHelper r5 = r2.nestedScrollChildHelper
            float r0 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r3)
            float r0 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.access$toViewVelocity(r0)
            float r1 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r3)
            float r1 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.access$toViewVelocity(r1)
            boolean r5 = r5.dispatchNestedPreFling(r0, r1)
            if (r5 == 0) goto L19
            goto L1f
        L19:
            androidx.compose.ui.unit.Velocity$Companion r3 = androidx.compose.ui.unit.Velocity.Companion
            long r3 = r3.m6547getZero9UxMQ8M()
        L1f:
            r2.interruptOngoingScrolls()
            androidx.compose.ui.unit.Velocity r3 = androidx.compose.ui.unit.Velocity.m6527boximpl(r3)
            return r3
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public long mo757onPreScrollOzD1aCk(long r15, int r17) {
            r14 = this;
            r0 = r14
            androidx.core.view.NestedScrollingChildHelper r1 = r0.nestedScrollChildHelper
            int r2 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.m5558access$getScrollAxesk4lQ0M(r15)
            int r3 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.m5560access$toViewTypeGyEprt8(r17)
            boolean r1 = r1.startNestedScroll(r2, r3)
            if (r1 == 0) goto L3f
            int[] r2 = r0.consumedScrollCache
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            kotlin.collections.ArraysKt.fill$default(r2, r3, r4, r5, r6, r7)
            androidx.core.view.NestedScrollingChildHelper r8 = r0.nestedScrollChildHelper
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r15)
            int r9 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.composeToViewOffset(r1)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r15)
            int r10 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.composeToViewOffset(r1)
            int[] r11 = r0.consumedScrollCache
            r12 = 0
            int r13 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.m5560access$toViewTypeGyEprt8(r17)
            r8.dispatchNestedPreScroll(r9, r10, r11, r12, r13)
            int[] r1 = r0.consumedScrollCache
            r2 = r15
            long r1 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.m5559access$toOffsetUv8p0NA(r1, r2)
            return r1
        L3f:
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            return r1
    }
}
