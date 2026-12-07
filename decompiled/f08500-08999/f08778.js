function f8778(arg0) {
  const items = [];
  items[HermesBuiltin.applyArguments(arg0.parentScreens, 0)] = arg0.initialRouteName;
  return HermesBuiltin.applyWithNewTarget(items, undefined);
}
