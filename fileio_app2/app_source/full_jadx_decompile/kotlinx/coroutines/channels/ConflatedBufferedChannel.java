package kotlinx.coroutines.channels;
/* compiled from: ConflatedBufferedChannel.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\"\b\u0002\u0010\u0007\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\n¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u000f\u001a\u00020\t2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0019\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00028\u0000H\u0090@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\r\u0010\u0018\u001a\u00020\rH\u0010¢\u0006\u0002\b\u0019J&\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020\rH\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!J&\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u0012\u001a\u00028\u0000H\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010\u001dJ.\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020\rH\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006&"}, d2 = {"Lkotlinx/coroutines/channels/ConflatedBufferedChannel;", "E", "Lkotlinx/coroutines/channels/BufferedChannel;", "capacity", "", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "onUndeliveredElement", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "(ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/jvm/functions/Function1;)V", "isConflatedDropOldest", "", "()Z", "registerSelectForSend", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "element", "", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendBroadcast", "sendBroadcast$kotlinx_coroutines_core", "shouldSendSuspend", "shouldSendSuspend$kotlinx_coroutines_core", "trySend", "Lkotlinx/coroutines/channels/ChannelResult;", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "trySendDropLatest", "isSendOp", "trySendDropLatest-Mj0NB7M", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "trySendDropOldest", "trySendDropOldest-JP2dKIU", "trySendImpl", "trySendImpl-Mj0NB7M", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public class ConflatedBufferedChannel<E> extends kotlinx.coroutines.channels.BufferedChannel<E> {
    private final int capacity;
    private final kotlinx.coroutines.channels.BufferOverflow onBufferOverflow;

    public ConflatedBufferedChannel(int r1, kotlinx.coroutines.channels.BufferOverflow r2, kotlin.jvm.functions.Function1<? super E, kotlin.Unit> r3) {
            r0 = this;
            r0.<init>(r1, r3)
            r0.capacity = r1
            r0.onBufferOverflow = r2
            kotlinx.coroutines.channels.BufferOverflow r3 = kotlinx.coroutines.channels.BufferOverflow.SUSPEND
            if (r2 == r3) goto L2e
            r2 = 1
            if (r1 < r2) goto Lf
            return
        Lf:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Buffered channel capacity must be at least 1, but "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = " was specified"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L2e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "This implementation does not support suspension for senders, use "
            r1.<init>(r2)
            java.lang.Class<kotlinx.coroutines.channels.BufferedChannel> r2 = kotlinx.coroutines.channels.BufferedChannel.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            java.lang.String r2 = r2.getSimpleName()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = " instead"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public /* synthetic */ ConflatedBufferedChannel(int r1, kotlinx.coroutines.channels.BufferOverflow r2, kotlin.jvm.functions.Function1 r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.<init>(r1, r2, r3)
            return
    }

    static /* synthetic */ <E> java.lang.Object send$suspendImpl(kotlinx.coroutines.channels.ConflatedBufferedChannel<E> r2, E r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r4 = 1
            java.lang.Object r4 = r2.m8154trySendImplMj0NB7M(r3, r4)
            boolean r0 = r4 instanceof kotlinx.coroutines.channels.ChannelResult.Closed
            if (r0 == 0) goto L28
            kotlinx.coroutines.channels.ChannelResult.m8140exceptionOrNullimpl(r4)
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r4 = r2.onUndeliveredElement
            if (r4 == 0) goto L23
            r0 = 2
            r1 = 0
            kotlinx.coroutines.internal.UndeliveredElementException r3 = kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(r4, r3, r1, r0, r1)
            if (r3 == 0) goto L23
            r4 = r3
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Throwable r2 = r2.getSendException()
            kotlin.ExceptionsKt.addSuppressed(r4, r2)
            throw r3
        L23:
            java.lang.Throwable r2 = r2.getSendException()
            throw r2
        L28:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    static /* synthetic */ <E> java.lang.Object sendBroadcast$suspendImpl(kotlinx.coroutines.channels.ConflatedBufferedChannel<E> r0, E r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r2 = 1
            java.lang.Object r0 = r0.m8154trySendImplMj0NB7M(r1, r2)
            boolean r1 = r0 instanceof kotlinx.coroutines.channels.ChannelResult.Failed
            if (r1 != 0) goto L10
            kotlin.Unit r0 = (kotlin.Unit) r0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r0
        L10:
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
    }

    /* renamed from: trySendDropLatest-Mj0NB7M  reason: not valid java name */
    private final java.lang.Object m8152trySendDropLatestMj0NB7M(E r3, boolean r4) {
            r2 = this;
            java.lang.Object r0 = super.mo8126trySendJP2dKIU(r3)
            boolean r1 = kotlinx.coroutines.channels.ChannelResult.m8146isSuccessimpl(r0)
            if (r1 != 0) goto L2a
            boolean r1 = kotlinx.coroutines.channels.ChannelResult.m8144isClosedimpl(r0)
            if (r1 == 0) goto L11
            goto L2a
        L11:
            if (r4 == 0) goto L21
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r4 = r2.onUndeliveredElement
            if (r4 == 0) goto L21
            r0 = 2
            r1 = 0
            kotlinx.coroutines.internal.UndeliveredElementException r3 = kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(r4, r3, r1, r0, r1)
            if (r3 != 0) goto L20
            goto L21
        L20:
            throw r3
        L21:
            kotlinx.coroutines.channels.ChannelResult$Companion r3 = kotlinx.coroutines.channels.ChannelResult.Companion
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            java.lang.Object r3 = r3.m8151successJP2dKIU(r4)
            return r3
        L2a:
            return r0
    }

    /* renamed from: trySendDropOldest-JP2dKIU  reason: not valid java name */
    private final java.lang.Object m8153trySendDropOldestJP2dKIU(E r17) {
            r16 = this;
            r0 = r16
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.access$getSendSegment$FU$p()
            r10 = r0
            kotlinx.coroutines.channels.BufferedChannel r10 = (kotlinx.coroutines.channels.BufferedChannel) r10
            java.lang.Object r1 = r1.get(r10)
            kotlinx.coroutines.channels.ChannelSegment r1 = (kotlinx.coroutines.channels.ChannelSegment) r1
        L11:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.channels.BufferedChannel.access$getSendersAndCloseStatus$FU$p()
            long r2 = r2.getAndIncrement(r10)
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r11 = r2 & r4
            boolean r13 = kotlinx.coroutines.channels.BufferedChannel.access$isClosedForSend0(r10, r2)
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r2
            long r2 = r11 / r2
            int r4 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r4 = (long) r4
            long r4 = r11 % r4
            int r14 = (int) r4
            long r4 = r1.id
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L4a
            kotlinx.coroutines.channels.ChannelSegment r2 = kotlinx.coroutines.channels.BufferedChannel.access$findSegmentSend(r10, r2, r1)
            if (r2 != 0) goto L48
            if (r13 == 0) goto L11
            kotlinx.coroutines.channels.ChannelResult$Companion r1 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Throwable r2 = r16.getSendException()
            java.lang.Object r1 = r1.m8149closedJP2dKIU(r2)
            return r1
        L48:
            r15 = r2
            goto L4b
        L4a:
            r15 = r1
        L4b:
            r1 = r10
            r2 = r15
            r3 = r14
            r4 = r17
            r5 = r11
            r7 = r9
            r8 = r13
            int r1 = kotlinx.coroutines.channels.BufferedChannel.access$updateCellSend(r1, r2, r3, r4, r5, r7, r8)
            if (r1 == 0) goto Lca
            r2 = 1
            if (r1 == r2) goto Lc1
            r2 = 2
            if (r1 == r2) goto L90
            r2 = 3
            if (r1 == r2) goto L84
            r2 = 4
            if (r1 == r2) goto L6e
            r2 = 5
            if (r1 == r2) goto L69
            goto L6c
        L69:
            r15.cleanPrev()
        L6c:
            r1 = r15
            goto L11
        L6e:
            long r1 = r10.getReceiversCounter$kotlinx_coroutines_core()
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 >= 0) goto L79
            r15.cleanPrev()
        L79:
            kotlinx.coroutines.channels.ChannelResult$Companion r1 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Throwable r2 = r16.getSendException()
            java.lang.Object r1 = r1.m8149closedJP2dKIU(r2)
            return r1
        L84:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "unexpected"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L90:
            if (r13 == 0) goto La0
            r15.onSlotCleaned()
            kotlinx.coroutines.channels.ChannelResult$Companion r1 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Throwable r2 = r16.getSendException()
            java.lang.Object r1 = r1.m8149closedJP2dKIU(r2)
            return r1
        La0:
            boolean r1 = r9 instanceof kotlinx.coroutines.Waiter
            if (r1 == 0) goto La7
            kotlinx.coroutines.Waiter r9 = (kotlinx.coroutines.Waiter) r9
            goto La8
        La7:
            r9 = 0
        La8:
            if (r9 == 0) goto Lad
            kotlinx.coroutines.channels.BufferedChannel.access$prepareSenderForSuspension(r10, r9, r15, r14)
        Lad:
            long r1 = r15.id
            int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r3 = (long) r3
            long r1 = r1 * r3
            long r3 = (long) r14
            long r1 = r1 + r3
            r0.dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(r1)
            kotlinx.coroutines.channels.ChannelResult$Companion r1 = kotlinx.coroutines.channels.ChannelResult.Companion
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.m8151successJP2dKIU(r2)
            return r1
        Lc1:
            kotlinx.coroutines.channels.ChannelResult$Companion r1 = kotlinx.coroutines.channels.ChannelResult.Companion
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.m8151successJP2dKIU(r2)
            return r1
        Lca:
            r15.cleanPrev()
            kotlinx.coroutines.channels.ChannelResult$Companion r1 = kotlinx.coroutines.channels.ChannelResult.Companion
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.m8151successJP2dKIU(r2)
            return r1
    }

    /* renamed from: trySendImpl-Mj0NB7M  reason: not valid java name */
    private final java.lang.Object m8154trySendImplMj0NB7M(E r3, boolean r4) {
            r2 = this;
            kotlinx.coroutines.channels.BufferOverflow r0 = r2.onBufferOverflow
            kotlinx.coroutines.channels.BufferOverflow r1 = kotlinx.coroutines.channels.BufferOverflow.DROP_LATEST
            if (r0 != r1) goto Lb
            java.lang.Object r3 = r2.m8152trySendDropLatestMj0NB7M(r3, r4)
            goto Lf
        Lb:
            java.lang.Object r3 = r2.m8153trySendDropOldestJP2dKIU(r3)
        Lf:
            return r3
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected boolean isConflatedDropOldest() {
            r2 = this;
            kotlinx.coroutines.channels.BufferOverflow r0 = r2.onBufferOverflow
            kotlinx.coroutines.channels.BufferOverflow r1 = kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST
            if (r0 != r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected void registerSelectForSend(kotlinx.coroutines.selects.SelectInstance<?> r2, java.lang.Object r3) {
            r1 = this;
            java.lang.Object r3 = r1.mo8126trySendJP2dKIU(r3)
            boolean r0 = r3 instanceof kotlinx.coroutines.channels.ChannelResult.Failed
            if (r0 != 0) goto L10
            kotlin.Unit r3 = (kotlin.Unit) r3
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r2.selectInRegistrationPhase(r3)
            return
        L10:
            boolean r0 = r3 instanceof kotlinx.coroutines.channels.ChannelResult.Closed
            if (r0 == 0) goto L1f
            kotlinx.coroutines.channels.ChannelResult.m8140exceptionOrNullimpl(r3)
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            r2.selectInRegistrationPhase(r3)
            return
        L1f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "unreachable"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public java.lang.Object send(E r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Object r1 = send$suspendImpl(r0, r1, r2)
            return r1
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public java.lang.Object sendBroadcast$kotlinx_coroutines_core(E r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r0 = this;
            java.lang.Object r1 = sendBroadcast$suspendImpl(r0, r1, r2)
            return r1
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public boolean shouldSendSuspend$kotlinx_coroutines_core() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    /* renamed from: trySend-JP2dKIU */
    public java.lang.Object mo8126trySendJP2dKIU(E r2) {
            r1 = this;
            r0 = 0
            java.lang.Object r2 = r1.m8154trySendImplMj0NB7M(r2, r0)
            return r2
    }
}
