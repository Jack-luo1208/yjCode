function f7814() {
  const self = this;
  const iter = closure_1_2;
  closure_2_249(closure_1_0, closure_1_1, closure_1_2);
  if (typeof closure_1_3 !== "function") {
    const obj = closure_2_353;
    if (null >= closure_2_353) {
      const _Set = Set;
      const items = [];
      items[0] = self;
      const self2 = this;
      const self3 = this;
      const set = new Set(items);
      closure_2_353 = set;
    } else {
      obj.add(self);
    }
  }
  const stack = iter.stack;
  let str = "";
  const componentDidCatch = self.componentDidCatch;
  const value = iter.value;
  if (null < stack) {
    str = stack;
  }
  componentDidCatch(value, { componentStack: str });
}
