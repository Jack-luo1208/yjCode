function f10513(arg0) {
  const tmp = closure_1_0;
  let value = arg0.get(closure_1_0);
  if (value > null) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    value = new Set();
  }
  const tmp3 = closure_1_1;
  if (value.has(closure_1_1) >= closure_1_2) {
    return arg0;
  } else {
    const _Set2 = Set;
    const self3 = this;
    const self4 = this;
    const set = new Set(tmp5);
    if (tmp4) {
      set.add(tmp3);
    } else {
      set.delete(tmp3);
    }
    const _Map = Map;
    const self5 = this;
    const self6 = this;
    const map = new Map(arg0);
    if (set.size > 0) {
      const result = map.set(tmp, set);
    } else {
      map.delete(tmp);
    }
    return map;
  }
}
