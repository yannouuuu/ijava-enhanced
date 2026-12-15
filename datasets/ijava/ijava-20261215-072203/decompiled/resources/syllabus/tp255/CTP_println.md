# void println(char[] codes, int[] r, int[]g, int[] b)

::: question
**La valeur d'une variable de type int[] une fois initialisée, comme vous le savez bien c'est ...**

- [ ] un entier
  > Hum, le tableau contient des entiers, mais la variable de type tableau est l'adresse mémoire du premier élément.
- [x] une adresse
  > Exactement ! Et du coup, println(t) n'affiche pas ce que l'on souhaiterait ...
- [ ] une liste d'entier
  > Ah non, la variable stocke juste l'information permettant d'accéder aux éléments en sachant juste où se trouve le premier (car les valeurs sont rangées consécutivement, c'est-à-dire les unes à la suite des autres)
:::

On comprend donc mieux maintenant pourquoi il est important et intéressant d'écrire cette fonction d'affichage ;)

<table>
<tr><th>Type de retour </th><th>Nom de la fonction</th><th>Paramètres</th></tr>
<tr><td><code>void</code></td>
    <td><code>println</code></td>
    <td><code>(char[] codes, int[] r, int[] g, int[] b)</code></td>
</tr>
<tr><td colspan="3">Affiche la palette passée en paramètre sous la forme d'une liste <code>lettre (r,g,b)</code> à raison d'un code couleur par ligne. On supposera la palette valide et il n'est pas nécessaire de le vérifier ici. Exemples (en supposant <code>codes</code>, <code>red</code>, <code>green</code> et <code>blue</code> déjà intialisés) :
<ul>
<li><code>println(codes, red, green, blue)</code> affichera :<br/>
<code>N (0,0,0)<br/>
B (255,255,255)<br/>
r (255,0,0)<br/>
v (0,255,0)<br/>
b (0,0,255)</br>
</code>
</li>
</ul>
</td></tr>
</table>
