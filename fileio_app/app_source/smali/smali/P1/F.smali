.class public final LP1/F;
.super Lx1/c;
.source "SourceFile"


# instance fields
.field public g:LP1/G;

.field public h:LP1/f;

.field public i:LP1/H;

.field public j:LM1/U;

.field public k:Ljava/lang/Object;

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:LP1/G;

.field public n:I


# direct methods
.method public constructor <init>(LP1/G;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP1/F;->m:LP1/G;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lx1/c;-><init>(Lv1/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LP1/F;->l:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LP1/F;->n:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LP1/F;->n:I

    .line 9
    .line 10
    iget-object p1, p0, LP1/F;->m:LP1/G;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LP1/G;->i(LP1/f;Lv1/d;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    sget-object p1, Lw1/a;->d:Lw1/a;

    .line 17
    .line 18
    return-object p1
.end method
