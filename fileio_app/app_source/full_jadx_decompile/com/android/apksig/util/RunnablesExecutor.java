package com.android.apksig.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public interface RunnablesExecutor {
    public static final com.android.apksig.util.RunnablesExecutor MULTI_THREADED = null;
    public static final com.android.apksig.util.RunnablesExecutor SINGLE_THREADED = null;

    /* renamed from: com.android.apksig.util.RunnablesExecutor$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    class AnonymousClass1 implements com.android.apksig.util.RunnablesExecutor {
        private final int PARALLELISM;
        private final int QUEUE_SIZE;

        AnonymousClass1() {
                r2 = this;
                r2.<init>()
                java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
                int r0 = r0.availableProcessors()
                r1 = 32
                int r0 = java.lang.Math.min(r1, r0)
                r2.PARALLELISM = r0
                r0 = 4
                r2.QUEUE_SIZE = r0
                return
        }

        static /* synthetic */ void lambda$execute$0(com.android.apksig.util.RunnablesProvider r1, java.util.concurrent.Phaser r2) {
                java.lang.Runnable r0 = r1.createRunnable()
                r0.run()
                r2.arriveAndDeregister()
                return
        }

        @Override // com.android.apksig.util.RunnablesExecutor
        public void execute(com.android.apksig.util.RunnablesProvider r10) {
                r9 = this;
                java.util.concurrent.ThreadPoolExecutor r8 = new java.util.concurrent.ThreadPoolExecutor
                int r1 = r9.PARALLELISM
                int r2 = r9.PARALLELISM
                r3 = 0
                java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
                java.util.concurrent.ArrayBlockingQueue r6 = new java.util.concurrent.ArrayBlockingQueue
                r0 = 4
                r6.<init>(r0)
                java.util.concurrent.ThreadPoolExecutor$CallerRunsPolicy r7 = new java.util.concurrent.ThreadPoolExecutor$CallerRunsPolicy
                r7.<init>()
                r0 = r8
                r0.<init>(r1, r2, r3, r5, r6, r7)
                java.util.concurrent.Phaser r1 = new java.util.concurrent.Phaser
                r2 = 1
                r1.<init>(r2)
                r2 = 0
            L20:
                int r3 = r9.PARALLELISM
                if (r2 >= r3) goto L32
                com.android.apksig.util.RunnablesExecutor$1$$ExternalSyntheticLambda0 r3 = new com.android.apksig.util.RunnablesExecutor$1$$ExternalSyntheticLambda0
                r3.<init>(r10, r1)
                r1.register()
                r0.execute(r3)
                int r2 = r2 + 1
                goto L20
            L32:
                r1.arriveAndAwaitAdvance()
                r0.shutdownNow()
                return
        }
    }

    static {
            com.android.apksig.util.RunnablesExecutor$$ExternalSyntheticLambda0 r0 = new com.android.apksig.util.RunnablesExecutor$$ExternalSyntheticLambda0
            r0.<init>()
            com.android.apksig.util.RunnablesExecutor.SINGLE_THREADED = r0
            com.android.apksig.util.RunnablesExecutor$1 r0 = new com.android.apksig.util.RunnablesExecutor$1
            r0.<init>()
            com.android.apksig.util.RunnablesExecutor.MULTI_THREADED = r0
            return
    }

    static /* synthetic */ void lambda$static$0(com.android.apksig.util.RunnablesProvider r1) {
            java.lang.Runnable r0 = r1.createRunnable()
            r0.run()
            return
    }

    void execute(com.android.apksig.util.RunnablesProvider r1);
}
