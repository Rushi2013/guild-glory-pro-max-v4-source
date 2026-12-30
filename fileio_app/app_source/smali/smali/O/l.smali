.class public final LO/l;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:LO/o;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:I


# direct methods
.method public constructor <init>(LO/o;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LO/l;->e:LO/o;

    .line 2
    .line 3
    iput-object p2, p0, LO/l;->f:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LO/l;->g:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, LO/l;->h:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p5, p0, LO/l;->i:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p6, p0, LO/l;->j:Ljava/lang/Object;

    .line 12
    .line 13
    iput-object p7, p0, LO/l;->k:Ljava/lang/Object;

    .line 14
    .line 15
    iput-object p8, p0, LO/l;->l:Ljava/lang/Object;

    .line 16
    .line 17
    iput p9, p0, LO/l;->m:I

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, LG/p;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LO/l;->m:I

    .line 10
    .line 11
    invoke-static {p1}, LG/d;->T(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    or-int/lit8 v9, p1, 0x1

    .line 16
    .line 17
    iget-object v6, p0, LO/l;->k:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v7, p0, LO/l;->l:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v0, p0, LO/l;->e:LO/o;

    .line 22
    .line 23
    iget-object v1, p0, LO/l;->f:Ljava/lang/Object;

    .line 24
    .line 25
    iget-object v2, p0, LO/l;->g:Ljava/lang/Object;

    .line 26
    .line 27
    iget-object v3, p0, LO/l;->h:Ljava/lang/Object;

    .line 28
    .line 29
    iget-object v4, p0, LO/l;->i:Ljava/lang/Object;

    .line 30
    .line 31
    iget-object v5, p0, LO/l;->j:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-virtual/range {v0 .. v9}, LO/o;->g(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LG/p;I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 37
    .line 38
    return-object p1
.end method
