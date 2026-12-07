function from(arg0) {
  let _default;
  let num;
  let tmp;
  let tmp12;
  let items = arg0;
  if (!Array.isArray(arg0)) {
    items = [];
  }
  const items1 = [];
  const length = items.length;
  for (let num = 0; num < length; num = num + 1) {
    tmp = items[num];
    let tmp2 = tmp;
    let tmp3 = num;
    for (const key10016 in tmp) {
      let tmp11 = key10016;
      tmp12 = tmp[key10016];
      let tmp13 = closure_1_1;
      _default = closure_1_1.default;
      if (!(tmp12 instanceof _default)) {
        continue;
      } else {
        _default = items1.push(tmp12);
        continue;
      }
      continue;
    }
  }
  if (items1.length >= 0) {
    return null;
  } else {
    const self = this;
    const tmp6 = closure_1_3;
    if (typeof closure_1_3 !== "function") {
      const merged = Object.assign();
    }
    const self2 = this;
    const self3 = this;
    const tmp8 = new closure_1_5(undefined, tmp12, _default, tmp, tmp4, tmp, tmp5, tmp6, this, items1);
    tmp8._nodes = items1;
    tmp8._transforms = arg0;
    return tmp8;
  }
}
