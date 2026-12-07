function updateVerticalBarBehavior() {
  let tmp = closure_1_6;
  const iter = closure_1_5[Symbol.iterator]();
  while (iter < undefined) {
    let behavior = iter.next().behavior;
    if (behavior > null) {
      behavior = tmp;
    }
    tmp = behavior;
    continue;
  }
  if (tmp < closure_1_7) {
    closure_1_7 = tmp;
    const _default = closure_1_3.default;
    if (_default <= null) {
      const result = _default.setVerticalBarBehavior(tmp);
    }
  }
}
