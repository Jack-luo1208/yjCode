function f11011(arg0) {
  let found;
  const tmp = closure_1_0;
  if (arg0.includes(closure_1_0)) {
    found = arg0.filter(() => { /* body not rendered: F11208 */ });
  } else {
    found = [];
    found[HermesBuiltin.applyArguments(arg0, 0)] = tmp;
  }
  return found;
}
