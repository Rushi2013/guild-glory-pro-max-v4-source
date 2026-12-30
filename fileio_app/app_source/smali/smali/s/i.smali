.class public final Ls/i;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:LS/q;

.field public final synthetic f:Ls/u;

.field public final synthetic g:Lr/H;

.field public final synthetic h:Z

.field public final synthetic i:Lp/m;

.field public final synthetic j:Z

.field public final synthetic k:I

.field public final synthetic l:LS/c;

.field public final synthetic m:Lr/h;

.field public final synthetic n:LS/h;

.field public final synthetic o:Lr/f;

.field public final synthetic p:Lkotlin/jvm/functions/Function1;

.field public final synthetic q:I

.field public final synthetic r:I


# direct methods
.method public constructor <init>(LS/q;Ls/u;Lr/H;ZLp/m;ZILS/c;Lr/h;LS/h;Lr/f;Lkotlin/jvm/functions/Function1;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls/i;->e:LS/q;

    .line 2
    .line 3
    iput-object p2, p0, Ls/i;->f:Ls/u;

    .line 4
    .line 5
    iput-object p3, p0, Ls/i;->g:Lr/H;

    .line 6
    .line 7
    iput-boolean p4, p0, Ls/i;->h:Z

    .line 8
    .line 9
    iput-object p5, p0, Ls/i;->i:Lp/m;

    .line 10
    .line 11
    iput-boolean p6, p0, Ls/i;->j:Z

    .line 12
    .line 13
    iput p7, p0, Ls/i;->k:I

    .line 14
    .line 15
    iput-object p8, p0, Ls/i;->l:LS/c;

    .line 16
    .line 17
    iput-object p9, p0, Ls/i;->m:Lr/h;

    .line 18
    .line 19
    iput-object p10, p0, Ls/i;->n:LS/h;

    .line 20
    .line 21
    iput-object p11, p0, Ls/i;->o:Lr/f;

    .line 22
    .line 23
    iput-object p12, p0, Ls/i;->p:Lkotlin/jvm/functions/Function1;

    .line 24
    .line 25
    iput p13, p0, Ls/i;->q:I

    .line 26
    .line 27
    iput p14, p0, Ls/i;->r:I

    .line 28
    .line 29
    const/4 p1, 0x2

    .line 30
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    check-cast v13, LG/p;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    iget v1, v0, Ls/i;->q:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, LG/d;->T(I)I

    .line 19
    .line 20
    .line 21
    move-result v14

    .line 22
    iget v1, v0, Ls/i;->r:I

    .line 23
    .line 24
    invoke-static {v1}, LG/d;->T(I)I

    .line 25
    .line 26
    .line 27
    move-result v15

    .line 28
    iget-object v9, v0, Ls/i;->m:Lr/h;

    .line 29
    .line 30
    iget-object v10, v0, Ls/i;->n:LS/h;

    .line 31
    .line 32
    iget-object v1, v0, Ls/i;->e:LS/q;

    .line 33
    .line 34
    iget-object v2, v0, Ls/i;->f:Ls/u;

    .line 35
    .line 36
    iget-object v3, v0, Ls/i;->g:Lr/H;

    .line 37
    .line 38
    iget-boolean v4, v0, Ls/i;->h:Z

    .line 39
    .line 40
    iget-object v5, v0, Ls/i;->i:Lp/m;

    .line 41
    .line 42
    iget-boolean v6, v0, Ls/i;->j:Z

    .line 43
    .line 44
    iget v7, v0, Ls/i;->k:I

    .line 45
    .line 46
    iget-object v8, v0, Ls/i;->l:LS/c;

    .line 47
    .line 48
    iget-object v11, v0, Ls/i;->o:Lr/f;

    .line 49
    .line 50
    iget-object v12, v0, Ls/i;->p:Lkotlin/jvm/functions/Function1;

    .line 51
    .line 52
    invoke-static/range {v1 .. v15}, LY/d;->w(LS/q;Ls/u;Lr/H;ZLp/m;ZILS/c;Lr/h;LS/h;Lr/f;Lkotlin/jvm/functions/Function1;LG/p;II)V

    .line 53
    .line 54
    .line 55
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 56
    .line 57
    return-object v1
.end method
