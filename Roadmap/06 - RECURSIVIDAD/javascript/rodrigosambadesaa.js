function countdown(value) {
  if (value < 0) return;
  console.log(value);
  countdown(value - 1);
}

countdown(100);