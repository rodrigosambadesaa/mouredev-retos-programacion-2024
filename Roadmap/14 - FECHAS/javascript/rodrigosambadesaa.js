const current = new Date();
const birth = new Date(1994, 9, 14, 12, 0, 0);
let years = current.getFullYear() - birth.getFullYear();
const anniversary = new Date(birth); anniversary.setFullYear(birth.getFullYear() + years);
if (current < anniversary) years--;
const formats = [{dateStyle:'short'},{dateStyle:'medium'},{dateStyle:'long'},{dateStyle:'full'},{weekday:'long'},{month:'long'},{year:'numeric'},{day:'numeric'},{hour:'numeric',minute:'numeric',second:'numeric'},{weekday:'short',year:'numeric',month:'2-digit',day:'2-digit'}];
console.log('Years elapsed:', years);
formats.forEach(format => console.log(new Intl.DateTimeFormat('en-US', format).format(birth)));