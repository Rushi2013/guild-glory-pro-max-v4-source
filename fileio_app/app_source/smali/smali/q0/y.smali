.class public final Lq0/y;
.super Lq0/Z;
.source "SourceFile"


# static fields
.field public static final O:LZ/g;


# instance fields
.field public M:Lq0/w;

.field public N:Lq0/x;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    invoke-static {}, LZ/J;->g()LZ/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, LZ/t;->h:I

    .line 6
    .line 7
    sget-wide v1, LZ/t;->e:J

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, LZ/g;->e(J)V

    .line 10
    .line 11
    .line 12
    const/high16 v1, 0x3f800000    # 1.0f

    .line 13
    .line 14
    invoke-virtual {v0, v1}, LZ/g;->k(F)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {v0, v1}, LZ/g;->l(I)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lq0/y;->O:LZ/g;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lq0/D;Lq0/w;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lq0/Z;-><init>(Lq0/D;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lq0/y;->M:Lq0/w;

    .line 5
    .line 6
    iget-object p1, p1, Lq0/D;->f:Lq0/D;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance v0, Lq0/x;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lq0/x;-><init>(Lq0/y;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iput-object v0, p0, Lq0/y;->N:Lq0/x;

    .line 17
    .line 18
    check-cast p2, LS/p;

    .line 19
    .line 20
    iget-object p1, p2, LS/p;->d:LS/p;

    .line 21
    .line 22
    iget p1, p1, LS/p;->f:I

    .line 23
    .line 24
    and-int/lit16 p1, p1, 0x200

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 32
    .line 33
    .line 34
    throw p1
.end method


# virtual methods
.method public final D0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/y;->N:Lq0/x;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lq0/x;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lq0/x;-><init>(Lq0/y;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lq0/y;->N:Lq0/x;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final G0()Lq0/O;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/y;->N:Lq0/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public final I0()LS/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/y;->M:Lq0/w;

    .line 2
    .line 3
    check-cast v0, LS/p;

    .line 4
    .line 5
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 6
    .line 7
    return-object v0
.end method

.method public final N(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/y;->M:Lq0/w;

    .line 2
    .line 3
    iget-object v1, p0, Lq0/Z;->p:Lq0/Z;

    .line 4
    .line 5
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, p0, v1, p1}, Lq0/w;->f(Lq0/N;Lo0/D;I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final Q(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/y;->M:Lq0/w;

    .line 2
    .line 3
    iget-object v1, p0, Lq0/Z;->p:Lq0/Z;

    .line 4
    .line 5
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, p0, v1, p1}, Lq0/w;->c(Lq0/N;Lo0/D;I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final R(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/y;->M:Lq0/w;

    .line 2
    .line 3
    iget-object v1, p0, Lq0/Z;->p:Lq0/Z;

    .line 4
    .line 5
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, p0, v1, p1}, Lq0/w;->a(Lq0/N;Lo0/D;I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final U0(LZ/p;Lc0/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/Z;->p:Lq0/Z;

    .line 2
    .line 3
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Lq0/Z;->A0(LZ/p;Lc0/b;)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lq0/Z;->o:Lq0/D;

    .line 10
    .line 11
    invoke-static {p2}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lr0/w;

    .line 16
    .line 17
    invoke-virtual {p2}, Lr0/w;->getShowLayoutBounds()Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    sget-object p2, Lq0/y;->O:LZ/g;

    .line 24
    .line 25
    invoke-virtual {p0, p1, p2}, Lq0/Z;->B0(LZ/p;LZ/g;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final a(J)Lo0/M;
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2}, Lo0/M;->h0(J)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq0/y;->M:Lq0/w;

    .line 5
    .line 6
    iget-object v1, p0, Lq0/Z;->p:Lq0/Z;

    .line 7
    .line 8
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, p0, v1, p1, p2}, Lq0/w;->h(Lo0/G;Lo0/D;J)Lo0/F;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Lq0/Z;->X0(Lo0/F;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lq0/Z;->S0()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public final c(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/y;->M:Lq0/w;

    .line 2
    .line 3
    iget-object v1, p0, Lq0/Z;->p:Lq0/Z;

    .line 4
    .line 5
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, p0, v1, p1}, Lq0/w;->d(Lq0/N;Lo0/D;I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final c0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lq0/Z;->V0(JFLkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lq0/N;->j:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lq0/Z;->T0()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lq0/Z;->r0()Lo0/F;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1}, Lo0/F;->j()V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lq0/Z;->p:Lq0/Z;

    .line 20
    .line 21
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public final f1(Lq0/w;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/y;->M:Lq0/w;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, LS/p;

    .line 11
    .line 12
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 13
    .line 14
    iget v0, v0, LS/p;->f:I

    .line 15
    .line 16
    and-int/lit16 v0, v0, 0x200

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    :goto_0
    iput-object p1, p0, Lq0/y;->M:Lq0/w;

    .line 28
    .line 29
    return-void
.end method

.method public final k0(Lo0/l;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/y;->N:Lq0/x;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, v0, Lq0/O;->t:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/Integer;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/high16 p1, -0x80000000

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-static {p0, p1}, Lq0/f;->c(Lq0/N;Lo0/l;)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    :goto_0
    return p1
.end method
