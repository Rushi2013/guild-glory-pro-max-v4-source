.class public final LP1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP1/e;


# instance fields
.field public final d:LP1/e;


# direct methods
.method public constructor <init>(LP1/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP1/d;->d:LP1/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(LP1/f;Lv1/d;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, LD1/t;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LQ1/c;->b:LR1/u;

    .line 7
    .line 8
    iput-object v1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 9
    .line 10
    new-instance v1, LP1/c;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, v0, p1, v2}, LP1/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LP1/d;->d:LP1/e;

    .line 17
    .line 18
    invoke-interface {p1, v1, p2}, LP1/e;->i(LP1/f;Lv1/d;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object p2, Lw1/a;->d:Lw1/a;

    .line 23
    .line 24
    if-ne p1, p2, :cond_0

    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 28
    .line 29
    return-object p1
.end method
