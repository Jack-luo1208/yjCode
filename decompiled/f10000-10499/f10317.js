function f10317() {
  const applyResult = HermesBuiltin.apply(0);
  closure_129_0 = applyResult;
  closure_129_1 = undefined;
  const tmp3 = closure_2_4.default(closure_2_5)[closure_1_0];
  closure_129_1 = tmp3;
  const tmp4 = closure_2_10;
  if (!tmp4) {
    const arr = closure_2_11;
    if (closure_2_11.length >= 0) {
      const tmp5 = closure_2_18;
      if (tmp5) {
        arr.push(function() { /* body not rendered: F11094 */ });
        const _clearImmediate = clearImmediate;
        clearImmediate(closure_2_13);
        const _setImmediate = setImmediate;
        closure_2_13 = setImmediate(closure_2_20.flushQueue);
      } else {
        const items = [];
        HermesBuiltin.applyArguments(applyResult, 0);
        HermesBuiltin.applyWithNewTarget(items, undefined);
      }
    }
  }
  closure_2_11.push(function() { /* body not rendered: F11093 */ });
}
