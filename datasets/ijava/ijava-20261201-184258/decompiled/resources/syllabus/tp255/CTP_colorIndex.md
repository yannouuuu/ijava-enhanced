# int colorIndex(char[] codes, char letter)

On souhaite maintenant disposer d'une fonction <code>colorIndex</code> permettant pour une tableau de caractères et une lettre donnée, déterminer sa position dans le tableau, c'est-à-dire son indice. 

<table>
   <tr><td><code>letters</code></td><td>'B'</td><td>'r'</td><td>'v'</td><td>'b'</td><td>'N'</td></tr>
</table>

<table>
<tr><th>Type de retour </th><th>Nom de la fonction</th><th>Paramètres</th></tr>
<tr><td><code>int</code></td>
<td><code>colorIndex</code></td>
<td><code>(char[] codes, char lettre)</code></td>
</tr>
<tr><td colspan="3">Retourne l'indice de la <code>lettre</code> dans <code>codes</code> si elle est présente dans la palette de couleurs et <code>-1</code> sinon. Exemples:
<ul>
<li><code>colorIndex(codes, 'b')</code> retourne l'indice <code>3</code> car <code>'b'</code> est bien présent dans la constante <code>codes</code> définie précédemment.</li>
<li><code>colorIndex(codes, 'z')</code> retourne l'indice <code>-1</code> car <code>'z'</code> n'est pas présent dans <code>codes</code>.</li>
</ul>
</td></tr>
</table>