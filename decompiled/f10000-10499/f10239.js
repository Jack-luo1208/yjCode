function next() {
  if (closure_1_1.length) {
    const arr1 = closure_1_1.pop();
    const arr = closure_1_1;
    closure_1_2.value = arr1;
    closure_1_2.done = false;
    return closure_1_2;
  }
  closure_1_2.done = true;
  return closure_1_2;
}
