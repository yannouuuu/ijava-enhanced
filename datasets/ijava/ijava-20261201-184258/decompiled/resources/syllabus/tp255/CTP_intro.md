# Nouveau changement de représentation des images !

Comme vous l'avez sûrement appris, notre langage de programmation a connu une évolution significative avec l'ajout d'une structure de données, le tableau, qui nous permet (enfin !) de gérer un ensemble de valeurs de même type !

Quand on pense à la représentation actuelle de nos images, qui ne nécessite pas moins de 3 chaînes de caractères et pas mal de code pour gérer les décalages au sein de certaines chaînes ... peut-être que les tableaux pourraient nous aider à simplifier tout cela ?

Si l'on reprend notre palette de couleurs d'exemple de la `Semaine3` :

<table>
   <tr><td>Noir</td><td>Blanc</td><td>Rouge</td><td>Vert</td><td>Bleu</td>></tr>
   <tr><td>0,0,0</td><td>255,255,255</td><td>255,0,0</td><td>0,255,0</td><td>0,0,255</td>></tr>
   <tr><td>N</td><td>B</td><td>r</td><td>v</td><td>b</td>></tr>
</table>

Il serait bien plus simple de représenter notre palette avec quatre tableaux :
1. un tableau de caractères contenant les différentes lettres représentant les couleurs disponibles,
1. trois tableaux d'entiers, un par composante de couleur pour représenter la couleur RGB associée à une lettre.

Si l'on aligne proprement ces tableaux, le même indice nous permettra de sélectionner facilement les informations nous intéressant !

Voici une représentation de la nouvelle représentation proposée : 

<table>
   <tr><td><code>letters</code></td><td>'B'</td><td>'r'</td><td>'v'</td><td>'b'</td><td>'N'</td></tr>
   <tr><td><code>red</code></td><td>255</td><td>255</td><td>0,</td><td>0</td><td>0</td></tr>
   <tr><td><code>green</code></td><td>255</td><td>0</td><td>255</td><td>0</td><td>0</td></tr>
   <tr><td><code>blue</code></td><td>255</td><td>0</td><td>0</td><td>255</td><td>0</td></tr>
</table>

Ainsi, lorsque l'on connait l'indice de la couleur souhaitée, on accède directement avec le même indice à ses composantes RGB :)

::: question
**Ainsi, l'indice 1 permet d'obtenir quelles informations ?**

- [ ] B, 255, 255, 255
  > Ah non, ces informations correspondent à l'indice 0 !
- [x] r, 255, 0, 0
  > Exactement : letters[1] = 'r', red[1] = 255, green[1] = 0 et blue[1] = 0
- [ ] v, 0, 255, 0
  > Ah non, ces informations correspondent à l'indice 2 !
- [ ] aucune idée, j'ai pas compris la représentation
  > Regardez le tableau donné en exemple, chaque colonne est accessible grâce à un indice. Si on prend l'indice 0, cela permet d'accéder à la première case du tableau letters, mais ce même indice permet aussi d'accéder à la première case des tableaux red, green et blue. Regardez la réponse ci-dessus pour voir comment avec le même indice, en allant chercher les informations dans les différents tableaux, on peut récupérer le symbole de la couleur (dans letters) et ses composantes de couleur dans les autres tableaux (red, green et blue).
:::
