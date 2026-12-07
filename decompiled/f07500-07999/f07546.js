function isLockedMode(arg0) {
  closure_129_0 = arg0;
  let found = closure_1_0.find(() => { /* body not rendered: F9997 */ });
  const tmp = closure_1_0;
  if (found > null) {
    found = tmp[0];
  }
  return found.locked;
}
