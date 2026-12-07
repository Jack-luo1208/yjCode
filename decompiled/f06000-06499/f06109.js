function createStandardRouterNavigator(arg0, arg1) {
  const items = [, ];
  const applyResult = HermesBuiltin.apply(2);
  items[0] = closure_1_4().createStandardNavigator(arg0);
  items[1] = arg1;
  HermesBuiltin.applyArguments(applyResult, 2);
  return HermesBuiltin.applyWithNewTarget(items, undefined);
}
