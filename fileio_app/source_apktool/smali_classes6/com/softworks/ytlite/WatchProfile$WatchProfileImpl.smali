.class final Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;
.super Lcom/softworks/ytlite/WatchProfile;
.source "WatchProfile.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/softworks/ytlite/WatchProfile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "WatchProfileImpl"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0012\u0008\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\n\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\u0008\u0012\u0006\u0010\u000c\u001a\u00020\u0008\u0012\u0006\u0010\r\u001a\u00020\u0008\u00a2\u0006\u0002\u0010\u000eR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\u0008X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\u0008X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0012R\u0014\u0010\n\u001a\u00020\u0008X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0012R\u0014\u0010\r\u001a\u00020\u0008X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0012R\u0014\u0010\u000c\u001a\u00020\u0008X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u0008X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;",
        "Lcom/softworks/ytlite/WatchProfile;",
        "watchMs",
        "",
        "actions",
        "",
        "Lcom/softworks/ytlite/WatchProfile$Action;",
        "skipSec",
        "",
        "backSec",
        "pauseMs",
        "jitter",
        "scrollSteps",
        "scrollPauseMs",
        "(JLjava/util/List;IIIIII)V",
        "getActions",
        "()Ljava/util/List;",
        "getBackSec",
        "()I",
        "getJitter",
        "getPauseMs",
        "getScrollPauseMs",
        "getScrollSteps",
        "getSkipSec",
        "getWatchMs",
        "()J",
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
.method public constructor <init>(JLjava/util/List;IIIIII)V
    .locals 2
    .param p1, "watchMs"    # J
    .param p3, "actions"    # Ljava/util/List;
    .param p4, "skipSec"    # I
    .param p5, "backSec"    # I
    .param p6, "pauseMs"    # I
    .param p7, "jitter"    # I
    .param p8, "scrollSteps"    # I
    .param p9, "scrollPauseMs"    # I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "+",
            "Lcom/softworks/ytlite/WatchProfile$Action;",
            ">;IIIIII)V"
        }
    .end annotation

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    const-wide/16 v0, 0x0

    invoke-direct {p0, v0, v1}, Lcom/softworks/ytlite/WatchProfile;-><init>(J)V

    .line 73
    iput-wide p1, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->watchMs:J

    .line 74
    iput-object p3, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->actions:Ljava/util/List;

    .line 75
    iput p4, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->skipSec:I

    .line 76
    iput p5, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->backSec:I

    .line 77
    iput p6, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->pauseMs:I

    .line 78
    iput p7, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->jitter:I

    .line 79
    iput p8, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->scrollSteps:I

    .line 80
    iput p9, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->scrollPauseMs:I

    .line 72
    return-void

    :array_0
    .array-data 1
        -0x4ft
        0x2ct
        0x28t
        0x26t
        -0x54t
        -0x2t
        -0x5at
    .end array-data

    :array_1
    .array-data 1
        -0x30t
        0x4ft
        0x5ct
        0x4ft
        -0x3dt
        -0x70t
        -0x2bt
        -0x57t
    .end array-data
.end method


# virtual methods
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

    .line 74
    iget-object v0, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->actions:Ljava/util/List;

    return-object v0
.end method

.method public getBackSec()I
    .locals 1

    .line 76
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->backSec:I

    return v0
.end method

.method public getJitter()I
    .locals 1

    .line 78
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->jitter:I

    return v0
.end method

.method public getPauseMs()I
    .locals 1

    .line 77
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->pauseMs:I

    return v0
.end method

.method public getScrollPauseMs()I
    .locals 1

    .line 80
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->scrollPauseMs:I

    return v0
.end method

.method public getScrollSteps()I
    .locals 1

    .line 79
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->scrollSteps:I

    return v0
.end method

.method public getSkipSec()I
    .locals 1

    .line 75
    iget v0, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->skipSec:I

    return v0
.end method

.method public getWatchMs()J
    .locals 2

    .line 73
    iget-wide v0, p0, Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;->watchMs:J

    return-wide v0
.end method
