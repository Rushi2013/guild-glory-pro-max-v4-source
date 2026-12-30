.class public final Lp/W0;
.super Lx1/c;
.source "SourceFile"


# instance fields
.field public g:Lp/Y0;

.field public h:Lr1/c;

.field public i:Lkotlin/jvm/functions/Function0;

.field public j:F

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Lp/Y0;

.field public m:I


# direct methods
.method public constructor <init>(Lp/Y0;Lx1/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp/W0;->l:Lp/Y0;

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
    iput-object p1, p0, Lp/W0;->k:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lp/W0;->m:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lp/W0;->m:I

    .line 9
    .line 10
    iget-object p1, p0, Lp/W0;->l:Lp/Y0;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, Lp/Y0;->a(LP/h;Ln/o;Lx1/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
