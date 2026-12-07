function guarded() {
  let self = closure_1_1;
  const applyWithGuard = closure_2_2.applyWithGuard;
  const applyResult = HermesBuiltin.apply(0);
  const tmp4 = closure_1_0;
  if (closure_1_1 > null) {
    self = this;
  }
  return applyWithGuard(tmp4, self, applyResult, null, closure_1_2);
}
