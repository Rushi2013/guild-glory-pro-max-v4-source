.class public final Lm/V;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:LD1/t;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lm/f;

.field public final synthetic h:Lm/o;

.field public final synthetic i:Lm/j;

.field public final synthetic j:F

.field public final synthetic k:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(LD1/t;Ljava/lang/Object;Lm/f;Lm/o;Lm/j;FLkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm/V;->e:LD1/t;

    .line 2
    .line 3
    iput-object p2, p0, Lm/V;->f:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lm/V;->g:Lm/f;

    .line 6
    .line 7
    iput-object p4, p0, Lm/V;->h:Lm/o;

    .line 8
    .line 9
    iput-object p5, p0, Lm/V;->i:Lm/j;

    .line 10
    .line 11
    iput p6, p0, Lm/V;->j:F

    .line 12
    .line 13
    iput-object p7, p0, Lm/V;->k:Lkotlin/jvm/functions/Function1;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v10

    .line 7
    new-instance p1, Lm/h;

    .line 8
    .line 9
    iget-object v0, p0, Lm/V;->g:Lm/f;

    .line 10
    .line 11
    invoke-interface {v0}, Lm/f;->d()Ly/s;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v0}, Lm/f;->e()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    new-instance v9, LA/I;

    .line 20
    .line 21
    iget-object v0, p0, Lm/V;->i:Lm/j;

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-direct {v9, v0, v1}, LA/I;-><init>(Lm/j;I)V

    .line 25
    .line 26
    .line 27
    iget-object v3, p0, Lm/V;->h:Lm/o;

    .line 28
    .line 29
    iget-object v1, p0, Lm/V;->f:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v0, p1

    .line 32
    move-wide v4, v10

    .line 33
    move-wide v7, v10

    .line 34
    invoke-direct/range {v0 .. v9}, Lm/h;-><init>(Ljava/lang/Object;Ly/s;Lm/o;JLjava/lang/Object;JLkotlin/jvm/functions/Function0;)V

    .line 35
    .line 36
    .line 37
    iget v3, p0, Lm/V;->j:F

    .line 38
    .line 39
    iget-object v4, p0, Lm/V;->g:Lm/f;

    .line 40
    .line 41
    iget-object v5, p0, Lm/V;->i:Lm/j;

    .line 42
    .line 43
    iget-object v6, p0, Lm/V;->k:Lkotlin/jvm/functions/Function1;

    .line 44
    .line 45
    move-object v0, p1

    .line 46
    move-wide v1, v10

    .line 47
    invoke-static/range {v0 .. v6}, Lm/e;->g(Lm/h;JFLm/f;Lm/j;Lkotlin/jvm/functions/Function1;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lm/V;->e:LD1/t;

    .line 51
    .line 52
    iput-object p1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 53
    .line 54
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 55
    .line 56
    return-object p1
.end method
