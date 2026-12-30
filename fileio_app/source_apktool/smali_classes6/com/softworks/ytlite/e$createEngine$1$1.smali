.class final Lcom/softworks/ytlite/e$createEngine$1$1;
.super Lkotlin/jvm/internal/Lambda;
.source "e.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/softworks/ytlite/e;->createEngine()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Boolean;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\u0008\u0004"
    }
    d2 = {
        "<anonymous>",
        "",
        "<anonymous parameter 0>",
        "",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $eng:Lcom/softworks/ytlite/VideoEngine;

.field final synthetic this$0:Lcom/softworks/ytlite/e;


# direct methods
.method constructor <init>(Lcom/softworks/ytlite/e;Lcom/softworks/ytlite/VideoEngine;)V
    .locals 1

    iput-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    iput-object p2, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1, "p1"    # Ljava/lang/Object;

    .line 286
    move-object v0, p1

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/e$createEngine$1$1;->invoke(Z)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke(Z)V
    .locals 9

    .line 287
    const/4 p1, 0x6

    new-array v0, p1, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-static {v2}, Lcom/softworks/ytlite/e;->access$getCycleCount$p(Lcom/softworks/ytlite/e;)I

    move-result v2

    .line 288
    iget-object v3, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v3}, Lcom/softworks/ytlite/VideoEngine;->getTargetPlayedFull()Z

    move-result v3

    iget-object v4, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v4}, Lcom/softworks/ytlite/VideoEngine;->getMissionExhausted()Z

    move-result v4

    .line 289
    iget-object v5, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v5}, Lcom/softworks/ytlite/VideoEngine;->isPlaying()Z

    move-result v5

    iget-object v6, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v6}, Lcom/softworks/ytlite/VideoEngine;->getTargetVideoIdForLog()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "engine cycle done \u2013 cyclesDone="

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v7, " fullTargetPlayed="

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " missionExhausted="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " playing="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " targetId="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 287
    invoke-static {v0, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 300
    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->getTargetPlayedFull()Z

    move-result v0

    const/4 v2, 0x1

    if-nez v0, :cond_6

    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->getMissionExhausted()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_0

    .line 346
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-static {v0}, Lcom/softworks/ytlite/e;->access$getCycleCount$p(Lcom/softworks/ytlite/e;)I

    move-result v3

    add-int/2addr v3, v2

    invoke-static {v0, v3}, Lcom/softworks/ytlite/e;->access$setCycleCount$p(Lcom/softworks/ytlite/e;I)V

    .line 347
    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->getAllTargetsDone()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 348
    new-array p1, p1, [B

    fill-array-data p1, :array_2

    new-array v0, v1, [B

    fill-array-data v0, :array_3

    invoke-static {p1, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object p1

    const/16 v0, 0x24

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 349
    iget-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-virtual {p1}, Lcom/softworks/ytlite/e;->stopSelf()V

    goto/16 :goto_1

    .line 350
    :cond_1
    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->getMultiTargetActive()Z

    move-result v0

    const-string v2, ") \u2013 stopping"

    if-eqz v0, :cond_3

    .line 356
    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-static {v0}, Lcom/softworks/ytlite/e;->access$getCycleCount$p(Lcom/softworks/ytlite/e;)I

    move-result v0

    if-le v0, v1, :cond_2

    .line 357
    new-array p1, p1, [B

    fill-array-data p1, :array_6

    new-array v0, v1, [B

    fill-array-data v0, :array_7

    invoke-static {p1, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-static {v0}, Lcom/softworks/ytlite/e;->access$getCycleCount$p(Lcom/softworks/ytlite/e;)I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "multi-target safety cap reached ("

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 358
    iget-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-virtual {p1}, Lcom/softworks/ytlite/e;->stopSelf()V

    goto/16 :goto_1

    .line 360
    :cond_2
    iget-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {p1, v0}, Lcom/softworks/ytlite/e;->access$scheduleNextCycle(Lcom/softworks/ytlite/e;Lcom/softworks/ytlite/VideoEngine;)V

    goto/16 :goto_1

    .line 362
    :cond_3
    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-static {v0}, Lcom/softworks/ytlite/e;->access$getPlayedThisOpen(Lcom/softworks/ytlite/e;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 364
    new-array p1, p1, [B

    fill-array-data p1, :array_8

    new-array v0, v1, [B

    fill-array-data v0, :array_9

    invoke-static {p1, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object p1

    const/16 v0, 0x3c

    new-array v0, v0, [B

    fill-array-data v0, :array_a

    new-array v1, v1, [B

    fill-array-data v1, :array_b

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 365
    iget-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-virtual {p1}, Lcom/softworks/ytlite/e;->stopSelf()V

    goto/16 :goto_1

    .line 366
    :cond_4
    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-static {v0}, Lcom/softworks/ytlite/e;->access$getCycleCount$p(Lcom/softworks/ytlite/e;)I

    move-result v0

    const/4 v3, 0x2

    if-le v0, v3, :cond_5

    .line 367
    new-array p1, p1, [B

    fill-array-data p1, :array_c

    new-array v0, v1, [B

    fill-array-data v0, :array_d

    invoke-static {p1, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-static {v0}, Lcom/softworks/ytlite/e;->access$getCycleCount$p(Lcom/softworks/ytlite/e;)I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "cycle cap reached ("

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 368
    iget-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-virtual {p1}, Lcom/softworks/ytlite/e;->stopSelf()V

    goto/16 :goto_1

    .line 370
    :cond_5
    iget-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {p1, v0}, Lcom/softworks/ytlite/e;->access$scheduleNextCycle(Lcom/softworks/ytlite/e;Lcom/softworks/ytlite/VideoEngine;)V

    goto/16 :goto_1

    .line 301
    :cond_6
    :goto_0
    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->getTargetPlayedFull()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 317
    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->advanceToNextTarget()Ljava/lang/String;

    move-result-object v0

    .line 318
    .local v0, "nextId":Ljava/lang/String;
    move-object v3, v0

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    xor-int/2addr v3, v2

    if-eqz v3, :cond_7

    .line 319
    iget-object v3, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-static {v3, v2}, Lcom/softworks/ytlite/e;->access$setPlayedThisOpen(Lcom/softworks/ytlite/e;Z)V

    .line 320
    new-array p1, p1, [B

    fill-array-data p1, :array_e

    new-array v1, v1, [B

    fill-array-data v1, :array_f

    invoke-static {p1, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "target fully played \u2013 advancing to next target "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 321
    iget-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    iget-object v1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {p1, v1}, Lcom/softworks/ytlite/e;->access$scheduleNextCycle(Lcom/softworks/ytlite/e;Lcom/softworks/ytlite/VideoEngine;)V

    goto/16 :goto_1

    .line 323
    :cond_7
    iget-object v2, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    iget-object v3, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v3}, Lcom/softworks/ytlite/VideoEngine;->getTargetPlayedFull()Z

    move-result v3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/e;->access$setPlayedThisOpen(Lcom/softworks/ytlite/e;Z)V

    .line 324
    new-array p1, p1, [B

    fill-array-data p1, :array_10

    new-array v2, v1, [B

    fill-array-data v2, :array_11

    invoke-static {p1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object p1

    const/16 v2, 0x1f

    new-array v2, v2, [B

    fill-array-data v2, :array_12

    new-array v1, v1, [B

    fill-array-data v1, :array_13

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 325
    iget-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-virtual {p1}, Lcom/softworks/ytlite/e;->stopSelf()V

    .end local v0    # "nextId":Ljava/lang/String;
    goto/16 :goto_1

    .line 327
    :cond_8
    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->getMultiTargetActive()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 333
    iget-object v0, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->advanceToNextTarget()Ljava/lang/String;

    move-result-object v0

    .line 334
    .restart local v0    # "nextId":Ljava/lang/String;
    move-object v3, v0

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    xor-int/2addr v2, v3

    if-eqz v2, :cond_9

    .line 335
    new-array p1, p1, [B

    fill-array-data p1, :array_14

    new-array v1, v1, [B

    fill-array-data v1, :array_15

    invoke-static {p1, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "target b3 done \u2013 advancing to next target "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 336
    iget-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    iget-object v1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {p1, v1}, Lcom/softworks/ytlite/e;->access$scheduleNextCycle(Lcom/softworks/ytlite/e;Lcom/softworks/ytlite/VideoEngine;)V

    goto :goto_1

    .line 338
    :cond_9
    new-array p1, p1, [B

    fill-array-data p1, :array_16

    new-array v2, v1, [B

    fill-array-data v2, :array_17

    invoke-static {p1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object p1

    const/16 v2, 0x22

    new-array v2, v2, [B

    fill-array-data v2, :array_18

    new-array v1, v1, [B

    fill-array-data v1, :array_19

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 339
    iget-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-virtual {p1}, Lcom/softworks/ytlite/e;->stopSelf()V

    .end local v0    # "nextId":Ljava/lang/String;
    goto :goto_1

    .line 342
    :cond_a
    new-array p1, p1, [B

    fill-array-data p1, :array_1a

    new-array v0, v1, [B

    fill-array-data v0, :array_1b

    invoke-static {p1, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object p1

    const/16 v0, 0x1d

    new-array v0, v0, [B

    fill-array-data v0, :array_1c

    new-array v1, v1, [B

    fill-array-data v1, :array_1d

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 343
    iget-object p1, p0, Lcom/softworks/ytlite/e$createEngine$1$1;->this$0:Lcom/softworks/ytlite/e;

    invoke-virtual {p1}, Lcom/softworks/ytlite/e;->stopSelf()V

    .line 373
    :goto_1
    return-void

    :array_0
    .array-data 1
        0x5bt
        0x78t
        -0x5dt
        -0x52t
        0x79t
        -0x19t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x2t
        0xct
        -0x11t
        -0x39t
        0xdt
        -0x7et
        -0x5dt
        0x68t
    .end array-data

    :array_2
    .array-data 1
        -0x72t
        0x6ft
        0x65t
        0x0t
        -0x66t
        -0x46t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x29t
        0x1bt
        0x29t
        0x69t
        -0x12t
        -0x21t
        -0x2et
        -0x2ft
    .end array-data

    :array_4
    .array-data 1
        0x1at
        -0x6ft
        -0x77t
        0x7et
        0x35t
        0x27t
        -0x6ft
        0x5at
        0xft
        -0x68t
        -0x3bt
        0x2at
        0x26t
        0x30t
        -0x65t
        0x50t
        0xft
        -0x72t
        -0x3bt
        0x3at
        0x28t
        0x2ct
        -0x67t
        0x15t
        -0x67t
        0x7dt
        0x76t
        0x7et
        0x34t
        0x36t
        -0x6dt
        0x45t
        0xbt
        -0x6ct
        -0x75t
        0x39t
    .end array-data

    :array_5
    .array-data 1
        0x7bt
        -0x3t
        -0x1bt
        0x5et
        0x47t
        0x42t
        -0x4t
        0x35t
    .end array-data

    :array_6
    .array-data 1
        -0x2t
        -0x2et
        0x53t
        -0x1dt
        0x4dt
        -0x61t
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x59t
        -0x5at
        0x1ft
        -0x76t
        0x39t
        -0x6t
        -0x7dt
        0x77t
    .end array-data

    :array_8
    .array-data 1
        0x42t
        0x3ft
        -0x2at
        0x34t
        0x31t
        0x52t
    .end array-data

    nop

    :array_9
    .array-data 1
        0x1bt
        0x4bt
        -0x66t
        0x5dt
        0x45t
        0x37t
        0x3ft
        0x70t
    .end array-data

    :array_a
    .array-data 1
        0x45t
        0x78t
        -0x77t
        -0x10t
        -0x2t
        0x45t
        -0x3bt
        -0x75t
        0x54t
        0x78t
        -0x66t
        -0x14t
        -0x6t
        0x45t
        -0x64t
        -0x3ct
        0x4at
        0x77t
        -0x62t
        -0x4bt
        -0x15t
        0x49t
        -0x2bt
        -0x28t
        0x4t
        0x7bt
        -0x75t
        -0x10t
        -0xft
        0x1t
        0x5et
        0x2bt
        -0x49t
        0x34t
        -0x78t
        -0x1ft
        -0x10t
        0x51t
        -0x34t
        -0x3et
        0x4at
        0x73t
        -0x25t
        -0x43t
        -0x52t
        0x1t
        -0x34t
        -0x39t
        0x45t
        0x6dt
        -0x25t
        -0x1bt
        -0x6t
        0x53t
        -0x64t
        -0x3ct
        0x54t
        0x71t
        -0x6bt
        -0x44t
    .end array-data

    :array_b
    .array-data 1
        0x24t
        0x14t
        -0x5t
        -0x6bt
        -0x61t
        0x21t
        -0x44t
        -0x55t
    .end array-data

    :array_c
    .array-data 1
        -0x4et
        -0x5ct
        -0x71t
        -0x43t
        0x62t
        0x23t
    .end array-data

    nop

    :array_d
    .array-data 1
        -0x15t
        -0x30t
        -0x3dt
        -0x2ct
        0x16t
        0x46t
        -0x22t
        -0x7ct
    .end array-data

    :array_e
    .array-data 1
        -0x5ft
        0x75t
        0x13t
        -0x3dt
        -0x7at
        -0x7et
    .end array-data

    nop

    :array_f
    .array-data 1
        -0x8t
        0x1t
        0x5ft
        -0x56t
        -0xet
        -0x19t
        0x2et
        0x1at
    .end array-data

    :array_10
    .array-data 1
        -0x37t
        0x2dt
        0x32t
        0x72t
        -0x28t
        -0x15t
    .end array-data

    nop

    :array_11
    .array-data 1
        -0x70t
        0x59t
        0x7et
        0x1bt
        -0x54t
        -0x72t
        0x7et
        -0x57t
    .end array-data

    :array_12
    .array-data 1
        0x4dt
        0xbt
        -0xdt
        0x6bt
        0x27t
        0x12t
        -0x4et
        -0x70t
        0x49t
        0x13t
        -0x14t
        0x6bt
        0x23t
        0x1ft
        -0x5ft
        -0x72t
        0x49t
        0x3t
        -0x41t
        -0x57t
        -0x2dt
        -0x20t
        -0x20t
        -0x7ct
        0x58t
        0x8t
        -0x11t
        0x3bt
        0x3at
        0x1dt
        -0x59t
    .end array-data

    :array_13
    .array-data 1
        0x2ct
        0x67t
        -0x61t
        0x4bt
        0x53t
        0x73t
        -0x40t
        -0x9t
    .end array-data

    :array_14
    .array-data 1
        -0x12t
        0x42t
        -0x71t
        -0x2ct
        0x4t
        -0x45t
    .end array-data

    nop

    :array_15
    .array-data 1
        -0x49t
        0x36t
        -0x3dt
        -0x43t
        0x70t
        -0x22t
        0x34t
        -0x1bt
    .end array-data

    :array_16
    .array-data 1
        0x73t
        -0x2bt
        -0x73t
        0x5ft
        0x6et
        0x4dt
    .end array-data

    nop

    :array_17
    .array-data 1
        0x2at
        -0x5ft
        -0x3ft
        0x36t
        0x1at
        0x28t
        0x23t
        -0x6dt
    .end array-data

    :array_18
    .array-data 1
        -0x7dt
        0x68t
        0x2at
        -0xat
        0x56t
        -0x1at
        -0x65t
        0x60t
        -0x79t
        0x70t
        0x35t
        -0xat
        0x46t
        -0x18t
        -0x79t
        0x62t
        -0x3et
        0x2ct
        0x24t
        -0x1bt
        0xbt
        -0x59t
        0xbt
        -0x79t
        0x71t
        0x24t
        0x35t
        -0x5et
        0x4dt
        -0x9t
        -0x67t
        0x6et
        -0x74t
        0x63t
    .end array-data

    nop

    :array_19
    .array-data 1
        -0x1et
        0x4t
        0x46t
        -0x2at
        0x22t
        -0x79t
        -0x17t
        0x7t
    .end array-data

    :array_1a
    .array-data 1
        0x7ct
        0x5t
        -0xbt
        0x5at
        0x71t
        0x74t
    .end array-data

    nop

    :array_1b
    .array-data 1
        0x25t
        0x71t
        -0x47t
        0x33t
        0x5t
        0x11t
        -0x61t
        -0x56t
    .end array-data

    :array_1c
    .array-data 1
        0x78t
        -0x7t
        -0x45t
        0x28t
        -0x5bt
        0x38t
        0x65t
        -0x47t
        0x61t
        -0x3t
        -0x4at
        0x7dt
        -0x4ct
        0x7ft
        0x20t
        -0x48t
        0x39t
        0x77t
        0x57t
        -0x65t
        -0x19t
        0x78t
        0x31t
        -0x4dt
        0x69t
        -0x1bt
        -0x42t
        0x66t
        -0x60t
    .end array-data

    nop

    :array_1d
    .array-data 1
        0x19t
        -0x6bt
        -0x29t
        0x8t
        -0x39t
        0xbt
        0x45t
        -0x24t
    .end array-data
.end method
