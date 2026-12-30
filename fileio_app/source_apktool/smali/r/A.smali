.class public final Lr/A;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/i0;


# instance fields
.field public q:LS/g;


# virtual methods
.method public final Z(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    instance-of v0, p1, Lr/K;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lr/K;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-nez p1, :cond_1

    .line 10
    .line 11
    new-instance p1, Lr/K;

    .line 12
    .line 13
    invoke-direct {p1}, Lr/K;-><init>()V

    .line 14
    .line 15
    .line 16
    :cond_1
    iget-object v0, p0, Lr/A;->q:LS/g;

    .line 17
    .line 18
    new-instance v1, Lr/w;

    .line 19
    .line 20
    invoke-direct {v1, v0}, Lr/w;-><init>(LS/g;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p1, Lr/K;->c:Lr/w;

    .line 24
    .line 25
    return-object p1
.end method
