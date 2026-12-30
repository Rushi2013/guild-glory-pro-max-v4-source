.class public final Lx/c;
.super Lq0/m;
.source "SourceFile"

# interfaces
.implements Lq0/w;
.implements Lq0/k0;
.implements LX/c;


# instance fields
.field public s:Lkotlin/jvm/functions/Function0;

.field public t:Z

.field public final u:Lk0/C;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lq0/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx/c;->s:Lkotlin/jvm/functions/Function0;

    .line 5
    .line 6
    new-instance p1, Lx/b;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, p0, v0}, Lx/b;-><init>(Lx/c;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    sget-object v1, Lk0/w;->a:Lk0/i;

    .line 13
    .line 14
    new-instance v1, Lk0/C;

    .line 15
    .line 16
    invoke-direct {v1, v0, v0, v0, p1}, Lk0/C;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Lq0/m;->w0(Lq0/l;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lx/c;->u:Lk0/C;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final L(LX/s;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, LX/s;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput-boolean p1, p0, Lx/c;->t:Z

    .line 6
    .line 7
    return-void
.end method

.method public final N()V
    .locals 1

    .line 1
    iget-object v0, p0, Lx/c;->u:Lk0/C;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk0/C;->N()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final W(Lk0/i;Lk0/j;J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lx/c;->u:Lk0/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lk0/C;->W(Lk0/i;Lk0/j;J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final h(Lo0/G;Lo0/D;J)Lo0/F;
    .locals 4

    .line 1
    sget v0, Landroidx/compose/foundation/text/handwriting/a;->a:F

    .line 2
    .line 3
    invoke-interface {p1, v0}, LL0/b;->k(F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sget v1, Landroidx/compose/foundation/text/handwriting/a;->b:F

    .line 8
    .line 9
    invoke-interface {p1, v1}, LL0/b;->k(F)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    mul-int/lit8 v2, v1, 0x2

    .line 14
    .line 15
    mul-int/lit8 v3, v0, 0x2

    .line 16
    .line 17
    invoke-static {v2, v3, p3, p4}, LF1/a;->U(IIJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide p3

    .line 21
    invoke-interface {p2, p3, p4}, Lo0/D;->a(J)Lo0/M;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    iget p3, p2, Lo0/M;->e:I

    .line 26
    .line 27
    sub-int/2addr p3, v3

    .line 28
    iget p4, p2, Lo0/M;->d:I

    .line 29
    .line 30
    sub-int/2addr p4, v2

    .line 31
    new-instance v2, LD/a0;

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    invoke-direct {v2, p2, v1, v0, v3}, LD/a0;-><init>(Ljava/lang/Object;III)V

    .line 35
    .line 36
    .line 37
    sget-object p2, Ls1/u;->d:Ls1/u;

    .line 38
    .line 39
    invoke-interface {p1, p4, p3, p2, v2}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method
