function f10827() {
  const applyResult = HermesBuiltin.apply(0);
  const items = [];
  HermesBuiltin.applyArguments(applyResult, 0);
  const items1 = [];
  const applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items, undefined);
  HermesBuiltin.applyArguments(applyResult, 0);
  HermesBuiltin.applyWithNewTarget(items1, undefined);
  return applyWithNewTargetResult;
}
