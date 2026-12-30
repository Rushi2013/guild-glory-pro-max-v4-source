.class public final Ll/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/q;


# instance fields
.field public final a:Lm/a0;

.field public final b:LG/c0;

.field public final synthetic c:Ll/m;


# direct methods
.method public constructor <init>(Ll/m;Lm/a0;LG/c0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll/l;->c:Ll/m;

    .line 5
    .line 6
    iput-object p2, p0, Ll/l;->a:Lm/a0;

    .line 7
    .line 8
    iput-object p3, p0, Ll/l;->b:LG/c0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lo0/D;->R(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final c(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lo0/D;->Q(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final d(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lo0/D;->c(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final f(Lq0/N;Lo0/D;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lo0/D;->N(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final h(Lo0/G;Lo0/D;J)Lo0/F;
    .locals 4

    .line 1
    invoke-interface {p2, p3, p4}, Lo0/D;->a(J)Lo0/M;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance p3, LA/y;

    .line 6
    .line 7
    iget-object p4, p0, Ll/l;->c:Ll/m;

    .line 8
    .line 9
    const/16 v0, 0xd

    .line 10
    .line 11
    invoke-direct {p3, p4, v0, p0}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, LA/h0;

    .line 15
    .line 16
    const/16 v1, 0x10

    .line 17
    .line 18
    invoke-direct {v0, v1, p4}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Ll/l;->a:Lm/a0;

    .line 22
    .line 23
    invoke-virtual {v1, p3, v0}, Lm/a0;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm/Z;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    invoke-interface {p1}, Lo0/m;->A()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget p3, p2, Lo0/M;->d:I

    .line 34
    .line 35
    iget v0, p2, Lo0/M;->e:I

    .line 36
    .line 37
    invoke-static {p3, v0}, Li0/c;->c(II)J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {p3}, Lm/Z;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    check-cast p3, LL0/j;

    .line 47
    .line 48
    iget-wide v0, p3, LL0/j;->a:J

    .line 49
    .line 50
    :goto_0
    const/16 p3, 0x20

    .line 51
    .line 52
    shr-long v2, v0, p3

    .line 53
    .line 54
    long-to-int p3, v2

    .line 55
    const-wide v2, 0xffffffffL

    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    and-long/2addr v2, v0

    .line 61
    long-to-int v2, v2

    .line 62
    new-instance v3, Ll/k;

    .line 63
    .line 64
    invoke-direct {v3, p4, p2, v0, v1}, Ll/k;-><init>(Ll/m;Lo0/M;J)V

    .line 65
    .line 66
    .line 67
    sget-object p2, Ls1/u;->d:Ls1/u;

    .line 68
    .line 69
    invoke-interface {p1, p3, v2, p2, v3}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1
.end method
