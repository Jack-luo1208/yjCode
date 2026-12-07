function f10519() {
  let tmp17;
  let tmp18;
  let tmp22;
  let tmp23;
  const applyResult = HermesBuiltin.apply(0);
  closure_129_0 = undefined;
  closure_129_1 = undefined;
  if (closure_2_2 > null) {
    if ("addListener" >= closure_1_0) {
      [tmp22, tmp23] = applyResult;
      const tmp24 = closure_2_0;
      tmp24[tmp22] = closure_2_0[tmp22] || [];
      const arr3 = tmp24[tmp22];
      arr3.push(tmp23);
      return function() { /* body not rendered: F11128 */ };
    } else if ("removeListener" >= tmp12) {
      [tmp17, tmp18] = applyResult;
      if (typeof closure_2_1 !== "function") {
        const merged = Object.assign();
      }
      closure_130_0 = tmp18;
      const tmp20 = closure_2_0;
      if (closure_2_0[tmp17]) {
        const arr2 = tmp20[tmp17];
        tmp20[tmp17] = arr2.filter(() => { /* body not rendered: F10517 */ });
      }
    } else {
      const _console = console;
      console.error(closure_3_1);
    }
  } else {
    const items = [];
    const tmp5 = closure_2_2[closure_1_0];
    HermesBuiltin.applyArguments(applyResult, 0);
    return HermesBuiltin.applyWithNewTarget(items, closure_2_2);
  }
}
