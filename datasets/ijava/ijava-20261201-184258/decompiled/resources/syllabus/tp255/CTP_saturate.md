# void saturate(int max, int[] r, int[]g, int[] b)

On souhaite une fonction fixant une valeur maximale ne pouvant être dépassée par aucune composante de couleur.


::: question
**Ainsi, avec cette couleur (255, 185, 96), l'appel à la fonction saturate avec un max de 180 produira **

- [ ] (255, 255, 255)
  > Euh, la valeur max a utilisé est celle précisé en paramètre, pas l'une des composantes de la couleur ...
- [ ] (180, 180, 180]
  > Hum, non plus, ce n'est pas le max que l'on fixe sur toutes les composantes, il ne faut remplacer que si la valeur est plus grande que le max !
- [x] (180, 180, 96) 
  > Bien joué, c'est tout à fait ça :)
:::

<table>
<tr><th>Type de retour </th><th>Nom de la fonction</th><th>Paramètres</th></tr>
<tr><td><code>void</code></td>
    <td><code>saturate</code></td>
    <td><code>(int max, int[] r, int[] g, int[] b)</code></td>
</tr>
<tr><td colspan="3">Modifie les composantes RGB de la couleur pour s'assurer qu'aucune d'elle ne soit supérieure à <code>max</code>.</td>
</tr>
</table>