function f8107() {
  const applyResult = HermesBuiltin.apply(0);
  const tmp3 = closure_1_1;
  if (closure_1_1.onComplete) {
    const onComplete = tmp3.onComplete;
    const items = [];
    HermesBuiltin.applyArguments(applyResult, 0);
    HermesBuiltin.applyWithNewTarget(items, tmp3);
  }
  const tmp11 = closure_1_0;
  if (tmp11) {
    const items1 = [];
    HermesBuiltin.applyArguments(applyResult, 0);
    HermesBuiltin.applyWithNewTarget(items1, undefined);
  }
}
