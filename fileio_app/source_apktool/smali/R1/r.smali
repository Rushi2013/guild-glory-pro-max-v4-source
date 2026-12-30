.class public LR1/r;
.super LM1/a;
.source "SourceFile"

# interfaces
.implements Lx1/d;


# instance fields
.field public final g:Lv1/d;


# direct methods
.method public constructor <init>(Lv1/d;Lv1/i;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p2, v0}, LM1/a;-><init>(Lv1/i;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LR1/r;->g:Lv1/d;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public B(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR1/r;->g:Lv1/d;

    .line 2
    .line 3
    invoke-static {v0}, LY/h;->w(Lv1/d;)Lv1/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1}, LM1/x;->q(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1, v0}, LR1/a;->i(Ljava/lang/Object;Lv1/d;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public D(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR1/r;->g:Lv1/d;

    .line 2
    .line 3
    invoke-static {p1}, LM1/x;->q(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lv1/d;->r(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final U()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final h()Lx1/d;
    .locals 2

    .line 1
    iget-object v0, p0, LR1/r;->g:Lv1/d;

    .line 2
    .line 3
    instance-of v1, v0, Lx1/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lx1/d;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method
