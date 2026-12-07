# char convert(int r, int g, int b)

On souhaite pouvoir convertir une image en couleurs en une image en niveau de gris, avec très peu de niveaux : soit noir, soit gris, soit blanc.

Pour cela, le principe consiste à faire la somme des composantes RGB et déterminer dans quel intervalle on se trouve :

<table>
   <tr><td>0 à 255</td><td>256 à 512</td><td>513 à 765</td></tr>
   <tr><td>b</td><td>g</td><td>w</td>
   <tr><td>noir (black)</td><td>gris (grey)</td><td>blanc (white)</td><</tr>
</table>

<table>
<tr><th>Type de retour </th><th>Nom de la fonction</th><th>Paramètres</th></tr>
<tr><td><code>char</code></td>
    <td><code>convert</code></td>
    <td><code>(int r, int g, int b)</code></td>
</tr>
<tr><td colspan="3">Retourne le caractère <code>b</code> si la somme des composantes de couleurs est entre 0 et 255, ou  <code>g</code> si elle est entre 256 et 512 ou <code>w</code> sinon. Exemples:
<ul>
<li><code>convert(255, 0, 0)</code> retourne le caractère <code>b</code> car 255+0+0=255 appartient à [0, 255].</li>
<li><code>convert(255, 255, 0)</code> retourne le caractère <code>g</code> car 255+255+0=510 appartient à [256, 512].</li>
<li><code>convert(200, 200, 200)</code> retourne le caractère <code>w</code> car 200+200+200=600 appartient à [513, 765].</li>
</ul>
</td></tr>
</table>