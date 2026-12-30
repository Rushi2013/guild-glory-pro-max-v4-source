.class public final Lr/o;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:Lo0/M;

.field public final synthetic f:Lo0/D;

.field public final synthetic g:Lo0/G;

.field public final synthetic h:I

.field public final synthetic i:I

.field public final synthetic j:Lr/q;


# direct methods
.method public constructor <init>(Lo0/M;Lo0/D;Lo0/G;IILr/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr/o;->e:Lo0/M;

    .line 2
    .line 3
    iput-object p2, p0, Lr/o;->f:Lo0/D;

    .line 4
    .line 5
    iput-object p3, p0, Lr/o;->g:Lo0/G;

    .line 6
    .line 7
    iput p4, p0, Lr/o;->h:I

    .line 8
    .line 9
    iput p5, p0, Lr/o;->i:I

    .line 10
    .line 11
    iput-object p6, p0, Lr/o;->j:Lr/q;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lo0/L;

    .line 3
    .line 4
    iget-object p1, p0, Lr/o;->g:Lo0/G;

    .line 5
    .line 6
    invoke-interface {p1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    iget-object p1, p0, Lr/o;->j:Lr/q;

    .line 11
    .line 12
    iget-object v6, p1, Lr/q;->a:LS/i;

    .line 13
    .line 14
    iget-object v2, p0, Lr/o;->f:Lo0/D;

    .line 15
    .line 16
    iget-object v1, p0, Lr/o;->e:Lo0/M;

    .line 17
    .line 18
    iget v4, p0, Lr/o;->h:I

    .line 19
    .line 20
    iget v5, p0, Lr/o;->i:I

    .line 21
    .line 22
    invoke-static/range {v0 .. v6}, Lr/n;->b(Lo0/L;Lo0/M;Lo0/D;LL0/k;IILS/i;)V

    .line 23
    .line 24
    .line 25
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 26
    .line 27
    return-object p1
.end method
