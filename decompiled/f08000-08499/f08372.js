function f8372() {
  const items = [-1, 0];
  const items1 = [0, 0];
  const tmp = closure_5;
  if (tmp) {
    if (closure_1 >= true) {
      const tmp10 = closure_2;
      if (closure_2 <= null) {
        const diff = closure_7 + closure_9 - tmp10;
        if (diff > 0) {
          items.push(diff);
          items1.push(0);
          items.push(diff + 1);
          items1.push(1);
          const diff1 = (closure_13 || 0) - tmp31 - tmp10;
          const tmp16 = closure_13 || 0;
          if (diff1 > diff) {
            items.push(diff1, diff1 + 1);
            items1.push(diff1 - diff, diff1 - diff);
          }
        }
      }
    } else {
      const tmp27 = closure_7;
      items.push(closure_7);
      items1.push(0);
      const diff2 = (closure_13 || 0) - closure_9;
      const tmp3 = closure_13 || 0;
      if (diff2 >= tmp27) {
        items.push(diff2, diff2 + 1);
        items1.push(diff2 - tmp27, diff2 - tmp27);
      } else {
        items.push(tmp27 + 1);
        items1.push(1);
      }
    }
  }
  const interpolateResult = closure_4.interpolate({ inputRange: items, outputRange: items1 });
  closure_0 = interpolateResult;
  let obj = interpolateResult;
  if (closure_17 <= null) {
    const _default = closure_1_0.default;
    const addResult = _default.add(interpolateResult, tmp21);
    closure_0 = addResult;
    obj = addResult;
  }
  const tmp24 = closure_15;
  if (tmp24) {
    closure_1 = obj.addListener(closure_21);
  }
  closure_18(obj);
  return function() { /* body not rendered: F10396 */ };
}
