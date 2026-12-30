.class public Lcom/softworks/ytlite/WatchProfile;
.super Ljava/lang/Object;
.source "WatchProfile.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/WatchProfile$Action;,
        Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0013\u0008\u0016\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u001b\u001a\u00020\u0000R\u001a\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/softworks/ytlite/WatchProfile;",
        "",
        "seed",
        "",
        "(J)V",
        "actions",
        "",
        "Lcom/softworks/ytlite/WatchProfile$Action;",
        "getActions",
        "()Ljava/util/List;",
        "backSec",
        "",
        "getBackSec",
        "()I",
        "jitter",
        "getJitter",
        "pauseMs",
        "getPauseMs",
        "scrollPauseMs",
        "getScrollPauseMs",
        "scrollSteps",
        "getScrollSteps",
        "skipSec",
        "getSkipSec",
        "watchMs",
        "getWatchMs",
        "()J",
        "asRepeat",
        "Action",
        "WatchProfileImpl",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final actions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/WatchProfile$Action;",
            ">;"
        }
    .end annotation
.end field

.field private final backSec:I

.field private final jitter:I

.field private final pauseMs:I

.field private final scrollPauseMs:I

.field private final scrollSteps:I

.field private final skipSec:I

.field private final watchMs:J


# direct methods
.method public constructor <init>(J)V
    .locals 7
    .param p1, "seed"    # J

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    nop

    .line 26
    new-instance v0, Ljava/util/Random;

    const-wide/16 v1, 0x5eed

    xor-long/2addr v1, p1

    invoke-direct {v0, v1, v2}, Ljava/util/Random;-><init>(J)V

    .line 29
    .local v0, "rng":Ljava/util/Random;
    nop

    .line 30
    const-wide/32 v1, 0x83d60

    long-to-float v1, v1

    .line 31
    invoke-virtual {v0}, Ljava/util/Random;->nextFloat()F

    move-result v2

    const v3, 0x3f19999a    # 0.6f

    mul-float/2addr v2, v3

    const v3, 0x3ecccccd    # 0.4f

    add-float/2addr v2, v3

    .line 30
    mul-float/2addr v1, v2

    .line 31
    float-to-long v1, v1

    .line 29
    const-wide/32 v3, 0xea60

    add-long/2addr v1, v3

    iput-wide v1, p0, Lcom/softworks/ytlite/WatchProfile;->watchMs:J

    .line 39
    invoke-static {}, Lkotlin/collections/CollectionsKt;->createListBuilder()Ljava/util/List;

    move-result-object v1

    move-object v2, v1

    .local v2, "$this$_init__u24lambda_u240":Ljava/util/List;
    const/4 v3, 0x0

    .line 40
    .local v3, "$i$a$-buildList-WatchProfile$1":I
    const/16 v4, 0x64

    invoke-virtual {v0, v4}, Ljava/util/Random;->nextInt(I)I

    move-result v5

    const/16 v6, 0x19

    if-ge v5, v6, :cond_0

    sget-object v5, Lcom/softworks/ytlite/WatchProfile$Action;->SKIP:Lcom/softworks/ytlite/WatchProfile$Action;

    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    :cond_0
    invoke-virtual {v0, v4}, Ljava/util/Random;->nextInt(I)I

    move-result v5

    const/16 v6, 0x12

    if-ge v5, v6, :cond_1

    sget-object v5, Lcom/softworks/ytlite/WatchProfile$Action;->BACK:Lcom/softworks/ytlite/WatchProfile$Action;

    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    :cond_1
    invoke-virtual {v0, v4}, Ljava/util/Random;->nextInt(I)I

    move-result v4

    const/16 v5, 0x16

    if-ge v4, v5, :cond_2

    sget-object v4, Lcom/softworks/ytlite/WatchProfile$Action;->PAUSE:Lcom/softworks/ytlite/WatchProfile$Action;

    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    :cond_2
    nop

    .line 39
    .end local v2    # "$this$_init__u24lambda_u240":Ljava/util/List;
    .end local v3    # "$i$a$-buildList-WatchProfile$1":I
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->build(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 43
    invoke-static {v1, v0}, Lkotlin/collections/CollectionsKt;->shuffled(Ljava/lang/Iterable;Ljava/util/Random;)Ljava/util/List;

    move-result-object v1

    .line 39
    iput-object v1, p0, Lcom/softworks/ytlite/WatchProfile;->actions:Ljava/util/List;

    .line 45
    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    add-int/lit8 v1, v1, 0x3

    iput v1, p0, Lcom/softworks/ytlite/WatchProfile;->skipSec:I

    .line 46
    const/4 v1, 0x5

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    add-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/softworks/ytlite/WatchProfile;->backSec:I

    .line 47
    const/16 v1, 0x898

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    add-int/lit16 v1, v1, 0x320

    iput v1, p0, Lcom/softworks/ytlite/WatchProfile;->pauseMs:I

    .line 48
    const/16 v1, 0x6a4

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    add-int/lit16 v1, v1, 0x320

    iput v1, p0, Lcom/softworks/ytlite/WatchProfile;->jitter:I

    .line 49
    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    add-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/softworks/ytlite/WatchProfile;->scrollSteps:I

    .line 50
    const/16 v1, 0x3e8

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    add-int/lit16 v1, v1, 0x1f4

    iput v1, p0, Lcom/softworks/ytlite/WatchProfile;->scrollPauseMs:I

    .line 51
    .end local v0    # "rng":Ljava/util/Random;
    nop

    .line 12
    return-void
.end method


# virtual methods
.method public final asRepeat()Lcom/softworks/ytlite/WatchProfile;
    .locals 15

    .line 60
    new-instance v10, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;

    .line 61
    nop

    .line 62
    const-wide/32 v0, 0xafc8

    long-to-float v2, v0

    .line 63
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v3

    double-to-float v3, v3

    .line 62
    mul-float/2addr v2, v3

    .line 63
    float-to-long v2, v2

    .line 61
    add-long v1, v2, v0

    .line 64
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v3

    .line 65
    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    .line 66
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v7

    const/16 v0, 0x384

    int-to-double v11, v0

    mul-double/2addr v7, v11

    double-to-int v0, v7

    add-int/lit16 v7, v0, 0x258

    .line 67
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v8

    const/4 v0, 0x2

    int-to-double v11, v0

    mul-double/2addr v8, v11

    double-to-int v0, v8

    add-int/lit8 v8, v0, 0x1

    .line 68
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v11

    const/16 v0, 0x1f4

    int-to-double v13, v0

    mul-double/2addr v11, v13

    double-to-int v0, v11

    add-int/lit16 v9, v0, 0x190

    .line 60
    move-object v0, v10

    invoke-direct/range {v0 .. v9}, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;-><init>(JLjava/util/List;IIIIII)V

    check-cast v10, Lcom/softworks/ytlite/WatchProfile;

    return-object v10
.end method

.method public getActions()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/WatchProfile$Action;",
            ">;"
        }
    .end annotation

    .line 17
    iget-object v0, p0, Lcom/softworks/ytlite/WatchProfile;->actions:Ljava/util/List;

    return-object v0
.end method

.method public getBackSec()I
    .locals 1

    .line 19
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile;->backSec:I

    return v0
.end method

.method public getJitter()I
    .locals 1

    .line 21
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile;->jitter:I

    return v0
.end method

.method public getPauseMs()I
    .locals 1

    .line 20
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile;->pauseMs:I

    return v0
.end method

.method public getScrollPauseMs()I
    .locals 1

    .line 23
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile;->scrollPauseMs:I

    return v0
.end method

.method public getScrollSteps()I
    .locals 1

    .line 22
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile;->scrollSteps:I

    return v0
.end method

.method public getSkipSec()I
    .locals 1

    .line 18
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile;->skipSec:I

    return v0
.end method

.method public getWatchMs()J
    .locals 2

    .line 16
    iget-wide v0, p0, Lcom/softworks/ytlite/WatchProfile;->watchMs:J

    return-wide v0
.end method
