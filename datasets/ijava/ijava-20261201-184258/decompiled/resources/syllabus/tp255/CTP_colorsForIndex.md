# int[] colorsForIndex(int[] r, int[] g, int[] b, int index)

On souhaite maintenant disposer d'une fonction permettant pour une palette et un indice donné, obtenir les composantes de couleurs correspondantes. 

<table>
   <tr><td>red</td><td>255</td><td>255</td><td>0</td><td>0</td><td>0</td></tr>
   <tr><td>green</td><td>255</td><td>0</td><td>255</td><td>0</td><td>0</td></tr>
   <tr><td>blue</td><td>255</td><td>0</td><td>0</td><td>255</td><td>0</td></tr>
</table>

::: question
**Ainsi, l'appel colorsForIndex(red, green, blue, 2), retournera**

- [ ] [255, 255, 255]
  > Ah non, ces informations correspondent à l'indice 0 !
- [x] [0, 255, 0]
  > Exactement : red[2] = 0, green[2] = 255 et blue[2] = 0
- [ ] [255, 0, 0]
  > Ah non, ces informations correspondent à l'indice 1, mais rappelez-vous que le premier indice vaut 0 !
:::

<table>
<tr><th>Type de retour </th><th>Nom de la fonction</th><th>Paramètres</th></tr>
<tr><td><code>int[]</code></td>
    <td><code>colorsForIndex</code></td>
    <td><code>(int[] r, int[] g, int[] b, int index)</code></td>
</tr>
<tr><td colspan="3">Retourne un tableau d'entiers contenant les composantes RGB (données dans <code>r</code>, <code>g</code> et <code>b</code>) de l'indice donné si il est valide, ou un tableau vide sinon (dit autrement, un tableau de taille 0). On suppose la palette valide, c'est-à-dire que les 3 tableaux ont la même taille. Exemples:
<ul>
<li><code>colorsForIndex(red, green, blue, 0)</code> retourne le tableau <code>[255, 255, 255]</code> car <code>B</code> est bien présent dans la constante <code>codes</code> définie précédemment et correspond à la couleur blanche.</li>
<li><code>colorsForIndex(red, green, blue, 5)</code> retourne un tableau vide <code>[]</code> car <code>5</code> n'est pas un indice valide (le dernier valide étant 4).</li>
</ul>
</td></tr>
</table>
