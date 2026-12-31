package androidx.compose.ui.input.nestedscroll;
/* compiled from: NestedScrollModifier.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "onPostFling", "Landroidx/compose/ui/unit/Velocity;", "consumed", "available", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface NestedScrollConnection {

    /* compiled from: NestedScrollModifier.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        /* renamed from: onPostFling-RZ2iAVY  reason: not valid java name */
        public static java.lang.Object m4918onPostFlingRZ2iAVY(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0, long r1, long r3, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r5) {
                java.lang.Object r0 = androidx.compose.ui.input.nestedscroll.NestedScrollConnection.m4912access$onPostFlingRZ2iAVY$jd(r0, r1, r3, r5)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: onPostScroll-DzOQY0M  reason: not valid java name */
        public static long m4919onPostScrollDzOQY0M(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0, long r1, long r3, int r5) {
                long r0 = androidx.compose.ui.input.nestedscroll.NestedScrollConnection.m4913access$onPostScrollDzOQY0M$jd(r0, r1, r3, r5)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: onPreFling-QWom1Mo  reason: not valid java name */
        public static java.lang.Object m4920onPreFlingQWom1Mo(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0, long r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r3) {
                java.lang.Object r0 = androidx.compose.ui.input.nestedscroll.NestedScrollConnection.m4914access$onPreFlingQWom1Mo$jd(r0, r1, r3)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: onPreScroll-OzD1aCk  reason: not valid java name */
        public static long m4921onPreScrollOzD1aCk(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0, long r1, int r3) {
                long r0 = androidx.compose.ui.input.nestedscroll.NestedScrollConnection.m4915access$onPreScrollOzD1aCk$jd(r0, r1, r3)
                return r0
        }
    }

    /* renamed from: access$onPostFling-RZ2iAVY$jd  reason: not valid java name */
    static /* synthetic */ java.lang.Object m4912access$onPostFlingRZ2iAVY$jd(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0, long r1, long r3, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = super.mo482onPostFlingRZ2iAVY(r1, r3, r5)
            return r0
    }

    /* renamed from: access$onPostScroll-DzOQY0M$jd  reason: not valid java name */
    static /* synthetic */ long m4913access$onPostScrollDzOQY0M$jd(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0, long r1, long r3, int r5) {
            long r0 = super.mo483onPostScrollDzOQY0M(r1, r3, r5)
            return r0
    }

    /* renamed from: access$onPreFling-QWom1Mo$jd  reason: not valid java name */
    static /* synthetic */ java.lang.Object m4914access$onPreFlingQWom1Mo$jd(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0, long r1, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = super.mo756onPreFlingQWom1Mo(r1, r3)
            return r0
    }

    /* renamed from: access$onPreScroll-OzD1aCk$jd  reason: not valid java name */
    static /* synthetic */ long m4915access$onPreScrollOzD1aCk$jd(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0, long r1, int r3) {
            long r0 = super.mo757onPreScrollOzD1aCk(r1, r3)
            return r0
    }

    /* renamed from: onPostFling-RZ2iAVY$suspendImpl  reason: not valid java name */
    static /* synthetic */ java.lang.Object m4916onPostFlingRZ2iAVY$suspendImpl(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0, long r1, long r3, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r5) {
            androidx.compose.ui.unit.Velocity$Companion r0 = androidx.compose.ui.unit.Velocity.Companion
            long r0 = r0.m6547getZero9UxMQ8M()
            androidx.compose.ui.unit.Velocity r0 = androidx.compose.ui.unit.Velocity.m6527boximpl(r0)
            return r0
    }

    /* renamed from: onPreFling-QWom1Mo$suspendImpl  reason: not valid java name */
    static /* synthetic */ java.lang.Object m4917onPreFlingQWom1Mo$suspendImpl(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0, long r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r3) {
            androidx.compose.ui.unit.Velocity$Companion r0 = androidx.compose.ui.unit.Velocity.Companion
            long r0 = r0.m6547getZero9UxMQ8M()
            androidx.compose.ui.unit.Velocity r0 = androidx.compose.ui.unit.Velocity.m6527boximpl(r0)
            return r0
    }

    /* renamed from: onPostFling-RZ2iAVY */
    default java.lang.Object mo482onPostFlingRZ2iAVY(long r1, long r3, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r5) {
            r0 = this;
            java.lang.Object r1 = m4916onPostFlingRZ2iAVY$suspendImpl(r0, r1, r3, r5)
            return r1
    }

    /* renamed from: onPostScroll-DzOQY0M */
    default long mo483onPostScrollDzOQY0M(long r1, long r3, int r5) {
            r0 = this;
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            return r1
    }

    /* renamed from: onPreFling-QWom1Mo */
    default java.lang.Object mo756onPreFlingQWom1Mo(long r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r3) {
            r0 = this;
            java.lang.Object r1 = m4917onPreFlingQWom1Mo$suspendImpl(r0, r1, r3)
            return r1
    }

    /* renamed from: onPreScroll-OzD1aCk */
    default long mo757onPreScrollOzD1aCk(long r1, int r3) {
            r0 = this;
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            return r1
    }
}
