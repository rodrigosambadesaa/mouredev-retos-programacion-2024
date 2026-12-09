function sum(left, right) {
  return left + right;
}

function assert(condition, message) {
  if (!condition) throw new Error(message);
}

function testSum() {
  assert(sum(2, 3) === 5, '2 + 3 must equal 5');
  assert(sum(-10, 4) === -6, '-10 + 4 must equal -6');
  assert(sum(0, 0) === 0, '0 + 0 must equal 0');
}

function testProfile() {
  const profile = {
    name: 'Rodrigo',
    age: 32,
    birth_date: '1994-10-14',
    programming_languages: ['JavaScript', 'C', 'Java']
  };
  const fields = ['name', 'age', 'birth_date', 'programming_languages'];
  fields.forEach((field) => assert(Object.prototype.hasOwnProperty.call(profile, field), `Missing field: ${field}`));
  assert(profile.name === 'Rodrigo', 'Unexpected name');
  assert(profile.age === 32, 'Unexpected age');
  assert(profile.birth_date === '1994-10-14', 'Unexpected birth date');
  assert(profile.programming_languages.length === 3, 'Unexpected languages');
}

testSum();
testProfile();
console.log('All tests passed');