.class final Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "MainActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nexvo/mods/MainActivityKt;->NexvoRoot(Landroidx/compose/runtime/Composer;I)V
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
    c = "com.nexvo.mods.MainActivityKt$NexvoRoot$1$1"
    f = "MainActivity.kt"
    i = {}
    l = {
        0xaa,
        0xb1,
        0xc0
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field final synthetic $ctx:Landroid/content/Context;

.field final synthetic $prefs:Landroid/content/SharedPreferences;

.field final synthetic $screen$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/nexvo/mods/Screen;",
            ">;"
        }
    .end annotation
.end field

.field label:I


# direct methods
.method constructor <init>(Landroid/content/Context;Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/content/SharedPreferences;",
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/nexvo/mods/Screen;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$ctx:Landroid/content/Context;

    iput-object p2, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$prefs:Landroid/content/SharedPreferences;

    iput-object p3, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$screen$delegate:Landroidx/compose/runtime/MutableState;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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

    new-instance p1, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;

    iget-object v0, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$ctx:Landroid/content/Context;

    iget-object v1, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$prefs:Landroid/content/SharedPreferences;

    iget-object v2, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$screen$delegate:Landroidx/compose/runtime/MutableState;

    invoke-direct {p1, v0, v1, v2, p2}, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;-><init>(Landroid/content/Context;Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    check-cast p1, Lkotlin/coroutines/Continuation;

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

    invoke-virtual {p0, p1, p2}, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p1

    check-cast p1, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;

    sget-object p2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p1, p2}, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 169
    iget v1, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->label:I

    const/4 v2, 0x0

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 170
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object p1

    check-cast p1, Lkotlin/coroutines/CoroutineContext;

    new-instance v1, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$c$1;

    invoke-direct {v1, v2}, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$c$1;-><init>(Lkotlin/coroutines/Continuation;)V

    check-cast v1, Lkotlin/jvm/functions/Function2;

    move-object v6, p0

    check-cast v6, Lkotlin/coroutines/Continuation;

    iput v5, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->label:I

    invoke-static {p1, v1, v6}, Lkotlinx/coroutines/BuildersKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    .line 169
    :cond_4
    :goto_0
    check-cast p1, Lcom/nexvo/mods/Cfg;

    if-eqz p1, :cond_5

    .line 172
    sget-object v1, Lcom/nexvo/mods/AppState;->INSTANCE:Lcom/nexvo/mods/AppState;

    invoke-virtual {p1}, Lcom/nexvo/mods/Cfg;->getTgVerify()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Lcom/nexvo/mods/AppState;->setTgVerify(Ljava/lang/String;)V

    .line 173
    sget-object v1, Lcom/nexvo/mods/AppState;->INSTANCE:Lcom/nexvo/mods/AppState;

    invoke-virtual {p1}, Lcom/nexvo/mods/Cfg;->getTgExpired()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lcom/nexvo/mods/AppState;->setTgExpired(Ljava/lang/String;)V

    .line 175
    :cond_5
    sget-object p1, Lcom/nexvo/mods/NexvoApi;->INSTANCE:Lcom/nexvo/mods/NexvoApi;

    iget-object v1, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$ctx:Landroid/content/Context;

    invoke-virtual {p1, v1}, Lcom/nexvo/mods/NexvoApi;->deviceId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    .line 176
    iget-object v1, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$ctx:Landroid/content/Context;

    invoke-static {v1}, Lcom/nexvo/mods/MainActivityKt;->appVersion(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    .line 177
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object v5

    check-cast v5, Lkotlin/coroutines/CoroutineContext;

    new-instance v6, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;

    invoke-direct {v6, p1, v1, v2}, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1$1;-><init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    check-cast v6, Lkotlin/jvm/functions/Function2;

    move-object p1, p0

    check-cast p1, Lkotlin/coroutines/Continuation;

    iput v4, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->label:I

    invoke-static {v5, v6, p1}, Lkotlinx/coroutines/BuildersKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    return-object v0

    .line 192
    :cond_6
    :goto_1
    move-object p1, p0

    check-cast p1, Lkotlin/coroutines/Continuation;

    iput v3, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->label:I

    const-wide/16 v1, 0x5dc

    invoke-static {v1, v2, p1}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    return-object v0

    .line 193
    :cond_7
    :goto_2
    iget-object p1, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$screen$delegate:Landroidx/compose/runtime/MutableState;

    .line 194
    sget-object v0, Lcom/nexvo/mods/AppState;->INSTANCE:Lcom/nexvo/mods/AppState;

    invoke-virtual {v0}, Lcom/nexvo/mods/AppState;->getExpired()Z

    move-result v0

    if-eqz v0, :cond_8

    sget-object v0, Lcom/nexvo/mods/Screen;->EXPIRED:Lcom/nexvo/mods/Screen;

    goto :goto_3

    .line 195
    :cond_8
    iget-object v0, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$prefs:Landroid/content/SharedPreferences;

    const-string v1, "verified"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_9

    sget-object v0, Lcom/nexvo/mods/Screen;->VERIFY:Lcom/nexvo/mods/Screen;

    goto :goto_3

    .line 196
    :cond_9
    iget-object v0, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$prefs:Landroid/content/SharedPreferences;

    const-string v1, "welcomed"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_a

    sget-object v0, Lcom/nexvo/mods/Screen;->WELCOME:Lcom/nexvo/mods/Screen;

    goto :goto_3

    .line 197
    :cond_a
    iget-object v0, p0, Lcom/nexvo/mods/MainActivityKt$NexvoRoot$1$1;->$prefs:Landroid/content/SharedPreferences;

    const-string v1, "perms_done"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_b

    sget-object v0, Lcom/nexvo/mods/Screen;->PERMS:Lcom/nexvo/mods/Screen;

    goto :goto_3

    .line 198
    :cond_b
    sget-object v0, Lcom/nexvo/mods/Screen;->MAIN:Lcom/nexvo/mods/Screen;

    .line 193
    :goto_3
    invoke-static {p1, v0}, Lcom/nexvo/mods/MainActivityKt;->access$NexvoRoot$lambda$6(Landroidx/compose/runtime/MutableState;Lcom/nexvo/mods/Screen;)V

    .line 200
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method
