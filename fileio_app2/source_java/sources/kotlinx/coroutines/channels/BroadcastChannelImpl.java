package kotlinx.coroutines.channels;
/* compiled from: BroadcastChannel.kt */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u000245B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010!H\u0010¢\u0006\u0002\b\"J\u0012\u0010#\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016J\u001e\u0010&\u001a\u00020'2\n\u0010(\u001a\u0006\u0012\u0002\b\u00030\u00132\b\u0010)\u001a\u0004\u0018\u00010\rH\u0014J\u0016\u0010*\u001a\u00020'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0002J\u0019\u0010,\u001a\u00020'2\u0006\u0010)\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020/H\u0016J&\u00100\u001a\b\u0012\u0004\u0012\u00020'012\u0006\u0010)\u001a\u00028\u0000H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00060\u000fj\u0002`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u0011\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0012j\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0012\u0006\u0012\u0004\u0018\u00010\r`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001c\u001a\u0004\u0018\u00018\u00008F¢\u0006\f\u0012\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00066"}, d2 = {"Lkotlinx/coroutines/channels/BroadcastChannelImpl;", "E", "Lkotlinx/coroutines/channels/BufferedChannel;", "Lkotlinx/coroutines/channels/BroadcastChannel;", "capacity", "", "(I)V", "getCapacity", "()I", "isClosedForSend", "", "()Z", "lastConflatedElement", "", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "onSendInternalResult", "Ljava/util/HashMap;", "Lkotlinx/coroutines/selects/SelectInstance;", "Lkotlin/collections/HashMap;", "subscribers", "", "value", "getValue$annotations", "()V", "getValue", "()Ljava/lang/Object;", "valueOrNull", "getValueOrNull$annotations", "getValueOrNull", "cancelImpl", "cause", "", "cancelImpl$kotlinx_coroutines_core", "close", "openSubscription", "Lkotlinx/coroutines/channels/ReceiveChannel;", "registerSelectForSend", "", "select", "element", "removeSubscriber", "s", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toString", "", "trySend", "Lkotlinx/coroutines/channels/ChannelResult;", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "SubscriberBuffered", "SubscriberConflated", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class BroadcastChannelImpl<E> extends kotlinx.coroutines.channels.BufferedChannel<E> implements kotlinx.coroutines.channels.BroadcastChannel<E> {
    private final int capacity;
    private java.lang.Object lastConflatedElement;
    private final java.util.concurrent.locks.ReentrantLock lock;
    private final java.util.HashMap<kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object> onSendInternalResult;
    private java.util.List<? extends kotlinx.coroutines.channels.BufferedChannel<E>> subscribers;

    /* compiled from: BroadcastChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberBuffered;", "Lkotlinx/coroutines/channels/BufferedChannel;", "(Lkotlinx/coroutines/channels/BroadcastChannelImpl;)V", "cancelImpl", "", "cause", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    private final class SubscriberBuffered extends kotlinx.coroutines.channels.BufferedChannel<E> {
        final /* synthetic */ kotlinx.coroutines.channels.BroadcastChannelImpl<E> this$0;

        public SubscriberBuffered(kotlinx.coroutines.channels.BroadcastChannelImpl r3) {
                r2 = this;
                r2.this$0 = r3
                int r3 = r3.getCapacity()
                r0 = 0
                r1 = 2
                r2.<init>(r3, r0, r1, r0)
                return
        }

        public boolean cancelImpl(java.lang.Throwable r4) {
                r3 = this;
                kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r3.this$0
                java.util.concurrent.locks.ReentrantLock r0 = kotlinx.coroutines.channels.BroadcastChannelImpl.access$getLock$p(r0)
                kotlinx.coroutines.channels.BroadcastChannelImpl<E> r1 = r3.this$0
                java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
                r0.lock()
                r2 = r3
                kotlinx.coroutines.channels.ReceiveChannel r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2     // Catch: java.lang.Throwable -> L1b
                kotlinx.coroutines.channels.BroadcastChannelImpl.access$removeSubscriber(r1, r2)     // Catch: java.lang.Throwable -> L1b
                boolean r4 = super.cancelImpl$kotlinx_coroutines_core(r4)     // Catch: java.lang.Throwable -> L1b
                r0.unlock()
                return r4
            L1b:
                r4 = move-exception
                r0.unlock()
                throw r4
        }

        @Override // kotlinx.coroutines.channels.BufferedChannel
        public /* bridge */ /* synthetic */ boolean cancelImpl$kotlinx_coroutines_core(java.lang.Throwable r1) {
                r0 = this;
                boolean r1 = r0.cancelImpl(r1)
                return r1
        }
    }

    /* compiled from: BroadcastChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberConflated;", "Lkotlinx/coroutines/channels/ConflatedBufferedChannel;", "(Lkotlinx/coroutines/channels/BroadcastChannelImpl;)V", "cancelImpl", "", "cause", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    private final class SubscriberConflated extends kotlinx.coroutines.channels.ConflatedBufferedChannel<E> {
        final /* synthetic */ kotlinx.coroutines.channels.BroadcastChannelImpl<E> this$0;

        public SubscriberConflated(kotlinx.coroutines.channels.BroadcastChannelImpl r7) {
                r6 = this;
                r6.this$0 = r7
                kotlinx.coroutines.channels.BufferOverflow r2 = kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST
                r4 = 4
                r5 = 0
                r1 = 1
                r3 = 0
                r0 = r6
                r0.<init>(r1, r2, r3, r4, r5)
                return
        }

        public boolean cancelImpl(java.lang.Throwable r3) {
                r2 = this;
                kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r2.this$0
                r1 = r2
                kotlinx.coroutines.channels.ReceiveChannel r1 = (kotlinx.coroutines.channels.ReceiveChannel) r1
                kotlinx.coroutines.channels.BroadcastChannelImpl.access$removeSubscriber(r0, r1)
                boolean r3 = super.cancelImpl$kotlinx_coroutines_core(r3)
                return r3
        }

        @Override // kotlinx.coroutines.channels.BufferedChannel
        public /* bridge */ /* synthetic */ boolean cancelImpl$kotlinx_coroutines_core(java.lang.Throwable r1) {
                r0 = this;
                boolean r1 = r0.cancelImpl(r1)
                return r1
        }
    }

    public BroadcastChannelImpl(int r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r0, r1)
            r2.capacity = r3
            r0 = 1
            if (r3 >= r0) goto L2d
            r0 = -1
            if (r3 != r0) goto Le
            goto L2d
        Le:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BroadcastChannel capacity must be positive or Channel.CONFLATED, but "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = " was specified"
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L2d:
            java.util.concurrent.locks.ReentrantLock r3 = new java.util.concurrent.locks.ReentrantLock
            r3.<init>()
            r2.lock = r3
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
            r2.subscribers = r3
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.channels.BroadcastChannelKt.access$getNO_ELEMENT$p()
            r2.lastConflatedElement = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.onSendInternalResult = r3
            return
    }

    public static final /* synthetic */ java.util.concurrent.locks.ReentrantLock access$getLock$p(kotlinx.coroutines.channels.BroadcastChannelImpl r0) {
            java.util.concurrent.locks.ReentrantLock r0 = r0.lock
            return r0
    }

    public static final /* synthetic */ java.util.HashMap access$getOnSendInternalResult$p(kotlinx.coroutines.channels.BroadcastChannelImpl r0) {
            java.util.HashMap<kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object> r0 = r0.onSendInternalResult
            return r0
    }

    public static final /* synthetic */ void access$removeSubscriber(kotlinx.coroutines.channels.BroadcastChannelImpl r0, kotlinx.coroutines.channels.ReceiveChannel r1) {
            r0.removeSubscriber(r1)
            return
    }

    public static /* synthetic */ void getValue$annotations() {
            return
    }

    public static /* synthetic */ void getValueOrNull$annotations() {
            return
    }

    private final void removeSubscriber(kotlinx.coroutines.channels.ReceiveChannel<? extends E> r6) {
            r5 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r5.lock
            java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
            r0.lock()
            java.util.List<? extends kotlinx.coroutines.channels.BufferedChannel<E>> r1 = r5.subscribers     // Catch: java.lang.Throwable -> L33
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L33
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L33
            r2.<init>()     // Catch: java.lang.Throwable -> L33
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L33
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L33
        L16:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L33
            if (r3 == 0) goto L29
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L33
            r4 = r3
            kotlinx.coroutines.channels.BufferedChannel r4 = (kotlinx.coroutines.channels.BufferedChannel) r4     // Catch: java.lang.Throwable -> L33
            if (r4 == r6) goto L16
            r2.add(r3)     // Catch: java.lang.Throwable -> L33
            goto L16
        L29:
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L33
            r5.subscribers = r2     // Catch: java.lang.Throwable -> L33
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L33
            r0.unlock()
            return
        L33:
            r6 = move-exception
            r0.unlock()
            throw r6
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public boolean cancelImpl$kotlinx_coroutines_core(java.lang.Throwable r4) {
            r3 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r3.lock
            java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
            r0.lock()
            java.util.List<? extends kotlinx.coroutines.channels.BufferedChannel<E>> r1 = r3.subscribers     // Catch: java.lang.Throwable -> L2d
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2d
        Lf:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L1f
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L2d
            kotlinx.coroutines.channels.BufferedChannel r2 = (kotlinx.coroutines.channels.BufferedChannel) r2     // Catch: java.lang.Throwable -> L2d
            r2.cancelImpl$kotlinx_coroutines_core(r4)     // Catch: java.lang.Throwable -> L2d
            goto Lf
        L1f:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BroadcastChannelKt.access$getNO_ELEMENT$p()     // Catch: java.lang.Throwable -> L2d
            r3.lastConflatedElement = r1     // Catch: java.lang.Throwable -> L2d
            boolean r4 = super.cancelImpl$kotlinx_coroutines_core(r4)     // Catch: java.lang.Throwable -> L2d
            r0.unlock()
            return r4
        L2d:
            r4 = move-exception
            r0.unlock()
            throw r4
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public boolean close(java.lang.Throwable r6) {
            r5 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r5.lock
            java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
            r0.lock()
            java.util.List<? extends kotlinx.coroutines.channels.BufferedChannel<E>> r1 = r5.subscribers     // Catch: java.lang.Throwable -> L51
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L51
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L51
        Lf:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L51
            if (r2 == 0) goto L1f
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L51
            kotlinx.coroutines.channels.BufferedChannel r2 = (kotlinx.coroutines.channels.BufferedChannel) r2     // Catch: java.lang.Throwable -> L51
            r2.close(r6)     // Catch: java.lang.Throwable -> L51
            goto Lf
        L1f:
            java.util.List<? extends kotlinx.coroutines.channels.BufferedChannel<E>> r1 = r5.subscribers     // Catch: java.lang.Throwable -> L51
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L51
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L51
            r2.<init>()     // Catch: java.lang.Throwable -> L51
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L51
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L51
        L2e:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L51
            if (r3 == 0) goto L45
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L51
            r4 = r3
            kotlinx.coroutines.channels.BufferedChannel r4 = (kotlinx.coroutines.channels.BufferedChannel) r4     // Catch: java.lang.Throwable -> L51
            boolean r4 = r4.hasElements$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> L51
            if (r4 == 0) goto L2e
            r2.add(r3)     // Catch: java.lang.Throwable -> L51
            goto L2e
        L45:
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L51
            r5.subscribers = r2     // Catch: java.lang.Throwable -> L51
            boolean r6 = super.close(r6)     // Catch: java.lang.Throwable -> L51
            r0.unlock()
            return r6
        L51:
            r6 = move-exception
            r0.unlock()
            throw r6
    }

    public final int getCapacity() {
            r1 = this;
            int r0 = r1.capacity
            return r0
    }

    public final E getValue() {
            r3 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r3.lock
            java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
            r0.lock()
            boolean r1 = r3.isClosedForSend()     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L1d
            java.lang.Throwable r1 = r3.getCloseCause()     // Catch: java.lang.Throwable -> L37
            if (r1 != 0) goto L1c
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L37
            java.lang.String r2 = "This broadcast channel is closed"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L37
            java.lang.Throwable r1 = (java.lang.Throwable) r1     // Catch: java.lang.Throwable -> L37
        L1c:
            throw r1     // Catch: java.lang.Throwable -> L37
        L1d:
            java.lang.Object r1 = r3.lastConflatedElement     // Catch: java.lang.Throwable -> L37
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BroadcastChannelKt.access$getNO_ELEMENT$p()     // Catch: java.lang.Throwable -> L37
            if (r1 == r2) goto L2b
            java.lang.Object r1 = r3.lastConflatedElement     // Catch: java.lang.Throwable -> L37
            r0.unlock()
            return r1
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L37
            java.lang.String r2 = "No value"
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L37
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L37
            throw r1     // Catch: java.lang.Throwable -> L37
        L37:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    public final E getValueOrNull() {
            r4 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r4.lock
            java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
            r0.lock()
            boolean r1 = r4.isClosedForReceive()     // Catch: java.lang.Throwable -> L1e
            r2 = 0
            if (r1 == 0) goto Lf
            goto L1a
        Lf:
            java.lang.Object r1 = r4.lastConflatedElement     // Catch: java.lang.Throwable -> L1e
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.channels.BroadcastChannelKt.access$getNO_ELEMENT$p()     // Catch: java.lang.Throwable -> L1e
            if (r1 != r3) goto L18
            goto L1a
        L18:
            java.lang.Object r2 = r4.lastConflatedElement     // Catch: java.lang.Throwable -> L1e
        L1a:
            r0.unlock()
            return r2
        L1e:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public boolean isClosedForSend() {
            r2 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r2.lock
            java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
            r0.lock()
            boolean r1 = super.isClosedForSend()     // Catch: java.lang.Throwable -> Lf
            r0.unlock()
            return r1
        Lf:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    public kotlinx.coroutines.channels.ReceiveChannel<E> openSubscription() {
            r4 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r4.lock
            java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
            r0.lock()
            int r1 = r4.capacity     // Catch: java.lang.Throwable -> L54
            r2 = -1
            if (r1 != r2) goto L14
            kotlinx.coroutines.channels.BroadcastChannelImpl$SubscriberConflated r1 = new kotlinx.coroutines.channels.BroadcastChannelImpl$SubscriberConflated     // Catch: java.lang.Throwable -> L54
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L54
        L11:
            kotlinx.coroutines.channels.BufferedChannel r1 = (kotlinx.coroutines.channels.BufferedChannel) r1     // Catch: java.lang.Throwable -> L54
            goto L1a
        L14:
            kotlinx.coroutines.channels.BroadcastChannelImpl$SubscriberBuffered r1 = new kotlinx.coroutines.channels.BroadcastChannelImpl$SubscriberBuffered     // Catch: java.lang.Throwable -> L54
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L54
            goto L11
        L1a:
            boolean r2 = r4.isClosedForSend()     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L35
            java.lang.Object r2 = r4.lastConflatedElement     // Catch: java.lang.Throwable -> L54
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.channels.BroadcastChannelKt.access$getNO_ELEMENT$p()     // Catch: java.lang.Throwable -> L54
            if (r2 != r3) goto L35
            java.lang.Throwable r2 = r4.getCloseCause()     // Catch: java.lang.Throwable -> L54
            r1.close(r2)     // Catch: java.lang.Throwable -> L54
            kotlinx.coroutines.channels.ReceiveChannel r1 = (kotlinx.coroutines.channels.ReceiveChannel) r1     // Catch: java.lang.Throwable -> L54
            r0.unlock()
            return r1
        L35:
            java.lang.Object r2 = r4.lastConflatedElement     // Catch: java.lang.Throwable -> L54
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.channels.BroadcastChannelKt.access$getNO_ELEMENT$p()     // Catch: java.lang.Throwable -> L54
            if (r2 == r3) goto L44
            java.lang.Object r2 = r4.getValue()     // Catch: java.lang.Throwable -> L54
            r1.mo8126trySendJP2dKIU(r2)     // Catch: java.lang.Throwable -> L54
        L44:
            java.util.List<? extends kotlinx.coroutines.channels.BufferedChannel<E>> r2 = r4.subscribers     // Catch: java.lang.Throwable -> L54
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L54
            java.util.List r2 = kotlin.collections.CollectionsKt.plus(r2, r1)     // Catch: java.lang.Throwable -> L54
            r4.subscribers = r2     // Catch: java.lang.Throwable -> L54
            r0.unlock()
            kotlinx.coroutines.channels.ReceiveChannel r1 = (kotlinx.coroutines.channels.ReceiveChannel) r1
            return r1
        L54:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected void registerSelectForSend(kotlinx.coroutines.selects.SelectInstance<?> r8, java.lang.Object r9) {
            r7 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r7.lock
            java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
            r0.lock()
            java.util.HashMap<kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object> r1 = r7.onSendInternalResult     // Catch: java.lang.Throwable -> L34
            java.lang.Object r1 = r1.remove(r8)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L16
            r8.selectInRegistrationPhase(r1)     // Catch: java.lang.Throwable -> L34
            r0.unlock()
            return
        L16:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L34
            r0.unlock()
            kotlin.coroutines.CoroutineContext r0 = r8.getContext()
            kotlinx.coroutines.CoroutineScope r1 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            kotlinx.coroutines.CoroutineStart r3 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
            kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2 r0 = new kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2
            r2 = 0
            r0.<init>(r7, r9, r8, r2)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 1
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
        L34:
            r8 = move-exception
            r0.unlock()
            throw r8
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public java.lang.Object send(E r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r8 instanceof kotlinx.coroutines.channels.BroadcastChannelImpl$send$1
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.channels.BroadcastChannelImpl$send$1 r0 = (kotlinx.coroutines.channels.BroadcastChannelImpl$send$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            kotlinx.coroutines.channels.BroadcastChannelImpl$send$1 r0 = new kotlinx.coroutines.channels.BroadcastChannelImpl$send$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.L$2
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r2 = r0.L$1
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.channels.BroadcastChannelImpl r4 = (kotlinx.coroutines.channels.BroadcastChannelImpl) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L80
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.concurrent.locks.ReentrantLock r8 = r6.lock
            java.util.concurrent.locks.Lock r8 = (java.util.concurrent.locks.Lock) r8
            r8.lock()
            boolean r2 = r6.isClosedForSend()     // Catch: java.lang.Throwable -> L9e
            if (r2 != 0) goto L99
            int r2 = r6.capacity     // Catch: java.lang.Throwable -> L9e
            r4 = -1
            if (r2 != r4) goto L53
            r6.lastConflatedElement = r7     // Catch: java.lang.Throwable -> L9e
        L53:
            java.util.List<? extends kotlinx.coroutines.channels.BufferedChannel<E>> r2 = r6.subscribers     // Catch: java.lang.Throwable -> L9e
            r8.unlock()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r8 = r2.iterator()
            r4 = r6
            r5 = r8
            r8 = r7
            r7 = r5
        L62:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L96
            java.lang.Object r2 = r7.next()
            kotlinx.coroutines.channels.BufferedChannel r2 = (kotlinx.coroutines.channels.BufferedChannel) r2
            r0.L$0 = r4
            r0.L$1 = r8
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r2 = r2.sendBroadcast$kotlinx_coroutines_core(r8, r0)
            if (r2 != r1) goto L7d
            return r1
        L7d:
            r5 = r2
            r2 = r8
            r8 = r5
        L80:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L94
            boolean r8 = r4.isClosedForSend()
            if (r8 != 0) goto L8f
            goto L94
        L8f:
            java.lang.Throwable r7 = r4.getSendException()
            throw r7
        L94:
            r8 = r2
            goto L62
        L96:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L99:
            java.lang.Throwable r7 = r6.getSendException()     // Catch: java.lang.Throwable -> L9e
            throw r7     // Catch: java.lang.Throwable -> L9e
        L9e:
            r7 = move-exception
            r8.unlock()
            throw r7
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public java.lang.String toString() {
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = r11.lastConflatedElement
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BroadcastChannelKt.access$getNO_ELEMENT$p()
            if (r1 == r2) goto L25
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "CONFLATED_ELEMENT="
            r1.<init>(r2)
            java.lang.Object r2 = r11.lastConflatedElement
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "; "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            goto L27
        L25:
            java.lang.String r1 = ""
        L27:
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "BROADCAST=<"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = super.toString()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ">; SUBSCRIBERS="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.List<? extends kotlinx.coroutines.channels.BufferedChannel<E>> r1 = r11.subscribers
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.String r1 = ";"
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r1 = "<"
            r4 = r1
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.String r1 = ">"
            r5 = r1
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r9 = 56
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r1 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    /* renamed from: trySend-JP2dKIU  reason: not valid java name */
    public java.lang.Object mo8126trySendJP2dKIU(E r4) {
            r3 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r3.lock
            java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
            r0.lock()
            boolean r1 = r3.isClosedForSend()     // Catch: java.lang.Throwable -> L72
            if (r1 == 0) goto L15
            java.lang.Object r4 = super.mo8126trySendJP2dKIU(r4)     // Catch: java.lang.Throwable -> L72
            r0.unlock()
            return r4
        L15:
            java.util.List<? extends kotlinx.coroutines.channels.BufferedChannel<E>> r1 = r3.subscribers     // Catch: java.lang.Throwable -> L72
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L72
            boolean r2 = r1 instanceof java.util.Collection     // Catch: java.lang.Throwable -> L72
            if (r2 == 0) goto L27
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L72
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L72
            if (r2 == 0) goto L27
            goto L47
        L27:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L72
        L2b:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L72
            if (r2 == 0) goto L47
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L72
            kotlinx.coroutines.channels.BufferedChannel r2 = (kotlinx.coroutines.channels.BufferedChannel) r2     // Catch: java.lang.Throwable -> L72
            boolean r2 = r2.shouldSendSuspend$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> L72
            if (r2 == 0) goto L2b
            kotlinx.coroutines.channels.ChannelResult$Companion r4 = kotlinx.coroutines.channels.ChannelResult.Companion     // Catch: java.lang.Throwable -> L72
            java.lang.Object r4 = r4.m8150failurePtdJZtk()     // Catch: java.lang.Throwable -> L72
            r0.unlock()
            return r4
        L47:
            int r1 = r3.capacity     // Catch: java.lang.Throwable -> L72
            r2 = -1
            if (r1 != r2) goto L4e
            r3.lastConflatedElement = r4     // Catch: java.lang.Throwable -> L72
        L4e:
            java.util.List<? extends kotlinx.coroutines.channels.BufferedChannel<E>> r1 = r3.subscribers     // Catch: java.lang.Throwable -> L72
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L72
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L72
        L56:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L72
            if (r2 == 0) goto L66
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L72
            kotlinx.coroutines.channels.BufferedChannel r2 = (kotlinx.coroutines.channels.BufferedChannel) r2     // Catch: java.lang.Throwable -> L72
            r2.mo8126trySendJP2dKIU(r4)     // Catch: java.lang.Throwable -> L72
            goto L56
        L66:
            kotlinx.coroutines.channels.ChannelResult$Companion r4 = kotlinx.coroutines.channels.ChannelResult.Companion     // Catch: java.lang.Throwable -> L72
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L72
            java.lang.Object r4 = r4.m8151successJP2dKIU(r1)     // Catch: java.lang.Throwable -> L72
            r0.unlock()
            return r4
        L72:
            r4 = move-exception
            r0.unlock()
            throw r4
    }
}
