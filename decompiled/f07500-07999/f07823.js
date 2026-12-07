function Class() {
  let merged;
  const self = this;
  const apply = closure_1_0.apply;
  const tmp2 = closure_1_0;
  if (tmp == apply) {
    merged = Object.assign(self);
  } else {
    merged = apply(self, arguments);
  }
  return merged;
}
