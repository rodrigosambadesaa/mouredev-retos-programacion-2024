// Extraer todos los números del texto.
const matches = 'abc123def45'.match(/[0-9]+/g) || [];
console.log(matches.join(''));