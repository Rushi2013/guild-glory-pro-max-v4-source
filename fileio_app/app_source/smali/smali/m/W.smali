.class public final Lm/W;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:LD1/t;

.field public final synthetic f:F

.field public final synthetic g:Lm/f;

.field public final synthetic h:Lm/j;

.field public final synthetic i:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(LD1/t;FLm/f;Lm/j;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm/W;->e:LD1/t;

    .line 2
    .line 3
    iput p2, p0, Lm/W;->f:F

    .line 4
    .line 5
    iput-object p3, p0, Lm/W;->g:Lm/f;

    .line 6
    .line 7
    iput-object p4, p0, Lm/W;->h:Lm/j;

    .line 8
    .line 9
    iput-object p5, p0, Lm/W;->i:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    iget-object p1, p0, Lm/W;->e:LD1/t;

    .line 8
    .line 9
    iget-object p1, p1, LD1/t;->d:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Lm/h;

    .line 16
    .line 17
    iget-object v5, p0, Lm/W;->h:Lm/j;

    .line 18
    .line 19
    iget-object v6, p0, Lm/W;->i:Lkotlin/jvm/functions/Function1;

    .line 20
    .line 21
    iget v3, p0, Lm/W;->f:F

    .line 22
    .line 23
    iget-object v4, p0, Lm/W;->g:Lm/f;

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, Lm/e;->g(Lm/h;JFLm/f;Lm/j;Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 29
    .line 30
    return-object p1
.end method
