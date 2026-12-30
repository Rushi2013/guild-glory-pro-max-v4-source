.class public final Lw/h;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LS/q;

.field public final synthetic g:Lz0/G;

.field public final synthetic h:Lkotlin/jvm/functions/Function1;

.field public final synthetic i:I

.field public final synthetic j:Z

.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:LA/Z;

.field public final synthetic n:I

.field public final synthetic o:I


# direct methods
.method public constructor <init>(Ljava/lang/String;LS/q;Lz0/G;Lkotlin/jvm/functions/Function1;IZIILA/Z;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw/h;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lw/h;->f:LS/q;

    .line 4
    .line 5
    iput-object p3, p0, Lw/h;->g:Lz0/G;

    .line 6
    .line 7
    iput-object p4, p0, Lw/h;->h:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput p5, p0, Lw/h;->i:I

    .line 10
    .line 11
    iput-boolean p6, p0, Lw/h;->j:Z

    .line 12
    .line 13
    iput p7, p0, Lw/h;->k:I

    .line 14
    .line 15
    iput p8, p0, Lw/h;->l:I

    .line 16
    .line 17
    iput-object p9, p0, Lw/h;->m:LA/Z;

    .line 18
    .line 19
    iput p10, p0, Lw/h;->n:I

    .line 20
    .line 21
    iput p11, p0, Lw/h;->o:I

    .line 22
    .line 23
    const/4 p1, 0x2

    .line 24
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, LG/p;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lw/h;->n:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, LG/d;->T(I)I

    .line 14
    .line 15
    .line 16
    move-result v10

    .line 17
    iget v6, p0, Lw/h;->k:I

    .line 18
    .line 19
    iget v11, p0, Lw/h;->o:I

    .line 20
    .line 21
    iget-object v0, p0, Lw/h;->e:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v1, p0, Lw/h;->f:LS/q;

    .line 24
    .line 25
    iget-object v2, p0, Lw/h;->g:Lz0/G;

    .line 26
    .line 27
    iget-object v3, p0, Lw/h;->h:Lkotlin/jvm/functions/Function1;

    .line 28
    .line 29
    iget v4, p0, Lw/h;->i:I

    .line 30
    .line 31
    iget-boolean v5, p0, Lw/h;->j:Z

    .line 32
    .line 33
    iget v7, p0, Lw/h;->l:I

    .line 34
    .line 35
    iget-object v8, p0, Lw/h;->m:LA/Z;

    .line 36
    .line 37
    invoke-static/range {v0 .. v11}, Lw/N;->a(Ljava/lang/String;LS/q;Lz0/G;Lkotlin/jvm/functions/Function1;IZIILA/Z;LG/p;II)V

    .line 38
    .line 39
    .line 40
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 41
    .line 42
    return-object p1
.end method
