package p1;
/* renamed from: p1.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class RunnableC0709i implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5989d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5990e;

    public /* synthetic */ RunnableC0709i(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f5989d = r1
            r0.f5990e = r2
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            int r0 = r7.f5989d
            switch(r0) {
                case 0: goto Lb5;
                case 1: goto L76;
                case 2: goto L57;
                case 3: goto L3e;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r7.f5990e
            r0.w r0 = (r0.C0851w) r0
            r0.removeCallbacks(r7)
            android.view.MotionEvent r2 = r0.f6974p0
            if (r2 == 0) goto L3d
            r0 = 0
            int r1 = r2.getToolType(r0)
            r3 = 3
            r4 = 1
            if (r1 != r3) goto L1a
            r0 = r4
        L1a:
            int r1 = r2.getActionMasked()
            if (r0 == 0) goto L27
            r0 = 10
            if (r1 == r0) goto L3d
            if (r1 == r4) goto L3d
            goto L29
        L27:
            if (r1 == r4) goto L3d
        L29:
            r0 = 7
            if (r1 == r0) goto L31
            r3 = 9
            if (r1 == r3) goto L31
            r0 = 2
        L31:
            r3 = r0
            java.lang.Object r0 = r7.f5990e
            r1 = r0
            r0.w r1 = (r0.C0851w) r1
            long r4 = r1.f6976q0
            r6 = 0
            r1.H(r2, r3, r4, r6)
        L3d:
            return
        L3e:
            java.lang.Object r0 = r7.f5990e
            com.guild.glory.updated.dbs3.engine.BotService r0 = (com.guild.glory.updated.dbs3.engine.BotService) r0
            boolean r1 = com.guild.glory.updated.dbs3.engine.BotService.access$getStopRequested$p(r0)
            if (r1 != 0) goto L49
            goto L56
        L49:
            java.util.concurrent.ExecutorService r1 = com.guild.glory.updated.dbs3.engine.BotService.access$getOverlayExecutor$p(r0)
            p1.h r2 = new p1.h
            r3 = 2
            r2.<init>(r0, r3)
            r1.execute(r2)
        L56:
            return
        L57:
            java.lang.Object r0 = r7.f5990e
            com.guild.glory.updated.dbs3.engine.BotService r0 = (com.guild.glory.updated.dbs3.engine.BotService) r0
            android.view.View r1 = com.guild.glory.updated.dbs3.engine.BotService.access$getOverlayRoot$p(r0)
            if (r1 != 0) goto L68
            android.view.View r1 = com.guild.glory.updated.dbs3.engine.BotService.access$getBubbleRoot$p(r0)
            if (r1 != 0) goto L68
            goto L75
        L68:
            java.util.concurrent.ExecutorService r1 = com.guild.glory.updated.dbs3.engine.BotService.access$getOverlayExecutor$p(r0)
            p1.h r2 = new p1.h
            r3 = 1
            r2.<init>(r0, r3)
            r1.execute(r2)
        L75:
            return
        L76:
            boolean r0 = p1.AbstractC0718r.g()
            if (r0 == 0) goto L91
            boolean r0 = p1.AbstractC0718r.j()
            if (r0 != 0) goto L83
            goto L91
        L83:
            java.lang.Object r0 = r7.f5990e
            com.guild.glory.updated.dbs3.engine.BotService r0 = (com.guild.glory.updated.dbs3.engine.BotService) r0
            android.os.Handler r0 = com.guild.glory.updated.dbs3.engine.BotService.access$getGuardHandler$p(r0)
            r1 = 1000(0x3e8, double:4.94E-321)
            r0.postDelayed(r7, r1)
            goto Lb4
        L91:
            p1.F r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.Companion
            r0.getClass()
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.access$getInstance$cp()
            if (r0 == 0) goto L9f
            r0.forceStop()
        L9f:
            p1.u r0 = p1.C0721u.f6070f
            if (r0 == 0) goto La6
            r0.d()
        La6:
            java.lang.Object r0 = r7.f5990e
            com.guild.glory.updated.dbs3.engine.BotService r0 = (com.guild.glory.updated.dbs3.engine.BotService) r0
            com.guild.glory.updated.dbs3.engine.BotService.access$removeOverlay(r0)
            java.lang.Object r0 = r7.f5990e
            com.guild.glory.updated.dbs3.engine.BotService r0 = (com.guild.glory.updated.dbs3.engine.BotService) r0
            r0.stopSelf()
        Lb4:
            return
        Lb5:
            java.lang.Object r0 = r7.f5990e
            com.guild.glory.updated.dbs3.engine.BotService r0 = (com.guild.glory.updated.dbs3.engine.BotService) r0
            java.util.concurrent.ExecutorService r1 = com.guild.glory.updated.dbs3.engine.BotService.access$getAccessExecutor$p(r0)
            p1.h r2 = new p1.h
            r3 = 0
            r2.<init>(r0, r3)
            r1.execute(r2)
            return
    }
}
