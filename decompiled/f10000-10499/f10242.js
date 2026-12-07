function next() {
  const arr = closure_1_0.shift();
  return { done: arr === undefined, value: arr };
}
