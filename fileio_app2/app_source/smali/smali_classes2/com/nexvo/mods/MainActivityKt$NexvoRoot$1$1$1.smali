.class final Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "MainActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/CoroutineScope;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlinx/coroutines/CoroutineScope;"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.nexvo.mods.MainActivityKt$NexvoRoot$1$1$1"
    f = "MainActivity.kt"
    i = {}
    l = {}
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field final synthetic $did:Ljava/lang/String;

.field final synthetic $ver:Ljava/lang/String;

.field label:I


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->$did:Ljava/lang/String;

    iput-object p2, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->$ver:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    new-instance p1, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;

    iget-object v0, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->$did:Ljava/lang/String;

    iget-object v1, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->$ver:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p2}, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;-><init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    check-cast p1, Lkotlin/coroutines/Continuation;

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/CoroutineScope;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p1

    check-cast p1, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;

    sget-object p2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p1, p2}, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    .line 177
    iget v0, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->label:I

    if-nez v0, :cond_3

    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 179
    :try_start_0
    sget-object p1, Lcom/nexvo/mods/NexvoApi;->INSTANCE:Lcom/nexvo/mods/NexvoApi;

    iget-object v0, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->$did:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lcom/nexvo/mods/NexvoApi;->findDevice(Ljava/lang/String;)Lcom/nexvo/mods/DevInfo;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 181
    invoke-virtual {p1}, Lcom/nexvo/mods/DevInfo;->getExists()Z

    move-result v0

    if-nez v0, :cond_0

    .line 182
    sget-object p1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string v1, " "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 183
    sget-object v0, Lcom/nexvo/mods/NexvoApi;->INSTANCE:Lcom/nexvo/mods/NexvoApi;

    iget-object v1, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->$did:Ljava/lang/String;

    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v3, "MODEL"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->$ver:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, p1, v3}, Lcom/nexvo/mods/NexvoApi;->register(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    invoke-static {p1}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    goto :goto_0

    .line 185
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const/16 v2, 0x3e8

    int-to-long v2, v2

    div-long/2addr v0, v2

    .line 186
    invoke-virtual {p1}, Lcom/nexvo/mods/DevInfo;->getExpireAt()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    if-lez v2, :cond_1

    invoke-virtual {p1}, Lcom/nexvo/mods/DevInfo;->getExpireAt()J

    move-result-wide v2

    cmp-long p1, v2, v0

    if-gtz p1, :cond_1

    sget-object p1, Lcom/nexvo/mods/AppState;->INSTANCE:Lcom/nexvo/mods/AppState;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lcom/nexvo/mods/AppState;->setExpired(Z)V

    .line 188
    :cond_1
    :goto_0
    sget-object p1, Lcom/nexvo/mods/NexvoApi;->INSTANCE:Lcom/nexvo/mods/NexvoApi;

    iget-object v0, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->$did:Ljava/lang/String;

    iget-object v1, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;->$ver:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Lcom/nexvo/mods/NexvoApi;->beat(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 191
    :catch_0
    :cond_2
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1

    .line 177
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
