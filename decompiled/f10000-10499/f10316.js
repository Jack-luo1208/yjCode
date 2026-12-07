function f10316() {
  const push = closure_2_12.push;
  const items = [];
  items[0] = closure_1_0;
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 1);
  HermesBuiltin.applyWithNewTarget(items, closure_2_12);
  const tmp4 = closure_2_18;
  if (tmp4) {
    const _clearImmediate = clearImmediate;
    clearImmediate(closure_2_13);
    const _setImmediate = setImmediate;
    closure_2_13 = setImmediate(closure_2_20.flushQueue);
  }
}
