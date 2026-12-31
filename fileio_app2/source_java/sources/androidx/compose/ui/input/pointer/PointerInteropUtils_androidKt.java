package androidx.compose.ui.input.pointer;
/* compiled from: PointerInteropUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a&\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0000\u001a2\u0010\u0007\u001a\u00020\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a2\u0010\r\u001a\u00020\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\f\u001a:\u0010\r\u001a\u00020\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"emptyCancelMotionEventScope", "", "nowMillis", "", "block", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "toCancelMotionEventScope", "Landroidx/compose/ui/input/pointer/PointerEvent;", "offset", "Landroidx/compose/ui/geometry/Offset;", "toCancelMotionEventScope-d-4ec7I", "(Landroidx/compose/ui/input/pointer/PointerEvent;JLkotlin/jvm/functions/Function1;)V", "toMotionEventScope", "toMotionEventScope-d-4ec7I", "cancel", "", "toMotionEventScope-ubNVwUQ", "(Landroidx/compose/ui/input/pointer/PointerEvent;JLkotlin/jvm/functions/Function1;Z)V", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerInteropUtils_androidKt {
    public static final void emptyCancelMotionEventScope(long r8, kotlin.jvm.functions.Function1<? super android.view.MotionEvent, kotlin.Unit> r10) {
            r6 = 0
            r7 = 0
            r4 = 3
            r5 = 0
            r0 = r8
            r2 = r8
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r0, r2, r4, r5, r6, r7)
            r9 = 0
            r8.setSource(r9)
            r10.invoke(r8)
            r8.recycle()
            return
    }

    public static /* synthetic */ void emptyCancelMotionEventScope$default(long r0, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L8
            long r0 = android.os.SystemClock.uptimeMillis()
        L8:
            emptyCancelMotionEventScope(r0, r2)
            return
    }

    /* renamed from: toCancelMotionEventScope-d-4ec7I  reason: not valid java name */
    public static final void m5105toCancelMotionEventScoped4ec7I(androidx.compose.ui.input.pointer.PointerEvent r1, long r2, kotlin.jvm.functions.Function1<? super android.view.MotionEvent, kotlin.Unit> r4) {
            r0 = 1
            m5107toMotionEventScopeubNVwUQ(r1, r2, r4, r0)
            return
    }

    /* renamed from: toMotionEventScope-d-4ec7I  reason: not valid java name */
    public static final void m5106toMotionEventScoped4ec7I(androidx.compose.ui.input.pointer.PointerEvent r1, long r2, kotlin.jvm.functions.Function1<? super android.view.MotionEvent, kotlin.Unit> r4) {
            r0 = 0
            m5107toMotionEventScopeubNVwUQ(r1, r2, r4, r0)
            return
    }

    /* renamed from: toMotionEventScope-ubNVwUQ  reason: not valid java name */
    private static final void m5107toMotionEventScopeubNVwUQ(androidx.compose.ui.input.pointer.PointerEvent r2, long r3, kotlin.jvm.functions.Function1<? super android.view.MotionEvent, kotlin.Unit> r5, boolean r6) {
            android.view.MotionEvent r2 = r2.getMotionEvent$ui_release()
            if (r2 == 0) goto L2f
            int r0 = r2.getAction()
            if (r6 == 0) goto L10
            r6 = 3
            r2.setAction(r6)
        L10:
            float r6 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r6 = -r6
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r1 = -r1
            r2.offsetLocation(r6, r1)
            r5.invoke(r2)
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            r2.offsetLocation(r5, r3)
            r2.setAction(r0)
            return
        L2f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The PointerEvent receiver cannot have a null MotionEvent."
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }
}
