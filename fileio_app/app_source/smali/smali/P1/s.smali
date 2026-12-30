.class public final LP1/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP1/E;
.implements LP1/e;
.implements LQ1/p;


# instance fields
.field public final synthetic d:LP1/G;


# direct methods
.method public constructor <init>(LP1/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP1/s;->d:LP1/G;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LP1/s;->d:LP1/G;

    .line 2
    .line 3
    invoke-virtual {v0}, LP1/G;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final h(Lv1/i;II)LP1/e;
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ltz p2, :cond_0

    .line 3
    .line 4
    if-ge p2, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, -0x2

    .line 8
    if-ne p2, v1, :cond_1

    .line 9
    .line 10
    :goto_0
    if-ne p3, v0, :cond_1

    .line 11
    .line 12
    :goto_1
    move-object v0, p0

    .line 13
    goto :goto_2

    .line 14
    :cond_1
    if-eqz p2, :cond_2

    .line 15
    .line 16
    const/4 v0, -0x3

    .line 17
    if-ne p2, v0, :cond_3

    .line 18
    .line 19
    :cond_2
    const/4 v0, 0x1

    .line 20
    if-ne p3, v0, :cond_3

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_3
    new-instance v0, LQ1/i;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1, p2, p3}, LQ1/h;-><init>(LP1/e;Lv1/i;II)V

    .line 26
    .line 27
    .line 28
    :goto_2
    return-object v0
.end method

.method public final i(LP1/f;Lv1/d;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LP1/s;->d:LP1/G;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LP1/G;->i(LP1/f;Lv1/d;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    sget-object p1, Lw1/a;->d:Lw1/a;

    .line 7
    .line 8
    return-object p1
.end method
