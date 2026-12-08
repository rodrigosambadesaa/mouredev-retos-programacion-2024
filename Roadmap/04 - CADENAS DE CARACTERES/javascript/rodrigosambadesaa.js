// Reto #04: a palindrome check ignoring punctuation and case.



const normalized = 'Anita lava la tina'.replace(/[^a-z0-9]/gi, '').toLowerCase(); console.log(normalized === [...normalized].reverse().join(''));





