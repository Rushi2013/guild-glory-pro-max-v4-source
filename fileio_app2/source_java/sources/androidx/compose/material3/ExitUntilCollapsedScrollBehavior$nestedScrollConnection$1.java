package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"androidx/compose/material3/ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "onPostFling", "Landroidx/compose/ui/unit/Velocity;", "consumed", "available", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 implements androidx.compose.ui.input.nestedscroll.NestedScrollConnection {
    final /* synthetic */ androidx.compose.material3.ExitUntilCollapsedScrollBehavior this$0;

    ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1(androidx.compose.material3.ExitUntilCollapsedScrollBehavior r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public java.lang.Object mo482onPostFlingRZ2iAVY(long r10, long r12, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r14) {
            r9 = this;
            boolean r0 = r14 instanceof androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1
            if (r0 == 0) goto L14
            r0 = r14
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 r0 = (androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 r0 = new androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1
            r0.<init>(r9, r14)
        L19:
            java.lang.Object r14 = r0.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r8 = 2
            r2 = 1
            if (r1 == 0) goto L41
            if (r1 == r2) goto L37
            if (r1 != r8) goto L2f
            long r10 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L81
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            long r12 = r0.J$0
            java.lang.Object r10 = r0.L$0
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 r10 = (androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1) r10
            kotlin.ResultKt.throwOnFailure(r14)
            goto L56
        L41:
            kotlin.ResultKt.throwOnFailure(r14)
            r0.L$0 = r9
            r0.J$0 = r12
            r0.label = r2
            r1 = r9
            r2 = r10
            r4 = r12
            r6 = r0
            java.lang.Object r14 = super.mo482onPostFlingRZ2iAVY(r2, r4, r6)
            if (r14 != r7) goto L55
            return r7
        L55:
            r10 = r9
        L56:
            androidx.compose.ui.unit.Velocity r14 = (androidx.compose.ui.unit.Velocity) r14
            long r1 = r14.m6545unboximpl()
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r11 = r10.this$0
            androidx.compose.material3.TopAppBarState r11 = r11.getState()
            float r12 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r12)
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r13 = r10.this$0
            androidx.compose.animation.core.DecayAnimationSpec r13 = r13.getFlingAnimationSpec()
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r10 = r10.this$0
            androidx.compose.animation.core.AnimationSpec r10 = r10.getSnapAnimationSpec()
            r14 = 0
            r0.L$0 = r14
            r0.J$0 = r1
            r0.label = r8
            java.lang.Object r14 = androidx.compose.material3.AppBarKt.access$settleAppBar(r11, r12, r13, r10, r0)
            if (r14 != r7) goto L80
            return r7
        L80:
            r10 = r1
        L81:
            androidx.compose.ui.unit.Velocity r14 = (androidx.compose.ui.unit.Velocity) r14
            long r12 = r14.m6545unboximpl()
            long r10 = androidx.compose.ui.unit.Velocity.m6540plusAH228Gc(r10, r12)
            androidx.compose.ui.unit.Velocity r10 = androidx.compose.ui.unit.Velocity.m6527boximpl(r10)
            return r10
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo483onPostScrollDzOQY0M(long r3, long r5, int r7) {
            r2 = this;
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r7 = r2.this$0
            kotlin.jvm.functions.Function0 r7 = r7.getCanScroll()
            java.lang.Object r7 = r7.invoke()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L19
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r3.m3615getZeroF1C5BW0()
            return r3
        L19:
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r7 = r2.this$0
            androidx.compose.material3.TopAppBarState r7 = r7.getState()
            float r0 = r7.getContentOffset()
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r0 = r0 + r1
            r7.setContentOffset(r0)
            float r7 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            r0 = 0
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 < 0) goto L97
            float r7 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L3d
            goto L97
        L3d:
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L56
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto L56
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r3 = r2.this$0
            androidx.compose.material3.TopAppBarState r3 = r3.getState()
            r3.setContentOffset(r0)
        L56:
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto L90
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r3 = r2.this$0
            androidx.compose.material3.TopAppBarState r3 = r3.getState()
            float r3 = r3.getHeightOffset()
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r4 = r2.this$0
            androidx.compose.material3.TopAppBarState r4 = r4.getState()
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r7 = r2.this$0
            androidx.compose.material3.TopAppBarState r7 = r7.getState()
            float r7 = r7.getHeightOffset()
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            float r7 = r7 + r5
            r4.setHeightOffset(r7)
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r4 = r2.this$0
            androidx.compose.material3.TopAppBarState r4 = r4.getState()
            float r4 = r4.getHeightOffset()
            float r4 = r4 - r3
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r4)
            return r3
        L90:
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r3.m3615getZeroF1C5BW0()
            return r3
        L97:
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r5 = r2.this$0
            androidx.compose.material3.TopAppBarState r5 = r5.getState()
            float r5 = r5.getHeightOffset()
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r6 = r2.this$0
            androidx.compose.material3.TopAppBarState r6 = r6.getState()
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r7 = r2.this$0
            androidx.compose.material3.TopAppBarState r7 = r7.getState()
            float r7 = r7.getHeightOffset()
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r7 = r7 + r3
            r6.setHeightOffset(r7)
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r3 = r2.this$0
            androidx.compose.material3.TopAppBarState r3 = r3.getState()
            float r3 = r3.getHeightOffset()
            float r3 = r3 - r5
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r3)
            return r3
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public long mo757onPreScrollOzD1aCk(long r7, int r9) {
            r6 = this;
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r9 = r6.this$0
            kotlin.jvm.functions.Function0 r9 = r9.getCanScroll()
            java.lang.Object r9 = r9.invoke()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L5d
            float r9 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            r0 = 0
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 <= 0) goto L1c
            goto L5d
        L1c:
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r9 = r6.this$0
            androidx.compose.material3.TopAppBarState r9 = r9.getState()
            float r9 = r9.getHeightOffset()
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r0 = r6.this$0
            androidx.compose.material3.TopAppBarState r0 = r0.getState()
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r1 = r6.this$0
            androidx.compose.material3.TopAppBarState r1 = r1.getState()
            float r1 = r1.getHeightOffset()
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            float r1 = r1 + r2
            r0.setHeightOffset(r1)
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r0 = r6.this$0
            androidx.compose.material3.TopAppBarState r0 = r0.getState()
            float r0 = r0.getHeightOffset()
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 != 0) goto L53
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3615getZeroF1C5BW0()
            goto L5c
        L53:
            r4 = 2
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r7
            long r7 = androidx.compose.ui.geometry.Offset.m3593copydBAh8RU$default(r0, r2, r3, r4, r5)
        L5c:
            return r7
        L5d:
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3615getZeroF1C5BW0()
            return r7
    }
}
