.class public final LG/R0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm/p;


# instance fields
.field public final d:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(FFLm/o;)V
    .locals 4

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p3}, Lm/o;->b()I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, La/a;->O(II)LI1/d;

    move-result-object v0

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v0}, Ls1/n;->K(Ljava/lang/Iterable;)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    invoke-virtual {v0}, LI1/b;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    move-object v2, v0

    check-cast v2, LI1/c;

    .line 9
    iget-boolean v2, v2, LI1/c;->f:Z

    if-eqz v2, :cond_0

    .line 10
    move-object v2, v0

    check-cast v2, LI1/c;

    invoke-virtual {v2}, LI1/c;->a()I

    move-result v2

    .line 11
    new-instance v3, Lm/A;

    invoke-virtual {p3, v2}, Lm/o;->a(I)F

    move-result v2

    invoke-direct {v3, p1, p2, v2}, Lm/A;-><init>(FFF)V

    .line 12
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 13
    :cond_0
    iput-object v1, p0, LG/R0;->d:Ljava/util/ArrayList;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    packed-switch p1, :pswitch_data_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LG/R0;->d:Ljava/util/ArrayList;

    return-void

    .line 3
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    const/16 v0, 0x20

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, LG/R0;->d:Ljava/util/ArrayList;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    sget-object v1, Lf0/h;->b:Lf0/h;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public b(FFFFFF)V
    .locals 9

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v8, Lf0/i;

    .line 4
    .line 5
    move-object v1, v8

    .line 6
    move v2, p1

    .line 7
    move v3, p2

    .line 8
    move v4, p3

    .line 9
    move v5, p4

    .line 10
    move v6, p5

    .line 11
    move v7, p6

    .line 12
    invoke-direct/range {v1 .. v7}, Lf0/i;-><init>(FFFFFF)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public c(FFFFFF)V
    .locals 9

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v8, Lf0/n;

    .line 4
    .line 5
    move-object v1, v8

    .line 6
    move v2, p1

    .line 7
    move v3, p2

    .line 8
    move v4, p3

    .line 9
    move v5, p4

    .line 10
    move v6, p5

    .line 11
    move v7, p6

    .line 12
    invoke-direct/range {v1 .. v7}, Lf0/n;-><init>(FFFFFF)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public d(F)V
    .locals 2

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lf0/j;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lf0/j;-><init>(F)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public e(F)V
    .locals 2

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lf0/o;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lf0/o;-><init>(F)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public f(FF)V
    .locals 2

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lf0/k;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, Lf0/k;-><init>(FF)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public g(FF)V
    .locals 2

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lf0/p;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, Lf0/p;-><init>(FF)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public get(I)Lm/z;
    .locals 1

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lm/A;

    .line 8
    .line 9
    return-object p1
.end method

.method public h(FF)V
    .locals 2

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lf0/l;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, Lf0/l;-><init>(FF)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public i(FFFF)V
    .locals 2

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lf0/q;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2, p3, p4}, Lf0/q;-><init>(FFFF)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public j(F)V
    .locals 2

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lf0/s;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lf0/s;-><init>(F)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public k(F)V
    .locals 2

    .line 1
    iget-object v0, p0, LG/R0;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lf0/r;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lf0/r;-><init>(F)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
